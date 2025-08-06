package com.ruoyi.common.cache;

import com.ruoyi.common.core.redis.RedisCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 数据钻取缓存监控服务
 * 用于统计缓存命中率、性能指标等
 * 
 * @author system
 */
@Component
public class DataDrillCacheMonitor {
    
    private static final Logger log = LoggerFactory.getLogger(DataDrillCacheMonitor.class);
    
    @Autowired
    private RedisCache redisCache;
    
    // 缓存统计数据
    private final Map<String, CacheStats> statsMap = new ConcurrentHashMap<>();
    
    // 全局统计
    private final AtomicLong totalRequests = new AtomicLong(0);
    private final AtomicLong totalHits = new AtomicLong(0);
    private final AtomicLong totalMisses = new AtomicLong(0);
    
    /**
     * 记录缓存命中统计
     * 
     * @param deptId 部门ID
     * @param dataFlag 数据标识
     * @param groupOption 聚合选项
     * @param totalPoints 总时间点数
     * @param hitPoints 命中时间点数
     * @param queryTimeMs 查询耗时（毫秒）
     */
    public void recordCacheStats(Long deptId, String dataFlag, String groupOption, 
                                int totalPoints, int hitPoints, long queryTimeMs) {
        
        String key = String.format("%d:%s:%s", deptId, dataFlag, groupOption);
        
        CacheStats stats = statsMap.computeIfAbsent(key, k -> new CacheStats(deptId, dataFlag, groupOption));
        stats.addRecord(totalPoints, hitPoints, queryTimeMs);
        
        // 更新全局统计
        totalRequests.incrementAndGet();
        totalHits.addAndGet(hitPoints);
        totalMisses.addAndGet(totalPoints - hitPoints);
        
        // 记录详细日志
        double hitRate = totalPoints > 0 ? (double) hitPoints / totalPoints * 100 : 0;
        log.debug("缓存统计 - 部门:{}, 数据:{}, 聚合:{}, 命中率:{:.1f}%, 耗时:{}ms", 
                 deptId, dataFlag, groupOption, hitRate, queryTimeMs);
    }
    
