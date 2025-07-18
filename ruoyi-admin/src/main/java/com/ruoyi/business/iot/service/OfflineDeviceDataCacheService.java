package com.ruoyi.business.iot.service;

import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Offline Device Data Cache Service
 * Cache last batch data when gateway is offline
 * Cache time is 3 minutes
 *
 * @author system
 * @date 2025-01-18
 */
@Service
public class OfflineDeviceDataCacheService {
    
    private static final Logger log = LoggerFactory.getLogger(OfflineDeviceDataCacheService.class);
    
    // Cache expire time: 3 minutes
    private static final long CACHE_EXPIRE_TIME = 3 * 60 * 1000;
    
    // 缓存数据结构
    private static class CacheEntry {
        private final List<PropertyHistory> data;
        private final long timestamp;
        
        public CacheEntry(List<PropertyHistory> data) {
            this.data = data;
            this.timestamp = System.currentTimeMillis();
        }
        
        public List<PropertyHistory> getData() {
            return data;
        }
        
        public boolean isExpired() {
            return System.currentTimeMillis() - timestamp > CACHE_EXPIRE_TIME;
        }
        
        public long getAge() {
            return System.currentTimeMillis() - timestamp;
        }
    }
    
    // Device offline data cache - deviceId -> CacheEntry
    private final ConcurrentMap<Long, CacheEntry> offlineDataCache = new ConcurrentHashMap<>();

    /**
     * Get cached offline device data
     *
     * @param deviceId Device ID
     * @return Cached data, null if not exists or expired
     */
    public List<PropertyHistory> getCachedOfflineData(Long deviceId) {
        if (deviceId == null) {
            return null;
        }
        
        CacheEntry entry = offlineDataCache.get(deviceId);
        if (entry == null) {
            log.debug("Device {} offline data cache not exists", deviceId);
            return null;
        }

        if (entry.isExpired()) {
            // Cache expired, remove and return null
            offlineDataCache.remove(deviceId);
            log.debug("Device {} offline data cache expired, removed", deviceId);
            return null;
        }

        log.debug("Device {} offline data cache hit, age: {}ms", deviceId, entry.getAge());
        return entry.getData();
    }
    
    /**
     * Cache offline device data
     *
     * @param deviceId Device ID
     * @param data Data to cache
     */
    public void cacheOfflineData(Long deviceId, List<PropertyHistory> data) {
        if (deviceId == null || data == null) {
            log.warn("Invalid cache parameters: deviceId={}, data={}", deviceId, data);
            return;
        }

        CacheEntry entry = new CacheEntry(Collections.unmodifiableList(data));
        offlineDataCache.put(deviceId, entry);

        log.debug("Device {} offline data cached, data count: {}", deviceId, data.size());
    }
    
    /**
     * Remove cached data for specified device
     *
     * @param deviceId Device ID
     * @return Whether successfully removed
     */
    public boolean removeCachedData(Long deviceId) {
        if (deviceId == null) {
            return false;
        }

        CacheEntry removed = offlineDataCache.remove(deviceId);
        boolean success = removed != null;

        if (success) {
            log.debug("Device {} offline data cache removed", deviceId);
        }

        return success;
    }
    
    /**
     * Clean all expired cache entries
     *
     * @return Number of cleaned entries
     */
    public int cleanExpiredCache() {
        int removedCount = 0;

        for (Long deviceId : offlineDataCache.keySet()) {
            CacheEntry entry = offlineDataCache.get(deviceId);
            if (entry != null && entry.isExpired()) {
                if (offlineDataCache.remove(deviceId, entry)) {
                    removedCount++;
                    log.debug("Clean expired offline data cache: device {}", deviceId);
                }
            }
        }

        if (removedCount > 0) {
            log.info("Clean expired offline data cache completed, cleaned {} entries", removedCount);
        }

        return removedCount;
    }
    
    /**
     * Clear all cache
     */
    public void clearAllCache() {
        int size = offlineDataCache.size();
        offlineDataCache.clear();

        if (size > 0) {
            log.info("Clear all offline data cache, cleaned {} entries", size);
        }
    }

    /**
     * Get current cache size
     *
     * @return Number of cache entries
     */
    public int getCacheSize() {
        return offlineDataCache.size();
    }

    /**
     * Get cache statistics
     *
     * @return Cache statistics string
     */
    public String getCacheStats() {
        int totalSize = offlineDataCache.size();
        int expiredCount = 0;

        for (CacheEntry entry : offlineDataCache.values()) {
            if (entry.isExpired()) {
                expiredCount++;
            }
        }

        return String.format("Offline data cache stats - Total: %d, Expired: %d, Valid: %d",
                           totalSize, expiredCount, totalSize - expiredCount);
    }

    /**
     * Scheduled clean expired cache
     * Execute every 5 minutes
     */
    @Scheduled(fixedRate = 300000) // 300 seconds = 5 minutes
    public void scheduledCleanExpiredCache() {
        int removedCount = cleanExpiredCache();
        if (removedCount > 0) {
            log.debug("Scheduled clean offline data cache task completed, cleaned {} expired entries", removedCount);
        }
    }
}
