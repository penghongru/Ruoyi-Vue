package com.ruoyi.quartz.task;

import com.ruoyi.common.cache.DataDrillCacheMonitor;
import com.ruoyi.common.cache.DataDrillCacheWarmup;
import com.ruoyi.common.cache.QueryPerformanceMonitor;
import com.ruoyi.common.cache.CacheFallbackStrategy;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.Set;

/**
 * 数据钻取缓存定时任务
 * 用于缓存清理、预热、监控等
 * 
 * @author system
 */
@Component("dataDrillCacheTask")
public class DataDrillCacheTask {
    
    private static final Logger log = LoggerFactory.getLogger(DataDrillCacheTask.class);
    
    @Autowired
    private RedisCache redisCache;
    
    @Autowired
    private DataDrillCacheMonitor cacheMonitor;
    
    @Autowired
    private DataDrillCacheWarmup cacheWarmup;

    @Autowired
    private QueryPerformanceMonitor performanceMonitor;

    @Autowired
    private CacheFallbackStrategy fallbackStrategy;
    
    /**
     * 清理过期的缓存数据
     * 建议每天凌晨2点执行：0 0 2 * * ?
     */
    public void cleanExpiredCache() {
        log.info("开始执行数据钻取缓存清理任务");
        long startTime = System.currentTimeMillis();
        
        try {
            // 1. 清理过期的统计数据
            cacheMonitor.cleanExpiredStats();
            
            // 2. 清理过期的预热数据
            cacheWarmup.cleanExpiredWarmupData();
            
            // 3. 清理过期的缓存键（可选，Redis会自动清理）
            cleanExpiredCacheKeys();
            
            long endTime = System.currentTimeMillis();
            log.info("数据钻取缓存清理任务完成，耗时{}ms", endTime - startTime);
            
        } catch (Exception e) {
            log.error("数据钻取缓存清理任务执行失败", e);
        }
    }
    
    /**
     * 预热常用数据
     * 建议每天凌晨3点执行：0 0 3 * * ?
     */
    public void warmupCommonData() {
        log.info("开始执行数据钻取缓存预热任务");
        long startTime = System.currentTimeMillis();
        
        try {
            // 1. 预热下一天的数据结构
            cacheWarmup.warmupNextDayStructure();
            
            // 2. 预热常用部门的历史数据（最近7天）
            warmupCommonDepartments();
            
            long endTime = System.currentTimeMillis();
            log.info("数据钻取缓存预热任务完成，耗时{}ms", endTime - startTime);
            
        } catch (Exception e) {
            log.error("数据钻取缓存预热任务执行失败", e);
        }
    }
    
    /**
     * 生成缓存统计报告
     * 建议每小时执行：0 0 * * * ?
     */
    public void generateCacheReport() {
        log.info("开始生成数据钻取缓存统计报告");
        
        try {
            // 1. 获取全局统计
            var globalStats = cacheMonitor.getGlobalStats();
            log.info("全局缓存统计：总请求{}, 命中率{:.1f}%", 
                    globalStats.get("totalRequests"), globalStats.get("hitRate"));
            
            // 2. 获取数据类型统计
            var dataFlagStats = cacheMonitor.getDataFlagStats();
            log.info("数据类型统计：共{}种数据类型", dataFlagStats.size());
            
            // 3. 获取缓存使用情况
            var cacheUsage = cacheMonitor.getCacheUsage();
            log.info("缓存使用情况：总缓存键{}", cacheUsage.get("totalCacheKeys"));
            
            // 4. 获取预热统计
            var warmupStats = cacheWarmup.getWarmupStats();
            log.info("预热统计：预热比例{:.1f}%", warmupStats.get("warmupRatio"));
            
        } catch (Exception e) {
            log.error("生成缓存统计报告失败", e);
        }
    }
    
