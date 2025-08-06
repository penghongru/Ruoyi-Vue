package com.ruoyi.common.cache;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 查询性能监控器
 * 用于监控数据钻取查询的性能指标
 * 
 * @author system
 */
@Component
public class QueryPerformanceMonitor {
    
    private static final Logger log = LoggerFactory.getLogger(QueryPerformanceMonitor.class);
    
    // 性能统计数据
    private final Map<String, QueryStats> queryStatsMap = new ConcurrentHashMap<>();
    
    // 全局性能指标
    private final AtomicLong totalQueries = new AtomicLong(0);
    private final AtomicLong totalQueryTime = new AtomicLong(0);
    private final AtomicLong slowQueries = new AtomicLong(0);
    
    // 慢查询阈值（毫秒）
    private static final long SLOW_QUERY_THRESHOLD = 3000; // 3秒
    
    /**
     * 记录查询性能数据
     * 
     * @param deptId 部门ID
     * @param dataFlag 数据标识
     * @param groupOption 聚合选项
     * @param queryTimeMs 查询耗时（毫秒）
     * @param cacheHitRate 缓存命中率
     * @param dataPoints 数据点数量
     * @param dbQueryCount 数据库查询次数
     */
    public void recordQueryPerformance(Long deptId, String dataFlag, String groupOption,
                                     long queryTimeMs, double cacheHitRate, int dataPoints, int dbQueryCount) {
        
        String key = String.format("%d:%s:%s", deptId, dataFlag, groupOption);
        
        QueryStats stats = queryStatsMap.computeIfAbsent(key, 
            k -> new QueryStats(deptId, dataFlag, groupOption));
        stats.addRecord(queryTimeMs, cacheHitRate, dataPoints, dbQueryCount);
        
        // 更新全局统计
        totalQueries.incrementAndGet();
        totalQueryTime.addAndGet(queryTimeMs);
        
        if (queryTimeMs > SLOW_QUERY_THRESHOLD) {
            slowQueries.incrementAndGet();
            log.warn("慢查询检测 - 部门:{}, 数据:{}, 聚合:{}, 耗时:{}ms, 数据点:{}, DB查询:{}", 
                    deptId, dataFlag, groupOption, queryTimeMs, dataPoints, dbQueryCount);
        }
        
        log.debug("查询性能 - 部门:{}, 数据:{}, 聚合:{}, 耗时:{}ms, 命中率:{:.1f}%, 数据点:{}, DB查询:{}", 
                 deptId, dataFlag, groupOption, queryTimeMs, cacheHitRate, dataPoints, dbQueryCount);
    }
    
