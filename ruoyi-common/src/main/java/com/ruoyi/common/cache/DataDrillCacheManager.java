package com.ruoyi.common.cache;

import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.TimePointUtils;
import com.ruoyi.common.utils.TimeRangeOptimizer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/**
 * 数据钻取缓存管理器
 * 实现基于时间点的智能缓存策略
 * 
 * @author system
 */
@Component
public class DataDrillCacheManager {
    
    private static final Logger log = LoggerFactory.getLogger(DataDrillCacheManager.class);
    
    @Autowired
    private RedisCache redisCache;
    
    @Autowired
    private CacheExpirationStrategy expirationStrategy;

    @Autowired
    private DataDrillCacheMonitor cacheMonitor;

    @Autowired
    private QueryPerformanceMonitor performanceMonitor;

    @Autowired
    private CacheFallbackStrategy fallbackStrategy;
    
    /**
     * 获取时间范围内的数据，优先从缓存获取
     * 
     * @param deptId 部门ID
     * @param dataFlag 数据标识
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @param groupOption 聚合选项
     * @param dataSupplier 数据提供者（当缓存未命中时调用）
     * @return 完整的时间序列数据
     */
    public List<Map<String, Object>> getTimeRangeData(
            Long deptId, String dataFlag, Date startDate, Date endDate, 
            String groupOption, Supplier<List<Map<String, Object>>> dataSupplier) {
        
        long startTime = System.currentTimeMillis();
        
        // 1. 生成时间点列表
        List<String> timePoints = TimePointUtils.generateTimePoints(startDate, endDate, groupOption);
        log.debug("数据钻取缓存查询：部门{}，数据类型{}，时间点数量{}", deptId, dataFlag, timePoints.size());
        
        // 2. 检查缓存，分离已缓存和未缓存的时间点
        Map<String, Map<String, Object>> cachedData = new LinkedHashMap<>();
        List<String> missingTimePoints = new ArrayList<>();
        int cacheHits = 0;
        
        for (String timePoint : timePoints) {
            String cacheKey = TimePointUtils.generateCacheKey(deptId, dataFlag, groupOption, timePoint);
            Map<String, Object> cached = getCachedTimePointData(cacheKey);
            
            if (cached != null) {
                cachedData.put(timePoint, cached);
                cacheHits++;
            } else {
                missingTimePoints.add(timePoint);
            }
        }
        
        // 3. 记录缓存命中率
        double hitRate = timePoints.isEmpty() ? 0.0 : (double) cacheHits / timePoints.size() * 100;
        log.info("数据钻取缓存命中率：{:.1f}% ({}/{})", hitRate, cacheHits, timePoints.size());
        
        // 4. 智能查询缺失的数据
        int dbQueryCount = 0;
        if (!missingTimePoints.isEmpty()) {
            log.debug("需要查询{}个缺失的时间点", missingTimePoints.size());

            // 检查是否值得进行时间范围优化
            if (TimeRangeOptimizer.isWorthOptimizing(missingTimePoints, groupOption)) {
                // 使用优化的范围查询
                List<Map<String, Object>> freshData = queryMissingDataOptimized(
                    deptId, dataFlag, missingTimePoints, groupOption, dataSupplier);
                dbQueryCount = calculateDbQueryCount(missingTimePoints, groupOption);

                // 缓存新查询的数据
                cacheFreshDataWithFallback(deptId, dataFlag, groupOption, freshData);

                // 合并到结果中
                mergeFreshDataToCached(cachedData, freshData, timePoints);
            } else {
                // 使用传统的完整查询
                List<Map<String, Object>> freshData = executeQueryWithFallback(dataSupplier,
                    "查询数据-" + dataFlag);
                dbQueryCount = 1;

                // 缓存新查询的数据
                cacheFreshDataWithFallback(deptId, dataFlag, groupOption, freshData);

                // 合并到结果中
                mergeFreshDataToCached(cachedData, freshData, timePoints);
            }
        }
        
        // 7. 按时间顺序返回完整结果
        List<Map<String, Object>> result = buildOrderedResult(cachedData, timePoints);
        
        long endTime = System.currentTimeMillis();
        long queryTimeMs = endTime - startTime;

        // 计算缓存命中率
        double cacheHitRate = timePoints.isEmpty() ? 0.0 : (double) cacheHits / timePoints.size() * 100;

        // 记录缓存监控统计
        cacheMonitor.recordCacheStats(deptId, dataFlag, groupOption, timePoints.size(), cacheHits, queryTimeMs);

        // 记录查询性能监控
        performanceMonitor.recordQueryPerformance(deptId, dataFlag, groupOption, queryTimeMs,
            cacheHitRate, timePoints.size(), dbQueryCount);

        log.debug("数据钻取缓存查询完成，耗时{}ms，命中率{:.1f}%，DB查询{}次",
                 queryTimeMs, cacheHitRate, dbQueryCount);

        return result;
    }
    
    /**
     * 从缓存获取单个时间点的数据（带降级策略）
     */
    @SuppressWarnings("unchecked")
    private Map<String, Object> getCachedTimePointData(String cacheKey) {
        return fallbackStrategy.executeWithFallback(
            () -> redisCache.getCacheObject(cacheKey),
            () -> null, // 降级时返回null，表示缓存未命中
            "获取缓存-" + cacheKey
        );
    }