    /**
     * 获取全局缓存统计
     */
    public Map<String, Object> getGlobalStats() {
        Map<String, Object> result = new HashMap<>();
        
        long requests = totalRequests.get();
        long hits = totalHits.get();
        long misses = totalMisses.get();
        
        result.put("totalRequests", requests);
        result.put("totalHits", hits);
        result.put("totalMisses", misses);
        result.put("hitRate", requests > 0 ? (double) hits / (hits + misses) * 100 : 0);
        result.put("lastUpdateTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        return result;
    }
    
    /**
     * 获取部门级缓存统计
     */
    public List<Map<String, Object>> getDeptStats(Long deptId) {
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (CacheStats stats : statsMap.values()) {
            if (stats.getDeptId().equals(deptId)) {
                result.add(stats.toMap());
            }
        }
        
        // 按命中率排序
        result.sort((a, b) -> Double.compare((Double) b.get("hitRate"), (Double) a.get("hitRate")));
        
        return result;
    }
    
    /**
     * 获取数据类型统计
     */
    public List<Map<String, Object>> getDataFlagStats() {
        Map<String, CacheStats> dataFlagStatsMap = new HashMap<>();
        
        // 按数据类型聚合统计
        for (CacheStats stats : statsMap.values()) {
            String dataFlag = stats.getDataFlag();
            CacheStats aggregated = dataFlagStatsMap.computeIfAbsent(dataFlag, 
                k -> new CacheStats(null, dataFlag, "ALL"));
            aggregated.merge(stats);
        }
        
        List<Map<String, Object>> result = new ArrayList<>();
        for (CacheStats stats : dataFlagStatsMap.values()) {
            result.add(stats.toMap());
        }
        
        // 按请求次数排序
        result.sort((a, b) -> Long.compare((Long) b.get("requestCount"), (Long) a.get("requestCount")));
        
        return result;
    }
    
    /**
     * 清理过期的统计数据
     */
    public void cleanExpiredStats() {
        long expiredTime = System.currentTimeMillis() - 24 * 60 * 60 * 1000; // 24小时前
        
        Iterator<Map.Entry<String, CacheStats>> iterator = statsMap.entrySet().iterator();
        int removedCount = 0;
        
        while (iterator.hasNext()) {
            Map.Entry<String, CacheStats> entry = iterator.next();
            if (entry.getValue().getLastAccessTime() < expiredTime) {
                iterator.remove();
                removedCount++;
            }
        }
        
        if (removedCount > 0) {
            log.info("清理过期缓存统计数据：{}条", removedCount);
        }
    }
    
    /**
     * 获取缓存使用情况
     */
    public Map<String, Object> getCacheUsage() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 获取Redis中数据钻取相关的缓存键数量
            Collection<String> keys = redisCache.keys("data_drill:*");
            result.put("totalCacheKeys", keys != null ? keys.size() : 0);
            
            // 按部门统计缓存键数量
            Map<String, Integer> deptKeyCount = new HashMap<>();
            if (keys != null) {
                for (String key : keys) {
                    String[] parts = key.split(":");
                    if (parts.length >= 2) {
                        String deptId = parts[1];
                        deptKeyCount.put(deptId, deptKeyCount.getOrDefault(deptId, 0) + 1);
                    }
                }
            }
            result.put("deptKeyCount", deptKeyCount);
            
            // 按数据类型统计缓存键数量
            Map<String, Integer> dataFlagKeyCount = new HashMap<>();
            if (keys != null) {
                for (String key : keys) {
                    String[] parts = key.split(":");
                    if (parts.length >= 3) {
                        String dataFlag = parts[2];
                        dataFlagKeyCount.put(dataFlag, dataFlagKeyCount.getOrDefault(dataFlag, 0) + 1);
                    }
                }
            }
            result.put("dataFlagKeyCount", dataFlagKeyCount);
            
        } catch (Exception e) {
            log.error("获取缓存使用情况失败", e);
            result.put("error", e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 重置统计数据
     */
    public void resetStats() {
        statsMap.clear();
        totalRequests.set(0);
        totalHits.set(0);
        totalMisses.set(0);
        log.info("缓存统计数据已重置");
    }
    
    /**
     * 缓存统计数据类
     */
    private static class CacheStats {
        private final Long deptId;
        private final String dataFlag;
        private final String groupOption;
        private long requestCount = 0;
        private long totalPoints = 0;
        private long hitPoints = 0;
        private long totalQueryTime = 0;
        private long lastAccessTime = System.currentTimeMillis();
        
        public CacheStats(Long deptId, String dataFlag, String groupOption) {
            this.deptId = deptId;
            this.dataFlag = dataFlag;
            this.groupOption = groupOption;
        }
        
        public void addRecord(int totalPoints, int hitPoints, long queryTimeMs) {
            this.requestCount++;
            this.totalPoints += totalPoints;
            this.hitPoints += hitPoints;
            this.totalQueryTime += queryTimeMs;
            this.lastAccessTime = System.currentTimeMillis();
        }
        
        public void merge(CacheStats other) {
            this.requestCount += other.requestCount;
            this.totalPoints += other.totalPoints;
            this.hitPoints += other.hitPoints;
            this.totalQueryTime += other.totalQueryTime;
            this.lastAccessTime = Math.max(this.lastAccessTime, other.lastAccessTime);
        }
        
        public Map<String, Object> toMap() {
            Map<String, Object> result = new HashMap<>();
            result.put("deptId", deptId);
            result.put("dataFlag", dataFlag);
            result.put("groupOption", groupOption);
            result.put("requestCount", requestCount);
            result.put("totalPoints", totalPoints);
            result.put("hitPoints", hitPoints);
            result.put("hitRate", totalPoints > 0 ? (double) hitPoints / totalPoints * 100 : 0);
            result.put("avgQueryTime", requestCount > 0 ? (double) totalQueryTime / requestCount : 0);
            result.put("lastAccessTime", new Date(lastAccessTime));
            return result;
        }
        
        // Getters
        public Long getDeptId() { return deptId; }
        public String getDataFlag() { return dataFlag; }
        public String getGroupOption() { return groupOption; }
        public long getLastAccessTime() { return lastAccessTime; }
    }
}
