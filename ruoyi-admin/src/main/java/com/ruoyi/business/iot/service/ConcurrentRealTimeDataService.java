package com.ruoyi.business.iot.service;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.iot.collector.DeviceDataCollector;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

/**
 * 高并发实时数据采集服务
 * 解决高并发场景下的设备数据采集问题
 *
 * <p>锁机制说明：</p>
 * <ul>
 *   <li>网关级别的锁由 {@link com.ruoyi.iot.lock.GatewayLockManager} 统一管理</li>
 *   <li>设备级别的锁（deviceLocks）用于防止同一设备的并发采集请求</li>
 *   <li>网关任务合并（gatewayTasks）用于将同一网关下的多个设备请求合并</li>
 * </ul>
 *
 * <p>注意：此服务中的设备锁是应用层面的防重复请求机制，
 * 与 GatewayLockManager 中的网关锁是不同层次的锁。</p>
 *
 * @author system
 * @date 2025-01-18
 * @deprecated 此类已废弃，请使用 {@link com.ruoyi.business.iot.cache.DeviceDataCacheManager} 替代。
 *             新的缓存管理器提供了统一的缓存管理，支持定时采集和实时接口共用缓存，
 *             并解决了任务共享的竞争条件问题。
 */
@Deprecated
@Service
public class ConcurrentRealTimeDataService {
    private static final Logger log = LoggerFactory.getLogger(ConcurrentRealTimeDataService.class);

    @Resource
    private RealTimeDataCacheService cacheService;

    @Resource
    private DeviceDataCollector deviceDataCollector;

    @Resource
    private RealTimeDataCollectionService realTimeDataCollectionService;

    /**
     * 设备级别的采集锁 - 防止同一设备的并发采集请求
     * 注意：这是应用层面的防重复请求机制，与网关锁是不同层次
     */
    private final ConcurrentMap<Long, ReentrantLock> deviceLocks = new ConcurrentHashMap<>();

    /**
     * 网关级别的采集任务合并 - 将同一网关下的多个设备请求合并为一次批量采集
     */
    private final ConcurrentMap<String, GatewayCollectionTask> gatewayTasks = new ConcurrentHashMap<>();

    // Device collection result cache - return cached results directly for requests of the same device in a short time
    private final ConcurrentMap<Long, DeviceCollectionResult> deviceResultCache = new ConcurrentHashMap<>();

    // Concurrent processing thread pool
    private ThreadPoolExecutor concurrentExecutor;

    // Gateway task merge thread pool
    private ScheduledExecutorService gatewayMergeExecutor;

    // Cache cleanup thread pool
    private ScheduledExecutorService cacheCleanExecutor;

    // Collection result cache time (milliseconds)
    private static final long RESULT_CACHE_TIME = 2000; // 2 seconds

    // Gateway task merge wait time (milliseconds)
    private static final long GATEWAY_MERGE_DELAY = 100; // 100 milliseconds
    
    @PostConstruct
    public void init() {
        // Initialize concurrent processing thread pool
        concurrentExecutor = new ThreadPoolExecutor(
            10, // Core thread count
            50, // Maximum thread count
            60L, TimeUnit.SECONDS, // Idle thread survival time
            new LinkedBlockingQueue<>(1000), // Task queue
            new ThreadFactoryBuilder()
                .setNameFormat("concurrent-realtime-%d")
                .setDaemon(true)
                .build(),
            new ThreadPoolExecutor.CallerRunsPolicy() // Rejection policy
        );
        
        // 初始化网关任务合并线程池
        gatewayMergeExecutor = Executors.newScheduledThreadPool(5,
            new ThreadFactoryBuilder()
                .setNameFormat("gateway-merge-%d")
                .setDaemon(true)
                .build()
        );
        
        // 初始化缓存清理线程池
        cacheCleanExecutor = Executors.newScheduledThreadPool(1,
            new ThreadFactoryBuilder()
                .setNameFormat("cache-clean-%d")
                .setDaemon(true)
                .build()
        );
        
        // 启动定期清理任务
        cacheCleanExecutor.scheduleWithFixedDelay(this::cleanExpiredCache, 5, 5, TimeUnit.SECONDS);
        
        log.info("ConcurrentRealTimeDataService initialized successfully");
    }
    
    @PreDestroy
    public void destroy() {
        if (concurrentExecutor != null) {
            concurrentExecutor.shutdown();
        }
        if (gatewayMergeExecutor != null) {
            gatewayMergeExecutor.shutdown();
        }
        if (cacheCleanExecutor != null) {
            cacheCleanExecutor.shutdown();
        }
        log.info("ConcurrentRealTimeDataService destroyed");
    }
    
