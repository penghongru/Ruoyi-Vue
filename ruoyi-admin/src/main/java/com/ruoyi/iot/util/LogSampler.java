package com.ruoyi.iot.util;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 日志采样器
 * 对同一设备的重复错误进行限流，避免日志爆炸
 * 
 * @author ruoyi
 */
@Component
public class LogSampler {
    
    /**
     * 使用 Guava Cache 记录最近的日志时间和计数
     * key: 日志键（如 deviceId + errorType）
     * value: 上次记录日志的时间戳
     */
    private final Cache<String, LogEntry> logEntryCache = CacheBuilder.newBuilder()
            .expireAfterWrite(10, TimeUnit.MINUTES)
            .maximumSize(10000)
            .build();
    
    /**
     * 默认采样间隔（毫秒）- 同一设备同一错误类型，1分钟内只记录一次
     */
    private static final long DEFAULT_SAMPLE_INTERVAL_MS = 60000;
    
    /**
     * 判断是否应该记录日志（使用默认采样间隔）
     * 
     * @param key 日志键（如 "timeout:deviceId" 或 "error:gatewayCode"）
     * @return true 表示应该记录，false 表示跳过
     */
    public boolean shouldLog(String key) {
        return shouldLog(key, DEFAULT_SAMPLE_INTERVAL_MS);
    }
    
    /**
     * 判断是否应该记录日志（自定义采样间隔）
     * 
     * @param key 日志键
     * @param sampleIntervalMs 采样间隔（毫秒）
     * @return true 表示应该记录，false 表示跳过
     */
    public boolean shouldLog(String key, long sampleIntervalMs) {
        LogEntry entry = logEntryCache.getIfPresent(key);
        long now = System.currentTimeMillis();
        
        if (entry == null) {
            // 首次记录
            logEntryCache.put(key, new LogEntry(now));
            return true;
        }
        
        if (now - entry.lastLogTime > sampleIntervalMs) {
            // 超过采样间隔，记录日志并重置计数
            long skippedCount = entry.skippedCount.get();
            entry.lastLogTime = now;
            entry.skippedCount.set(0);
            return true;
        }
        
        // 在采样间隔内，跳过日志并增加计数
        entry.skippedCount.incrementAndGet();
        return false;
    }
    
    /**
     * 获取被跳过的日志数量
     * 
     * @param key 日志键
     * @return 被跳过的日志数量
     */
    public long getSkippedCount(String key) {
        LogEntry entry = logEntryCache.getIfPresent(key);
        return entry != null ? entry.skippedCount.get() : 0;
    }
    
    /**
     * 生成设备超时日志键
     * 
     * @param deviceId 设备ID
     * @return 日志键
     */
    public static String timeoutKey(Long deviceId) {
        return "timeout:" + deviceId;
    }
    
    /**
     * 生成设备超时日志键
     * 
     * @param deviceCode 设备编号
     * @return 日志键
     */
    public static String timeoutKey(String deviceCode) {
        return "timeout:" + deviceCode;
    }
    
    /**
     * 生成网关错误日志键
     * 
     * @param gatewayCode 网关编号
     * @param errorType 错误类型
     * @return 日志键
     */
    public static String gatewayErrorKey(String gatewayCode, String errorType) {
        return "gateway:" + gatewayCode + ":" + errorType;
    }
    
    /**
     * 日志条目
     */
    private static class LogEntry {
        volatile long lastLogTime;
        final AtomicLong skippedCount;
        
        LogEntry(long lastLogTime) {
            this.lastLogTime = lastLogTime;
            this.skippedCount = new AtomicLong(0);
        }
    }
}

