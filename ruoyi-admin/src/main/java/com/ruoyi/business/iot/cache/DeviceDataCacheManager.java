package com.ruoyi.business.iot.cache;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.service.RealTimeDataCacheService;
import com.ruoyi.business.iot.service.RealTimeDataCollectionService;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.*;

/**
 * 设备数据缓存管理器
 * 统一管理设备实时数据的缓存，供定时采集和实时接口共用
 *
 * <p>核心功能：</p>
 * <ul>
 *   <li>getDeviceData() - 获取设备实时数据（主接口）</li>
 *   <li>refreshCache() - 刷新设备缓存（定时采集调用）</li>
 *   <li>任务共享机制 - 避免同一设备短时间内重复采集</li>
 * </ul>
 *
 * <p>缓存策略：</p>
 * <ul>
 *   <li>存储方式：Redis + JSON字符串</li>
 *   <li>缓存过期：10天（考虑长假场景）</li>
 *   <li>新鲜度阈值：5秒内认为足够新，直接返回</li>
 * </ul>
 *
 * @author system
 * @date 2025-01-20
 */
@Component
public class DeviceDataCacheManager {

    private static final Logger log = LoggerFactory.getLogger(DeviceDataCacheManager.class);

    // ==================== 配置常量 ====================

    /** Redis缓存Key前缀 */
    private static final String CACHE_KEY_PREFIX = "device:data:cache:";

    /** 缓存过期时间（秒）- 10天 */
    private static final int CACHE_EXPIRE_SECONDS = 10 * 24 * 3600;

    /** 缓存新鲜度阈值（秒）- 在此时间内认为缓存足够新 */
    private static final int CACHE_FRESH_THRESHOLD_SECONDS = 5;

    /** 任务完成后保留时间（毫秒）- 供后续请求复用 */
    private static final long TASK_RETAIN_MS = 5000;

    /** 采集超时时间（秒） */
    private static final int COLLECTION_TIMEOUT_SECONDS = 8;

    /** 过期任务清理间隔（毫秒） */
    private static final long CLEANUP_INTERVAL_MS = 10000;

    // ==================== 依赖注入 ====================

    @Resource
    private RedisCache redisCache;

    @Resource
    private RealTimeDataCollectionService collectionService;

    @Resource
    private RealTimeDataCacheService deviceCacheService;

    // ==================== 内部状态 ====================

    /** 正在进行的采集任务 Map<deviceId, TaskWrapper> */
    private final ConcurrentHashMap<Long, CollectionTaskWrapper> runningTasks = new ConcurrentHashMap<>();

    /** 异步任务执行线程池 */
    private ExecutorService executorService;

    // ==================== 生命周期方法 ====================

