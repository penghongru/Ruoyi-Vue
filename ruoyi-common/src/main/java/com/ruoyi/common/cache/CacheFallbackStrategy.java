package com.ruoyi.common.cache;

import com.ruoyi.common.core.redis.RedisCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;

/**
 * 缓存降级策略
 * 当缓存服务异常或性能下降时，提供降级处理机制
 * 
 * @author system
 */
@Component
public class CacheFallbackStrategy {
    
    private static final Logger log = LoggerFactory.getLogger(CacheFallbackStrategy.class);
    
    @Autowired
    private RedisCache redisCache;
    
    // 降级状态控制
    private final AtomicBoolean cacheEnabled = new AtomicBoolean(true);
    private final AtomicBoolean fallbackMode = new AtomicBoolean(false);
    
    // 错误统计
    private final AtomicLong cacheErrors = new AtomicLong(0);
    private final AtomicLong fallbackCount = new AtomicLong(0);
    private long lastErrorTime = 0;
    
    // 降级配置
    private static final int MAX_ERRORS_PER_MINUTE = 10; // 每分钟最大错误数
    private static final long ERROR_WINDOW_MS = 60 * 1000; // 错误窗口时间（1分钟）
    private static final long FALLBACK_DURATION_MS = 5 * 60 * 1000; // 降级持续时间（5分钟）
    
    /**
     * 安全地执行缓存操作，支持降级
     * 
     * @param cacheOperation 缓存操作
     * @param fallbackOperation 降级操作
     * @param operationName 操作名称
     * @return 操作结果
     */
    public <T> T executeWithFallback(Supplier<T> cacheOperation, Supplier<T> fallbackOperation, String operationName) {
        // 如果缓存被禁用或处于降级模式，直接执行降级操作
        if (!cacheEnabled.get() || fallbackMode.get()) {
            log.debug("缓存降级模式，直接执行降级操作：{}", operationName);
            fallbackCount.incrementAndGet();
            return fallbackOperation.get();
        }
        
        try {
            // 尝试执行缓存操作
            T result = cacheOperation.get();
            
            // 操作成功，重置错误计数
            resetErrorCount();
            
            return result;
            
        } catch (Exception e) {
            log.warn("缓存操作失败，执行降级操作：{}，错误：{}", operationName, e.getMessage());
            
            // 记录错误并检查是否需要降级
            recordError();
            checkAndActivateFallback();
            
            // 执行降级操作
            fallbackCount.incrementAndGet();
            return fallbackOperation.get();
        }
    }
    
    /**
     * 检查缓存健康状态
     * 
     * @return true表示缓存健康
     */
    public boolean isCacheHealthy() {
        if (!cacheEnabled.get()) {
            return false;
        }
        
        try {
            // 执行简单的健康检查
            String testKey = "health_check_" + System.currentTimeMillis();
            redisCache.setCacheObject(testKey, "test", Integer.valueOf(10), TimeUnit.SECONDS);
            String result = redisCache.getCacheObject(testKey);
            redisCache.deleteObject(testKey);
            
            boolean healthy = "test".equals(result);
            if (healthy) {
                resetErrorCount();
            } else {
                recordError();
            }
            
            return healthy;
            
        } catch (Exception e) {
            log.warn("缓存健康检查失败：{}", e.getMessage());
            recordError();
            return false;
        }
    }
    
    /**
     * 手动启用缓存
     */
    public void enableCache() {
        cacheEnabled.set(true);
        fallbackMode.set(false);
        resetErrorCount();
        log.info("缓存已手动启用");
    }
    
    /**
     * 手动禁用缓存
     */
    public void disableCache() {
        cacheEnabled.set(false);
        fallbackMode.set(true);
        log.info("缓存已手动禁用，进入降级模式");
    }
    
    /**
     * 强制进入降级模式
     */
    public void forceFallbackMode() {
        fallbackMode.set(true);
        log.info("强制进入缓存降级模式");
    }
    
    /**
     * 退出降级模式
     */
    public void exitFallbackMode() {
        if (cacheEnabled.get() && isCacheHealthy()) {
            fallbackMode.set(false);
            resetErrorCount();
            log.info("退出缓存降级模式");
        } else {
            log.warn("缓存状态不健康，无法退出降级模式");
        }
    }
    
    /**
     * 获取降级状态信息
     */
    public Map<String, Object> getFallbackStatus() {
        Map<String, Object> status = new HashMap<>();
        
        status.put("cacheEnabled", cacheEnabled.get());
        status.put("fallbackMode", fallbackMode.get());
        status.put("cacheErrors", cacheErrors.get());
        status.put("fallbackCount", fallbackCount.get());
        status.put("lastErrorTime", lastErrorTime > 0 ? new Date(lastErrorTime) : null);
        status.put("cacheHealthy", isCacheHealthy());
        
        // 计算错误率
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastErrorTime < ERROR_WINDOW_MS) {
            status.put("errorRate", "高");
        } else {
            status.put("errorRate", "正常");
        }
        
