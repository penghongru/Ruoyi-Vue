package com.ruoyi.common.cache;

import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.TimePointUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * 数据钻取缓存预热服务
 * 用于预热常用的历史数据和下一天的数据结构
 * 
 * @author system
 */
@Component
public class DataDrillCacheWarmup {
    
    private static final Logger log = LoggerFactory.getLogger(DataDrillCacheWarmup.class);
    
    @Autowired
    private RedisCache redisCache;
    
    @Autowired
    private CacheExpirationStrategy expirationStrategy;
    
    // 常用的数据类型
    private static final String[] COMMON_DATA_FLAGS = {
        "用水量", "用电量", "用气量", "压力露点", "总用水量", "总用电量"
    };
    
    // 常用的聚合选项
    private static final String[] COMMON_GROUP_OPTIONS = {
        "day", "hour"
    };
    
    /**
     * 预热指定部门的历史数据
     * 
     * @param deptId 部门ID
     * @param days 预热最近几天的数据
     */
    public void warmupHistoricalData(Long deptId, int days) {
        log.info("开始预热部门{}最近{}天的历史数据", deptId, days);
        
        LocalDate endDate = LocalDate.now().minusDays(1); // 昨天
        LocalDate startDate = endDate.minusDays(days - 1);
        
        List<CompletableFuture<Void>> futures = new ArrayList<>();
        
        for (String dataFlag : COMMON_DATA_FLAGS) {
            for (String groupOption : COMMON_GROUP_OPTIONS) {
                CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                    try {
                        warmupDataRange(deptId, dataFlag, startDate, endDate, groupOption);
                    } catch (Exception e) {
                        log.error("预热数据失败：部门{}, 数据类型{}, 聚合{}", deptId, dataFlag, groupOption, e);
                    }
                });
                futures.add(future);
            }
        }
        
        // 等待所有预热任务完成
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
            .thenRun(() -> log.info("部门{}历史数据预热完成", deptId))
            .exceptionally(throwable -> {
                log.error("部门{}历史数据预热失败", deptId, throwable);
                return null;
            });
    }
    
    /**
     * 预热指定时间范围的数据
     */
    private void warmupDataRange(Long deptId, String dataFlag, LocalDate startDate, LocalDate endDate, String groupOption) {
        Date start = java.sql.Date.valueOf(startDate);
        Date end = java.sql.Date.valueOf(endDate);
        
        List<String> timePoints = TimePointUtils.generateTimePoints(start, end, groupOption);
        int prewarmedCount = 0;
        
        for (String timePoint : timePoints) {
            String cacheKey = TimePointUtils.generateCacheKey(deptId, dataFlag, groupOption, timePoint);
            
            // 检查缓存是否已存在
            if (redisCache.hasKey(cacheKey)) {
                // 如果已存在，检查是否为真实数据
                Map<String, Object> existingData = redisCache.getCacheObject(cacheKey);
                if (existingData != null && !Boolean.TRUE.equals(existingData.get("isPlaceholder"))) {
                    // 如果是真实数据，不覆盖
                    continue;
                }
                // 如果是占位符数据，可以继续预热（更新占位符）
            }
            
            // 只预热历史数据
            if (TimePointUtils.isHistoricalData(timePoint, groupOption)) {
                // 创建空的数据结构作为占位符
                Map<String, Object> placeholder = createDataPlaceholder(timePoint);
                
                int expiration = expirationStrategy.getCacheExpirationByDataType(dataFlag, timePoint, groupOption);
                if (expiration > 0) {
                    redisCache.setCacheObject(cacheKey, placeholder, Integer.valueOf(expiration), TimeUnit.SECONDS);
                    prewarmedCount++;
                }
            }
        }
        
        if (prewarmedCount > 0) {
            log.debug("预热完成：部门{}, 数据类型{}, 聚合{}, 预热{}个时间点", 
                     deptId, dataFlag, groupOption, prewarmedCount);
        }
    }
    
    /**
     * 创建数据占位符
     * 用于预热缓存，避免缓存穿透
     */
    private Map<String, Object> createDataPlaceholder(String timePoint) {
        Map<String, Object> placeholder = new HashMap<>();
        placeholder.put("time", timePoint);
        placeholder.put("value", 0.0);
        placeholder.put("isPlaceholder", true);
        placeholder.put("createTime", System.currentTimeMillis());
        return placeholder;
    }
    
    /**
     * 预热下一天的数据结构
     * 为明天的查询做准备
     */
    public void warmupNextDayStructure() {
        log.info("开始预热下一天的数据结构");
        
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        Date tomorrowDate = java.sql.Date.valueOf(tomorrow);
        
        // 获取所有活跃的部门ID（这里需要根据实际业务获取）
        List<Long> activeDeptIds = getActiveDeptIds();
        
        for (Long deptId : activeDeptIds) {
            for (String dataFlag : COMMON_DATA_FLAGS) {
                for (String groupOption : COMMON_GROUP_OPTIONS) {
                    try {
                        warmupSingleDay(deptId, dataFlag, tomorrow, groupOption);
                    } catch (Exception e) {
                        log.error("预热明天数据结构失败：部门{}, 数据类型{}", deptId, dataFlag, e);
                    }
                }
            }
        }
        
        log.info("下一天数据结构预热完成");
    }
    
    /**
     * 预热单天的数据结构
     */
    private void warmupSingleDay(Long deptId, String dataFlag, LocalDate date, String groupOption) {
        if ("hour".equals(groupOption)) {
            // 小时级预热：为明天的24小时创建占位符
            for (int hour = 0; hour < 24; hour++) {
                String timePoint = date.toString() + "-" + String.format("%02d", hour);
                String cacheKey = TimePointUtils.generateCacheKey(deptId, dataFlag, groupOption, timePoint);
                
                if (!redisCache.hasKey(cacheKey)) {
                    Map<String, Object> placeholder = createDataPlaceholder(timePoint);
                    // 未来数据使用较短的缓存时间
                    redisCache.setCacheObject(cacheKey, placeholder, Integer.valueOf(60), TimeUnit.SECONDS);
                }
            }
        } else if ("day".equals(groupOption)) {
            // 天级预热
            String timePoint = date.toString();
            String cacheKey = TimePointUtils.generateCacheKey(deptId, dataFlag, groupOption, timePoint);
            
            if (!redisCache.hasKey(cacheKey)) {
                Map<String, Object> placeholder = createDataPlaceholder(timePoint);
                redisCache.setCacheObject(cacheKey, placeholder, Integer.valueOf(60), TimeUnit.SECONDS);
            }
        }
    }
    
    /**
     * 获取活跃的部门ID列表
     * 这里需要根据实际业务逻辑实现
     */
    private List<Long> getActiveDeptIds() {
        // TODO: 实现获取活跃部门ID的逻辑
        // 可以从数据库查询最近有数据查询的部门
        // 或者从配置中获取需要预热的部门列表
        
        // 临时返回一些示例部门ID
        return Arrays.asList(100L, 101L, 102L, 103L, 104L);
    }
    
    /**
     * 清理过期的预热数据
     */
    public void cleanExpiredWarmupData() {
        log.info("开始清理过期的预热数据");
        
        try {
            Collection<String> keys = redisCache.keys("data_drill:*");
            if (keys == null || keys.isEmpty()) {
                return;
            }
            
            int cleanedCount = 0;
            for (String key : keys) {
                try {
                    Map<String, Object> data = redisCache.getCacheObject(key);
                    if (data != null && Boolean.TRUE.equals(data.get("isPlaceholder"))) {
                        Long createTime = (Long) data.get("createTime");
                        if (createTime != null && System.currentTimeMillis() - createTime > 24 * 60 * 60 * 1000) {
                            // 删除超过24小时的占位符数据
                            redisCache.deleteObject(key);
                            cleanedCount++;
                        }
                    }
                } catch (Exception e) {
                    log.warn("清理缓存键{}失败", key, e);
                }
            }
            
            if (cleanedCount > 0) {
                log.info("清理过期预热数据完成，清理{}个缓存项", cleanedCount);
            }
            
        } catch (Exception e) {
            log.error("清理过期预热数据失败", e);
        }
    }
    
    /**
     * 获取预热统计信息
     */
    public Map<String, Object> getWarmupStats() {
        Map<String, Object> stats = new HashMap<>();
        
        try {
            Collection<String> allKeys = redisCache.keys("data_drill:*");
            if (allKeys != null) {
                stats.put("totalCacheKeys", allKeys.size());
                
                int placeholderCount = 0;
                int realDataCount = 0;
                
                for (String key : allKeys) {
                    try {
                        Map<String, Object> data = redisCache.getCacheObject(key);
                        if (data != null) {
                            if (Boolean.TRUE.equals(data.get("isPlaceholder"))) {
                                placeholderCount++;
                            } else {
                                realDataCount++;
                            }
                        }
                    } catch (Exception e) {
                        // 忽略单个键的错误
                    }
                }
                
                stats.put("placeholderCount", placeholderCount);
                stats.put("realDataCount", realDataCount);
                stats.put("warmupRatio", allKeys.size() > 0 ? (double) placeholderCount / allKeys.size() * 100 : 0);
            } else {
                stats.put("totalCacheKeys", 0);
                stats.put("placeholderCount", 0);
                stats.put("realDataCount", 0);
                stats.put("warmupRatio", 0);
            }
            
        } catch (Exception e) {
            log.error("获取预热统计信息失败", e);
            stats.put("error", e.getMessage());
        }
        
        return stats;
    }
}
