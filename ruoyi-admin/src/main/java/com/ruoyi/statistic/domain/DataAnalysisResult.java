package com.ruoyi.statistic.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据分析结果
 *
 * @author system
 * @date 2025-01-20
 */
public class DataAnalysisResult {
    
    /**
     * 数据结果映射：dataFlag -> 时间序列数据
     */
    private Map<String, List<TimeSeriesData>> data = new HashMap<>();
    
    /**
     * 执行统计信息
     */
    private ExecutionStats stats = new ExecutionStats();
    
    /**
     * 错误信息
     */
    private Map<String, String> errors = new HashMap<>();
    
    /**
     * 添加数据
     */
    public void addData(String dataFlag, List<TimeSeriesData> timeSeriesData) {
        this.data.put(dataFlag, timeSeriesData);
    }
    
    /**
     * 添加错误信息
     */
    public void addError(String dataFlag, String error) {
        this.errors.put(dataFlag, error);
    }
    
    /**
     * 检查是否有错误
     */
    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    // Getter and Setter methods
    public Map<String, List<TimeSeriesData>> getData() {
        return data;
    }

    public void setData(Map<String, List<TimeSeriesData>> data) {
        this.data = data;
    }

    public ExecutionStats getStats() {
        return stats;
    }

    public void setStats(ExecutionStats stats) {
        this.stats = stats;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, String> errors) {
        this.errors = errors;
    }
    
    /**
     * 执行统计信息
     */
    public static class ExecutionStats {
        /**
         * 总执行时间（毫秒）
         */
        private long totalExecutionTime;
        
        /**
         * 查询执行时间（毫秒）
         */
        private long queryExecutionTime;
        
        /**
         * 缓存命中次数
         */
        private int cacheHits;
        
        /**
         * 缓存未命中次数
         */
        private int cacheMisses;
        
        /**
         * 并行查询数量
         */
        private int parallelQueries;
        
        /**
         * 串行查询数量
         */
        private int serialQueries;
        
        /**
         * 处理的数据点总数
         */
        private int totalDataPoints;
        
        /**
         * 各个数据类型的执行时间
         */
        private Map<String, Long> dataTypeExecutionTimes = new HashMap<>();
        
        /**
         * 添加数据类型执行时间
         */
        public void addDataTypeExecutionTime(String dataType, long executionTime) {
            dataTypeExecutionTimes.put(dataType, executionTime);
        }
        
        /**
         * 增加缓存命中
         */
        public void incrementCacheHit() {
            this.cacheHits++;
        }
        
        /**
         * 增加缓存未命中
         */
        public void incrementCacheMiss() {
            this.cacheMisses++;
        }
        
        /**
         * 计算缓存命中率
         */
        public double getCacheHitRate() {
            int total = cacheHits + cacheMisses;
            return total > 0 ? (double) cacheHits / total : 0.0;
        }

        // Getter and Setter methods for ExecutionStats
        public long getTotalExecutionTime() {
            return totalExecutionTime;
        }

        public void setTotalExecutionTime(long totalExecutionTime) {
            this.totalExecutionTime = totalExecutionTime;
        }

        public long getQueryExecutionTime() {
            return queryExecutionTime;
        }

        public void setQueryExecutionTime(long queryExecutionTime) {
            this.queryExecutionTime = queryExecutionTime;
        }

        public int getCacheHits() {
            return cacheHits;
        }

        public void setCacheHits(int cacheHits) {
            this.cacheHits = cacheHits;
        }

        public int getCacheMisses() {
            return cacheMisses;
        }

        public void setCacheMisses(int cacheMisses) {
            this.cacheMisses = cacheMisses;
        }

        public int getParallelQueries() {
            return parallelQueries;
        }

        public void setParallelQueries(int parallelQueries) {
            this.parallelQueries = parallelQueries;
        }

        public int getSerialQueries() {
            return serialQueries;
        }

        public void setSerialQueries(int serialQueries) {
            this.serialQueries = serialQueries;
        }

        public int getTotalDataPoints() {
            return totalDataPoints;
        }

        public void setTotalDataPoints(int totalDataPoints) {
            this.totalDataPoints = totalDataPoints;
        }

        public Map<String, Long> getDataTypeExecutionTimes() {
            return dataTypeExecutionTimes;
        }

        public void setDataTypeExecutionTimes(Map<String, Long> dataTypeExecutionTimes) {
            this.dataTypeExecutionTimes = dataTypeExecutionTimes;
        }
    }
}