        return status;
    }
    
    /**
     * 获取降级统计信息
     */
    public Map<String, Object> getFallbackStats() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalErrors", cacheErrors.get());
        stats.put("totalFallbacks", fallbackCount.get());
        stats.put("currentStatus", fallbackMode.get() ? "降级模式" : "正常模式");
        stats.put("maxErrorsPerMinute", MAX_ERRORS_PER_MINUTE);
        stats.put("fallbackDurationMinutes", FALLBACK_DURATION_MS / (60 * 1000));
        
        // 计算可用性
        long totalOperations = cacheErrors.get() + fallbackCount.get();
        if (totalOperations > 0) {
            double availability = (1.0 - (double) cacheErrors.get() / totalOperations) * 100;
            stats.put("availability", availability);
        } else {
            stats.put("availability", 100.0);
        }
        
        return stats;
    }
    
    /**
     * 记录缓存错误
     */
    private void recordError() {
        cacheErrors.incrementAndGet();
        lastErrorTime = System.currentTimeMillis();
    }
    
    /**
     * 重置错误计数
     */
    private void resetErrorCount() {
        // 如果错误窗口已过期，重置错误计数
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastErrorTime > ERROR_WINDOW_MS) {
            cacheErrors.set(0);
        }
    }
    
    /**
     * 检查并激活降级模式
     */
    private void checkAndActivateFallback() {
        long currentTime = System.currentTimeMillis();
        
        // 如果在错误窗口内错误次数超过阈值，激活降级模式
        if (currentTime - lastErrorTime < ERROR_WINDOW_MS && cacheErrors.get() >= MAX_ERRORS_PER_MINUTE) {
            if (!fallbackMode.get()) {
                fallbackMode.set(true);
                log.error("缓存错误率过高，激活降级模式。错误次数：{}，时间窗口：{}ms", 
                         cacheErrors.get(), ERROR_WINDOW_MS);
                
                // 启动定时任务，在降级持续时间后尝试恢复
                scheduleRecoveryCheck();
            }
        }
    }
    
    /**
     * 调度恢复检查
     */
    private void scheduleRecoveryCheck() {
        // 使用简单的延迟检查，实际项目中可以使用ScheduledExecutorService
        new Thread(() -> {
            try {
                Thread.sleep(FALLBACK_DURATION_MS);
                
                // 检查缓存是否恢复健康
                if (isCacheHealthy()) {
                    exitFallbackMode();
                } else {
                    log.warn("缓存仍不健康，继续降级模式");
                    // 可以继续调度下一次检查
                    scheduleRecoveryCheck();
                }
                
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.warn("降级恢复检查被中断");
            }
        }).start();
    }
    
    /**
     * 创建安全的缓存操作包装器
     */
    public <T> Supplier<T> wrapCacheOperation(Supplier<T> operation, String operationName) {
        return () -> executeWithFallback(
            operation,
            () -> {
                log.debug("缓存操作降级：{}", operationName);
                return null; // 返回null表示缓存未命中
            },
            operationName
        );
    }
    
    /**
     * 创建带默认值的安全缓存操作
     */
    public <T> Supplier<T> wrapCacheOperationWithDefault(Supplier<T> operation, T defaultValue, String operationName) {
        return () -> executeWithFallback(
            operation,
            () -> {
                log.debug("缓存操作降级，返回默认值：{}", operationName);
                return defaultValue;
            },
            operationName
        );
    }
    
    /**
     * 批量缓存操作的降级处理
     */
    public <T> List<T> executeBatchWithFallback(List<Supplier<T>> cacheOperations, 
                                               Supplier<List<T>> fallbackOperation, 
                                               String operationName) {
        if (!cacheEnabled.get() || fallbackMode.get()) {
            log.debug("批量缓存降级模式，直接执行降级操作：{}", operationName);
            fallbackCount.addAndGet(cacheOperations.size());
            return fallbackOperation.get();
        }
        
        List<T> results = new ArrayList<>();
        boolean hasError = false;
        
        for (Supplier<T> operation : cacheOperations) {
            try {
                T result = operation.get();
                results.add(result);
            } catch (Exception e) {
                log.warn("批量缓存操作中的单个操作失败：{}，错误：{}", operationName, e.getMessage());
                recordError();
                hasError = true;
                break;
            }
        }
        
        if (hasError) {
            checkAndActivateFallback();
            log.warn("批量缓存操作失败，执行降级操作：{}", operationName);
            fallbackCount.addAndGet(cacheOperations.size());
            return fallbackOperation.get();
        }
        
        resetErrorCount();
        return results;
    }
}