    /**
     * 清理指定日期之前的历史缓存
     * 
     * @param beforeDate 清理此日期之前的缓存，格式：yyyy-MM-dd
     */
    public void cleanHistoricalCache(String beforeDate) {
        if (StringUtils.isEmpty(beforeDate)) {
            log.warn("清理历史缓存任务：日期参数为空");
            return;
        }
        
        log.info("开始清理{}之前的历史缓存", beforeDate);
        long startTime = System.currentTimeMillis();
        
        try {
            LocalDate cutoffDate = LocalDate.parse(beforeDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            
            Collection<String> keys = redisCache.keys("data_drill:*");
            if (keys == null || keys.isEmpty()) {
                log.info("没有找到数据钻取缓存键");
                return;
            }
            
            int cleanedCount = 0;
            for (String key : keys) {
                try {
                    // 解析缓存键中的时间信息
                    String[] parts = key.split(":");
                    if (parts.length >= 5) {
                        String timePoint = parts[4];
                        LocalDate dataDate = parseTimePointDate(timePoint);
                        
                        if (dataDate != null && dataDate.isBefore(cutoffDate)) {
                            redisCache.deleteObject(key);
                            cleanedCount++;
                        }
                    }
                } catch (Exception e) {
                    log.warn("处理缓存键{}时出错", key, e);
                }
            }
            
            long endTime = System.currentTimeMillis();
            log.info("清理历史缓存完成：清理{}个缓存项，耗时{}ms", cleanedCount, endTime - startTime);
            
        } catch (Exception e) {
            log.error("清理历史缓存任务执行失败", e);
        }
    }
    
    /**
     * 重置缓存统计数据
     */
    public void resetCacheStats() {
        log.info("开始重置缓存统计数据");
        
        try {
            cacheMonitor.resetStats();
            log.info("缓存统计数据重置完成");
        } catch (Exception e) {
            log.error("重置缓存统计数据失败", e);
        }
    }
    
    /**
     * 清理过期的缓存键
     */
    private void cleanExpiredCacheKeys() {
        try {
            Collection<String> keys = redisCache.keys("data_drill:*");
            if (keys == null || keys.isEmpty()) {
                return;
            }
            
            int expiredCount = 0;
            for (String key : keys) {
                try {
                    // 检查键是否存在（Redis会自动删除过期键）
                    if (!redisCache.hasKey(key)) {
                        expiredCount++;
                    }
                } catch (Exception e) {
                    // 忽略单个键的错误
                }
            }
            
            if (expiredCount > 0) {
                log.info("发现{}个已过期的缓存键", expiredCount);
            }
            
        } catch (Exception e) {
            log.error("清理过期缓存键失败", e);
        }
    }
    
    /**
     * 预热常用部门的数据
     */
    private void warmupCommonDepartments() {
        // 这里可以从配置或数据库获取需要预热的部门列表
        Long[] commonDeptIds = {100L, 101L, 102L, 103L, 104L};
        
        for (Long deptId : commonDeptIds) {
            try {
                // 预热最近7天的历史数据
                cacheWarmup.warmupHistoricalData(deptId, 7);
            } catch (Exception e) {
                log.error("预热部门{}数据失败", deptId, e);
            }
        }
    }
    
    /**
     * 解析时间点字符串为LocalDate
     */
    private LocalDate parseTimePointDate(String timePoint) {
        try {
            if (timePoint.length() == 10) {
                // 格式：yyyy-MM-dd
                return LocalDate.parse(timePoint);
            } else if (timePoint.length() == 13) {
                // 格式：yyyy-MM-dd-HH
                return LocalDate.parse(timePoint.substring(0, 10));
            } else if (timePoint.length() == 7) {
                // 格式：yyyy-MM
                return LocalDate.parse(timePoint + "-01");
            }
        } catch (Exception e) {
            log.debug("解析时间点{}失败", timePoint, e);
        }
        return null;
    }
    
    /**
     * 获取缓存健康状态
     */
    public void checkCacheHealth() {
        log.info("开始检查数据钻取缓存健康状态");
        
        try {
            // 1. 检查Redis连接
            boolean redisConnected = redisCache.hasKey("health_check_" + System.currentTimeMillis());
            log.info("Redis连接状态：{}", redisConnected ? "正常" : "异常");
            
            // 2. 检查缓存键数量
            Collection<String> keys = redisCache.keys("data_drill:*");
            int keyCount = keys != null ? keys.size() : 0;
            log.info("数据钻取缓存键数量：{}", keyCount);
            
            // 3. 检查缓存命中率
            var globalStats = cacheMonitor.getGlobalStats();
            double hitRate = (Double) globalStats.get("hitRate");
            log.info("全局缓存命中率：{:.1f}%", hitRate);
            
            // 4. 健康状态评估
            if (hitRate < 50) {
                log.warn("缓存命中率偏低，建议检查缓存策略");
            } else if (hitRate > 90) {
                log.info("缓存命中率良好");
            }
            
            if (keyCount > 100000) {
                log.warn("缓存键数量过多，建议清理历史数据");
            }
            
        } catch (Exception e) {
            log.error("检查缓存健康状态失败", e);
        }
    }

    /**
     * 清理查询性能统计数据
     * 建议每天凌晨1点执行：0 0 1 * * ?
     */
    public void cleanPerformanceStats() {
        log.info("开始清理查询性能统计数据");

        try {
            performanceMonitor.cleanExpiredStats();
            log.info("查询性能统计数据清理完成");
        } catch (Exception e) {
            log.error("清理查询性能统计数据失败", e);
        }
    }

    /**
     * 检查缓存降级状态
     * 建议每5分钟执行：
     */
    public void checkFallbackStatus() {
        log.debug("开始检查缓存降级状态");

        try {
            // 检查缓存健康状态
            boolean healthy = fallbackStrategy.isCacheHealthy();
            var status = fallbackStrategy.getFallbackStatus();

            log.debug("缓存健康状态：{}，降级模式：{}", healthy, status.get("fallbackMode"));

            // 如果缓存不健康且错误率高，记录警告
            if (!healthy && "高".equals(status.get("errorRate"))) {
                log.warn("缓存状态异常，错误率较高，当前状态：{}", status);
            }

        } catch (Exception e) {
            log.error("检查缓存降级状态失败", e);
        }
    }

    /**
     * 生成性能分析报告
     * 建议每天早上8点执行：0 0 8 * * ?
     */
    public void generatePerformanceReport() {
        log.info("开始生成性能分析报告");

        try {
            // 1. 全局性能统计
            var globalPerf = performanceMonitor.getGlobalPerformanceStats();
            log.info("全局性能统计：总查询{}, 平均耗时{:.1f}ms, 慢查询率{:.1f}%",
                    globalPerf.get("totalQueries"), globalPerf.get("avgQueryTime"), globalPerf.get("slowQueryRate"));

            // 2. 慢查询统计
            var slowQueries = performanceMonitor.getSlowQueryStats();
            if (!slowQueries.isEmpty()) {
                log.warn("发现{}个慢查询类型，需要优化", slowQueries.size());
                for (var slowQuery : slowQueries.subList(0, Math.min(5, slowQueries.size()))) {
                    log.warn("慢查询：数据类型{}, 平均耗时{:.1f}ms, 慢查询次数{}",
                            slowQuery.get("dataFlag"), slowQuery.get("avgQueryTime"), slowQuery.get("slowQueryCount"));
                }
            }

            // 3. 缓存统计
            var globalCache = cacheMonitor.getGlobalStats();
            log.info("缓存统计：总请求{}, 命中率{:.1f}%",
                    globalCache.get("totalRequests"), globalCache.get("hitRate"));

            // 4. 降级统计
            var fallbackStats = fallbackStrategy.getFallbackStats();
            log.info("降级统计：总错误{}, 总降级{}, 可用性{:.1f}%",
                    fallbackStats.get("totalErrors"), fallbackStats.get("totalFallbacks"), fallbackStats.get("availability"));

        } catch (Exception e) {
            log.error("生成性能分析报告失败", e);
        }
    }

    /**
     * 优化建议分析
     * 建议每周日执行：0 0 9 ? * SUN
     */
    public void analyzeOptimizationSuggestions() {
        log.info("开始分析优化建议");

        try {
            // 1. 分析慢查询
            var slowQueries = performanceMonitor.getSlowQueryStats();
            if (!slowQueries.isEmpty()) {
                log.info("优化建议：发现{}个慢查询类型，建议：", slowQueries.size());
                log.info("1. 检查数据库索引是否合理");
                log.info("2. 考虑增加缓存预热");
                log.info("3. 优化查询时间范围");
            }

            // 2. 分析缓存命中率
            var globalCache = cacheMonitor.getGlobalStats();
            double hitRate = (Double) globalCache.get("hitRate");
            if (hitRate < 70) {
                log.info("优化建议：缓存命中率{:.1f}%偏低，建议：", hitRate);
                log.info("1. 增加缓存预热频率");
                log.info("2. 调整缓存过期时间");
                log.info("3. 分析用户查询模式");
            }

            // 3. 分析降级频率
            var fallbackStats = fallbackStrategy.getFallbackStats();
            double availability = (Double) fallbackStats.get("availability");
            if (availability < 95) {
                log.warn("优化建议：系统可用性{:.1f}%偏低，建议：", availability);
                log.warn("1. 检查Redis服务稳定性");
                log.warn("2. 优化网络连接");
                log.warn("3. 增加Redis集群节点");
            }

        } catch (Exception e) {
            log.error("分析优化建议失败", e);
        }
    }
}