    /**
     * 智能查询缺失的数据（优化版）
     */
    private List<Map<String, Object>> queryMissingDataOptimized(Long deptId, String dataFlag,
                                                               List<String> missingTimePoints,
                                                               String groupOption,
                                                               Supplier<List<Map<String, Object>>> dataSupplier) {

        // 将缺失的时间点合并为时间范围
        List<TimeRangeOptimizer.TimeRange> ranges = TimeRangeOptimizer.mergeToTimeRanges(missingTimePoints, groupOption);

        log.debug("时间范围优化：{}个时间点合并为{}个范围，优化比例{:.1f}%",
                 missingTimePoints.size(), ranges.size(),
                 TimeRangeOptimizer.calculateOptimizationRatio(missingTimePoints.size(), ranges.size()));

        // 这里可以根据实际需求实现分段查询
        // 目前先使用完整查询，后续可以优化为真正的分段查询
        return executeQueryWithFallback(dataSupplier, "优化查询-" + dataFlag);
    }

    /**
     * 带降级策略的查询执行
     */
    private List<Map<String, Object>> executeQueryWithFallback(Supplier<List<Map<String, Object>>> dataSupplier,
                                                              String operationName) {
        return fallbackStrategy.executeWithFallback(
            dataSupplier,
            Collections::emptyList, // 降级时返回空列表
            operationName
        );
    }

    /**
     * 计算数据库查询次数
     */
    private int calculateDbQueryCount(List<String> missingTimePoints, String groupOption) {
        if (missingTimePoints.isEmpty()) {
            return 0;
        }

        if (TimeRangeOptimizer.isWorthOptimizing(missingTimePoints, groupOption)) {
            List<TimeRangeOptimizer.TimeRange> ranges = TimeRangeOptimizer.mergeToTimeRanges(missingTimePoints, groupOption);
            return ranges.size();
        } else {
            return 1; // 完整查询
        }
    }
    
    /**
     * 缓存新查询的数据（带降级策略）
     */
    private void cacheFreshDataWithFallback(Long deptId, String dataFlag, String groupOption, List<Map<String, Object>> freshData) {
        if (freshData == null || freshData.isEmpty()) {
            return;
        }

        int cachedCount = 0;
        for (Map<String, Object> dataItem : freshData) {
            String timeStr = (String) dataItem.get("time");
            if (timeStr == null) {
                continue;
            }

            // 生成缓存键
            String cacheKey = TimePointUtils.generateCacheKey(deptId, dataFlag, groupOption, timeStr);

            // 获取缓存过期时间
            int expiration = expirationStrategy.getCacheExpirationByDataType(dataFlag, timeStr, groupOption);

            if (expiration > 0) {
                boolean cached = fallbackStrategy.executeWithFallback(
                    () -> {
                        redisCache.setCacheObject(cacheKey, dataItem, Integer.valueOf(expiration), TimeUnit.SECONDS);
                        return true;
                    },
                    () -> false, // 降级时不缓存
                    "缓存数据-" + cacheKey
                );

                if (cached) {
                    cachedCount++;
                }
            }
        }

        log.debug("成功缓存{}个时间点的数据", cachedCount);
    }

    /**
     * 缓存新查询的数据（兼容旧方法）
     */
    private void cacheFreshData(Long deptId, String dataFlag, String groupOption, List<Map<String, Object>> freshData) {
        cacheFreshDataWithFallback(deptId, dataFlag, groupOption, freshData);
    }
    
    /**
     * 将新查询的数据合并到缓存结果中
     */
    private void mergeFreshDataToCached(Map<String, Map<String, Object>> cachedData, 
                                       List<Map<String, Object>> freshData, 
                                       List<String> timePoints) {
        if (freshData == null) {
            return;
        }
        
        // 将新数据按时间点索引
        Map<String, Map<String, Object>> freshDataMap = new HashMap<>();
        for (Map<String, Object> dataItem : freshData) {
            String timeStr = (String) dataItem.get("time");
            if (timeStr != null) {
                freshDataMap.put(timeStr, dataItem);
            }
        }
        
        // 合并到缓存结果中
        for (String timePoint : timePoints) {
            if (!cachedData.containsKey(timePoint) && freshDataMap.containsKey(timePoint)) {
                cachedData.put(timePoint, freshDataMap.get(timePoint));
            }
        }
    }
    
    /**
     * 按时间顺序构建最终结果
     */
    private List<Map<String, Object>> buildOrderedResult(Map<String, Map<String, Object>> cachedData, 
                                                         List<String> timePoints) {
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (String timePoint : timePoints) {
            Map<String, Object> dataItem = cachedData.get(timePoint);
            if (dataItem != null) {
                result.add(dataItem);
            } else {
                // 如果某个时间点没有数据，创建一个空的数据项
                Map<String, Object> emptyItem = new HashMap<>();
                emptyItem.put("time", timePoint);
                emptyItem.put("value", 0.0);
                result.add(emptyItem);
            }
        }
        
        return result;
    }
    
    /**
     * 清除指定数据类型的所有缓存
     * 
     * @param deptId 部门ID
     * @param dataFlag 数据标识
     */
    public void evictDataTypeCache(Long deptId, String dataFlag) {
        String pattern = String.format("data_drill:%d:%s:*", deptId, dataFlag);
        try {
            redisCache.deleteByPattern(pattern);
            log.info("清除数据钻取缓存：部门{}，数据类型{}", deptId, dataFlag);
        } catch (Exception e) {
            log.error("清除缓存失败：{}", e.getMessage(), e);
        }
    }
    
    /**
     * 清除指定部门的所有数据钻取缓存
     * 
     * @param deptId 部门ID
     */
    public void evictDeptCache(Long deptId) {
        String pattern = String.format("data_drill:%d:*", deptId);
        try {
            redisCache.deleteByPattern(pattern);
            log.info("清除部门{}的所有数据钻取缓存", deptId);
        } catch (Exception e) {
            log.error("清除部门缓存失败：{}", e.getMessage(), e);
        }
    }
}