    /**
     * High concurrency real-time data collection
     *
     * @param deviceId Device ID
     * @return Device real-time data
     */
    public CompletableFuture<List<PropertyHistory>> collectRealTimeDataConcurrent(Long deviceId) {
        if (deviceId == null) {
            return CompletableFuture.completedFuture(Collections.emptyList());
        }
        
        // 1. Check cache
        DeviceCollectionResult cachedResult = deviceResultCache.get(deviceId);
        if (cachedResult != null && !cachedResult.isExpired()) {
            log.debug("Device {} real-time data cache hit", deviceId);
            return CompletableFuture.completedFuture(cachedResult.getData());
        }

        // 2. Get device lock to prevent concurrent collection of the same device
        ReentrantLock deviceLock = deviceLocks.computeIfAbsent(deviceId, k -> new ReentrantLock());
        
        return CompletableFuture.supplyAsync(() -> {
            // Try to acquire device lock
            boolean lockAcquired = false;
            try {
                lockAcquired = deviceLock.tryLock(3, TimeUnit.SECONDS);
                if (!lockAcquired) {
                    log.warn("Device {} collection lock acquisition timeout", deviceId);
                    return Collections.<PropertyHistory>emptyList();
                }

                // Double-check cache
                DeviceCollectionResult doubleCheckResult = deviceResultCache.get(deviceId);
                if (doubleCheckResult != null && !doubleCheckResult.isExpired()) {
                    log.debug("Device {} real-time data cache second hit", deviceId);
                    return doubleCheckResult.getData();
                }

                // 3. Get device information
                BsDevice device = cacheService.getDevice(deviceId);
                if (device == null) {
                    log.warn("Device {} does not exist", deviceId);
                    return Collections.<PropertyHistory>emptyList();
                }

                BsGateway gateway = cacheService.getGateway(device.getGatewayId());
                if (gateway == null) {
                    log.warn("Gateway associated with device {} does not exist", deviceId);
                    return Collections.<PropertyHistory>emptyList();
                }

                // 4. Check gateway status
                if (!"运行".equals(gateway.getGatewayStatus())) {
                    log.debug("Gateway {} is offline, device {} cannot collect real-time data", gateway.getName(), device.getName());
                    return Collections.<PropertyHistory>emptyList();
                }

                // 5. Use gateway task merge mechanism
                return collectDataWithGatewayMerge(device, gateway);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.error("Device {} collection interrupted", deviceId, e);
                return Collections.<PropertyHistory>emptyList();
            } catch (Exception e) {
                log.error("Device {} real-time data collection failed", deviceId, e);
                return Collections.<PropertyHistory>emptyList();
            } finally {
                if (lockAcquired) {
                    deviceLock.unlock();
                }
            }
        }, concurrentExecutor);
    }
    
    /**
     * Collect data using gateway task merge mechanism
     */
    private List<PropertyHistory> collectDataWithGatewayMerge(BsDevice device, BsGateway gateway) {
        String gatewayId = gateway.getId();

        // Get or create gateway collection task
        GatewayCollectionTask gatewayTask = gatewayTasks.computeIfAbsent(gatewayId,
            k -> new GatewayCollectionTask(gateway));

        // Add device to task
        CompletableFuture<List<PropertyHistory>> deviceFuture = gatewayTask.addDevice(device);

        try {
            // Wait for collection result
            List<PropertyHistory> result = deviceFuture.get(5, TimeUnit.SECONDS);

            // Cache result
            if (result != null && !result.isEmpty()) {
                deviceResultCache.put(device.getId(), new DeviceCollectionResult(result));
                log.debug("Device {} real-time data collection completed, cached", device.getId());
            }

            return result != null ? result : Collections.emptyList();

        } catch (TimeoutException e) {
            log.warn("Device {} collection timeout", device.getId());
            return Collections.emptyList();
        } catch (Exception e) {
            log.error("Device {} collection exception", device.getId(), e);
            return Collections.emptyList();
        }
    }
    
    /**
     * Clean expired cache
     */
    private void cleanExpiredCache() {
        try {
            // Clean device result cache
            int removedResults = 0;
            Iterator<Map.Entry<Long, DeviceCollectionResult>> resultIter = deviceResultCache.entrySet().iterator();
            while (resultIter.hasNext()) {
                Map.Entry<Long, DeviceCollectionResult> entry = resultIter.next();
                if (entry.getValue().isExpired()) {
                    resultIter.remove();
                    removedResults++;
                }
            }

            // Clean completed gateway tasks
            int removedTasks = 0;
            Iterator<Map.Entry<String, GatewayCollectionTask>> taskIter = gatewayTasks.entrySet().iterator();
            while (taskIter.hasNext()) {
                Map.Entry<String, GatewayCollectionTask> entry = taskIter.next();
                if (entry.getValue().isCompleted()) {
                    taskIter.remove();
                    removedTasks++;
                }
            }

            // Clean unused device locks
            int removedLocks = 0;
            Iterator<Map.Entry<Long, ReentrantLock>> lockIter = deviceLocks.entrySet().iterator();
            while (lockIter.hasNext()) {
                Map.Entry<Long, ReentrantLock> entry = lockIter.next();
                ReentrantLock lock = entry.getValue();
                if (!lock.isLocked() && !lock.hasQueuedThreads()) {
                    lockIter.remove();
                    removedLocks++;
                }
            }

            if (removedResults > 0 || removedTasks > 0 || removedLocks > 0) {
                log.debug("Clean expired cache completed - Result cache: {}, Gateway tasks: {}, Device locks: {}",
                         removedResults, removedTasks, removedLocks);
            }

        } catch (Exception e) {
            log.error("Clean expired cache failed", e);
        }
    }
    
    /**
     * Device collection result cache
     */
    private static class DeviceCollectionResult {
        private final List<PropertyHistory> data;
        private final long timestamp;
        
        public DeviceCollectionResult(List<PropertyHistory> data) {
            this.data = Collections.unmodifiableList(data);
            this.timestamp = System.currentTimeMillis();
        }
        
        public List<PropertyHistory> getData() {
            return data;
        }
        
        public boolean isExpired() {
            return System.currentTimeMillis() - timestamp > RESULT_CACHE_TIME;
        }
    }
}
