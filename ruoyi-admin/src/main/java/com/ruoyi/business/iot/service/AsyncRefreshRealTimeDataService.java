package com.ruoyi.business.iot.service;

import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.iot.domain.DeviceRealtimeCache;
import com.ruoyi.common.exception.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.List;
import java.util.concurrent.*;

/**
 * 设备实时数据服务（异步刷新策略）
 * 核心逻辑：
 * 1. 有缓存时：立即返回缓存 + 异步刷新（不等待）
 * 2. 无缓存时：启动异步刷新任务 + 等待结果
 * 
 * @author system
 * @date 2025-11-05
 */
@Service
public class AsyncRefreshRealTimeDataService {
    
    private static final Logger log = LoggerFactory.getLogger(AsyncRefreshRealTimeDataService.class);
    
    /**
     * 设备实时数据缓存
     * Key: 设备ID
     * Value: 设备实时数据缓存
     */
    private final ConcurrentHashMap<Long, DeviceRealtimeCache> deviceDataCache = new ConcurrentHashMap<>();
    
    /**
     * 正在执行的刷新任务
     * Key: 设备ID
     * Value: 异步刷新任务
     */
    private final ConcurrentHashMap<Long, CompletableFuture<DeviceRealtimeCache>> runningTasks = new ConcurrentHashMap<>();
    
    /**
     * 异步任务执行线程池
     */
    private ExecutorService executorService;
    
    @Autowired
    private RealTimeDataCollectionService collectionService;
    
    /**
     * 初始化线程池
     */
    @PostConstruct
    public void init() {
        // 创建专用线程池
        // 核心线程数：CPU核心数
        // 最大线程数：CPU核心数 * 2
        // 队列容量：1000
        int corePoolSize = Runtime.getRuntime().availableProcessors();
        int maxPoolSize = corePoolSize * 2;
        
        executorService = new ThreadPoolExecutor(
            corePoolSize,
            maxPoolSize,
            60L,
            TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(1000),
            new ThreadFactory() {
                private int count = 0;
                @Override
                public Thread newThread(Runnable r) {
                    Thread thread = new Thread(r);
                    thread.setName("device-realtime-refresh-" + count++);
                    thread.setDaemon(true);
                    return thread;
                }
            },
            new ThreadPoolExecutor.CallerRunsPolicy() // 队列满时由调用线程执行
        );
        
        log.info("设备实时数据异步刷新服务初始化完成，线程池配置：核心线程数={}, 最大线程数={}", 
            corePoolSize, maxPoolSize);
    }
    
    /**
     * 销毁线程池
     */
    @PreDestroy
    public void destroy() {
        if (executorService != null && !executorService.isShutdown()) {
            executorService.shutdown();
            try {
                if (!executorService.awaitTermination(10, TimeUnit.SECONDS)) {
                    executorService.shutdownNow();
                }
            } catch (InterruptedException e) {
                executorService.shutdownNow();
                Thread.currentThread().interrupt();
            }
            log.info("设备实时数据异步刷新服务已关闭");
        }
    }
    
    /**
     * 获取设备实时数据（核心方法）
     * 
     * @param deviceId 设备ID
     * @return 设备实时数据
     */
    public List<PropertyHistory> getRealTimeData(Long deviceId) {
        if (deviceId == null) {
            throw new ServiceException("设备ID不能为空");
        }
        
        // 1. 检查缓存
        DeviceRealtimeCache cache = deviceDataCache.get(deviceId);
        
        if (cache != null) {
            // 有缓存：立即返回缓存数据
            log.debug("设备{}实时数据缓存命中，年龄：{}秒", deviceId, cache.getAgeInSeconds());
            
            // 异步刷新缓存（不等待）
            triggerAsyncRefreshIfNeeded(deviceId);
            
            return cache.getData();
        } else {
            // 无缓存：启动异步刷新任务并等待结果
            log.info("设备{}实时数据缓存未命中，启动异步刷新任务", deviceId);
            
            CompletableFuture<DeviceRealtimeCache> future = getOrCreateRefreshTask(deviceId);
            
            try {
                // 等待任务完成，最多等待8秒
                DeviceRealtimeCache result = future.get(8, TimeUnit.SECONDS);
                
                if (result != null && result.getData() != null) {
                    log.info("设备{}实时数据刷新成功", deviceId);
                    return result.getData();
                } else {
                    log.warn("设备{}实时数据刷新失败，返回空数据", deviceId);
                    throw new ServiceException("设备数据采集失败");
                }
                
            } catch (TimeoutException e) {
                log.error("设备{}实时数据刷新超时", deviceId);
                throw new ServiceException("获取设备数据超时，请稍后重试");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.error("设备{}实时数据刷新被中断", deviceId);
                throw new ServiceException("获取设备数据被中断");
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                log.error("设备{}实时数据刷新异常", deviceId, cause);
                
                if (cause instanceof ServiceException) {
                    throw (ServiceException) cause;
                } else {
                    throw new ServiceException("设备数据采集失败: " + cause.getMessage());
                }
            }
        }
    }
    
    /**
     * 触发异步刷新（如果需要）
     * 
     * @param deviceId 设备ID
     */
    private void triggerAsyncRefreshIfNeeded(Long deviceId) {
        // 检查是否已有正在执行的刷新任务
        if (runningTasks.containsKey(deviceId)) {
            log.debug("设备{}已有正在执行的刷新任务，跳过", deviceId);
            return;
        }
        
        // 启动异步刷新任务（不等待）
        log.debug("设备{}启动后台异步刷新任务", deviceId);
        getOrCreateRefreshTask(deviceId);
    }
    
