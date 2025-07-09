package com.ruoyi.iot.cache;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 子表缓存管理器
 * 统一管理TDengine子表的存在性缓存，避免重复的子表创建检查
 * 
 * @author system
 * @date 2025-01-09
 */
@Component
public class SubTableCacheManager {
    
    private static final Logger log = LoggerFactory.getLogger("iot-collector");
    
    // 子表存在性缓存
    private static final Set<String> existingSubTables = ConcurrentHashMap.newKeySet();
    
    // 统计信息
    private static final AtomicLong cacheHitCount = new AtomicLong(0);
    private static final AtomicLong cacheMissCount = new AtomicLong(0);
    private static final AtomicLong subTableCreationCount = new AtomicLong(0);
    
    /**
     * 检查子表是否存在于缓存中
     * 
     * @param subTableName 子表名
     * @return 是否存在
     */
    public boolean isSubTableExists(String subTableName) {
        boolean exists = existingSubTables.contains(subTableName);
        if (exists) {
            cacheHitCount.incrementAndGet();
            log.debug("子表缓存命中: {}", subTableName);
        } else {
            cacheMissCount.incrementAndGet();
            log.debug("子表缓存未命中: {}", subTableName);
        }
        return exists;
    }
    
    /**
     * 添加子表到缓存
     * 
     * @param subTableName 子表名
     */
    public void addSubTableToCache(String subTableName) {
        boolean isNew = existingSubTables.add(subTableName);
        if (isNew) {
            subTableCreationCount.incrementAndGet();
            log.debug("子表添加到缓存: {}", subTableName);
        }
    }
    
    /**
     * 从缓存中移除子表
     * 
     * @param subTableName 子表名
     * @return 是否成功移除
     */
    public boolean removeSubTableFromCache(String subTableName) {
        boolean removed = existingSubTables.remove(subTableName);
        if (removed) {
            log.debug("子表从缓存中移除: {}", subTableName);
        }
        return removed;
    }
    
    /**
     * 清空所有缓存
     */
    public void clearCache() {
        int size = existingSubTables.size();
        existingSubTables.clear();
        log.info("清空子表缓存，共清理 {} 个子表记录", size);
        
        // 重置统计信息
        cacheHitCount.set(0);
        cacheMissCount.set(0);
        subTableCreationCount.set(0);
    }
    
    /**
     * 获取缓存大小
     * 
     * @return 缓存中的子表数量
     */
    public int getCacheSize() {
        return existingSubTables.size();
    }
    
    /**
     * 获取缓存命中率
     * 
     * @return 命中率（0-1之间的小数）
     */
    public double getCacheHitRate() {
        long totalAccess = cacheHitCount.get() + cacheMissCount.get();
        if (totalAccess == 0) {
            return 0.0;
        }
        return (double) cacheHitCount.get() / totalAccess;
    }
    
    /**
     * 获取统计信息
     * 
     * @return 统计信息字符串
     */
    public String getStatistics() {
        long totalAccess = cacheHitCount.get() + cacheMissCount.get();
        double hitRate = getCacheHitRate();
        
        return String.format(
            "子表缓存统计 - 缓存大小: %d, 总访问: %d, 命中: %d, 未命中: %d, 命中率: %.2f%%, 创建次数: %d",
            getCacheSize(), totalAccess, cacheHitCount.get(), cacheMissCount.get(), 
            hitRate * 100, subTableCreationCount.get()
        );
    }
    
    /**
     * 定期输出统计信息
     * 每30分钟输出一次缓存统计信息
     */
    @Scheduled(fixedRate = 1800000) // 30分钟 = 1800000毫秒
    public void logStatistics() {
        long totalAccess = cacheHitCount.get() + cacheMissCount.get();
        if (totalAccess > 0) {
            log.info(getStatistics());
        }
    }
    
    /**
     * 定期清理缓存（可选）
     * 如果需要定期清理缓存以释放内存，可以启用此方法
     * 当前注释掉，因为子表一旦创建通常不会删除
     */
    // @Scheduled(fixedRate = 86400000) // 24小时 = 86400000毫秒
    // public void cleanupCache() {
    //     // 可以根据业务需求实现缓存清理逻辑
    //     // 例如：清理超过一定时间未访问的缓存项
    //     log.info("执行子表缓存清理任务");
    // }
    
    /**
     * 批量添加子表到缓存
     * 用于系统启动时预加载已存在的子表
     * 
     * @param subTableNames 子表名集合
     */
    public void batchAddSubTablesToCache(Set<String> subTableNames) {
        if (subTableNames != null && !subTableNames.isEmpty()) {
            existingSubTables.addAll(subTableNames);
            log.info("批量添加 {} 个子表到缓存", subTableNames.size());
        }
    }
    
    /**
     * 获取所有缓存的子表名
     *
     * @return 子表名集合的副本
     */
    public Set<String> getAllCachedSubTables() {
        return new HashSet<>(existingSubTables);
    }
}