    @PostConstruct
    public void init() {
        int corePoolSize = Runtime.getRuntime().availableProcessors();
        int maxPoolSize = corePoolSize * 2;

        executorService = new ThreadPoolExecutor(
            corePoolSize,
            maxPoolSize,
            60L,
            TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(1000),
            r -> {
                Thread thread = new Thread(r);
                thread.setName("device-cache-collector-" + thread.getId());
                thread.setDaemon(true);
                return thread;
            },
            new ThreadPoolExecutor.CallerRunsPolicy()
        );

        log.info("DeviceDataCacheManager 初始化完成，线程池配置：核心线程数={}, 最大线程数={}",
            corePoolSize, maxPoolSize);
    }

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
            log.info("DeviceDataCacheManager 已关闭");
        }
    }

    // ==================== 对外接口 ====================

    /**
     * 获取设备实时数据（主接口）
     * - 缓存存在且足够新：直接返回
     * - 缓存存在但不够新：先返回缓存，同时异步刷新
     * - 缓存不存在：同步等待采集完成
     *
     * @param deviceId 设备ID
     * @return 设备实时数据
     */
    public List<PropertyHistory> getDeviceData(Long deviceId) {
        if (deviceId == null) {
            throw new ServiceException("设备ID不能为空");
        }

        String deviceCode = getDeviceCode(deviceId);

        // 1. 检查缓存
        DeviceDataCache cache = getCacheFromRedis(deviceId);

        if (cache != null && cache.getData() != null && !cache.getData().isEmpty()) {
            long ageSeconds = cache.getAgeInSeconds();

            // 1.1 缓存足够新，直接返回
            if (cache.isFresh(CACHE_FRESH_THRESHOLD_SECONDS)) {
                log.debug("设备[{}({})]缓存足够新({}秒)，直接返回", deviceCode, deviceId, ageSeconds);
                return cache.getData();
            }

            // 1.2 缓存存在但不够新，先返回缓存，同时异步刷新
            log.debug("设备[{}({})]缓存已过期({}秒)，返回缓存并异步刷新", deviceCode, deviceId, ageSeconds);
            triggerAsyncRefresh(deviceId, deviceCode);
            return cache.getData();
        }

        // 2. 缓存不存在，同步等待采集完成
        log.info("设备[{}({})]缓存不存在，同步等待采集", deviceCode, deviceId);
        return waitForCollection(deviceId, deviceCode);
    }

    /**
     * 触发异步刷新（不阻塞当前请求）
     */
    private void triggerAsyncRefresh(Long deviceId, String deviceCode) {
        // 检查是否已有进行中的任务
        CollectionTaskWrapper existing = runningTasks.get(deviceId);
        if (existing != null && existing.isUsable()) {
            log.debug("设备[{}({})]已有采集任务进行中，跳过异步刷新", deviceCode, deviceId);
            return;
        }

        // 异步触发采集（不等待结果）
        executorService.submit(() -> {
            try {
                log.debug("设备[{}({})]开始异步刷新", deviceCode, deviceId);
                List<PropertyHistory> data = collectionService.collectRealTimeData(deviceId);

                if (data != null && !data.isEmpty()) {
                    DeviceDataCache newCache = new DeviceDataCache(deviceId, data);
                    saveCacheToRedis(newCache);
                    log.debug("设备[{}({})]异步刷新成功，数据条数: {}", deviceCode, deviceId, data.size());
                }
            } catch (Exception e) {
                log.warn("设备[{}({})]异步刷新失败: {}", deviceCode, deviceId, e.getMessage());
            }
        });
    }

    /**
     * 同步等待采集完成
     */
    private List<PropertyHistory> waitForCollection(Long deviceId, String deviceCode) {
        CompletableFuture<List<PropertyHistory>> future = getOrCreateCollectionTask(deviceId);

        try {
            List<PropertyHistory> result = future.get(COLLECTION_TIMEOUT_SECONDS, TimeUnit.SECONDS);
            if (result != null && !result.isEmpty()) {
                return result;
            } else {
                throw new ServiceException("设备数据采集失败");
            }
        } catch (TimeoutException e) {
            log.error("设备[{}({})]数据采集超时", deviceCode, deviceId);
            throw new ServiceException("获取设备数据超时，请稍后重试");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ServiceException("获取设备数据被中断");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof ServiceException) {
                throw (ServiceException) cause;
            }
            throw new ServiceException("设备数据采集失败: " + cause.getMessage());
        }
    }

    /**
     * 刷新设备缓存（定时采集调用）
     * - 更新Redis缓存
     * - 如果有等待中的任务，完成该任务
     *
     * @param deviceId 设备ID
     * @param rawData  采集到的原始数据
     */
    public void refreshCache(Long deviceId, List<BsDeviceData> rawData) {
        if (deviceId == null || rawData == null || rawData.isEmpty()) {
            return;
        }

        try {
            // 1. 获取设备信息，转换数据格式
            BsDevice device = deviceCacheService.getDevice(deviceId);
            if (device == null) {
                log.warn("刷新缓存失败，设备不存在: {}", deviceId);
                return;
            }

            List<PropertyHistory> propertyData = collectionService.buildPropertyHistoryFromRawData(device, rawData);
            if (propertyData == null || propertyData.isEmpty()) {
                log.warn("刷新缓存失败，数据转换结果为空: deviceId={}", deviceId);
                return;
            }

            // 2. 保存到Redis缓存
            DeviceDataCache cache = new DeviceDataCache(deviceId, propertyData);
            saveCacheToRedis(cache);

            // 3. 如果有等待中的任务，完成该任务
            CollectionTaskWrapper wrapper = runningTasks.get(deviceId);
            if (wrapper != null && !wrapper.isCompleted()) {
                wrapper.complete(propertyData);
                log.debug("设备[{}]有等待中的任务，已完成并返回结果", deviceId);
            }

            log.debug("设备[{}]缓存已刷新，数据条数: {}", deviceId, propertyData.size());

        } catch (Exception e) {
            log.error("刷新设备[{}]缓存失败: {}", deviceId, e.getMessage(), e);
        }
    }

    /**
     * 获取缓存信息（监控/调试用）
     *
     * @param deviceId 设备ID
     * @return 缓存信息
     */
    public DeviceDataCache getCacheInfo(Long deviceId) {
        return getCacheFromRedis(deviceId);
    }

    /**
     * 手动清除缓存
     *
     * @param deviceId 设备ID
     */
    public void invalidateCache(Long deviceId) {
        boolean removed = redisCache.deleteObject(getCacheKey(deviceId));
        if (removed) {
            log.info("已清除设备{}的缓存", deviceId);
        }
    }

    // ==================== 任务管理 ====================

    /**
     * 获取或创建采集任务
     * 使用循环+CAS确保线程安全，避免竞争条件
     */
    private CompletableFuture<List<PropertyHistory>> getOrCreateCollectionTask(Long deviceId) {
        while (true) {
            CollectionTaskWrapper existing = runningTasks.get(deviceId);

            // 1. 有可用任务，直接复用
            if (existing != null && existing.isUsable()) {
                log.debug("设备[{}]复用已有采集任务", deviceId);
                return existing.getFuture();
            }

            // 2. 创建新任务
            CollectionTaskWrapper newWrapper = createCollectionTask(deviceId);

            // 3. 原子性放入
            CollectionTaskWrapper actual = runningTasks.putIfAbsent(deviceId, newWrapper);

            if (actual == null) {
                // 成功放入，返回新任务
                log.debug("设备[{}]创建新采集任务", deviceId);
                return newWrapper.getFuture();
            } else if (actual.isUsable()) {
                // 其他线程抢先放入了可用任务，复用它
                log.debug("设备[{}]复用其他线程创建的任务", deviceId);
                return actual.getFuture();
            }

            // 已存在的任务已过期，尝试替换
            if (runningTasks.replace(deviceId, actual, newWrapper)) {
                log.debug("设备[{}]替换过期任务，创建新采集任务", deviceId);
                return newWrapper.getFuture();
            }
            // 替换失败，重试循环
        }
    }

    /**
     * 创建采集任务
     */
    private CollectionTaskWrapper createCollectionTask(Long deviceId) {
        CompletableFuture<List<PropertyHistory>> future = new CompletableFuture<>();
        CollectionTaskWrapper wrapper = new CollectionTaskWrapper(future);

        // 异步执行采集
        executorService.submit(() -> {
            String deviceCode = getDeviceCode(deviceId);
            try {
                log.info("设备[{}({})]开始采集实时数据", deviceCode, deviceId);
                List<PropertyHistory> data = collectionService.collectRealTimeData(deviceId);

                if (data != null && !data.isEmpty()) {
                    // 采集成功，更新缓存
                    DeviceDataCache cache = new DeviceDataCache(deviceId, data);
                    saveCacheToRedis(cache);
                    log.info("设备[{}({})]采集成功，数据条数: {}", deviceCode, deviceId, data.size());

                    // 完成Future
                    wrapper.complete(data);
                } else {
                    // 采集失败，尝试返回旧缓存
                    DeviceDataCache oldCache = getCacheFromRedis(deviceId);
                    if (oldCache != null) {
                        log.warn("设备[{}({})]采集数据为空，返回旧缓存", deviceCode, deviceId);
                        wrapper.complete(oldCache.getData());
                    } else {
                        wrapper.completeExceptionally(new ServiceException("设备数据采集失败"));
                    }
                }

            } catch (Exception e) {
                log.warn("设备[{}({})]采集异常: {}", deviceCode, deviceId, e.getMessage());

                // 尝试返回旧缓存
                DeviceDataCache oldCache = getCacheFromRedis(deviceId);
                if (oldCache != null) {
                    log.info("设备[{}({})]采集异常，返回旧缓存", deviceCode, deviceId);
                    wrapper.complete(oldCache.getData());
                } else {
                    wrapper.completeExceptionally(e);
                }
            }
        });

        return wrapper;
    }

    /**
     * 定时清理过期任务
     */
    @Scheduled(fixedRate = CLEANUP_INTERVAL_MS)
    public void cleanupExpiredTasks() {
        if (runningTasks.isEmpty()) {
            return;
        }

        int removedCount = 0;
        Iterator<Map.Entry<Long, CollectionTaskWrapper>> iterator = runningTasks.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Long, CollectionTaskWrapper> entry = iterator.next();
            if (entry.getValue().isExpired()) {
                iterator.remove();
                removedCount++;
            }
        }

        if (removedCount > 0) {
            log.debug("清理过期采集任务: {} 个", removedCount);
        }
    }

    // ==================== Redis操作 ====================

    private String getCacheKey(Long deviceId) {
        return CACHE_KEY_PREFIX + deviceId;
    }

    private DeviceDataCache getCacheFromRedis(Long deviceId) {
        try {
            String cacheJson = redisCache.getCacheObject(getCacheKey(deviceId));
            if (StringUtils.isNotEmpty(cacheJson)) {
                return JSON.parseObject(cacheJson, DeviceDataCache.class);
            }
        } catch (Exception e) {
            log.error("设备{}从Redis读取缓存失败: {}", deviceId, e.getMessage());
        }
        return null;
    }

    private void saveCacheToRedis(DeviceDataCache cache) {
        try {
            String cacheJson = JSON.toJSONString(cache);
            redisCache.setCacheObject(getCacheKey(cache.getDeviceId()), cacheJson,
                CACHE_EXPIRE_SECONDS, TimeUnit.SECONDS);
        } catch (Exception e) {
            log.error("设备{}保存缓存到Redis失败: {}", cache.getDeviceId(), e.getMessage());
        }
    }

    private String getDeviceCode(Long deviceId) {
        try {
            BsDevice device = deviceCacheService.getDevice(deviceId);
            if (device != null && device.getCode() != null) {
                return device.getCode();
            }
        } catch (Exception e) {
            log.debug("获取设备编号失败: deviceId={}", deviceId);
        }
        return "未知";
    }

    // ==================== 统计信息 ====================

    /**
     * 获取缓存统计信息
     */
    public CacheStatistics getStatistics() {
        CacheStatistics stats = new CacheStatistics();

        // 统计Redis缓存数量
        Collection<String> keys = redisCache.keys(CACHE_KEY_PREFIX + "*");
        stats.setCachedDeviceCount(keys != null ? keys.size() : 0);

        // 统计正在运行的任务数量
        stats.setRunningTaskCount(runningTasks.size());

        // 统计线程池信息
        if (executorService instanceof ThreadPoolExecutor) {
            ThreadPoolExecutor tpe = (ThreadPoolExecutor) executorService;
            stats.setThreadPoolActiveCount(tpe.getActiveCount());
            stats.setThreadPoolQueueSize(tpe.getQueue().size());
        }

        return stats;
    }

    // ==================== 内部类 ====================

    /**
     * 采集任务包装器
     * 解决竞争条件：任务完成后保留一段时间，供后续请求复用
     */
    private static class CollectionTaskWrapper {
        private final CompletableFuture<List<PropertyHistory>> future;
        private final long createTime;
        private volatile long completeTime = 0;

        public CollectionTaskWrapper(CompletableFuture<List<PropertyHistory>> future) {
            this.future = future;
            this.createTime = System.currentTimeMillis();
        }

        public CompletableFuture<List<PropertyHistory>> getFuture() {
            return future;
        }

        public void complete(List<PropertyHistory> data) {
            if (!future.isDone()) {
                future.complete(data);
            }
            this.completeTime = System.currentTimeMillis();
        }

        public void completeExceptionally(Throwable ex) {
            if (!future.isDone()) {
                future.completeExceptionally(ex);
            }
            this.completeTime = System.currentTimeMillis();
        }

        public boolean isCompleted() {
            return completeTime > 0 || future.isDone();
        }

        /**
         * 任务是否过期（完成后超过保留时间）
         */
        public boolean isExpired() {
            if (!isCompleted()) {
                return false;
            }
            return System.currentTimeMillis() - completeTime > TASK_RETAIN_MS;
        }

        /**
         * 任务是否可用（未完成或完成后未过期）
         */
        public boolean isUsable() {
            return !isExpired();
        }
    }

    /**
     * 缓存统计信息
     */
    public static class CacheStatistics {
        private int cachedDeviceCount;
        private int runningTaskCount;
        private int threadPoolActiveCount;
        private int threadPoolQueueSize;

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
    }
}