    /**
     * 获取或创建刷新任务
     * 
     * @param deviceId 设备ID
     * @return 刷新任务Future
     */
    private CompletableFuture<DeviceRealtimeCache> getOrCreateRefreshTask(Long deviceId) {
        // 使用 computeIfAbsent 保证原子性
        return runningTasks.computeIfAbsent(deviceId, id -> {
            log.info("设备{}创建新的刷新任务", id);
            
            return CompletableFuture.supplyAsync(() -> {
                try {
                    // 执行设备数据采集
                    log.info("设备{}开始采集实时数据", id);
                    List<PropertyHistory> data = collectionService.collectRealTimeData(id);

                    if (data != null && !data.isEmpty()) {
                        // 采集成功，更新缓存
                        DeviceRealtimeCache newCache = new DeviceRealtimeCache(id, data);
                        deviceDataCache.put(id, newCache);

                        log.info("设备{}实时数据采集成功，已更新缓存，数据条数：{}", id, data.size());
                        return newCache;
                    } else {
                        // 采集失败或数据为空，不刷新缓存，避免污染现有缓存
                        log.warn("设备{}实时数据采集失败或数据为空，保留原有缓存不更新", id);

                        // 检查是否有旧缓存
                        DeviceRealtimeCache oldCache = deviceDataCache.get(id);
                        if (oldCache != null) {
                            log.info("设备{}返回旧缓存数据，年龄：{}秒", id, oldCache.getAgeInSeconds());
                            return oldCache;
                        } else {
                            log.warn("设备{}无旧缓存可用，返回null", id);
                            return null;
                        }
                    }

                } catch (Exception e) {
                    log.error("设备{}实时数据采集异常", id, e);

                    // 采集异常时，尝试返回旧缓存
                    DeviceRealtimeCache oldCache = deviceDataCache.get(id);
                    if (oldCache != null) {
                        log.info("设备{}采集异常，返回旧缓存数据，年龄：{}秒", id, oldCache.getAgeInSeconds());
                        return oldCache;
                    } else {
                        // 无旧缓存时，抛出异常
                        throw new CompletionException(e);
                    }
                } finally {
                    // 任务完成后，从运行任务列表中移除
                    runningTasks.remove(id);
                    log.debug("设备{}刷新任务已完成，从任务列表移除", id);
                }
            }, executorService);
        });
    }
    
    /**
     * 手动清除设备缓存
     * 
     * @param deviceId 设备ID
     */
    public void evictCache(Long deviceId) {
        DeviceRealtimeCache removed = deviceDataCache.remove(deviceId);
        if (removed != null) {
            log.info("已清除设备{}的缓存", deviceId);
        } else {
            log.debug("设备{}无缓存，无需清除", deviceId);
        }
    }
    
    /**
     * 清除所有缓存
     */
    public void evictAllCache() {
        int size = deviceDataCache.size();
        deviceDataCache.clear();
        log.info("已清除所有设备缓存，共{}条", size);
    }
    
    /**
     * 获取缓存统计信息
     * 
     * @return 统计信息
     */
    public CacheStatistics getCacheStatistics() {
        CacheStatistics stats = new CacheStatistics();
        stats.setCachedDeviceCount(deviceDataCache.size());
        stats.setRunningTaskCount(runningTasks.size());
        
        // 统计线程池信息
        if (executorService instanceof ThreadPoolExecutor) {
            ThreadPoolExecutor tpe = (ThreadPoolExecutor) executorService;
            stats.setThreadPoolActiveCount(tpe.getActiveCount());
            stats.setThreadPoolQueueSize(tpe.getQueue().size());
            stats.setThreadPoolCompletedTaskCount(tpe.getCompletedTaskCount());
        }
        
        return stats;
    }
    
    /**
     * 获取设备缓存信息
     * 
     * @param deviceId 设备ID
     * @return 缓存信息
     */
    public DeviceRealtimeCache getCacheInfo(Long deviceId) {
        return deviceDataCache.get(deviceId);
    }
    
    /**
     * 缓存统计信息
     */
    public static class CacheStatistics {
        private int cachedDeviceCount;
        private int runningTaskCount;
        private int threadPoolActiveCount;
        private int threadPoolQueueSize;
        private long threadPoolCompletedTaskCount;
        
        // Getters and Setters
        public int getCachedDeviceCount() {
            return cachedDeviceCount;
        }
        
        public void setCachedDeviceCount(int cachedDeviceCount) {
            this.cachedDeviceCount = cachedDeviceCount;
        }
        
        public int getRunningTaskCount() {
            return runningTaskCount;
        }
        
        public void setRunningTaskCount(int runningTaskCount) {
            this.runningTaskCount = runningTaskCount;
        }
        
        public int getThreadPoolActiveCount() {
            return threadPoolActiveCount;
        }
        
        public void setThreadPoolActiveCount(int threadPoolActiveCount) {
            this.threadPoolActiveCount = threadPoolActiveCount;
        }
        
        public int getThreadPoolQueueSize() {
            return threadPoolQueueSize;
        }
        
        public void setThreadPoolQueueSize(int threadPoolQueueSize) {
            this.threadPoolQueueSize = threadPoolQueueSize;
        }
        
        public long getThreadPoolCompletedTaskCount() {
            return threadPoolCompletedTaskCount;
        }
        
        public void setThreadPoolCompletedTaskCount(long threadPoolCompletedTaskCount) {
            this.threadPoolCompletedTaskCount = threadPoolCompletedTaskCount;
        }
    }
}

