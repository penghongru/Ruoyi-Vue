package com.ruoyi.common.cache;

import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.TimePointUtils;
import com.ruoyi.common.utils.TimeRangeOptimizer;
import com.alibaba.fastjson2.JSON;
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
        log.info("数据钻取缓存查询开始：部门{}，数据类型{}，时间点数量{}，时间范围{}-{}",
                deptId, dataFlag, timePoints.size(), startDate, endDate);
        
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
                log.debug("缓存命中：{} -> {}", cacheKey, cached.get("value"));
            } else {
                missingTimePoints.add(timePoint);
                log.debug("缓存未命中：{}", cacheKey);
            }
        }
        
        // 3. 记录缓存命中率
        double hitRate = timePoints.isEmpty() ? 0.0 : (double) cacheHits / timePoints.size() * 100;
        log.info("数据钻取缓存命中率：{:.1f}% ({}/{})", hitRate, cacheHits, timePoints.size());
        
        // 4. 智能查询缺失的数据
        int dbQueryCount = 0;
        if (!missingTimePoints.isEmpty()) {
            log.debug("缓存未命中，执行数据库查询：数据类型{}，缺失{}个时间点", dataFlag, missingTimePoints.size());

            // 直接执行数据库查询
            List<Map<String, Object>> freshData = dataSupplier.get();
            dbQueryCount = 1;

            log.debug("数据库查询完成：数据类型{}，返回{}条记录", dataFlag, freshData != null ? freshData.size() : 0);
            if (freshData != null && !freshData.isEmpty()) {
                log.debug("查询结果示例：{}", freshData.get(0));
            }

            // 标准化数据格式并缓存
            List<Map<String, Object>> normalizedData = normalizeDataFormat(freshData, dataFlag);
            cacheFreshDataWithFallback(deptId, dataFlag, groupOption, normalizedData);

            // 合并到结果中
            mergeFreshDataToCached(cachedData, normalizedData, timePoints);

            log.debug("数据合并完成：缓存数据包含{}个时间点", cachedData.size());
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
            () -> {
                Object cachedObject = redisCache.getCacheObject(cacheKey);

                if (cachedObject == null) {
                    return null;
                }

                Map<String, Object> cachedData;

                // 如果是字符串，说明是JSON序列化的数据，需要反序列化
                if (cachedObject instanceof String) {
                    try {
                        cachedData = JSON.parseObject((String) cachedObject, Map.class);
                    } catch (Exception e) {
                        log.warn("JSON反序列化失败，缓存键：{}，错误：{}", cacheKey, e.getMessage());
                        return null;
                    }
                } else if (cachedObject instanceof Map) {
                    // 如果是Map，说明是旧格式的缓存数据
                    cachedData = (Map<String, Object>) cachedObject;
                } else {
                    log.warn("未知的缓存数据类型：{}，缓存键：{}", cachedObject.getClass(), cacheKey);
                    return null;
                }

                // 检查是否为预热的占位符数据
                if (Boolean.TRUE.equals(cachedData.get("isPlaceholder"))) {
                    log.debug("发现预热占位符数据，视为缓存未命中：{}", cacheKey);
                    return null; // 占位符数据视为缓存未命中
                }

                return cachedData;
            },
            () -> null, // 降级时返回null，表示缓存未命中
            "获取缓存-" + cacheKey
        );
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
                        // 使用JSON序列化确保数据一致性
                        String jsonData = JSON.toJSONString(dataItem);
                        redisCache.setCacheObject(cacheKey, jsonData, Integer.valueOf(expiration), TimeUnit.SECONDS);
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
     * 简化数据结构用于缓存，避免复杂对象序列化问题
     *
     * @param dataItem 原始数据项
     * @return 简化后的数据项
     */
    private Map<String, Object> simplifyDataForCache(Map<String, Object> dataItem) {
        Map<String, Object> simplified = new HashMap<>();

        // 保留基本字段
        simplified.put("time", dataItem.get("time"));
        simplified.put("value", dataItem.get("value"));

        // 如果有data字段且是复杂对象，提取关键信息
        Object dataField = dataItem.get("data");
        if (dataField != null) {
            // 不直接存储复杂对象，而是提取关键信息
            Map<String, Object> dataInfo = new HashMap<>();

            // 使用反射或类型判断来提取关键字段
            if (dataField instanceof Map) {
                Map<?, ?> dataMap = (Map<?, ?>) dataField;
                // 只保留基本类型的字段
                for (Map.Entry<?, ?> entry : dataMap.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();

                    // 只保留基本类型和字符串类型的字段
                    if (key instanceof String && isSimpleType(value)) {
                        dataInfo.put((String) key, value);
                    }
                }
            }

            simplified.put("dataInfo", dataInfo);
        }

        // 添加缓存元数据
        simplified.put("cachedAt", System.currentTimeMillis());
        simplified.put("simplified", true);

        return simplified;
    }

    /**
     * 判断是否为简单类型
     */
    private boolean isSimpleType(Object value) {
        if (value == null) {
            return true;
        }

        return value instanceof String ||
               value instanceof Number ||
               value instanceof Boolean ||
               value instanceof Character;
    }

    /**
     * 从简化的缓存数据恢复原始结构
     *
     * @param simplifiedData 简化的缓存数据
     * @return 恢复后的数据结构
     */
    private Map<String, Object> restoreDataFromCache(Map<String, Object> simplifiedData) {
        Map<String, Object> restored = new HashMap<>();

        // 恢复基本字段
        restored.put("time", simplifiedData.get("time"));
        restored.put("value", simplifiedData.get("value"));

        // 恢复data字段（如果存在dataInfo）
        Object dataInfo = simplifiedData.get("dataInfo");
        if (dataInfo instanceof Map) {
            restored.put("data", dataInfo);
        }

        // 确保value字段存在
        if (!restored.containsKey("value")) {
            restored.put("value", 0.0);
        }

        log.debug("从简化缓存数据恢复：time={}, value={}",
                 restored.get("time"), restored.get("value"));

        return restored;
    }

    /**
     * 为缺失的时间点创建空数据
     * 当数据库查询失败时使用
     */
    private void createEmptyDataForMissingPoints(Map<String, Map<String, Object>> cachedData,
                                               List<String> missingTimePoints) {
        for (String timePoint : missingTimePoints) {
            Map<String, Object> emptyData = new HashMap<>();
            emptyData.put("time", timePoint);
            emptyData.put("value", 0.0);
            cachedData.put(timePoint, emptyData);
        }
        log.debug("为{}个缺失时间点创建了空数据", missingTimePoints.size());
    }

    /**
     * 标准化数据格式，确保所有数据都有统一的value字段
     *
     * @param freshData 原始数据
     * @param dataFlag 数据标识
     * @return 标准化后的数据
     */
    private List<Map<String, Object>> normalizeDataFormat(List<Map<String, Object>> freshData, String dataFlag) {
        if (freshData == null || freshData.isEmpty()) {
            return freshData;
        }

        List<Map<String, Object>> normalizedData = new ArrayList<>();

        for (Map<String, Object> dataItem : freshData) {
            Map<String, Object> normalized = new HashMap<>(dataItem);

            // 如果没有value字段，根据数据类型计算value
            if (!normalized.containsKey("value") || normalized.get("value") == null) {
                Object calculatedValue = calculateValueFromData(dataItem, dataFlag);
                normalized.put("value", calculatedValue);
                log.debug("为数据类型{}计算value字段：{}", dataFlag, calculatedValue);
            }

            normalizedData.add(normalized);
        }

        return normalizedData;
    }

    /**
     * 根据数据类型和data字段计算value值
     */
    private Object calculateValueFromData(Map<String, Object> dataItem, String dataFlag) {
        Object dataField = dataItem.get("data");

        if (dataField == null) {
            return 0.0;
        }

        // 根据不同的数据类型计算value
        switch (dataFlag) {
            case "用气量":
            case "用水量":
            case "用电量":
                return calculateSumFromDeviceData(dataField);
            case "压力露点":
            case "供气压力":
                return calculateAverageFromDeviceData(dataField);
            default:
                // 对于其他数据类型，尝试从data中提取数值
                return extractValueFromData(dataField);
        }
    }

    /**
     * 从设备数据中计算总和
     */
    private double calculateSumFromDeviceData(Object dataField) {
        if (!(dataField instanceof List)) {
            return 0.0;
        }

        List<?> deviceList = (List<?>) dataField;
        double sum = 0.0;

        for (Object device : deviceList) {
            if (device instanceof Map) {
                Map<?, ?> deviceMap = (Map<?, ?>) device;
                Object value = deviceMap.get("value");
                if (value instanceof Number) {
                    sum += ((Number) value).doubleValue();
                }
            }
        }

        return sum;
    }

    /**
     * 从设备数据中计算平均值
     */
    private double calculateAverageFromDeviceData(Object dataField) {
        if (!(dataField instanceof List)) {
            return 0.0;
        }

        List<?> deviceList = (List<?>) dataField;
        double sum = 0.0;
        int count = 0;

        for (Object device : deviceList) {
            if (device instanceof Map) {
                Map<?, ?> deviceMap = (Map<?, ?>) device;
                Object value = deviceMap.get("value");
                if (value instanceof Number) {
                    sum += ((Number) value).doubleValue();
                    count++;
                }
            }
        }

        return count > 0 ? sum / count : 0.0;
    }

    /**
     * 从复杂数据结构中提取数值
     */
    private Object extractValueFromData(Object dataField) {
        if (dataField instanceof Number) {
            return dataField;
        }

        if (dataField instanceof Map) {
            Map<?, ?> dataMap = (Map<?, ?>) dataField;
            // 尝试从常见的字段名中提取数值
            for (String key : new String[]{"value", "amount", "total", "sum", "avg", "average"}) {
                Object value = dataMap.get(key);
                if (value instanceof Number) {
                    return value;
                }
            }
        }

        return 0.0;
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
        int emptyCount = 0;

        for (String timePoint : timePoints) {
            Map<String, Object> dataItem = cachedData.get(timePoint);
            if (dataItem != null) {
                result.add(dataItem);
                log.debug("时间点{}有数据：{}", timePoint, dataItem.get("value"));
            } else {
                // 如果某个时间点没有数据，创建一个空的数据项
                Map<String, Object> emptyItem = new HashMap<>();
                emptyItem.put("time", timePoint);
                emptyItem.put("value", 0.0);
                result.add(emptyItem);
                emptyCount++;
                log.debug("时间点{}无数据，创建空数据项", timePoint);
            }
        }

        log.debug("构建结果完成：总{}个时间点，{}个有数据，{}个空数据", timePoints.size(), timePoints.size() - emptyCount, emptyCount);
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

    /**
     * 调试缓存数据 - 检查指定时间点的缓存状态
     *
     * @param deptId 部门ID
     * @param dataFlag 数据标识
     * @param groupOption 聚合选项
     * @param timePoint 时间点
     * @return 缓存调试信息
     */
    public Map<String, Object> debugCacheData(Long deptId, String dataFlag, String groupOption, String timePoint) {
        Map<String, Object> debugInfo = new HashMap<>();

        try {
            String cacheKey = TimePointUtils.generateCacheKey(deptId, dataFlag, groupOption, timePoint);
            debugInfo.put("cacheKey", cacheKey);

            // 检查缓存是否存在
            boolean exists = redisCache.hasKey(cacheKey);
            debugInfo.put("exists", exists);

            if (exists) {
                // 获取原始缓存数据
                Map<String, Object> rawData = redisCache.getCacheObject(cacheKey);
                debugInfo.put("rawData", rawData);

                // 检查是否为占位符
                boolean isPlaceholder = rawData != null && Boolean.TRUE.equals(rawData.get("isPlaceholder"));
                debugInfo.put("isPlaceholder", isPlaceholder);

                // 获取处理后的数据
                Map<String, Object> processedData = getCachedTimePointData(cacheKey);
                debugInfo.put("processedData", processedData);

                // 检查数据值
                if (rawData != null) {
                    debugInfo.put("rawValue", rawData.get("value"));
                    debugInfo.put("rawTime", rawData.get("time"));
                }

                if (processedData != null) {
                    debugInfo.put("processedValue", processedData.get("value"));
                    debugInfo.put("processedTime", processedData.get("time"));
                }
            }

            // 检查过期策略
            int expiration = expirationStrategy.getCacheExpirationByDataType(dataFlag, timePoint, groupOption);
            debugInfo.put("expectedExpiration", expiration);

            // 检查时间点类型
            debugInfo.put("isHistoricalData", TimePointUtils.isHistoricalData(timePoint, groupOption));
            debugInfo.put("isTodayData", TimePointUtils.isTodayData(timePoint, groupOption));

        } catch (Exception e) {
            debugInfo.put("error", e.getMessage());
            log.error("调试缓存数据失败", e);
        }

        return debugInfo;
    }

    /**
     * 批量调试缓存数据
     *
     * @param deptId 部门ID
     * @param dataFlag 数据标识
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @param groupOption 聚合选项
     * @return 批量调试信息
     */
    public Map<String, Object> debugCacheDataBatch(Long deptId, String dataFlag, Date startDate, Date endDate, String groupOption) {
        Map<String, Object> batchDebugInfo = new HashMap<>();

        try {
            List<String> timePoints = TimePointUtils.generateTimePoints(startDate, endDate, groupOption);
            batchDebugInfo.put("totalTimePoints", timePoints.size());

            Map<String, Map<String, Object>> timePointDebugInfo = new HashMap<>();
            int existsCount = 0;
            int placeholderCount = 0;
            int realDataCount = 0;

            for (String timePoint : timePoints) {
                Map<String, Object> debugInfo = debugCacheData(deptId, dataFlag, groupOption, timePoint);
                timePointDebugInfo.put(timePoint, debugInfo);

                if (Boolean.TRUE.equals(debugInfo.get("exists"))) {
                    existsCount++;
                    if (Boolean.TRUE.equals(debugInfo.get("isPlaceholder"))) {
                        placeholderCount++;
                    } else {
                        realDataCount++;
                    }
                }
            }

            batchDebugInfo.put("existsCount", existsCount);
            batchDebugInfo.put("placeholderCount", placeholderCount);
            batchDebugInfo.put("realDataCount", realDataCount);
            batchDebugInfo.put("cacheHitRate", timePoints.size() > 0 ? (double) realDataCount / timePoints.size() * 100 : 0);
            batchDebugInfo.put("timePointDetails", timePointDebugInfo);

        } catch (Exception e) {
            batchDebugInfo.put("error", e.getMessage());
            log.error("批量调试缓存数据失败", e);
        }

        return batchDebugInfo;
    }

    /**
     * 清理有问题的缓存数据
     * 清理所有现有缓存，让系统重新生成正确的缓存
     *
     * @param deptId 部门ID
     * @return 清理统计信息
     */
    public Map<String, Object> cleanComplexCacheData(Long deptId) {
        Map<String, Object> cleanStats = new HashMap<>();
        int totalChecked = 0;
        int cleanedCount = 0;

        try {
            String pattern = String.format("data_drill:%d:*", deptId);
            Collection<String> keys = redisCache.keys(pattern);

            if (keys != null) {
                totalChecked = keys.size();

                for (String key : keys) {
                    try {
                        // 删除所有现有缓存，让系统重新生成
                        redisCache.deleteObject(key);
                        cleanedCount++;
                        log.debug("清理缓存数据：{}", key);

                    } catch (Exception e) {
                        log.warn("删除缓存项{}时出错：{}", key, e.getMessage());
                    }
                }
            }

        } catch (Exception e) {
            log.error("清理缓存数据失败", e);
            cleanStats.put("error", e.getMessage());
        }

        cleanStats.put("totalChecked", totalChecked);
        cleanStats.put("cleanedCount", cleanedCount);

        log.info("清理缓存数据完成：检查{}个，清理{}个", totalChecked, cleanedCount);

        return cleanStats;
    }

    /**
     * 检查数据是否包含复杂对象
     */
    private boolean containsComplexObject(Map<String, Object> data) {
        // 检查是否包含@type字段（FastJson序列化标识）
        if (data.containsKey("@type")) {
            return true;
        }

        // 检查data字段是否为复杂对象
        Object dataField = data.get("data");
        if (dataField instanceof Map) {
            Map<?, ?> dataMap = (Map<?, ?>) dataField;
            // 如果data字段包含@type，说明是复杂对象
            if (dataMap.containsKey("@type")) {
                return true;
            }
        }

        return false;
    }
}