    /**
     * 获取全局性能统计
     */
    public Map<String, Object> getGlobalPerformanceStats() {
        Map<String, Object> result = new HashMap<>();
        
        long queries = totalQueries.get();
        long queryTime = totalQueryTime.get();
        long slowQueriesCount = slowQueries.get();
        
        result.put("totalQueries", queries);
        result.put("totalQueryTime", queryTime);
        result.put("avgQueryTime", queries > 0 ? (double) queryTime / queries : 0);
        result.put("slowQueries", slowQueriesCount);
        result.put("slowQueryRate", queries > 0 ? (double) slowQueriesCount / queries * 100 : 0);
        result.put("slowQueryThreshold", SLOW_QUERY_THRESHOLD);
        result.put("lastUpdateTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        return result;
    }
    
    /**
     * 获取部门性能统计
     */
    public List<Map<String, Object>> getDeptPerformanceStats(Long deptId) {
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (QueryStats stats : queryStatsMap.values()) {
            if (stats.getDeptId().equals(deptId)) {
                result.add(stats.toMap());
            }
        }
        
        // 按平均查询时间排序
        result.sort((a, b) -> Double.compare((Double) b.get("avgQueryTime"), (Double) a.get("avgQueryTime")));
        
        return result;
    }
    
    /**
     * 获取慢查询统计
     */
    public List<Map<String, Object>> getSlowQueryStats() {
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (QueryStats stats : queryStatsMap.values()) {
            if (stats.getSlowQueryCount() > 0) {
                Map<String, Object> slowQueryInfo = stats.toMap();
                slowQueryInfo.put("slowQueryCount", stats.getSlowQueryCount());
                slowQueryInfo.put("slowQueryRate", stats.getSlowQueryRate());
                result.add(slowQueryInfo);
            }
        }
        
        // 按慢查询数量排序
        result.sort((a, b) -> Long.compare((Long) b.get("slowQueryCount"), (Long) a.get("slowQueryCount")));
        
        return result;
    }
    
    /**
     * 获取数据类型性能统计
     */
    public List<Map<String, Object>> getDataFlagPerformanceStats() {
        Map<String, QueryStats> dataFlagStatsMap = new HashMap<>();
        
        // 按数据类型聚合统计
        for (QueryStats stats : queryStatsMap.values()) {
            String dataFlag = stats.getDataFlag();
            QueryStats aggregated = dataFlagStatsMap.computeIfAbsent(dataFlag, 
                k -> new QueryStats(null, dataFlag, "ALL"));
            aggregated.merge(stats);
        }
        
        List<Map<String, Object>> result = new ArrayList<>();
        for (QueryStats stats : dataFlagStatsMap.values()) {
            result.add(stats.toMap());
        }
        
        // 按查询次数排序
        result.sort((a, b) -> Long.compare((Long) b.get("queryCount"), (Long) a.get("queryCount")));
        
        return result;
    }
    
    /**
     * 获取性能趋势数据
     */
    public Map<String, Object> getPerformanceTrends() {
        Map<String, Object> result = new HashMap<>();
        
        // 计算各种性能指标的分布
        List<Double> queryTimes = new ArrayList<>();
        List<Double> cacheHitRates = new ArrayList<>();
        List<Integer> dataPointCounts = new ArrayList<>();
        
        for (QueryStats stats : queryStatsMap.values()) {
            queryTimes.add(stats.getAvgQueryTime());
            cacheHitRates.add(stats.getAvgCacheHitRate());
            dataPointCounts.add((int) stats.getAvgDataPoints());
        }
        
        result.put("queryTimeDistribution", calculateDistribution(queryTimes));
        result.put("cacheHitRateDistribution", calculateDistribution(cacheHitRates));
        result.put("dataPointDistribution", calculateIntDistribution(dataPointCounts));
        
        return result;
    }
    
    /**
     * 清理过期的性能统计数据
     */
    public void cleanExpiredStats() {
        long expiredTime = System.currentTimeMillis() - 24 * 60 * 60 * 1000; // 24小时前
        
        Iterator<Map.Entry<String, QueryStats>> iterator = queryStatsMap.entrySet().iterator();
        int removedCount = 0;
        
        while (iterator.hasNext()) {
            Map.Entry<String, QueryStats> entry = iterator.next();
            if (entry.getValue().getLastAccessTime() < expiredTime) {
                iterator.remove();
                removedCount++;
            }
        }
        
        if (removedCount > 0) {
            log.info("清理过期查询性能统计数据：{}条", removedCount);
        }
    }
    
    /**
     * 重置性能统计数据
     */
    public void resetStats() {
        queryStatsMap.clear();
        totalQueries.set(0);
        totalQueryTime.set(0);
        slowQueries.set(0);
        log.info("查询性能统计数据已重置");
    }
    
    /**
     * 计算数值分布
     */
    private Map<String, Object> calculateDistribution(List<Double> values) {
        if (values.isEmpty()) {
            Map<String, Object> emptyResult = new HashMap<>();
            emptyResult.put("min", 0.0);
            emptyResult.put("max", 0.0);
            emptyResult.put("avg", 0.0);
            emptyResult.put("median", 0.0);
            return emptyResult;
        }
        
        Collections.sort(values);
        double min = values.get(0);
        double max = values.get(values.size() - 1);
        double avg = values.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
        double median = values.size() % 2 == 0 ? 
            (values.get(values.size() / 2 - 1) + values.get(values.size() / 2)) / 2.0 :
            values.get(values.size() / 2);
        
        Map<String, Object> result = new HashMap<>();
        result.put("min", min);
        result.put("max", max);
        result.put("avg", avg);
        result.put("median", median);
        return result;
    }
    
    /**
     * 计算整数分布
     */
    private Map<String, Object> calculateIntDistribution(List<Integer> values) {
        if (values.isEmpty()) {
            Map<String, Object> emptyResult = new HashMap<>();
            emptyResult.put("min", 0);
            emptyResult.put("max", 0);
            emptyResult.put("avg", 0.0);
            emptyResult.put("median", 0);
            return emptyResult;
        }
        
        Collections.sort(values);
        int min = values.get(0);
        int max = values.get(values.size() - 1);
        double avg = values.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        int median = values.size() % 2 == 0 ? 
            (values.get(values.size() / 2 - 1) + values.get(values.size() / 2)) / 2 :
            values.get(values.size() / 2);
        
        Map<String, Object> result = new HashMap<>();
        result.put("min", min);
        result.put("max", max);
        result.put("avg", avg);
        result.put("median", median);
        return result;
    }
    
    /**
     * 查询统计数据类
     */
    private static class QueryStats {
        private final Long deptId;
        private final String dataFlag;
        private final String groupOption;
        private long queryCount = 0;
        private long totalQueryTime = 0;
        private double totalCacheHitRate = 0;
        private long totalDataPoints = 0;
        private long totalDbQueries = 0;
        private long slowQueryCount = 0;
        private long lastAccessTime = System.currentTimeMillis();
        
        public QueryStats(Long deptId, String dataFlag, String groupOption) {
            this.deptId = deptId;
            this.dataFlag = dataFlag;
            this.groupOption = groupOption;
        }
        
        public void addRecord(long queryTimeMs, double cacheHitRate, int dataPoints, int dbQueryCount) {
            this.queryCount++;
            this.totalQueryTime += queryTimeMs;
            this.totalCacheHitRate += cacheHitRate;
            this.totalDataPoints += dataPoints;
            this.totalDbQueries += dbQueryCount;
            this.lastAccessTime = System.currentTimeMillis();
            
            if (queryTimeMs > SLOW_QUERY_THRESHOLD) {
                this.slowQueryCount++;
            }
        }
        
        public void merge(QueryStats other) {
            this.queryCount += other.queryCount;
            this.totalQueryTime += other.totalQueryTime;
            this.totalCacheHitRate += other.totalCacheHitRate;
            this.totalDataPoints += other.totalDataPoints;
            this.totalDbQueries += other.totalDbQueries;
            this.slowQueryCount += other.slowQueryCount;
            this.lastAccessTime = Math.max(this.lastAccessTime, other.lastAccessTime);
        }
        
        public Map<String, Object> toMap() {
            Map<String, Object> result = new HashMap<>();
            result.put("deptId", deptId);
            result.put("dataFlag", dataFlag);
            result.put("groupOption", groupOption);
            result.put("queryCount", queryCount);
            result.put("avgQueryTime", queryCount > 0 ? (double) totalQueryTime / queryCount : 0);
            result.put("avgCacheHitRate", queryCount > 0 ? totalCacheHitRate / queryCount : 0);
            result.put("avgDataPoints", queryCount > 0 ? (double) totalDataPoints / queryCount : 0);
            result.put("avgDbQueries", queryCount > 0 ? (double) totalDbQueries / queryCount : 0);
            result.put("lastAccessTime", new Date(lastAccessTime));
            return result;
        }
        
        // Getters
        public Long getDeptId() { return deptId; }
        public String getDataFlag() { return dataFlag; }
        public String getGroupOption() { return groupOption; }
        public long getLastAccessTime() { return lastAccessTime; }
        public long getSlowQueryCount() { return slowQueryCount; }
        public double getSlowQueryRate() { return queryCount > 0 ? (double) slowQueryCount / queryCount * 100 : 0; }
        public double getAvgQueryTime() { return queryCount > 0 ? (double) totalQueryTime / queryCount : 0; }
        public double getAvgCacheHitRate() { return queryCount > 0 ? totalCacheHitRate / queryCount : 0; }
        public double getAvgDataPoints() { return queryCount > 0 ? (double) totalDataPoints / queryCount : 0; }
    }
}
