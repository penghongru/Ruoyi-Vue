package com.ruoyi.business.iot.service;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.iot.collector.DeviceDataCollector;
import com.ruoyi.common.utils.spring.SpringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

/**
 * 网关采集任务合并类
 * 将同一网关下的多个设备采集请求合并为一次批量采集
 * 
 * @author system
 * @date 2025-01-18
 */
public class GatewayCollectionTask {
    private static final Logger log = LoggerFactory.getLogger(GatewayCollectionTask.class);
    
    private final BsGateway gateway;
    private final Map<Long, DeviceCollectionRequest> deviceRequests = new ConcurrentHashMap<>();
    private final ReentrantLock taskLock = new ReentrantLock();
    private final AtomicBoolean isExecuting = new AtomicBoolean(false);
    private final AtomicBoolean isCompleted = new AtomicBoolean(false);
    
    // 任务合并等待时间
    private static final long MERGE_DELAY_MS = 100;
    
    // 任务超时时间
    private static final long TASK_TIMEOUT_MS = 5000;
    
    private volatile long lastRequestTime = System.currentTimeMillis();
    private ScheduledFuture<?> executionTask;
    
    public GatewayCollectionTask(BsGateway gateway) {
        this.gateway = gateway;
    }
    
    /**
     * 添加设备采集请求
     * 
     * @param device 设备
     * @return 采集结果Future
     */
    public CompletableFuture<List<PropertyHistory>> addDevice(BsDevice device) {
        if (isCompleted.get()) {
            // 任务已完成，创建新的单独采集
            return executeSingleDeviceCollection(device);
        }
        
        taskLock.lock();
        try {
            if (isCompleted.get()) {
                // 双重检查
                return executeSingleDeviceCollection(device);
            }
            
            // 创建设备请求
            DeviceCollectionRequest request = new DeviceCollectionRequest(device);
            deviceRequests.put(device.getId(), request);
            lastRequestTime = System.currentTimeMillis();
            
            log.debug("设备{}已添加到网关{}的采集任务中，当前设备数: {}", 
                     device.getName(), gateway.getName(), deviceRequests.size());
            
            // 如果还没有开始执行，启动延迟执行任务
            if (!isExecuting.get() && (executionTask == null || executionTask.isDone())) {
                scheduleExecution();
            }
            
            return request.getFuture();
            
        } finally {
            taskLock.unlock();
        }
    }
    
    /**
     * 调度执行任务
     */
    private void scheduleExecution() {
        ScheduledExecutorService scheduler = getScheduledExecutor();
        executionTask = scheduler.schedule(this::executeCollection, MERGE_DELAY_MS, TimeUnit.MILLISECONDS);
        log.debug("网关{}采集任务已调度，将在{}ms后执行", gateway.getName(), MERGE_DELAY_MS);
    }
    
    /**
     * 执行批量采集
     */
    private void executeCollection() {
        if (!isExecuting.compareAndSet(false, true)) {
            log.warn("网关{}采集任务已在执行中", gateway.getName());
            return;
        }
        
        taskLock.lock();
        Map<Long, DeviceCollectionRequest> currentRequests;
        try {
            if (deviceRequests.isEmpty()) {
                log.debug("网关{}没有待采集的设备", gateway.getName());
                isExecuting.set(false);
                return;
            }
            
            // 复制当前请求列表
            currentRequests = new HashMap<>(deviceRequests);
            log.info("开始执行网关{}的批量采集，设备数: {}", gateway.getName(), currentRequests.size());
            
        } finally {
            taskLock.unlock();
        }
        
        try {
            // 执行批量采集
            executeBatchCollection(currentRequests);
            
        } catch (Exception e) {
            log.error("网关{}批量采集执行失败", gateway.getName(), e);
            
            // 通知所有请求失败
            for (DeviceCollectionRequest request : currentRequests.values()) {
                request.getFuture().complete(Collections.emptyList());
            }
            
        } finally {
            // 标记任务完成
            isExecuting.set(false);
            isCompleted.set(true);
            
            log.debug("网关{}采集任务执行完成", gateway.getName());
        }
    }
    
    /**
     * 执行批量采集逻辑
     */
    private void executeBatchCollection(Map<Long, DeviceCollectionRequest> requests) {
        DeviceDataCollector collector = SpringUtils.getBean(DeviceDataCollector.class);
        RealTimeDataCollectionService realTimeService = SpringUtils.getBean(RealTimeDataCollectionService.class);
        
        // 并行采集所有设备
        List<CompletableFuture<Void>> collectionFutures = requests.values().stream()
            .map(request -> CompletableFuture.runAsync(() -> {
                try {
                    BsDevice device = request.getDevice();
                    log.debug("开始采集设备: {}", device.getName());
                    
                    // 采集单个设备数据
                    List<BsDeviceData> rawData = collector.collectDataFromDevice(gateway, device);
                    
                    // 转换为PropertyHistory格式
                    List<PropertyHistory> propertyHistories;
                    if (rawData != null && !rawData.isEmpty()) {
                        // 使用现有的转换逻辑
                        propertyHistories = realTimeService.buildPropertyHistoryFromRawData(device, rawData);
                    } else {
                        // 没有数据时返回空结构
                        propertyHistories = realTimeService.buildEmptyPropertyHistory(device);
                    }
                    
                    // 完成请求
                    request.getFuture().complete(propertyHistories);
                    log.debug("设备{}采集完成，数据条数: {}", device.getName(), propertyHistories.size());
                    
                } catch (Exception e) {
                    log.error("设备{}采集失败", request.getDevice().getName(), e);
                    request.getFuture().complete(Collections.emptyList());
                }
            }, getExecutor()))
            .collect(Collectors.toList());
        
        // 等待所有采集完成
        try {
            CompletableFuture.allOf(collectionFutures.toArray(new CompletableFuture[0]))
                .get(TASK_TIMEOUT_MS, TimeUnit.MILLISECONDS);
            
            log.info("网关{}批量采集全部完成", gateway.getName());
            
        } catch (TimeoutException e) {
            log.warn("网关{}批量采集超时", gateway.getName());
            
            // 取消未完成的任务
            for (CompletableFuture<Void> future : collectionFutures) {
                if (!future.isDone()) {
                    future.cancel(true);
                }
            }
            
            // 完成所有未完成的请求
            for (DeviceCollectionRequest request : requests.values()) {
                if (!request.getFuture().isDone()) {
                    request.getFuture().complete(Collections.emptyList());
                }
            }
            
        } catch (Exception e) {
            log.error("网关{}批量采集等待异常", gateway.getName(), e);
            
            // 完成所有未完成的请求
            for (DeviceCollectionRequest request : requests.values()) {
                if (!request.getFuture().isDone()) {
                    request.getFuture().complete(Collections.emptyList());
                }
            }
        }
    }
    
    /**
     * 执行单个设备采集（当任务已完成时的降级方案）
     */
    private CompletableFuture<List<PropertyHistory>> executeSingleDeviceCollection(BsDevice device) {
        log.debug("网关{}任务已完成，对设备{}执行单独采集", gateway.getName(), device.getName());
        
        return CompletableFuture.supplyAsync(() -> {
            try {
                RealTimeDataCollectionService realTimeService = SpringUtils.getBean(RealTimeDataCollectionService.class);
                return realTimeService.collectRealTimeData(device.getId());
            } catch (Exception e) {
                log.error("设备{}单独采集失败", device.getName(), e);
                return Collections.<PropertyHistory>emptyList();
            }
        }, getExecutor());
    }
    
    /**
     * 检查任务是否已完成
     */
    public boolean isCompleted() {
        return isCompleted.get() && !isExecuting.get();
    }
    
    /**
     * 获取执行器
     */
    private Executor getExecutor() {
        // 使用Spring管理的线程池或创建临时线程池
        try {
            return SpringUtils.getBean("taskExecutor");
        } catch (Exception e) {
            return ForkJoinPool.commonPool();
        }
    }

    /**
     * 获取调度执行器
     */
    private ScheduledExecutorService getScheduledExecutor() {
        // 使用Spring管理的调度线程池或创建临时线程池
        try {
            return SpringUtils.getBean("taskScheduler");
        } catch (Exception e) {
            return Executors.newSingleThreadScheduledExecutor(r -> {
                Thread t = new Thread(r, "gateway-task-scheduler");
                t.setDaemon(true);
                return t;
            });
        }
    }
    
    /**
     * 设备采集请求
     */
    private static class DeviceCollectionRequest {
        private final BsDevice device;
        private final CompletableFuture<List<PropertyHistory>> future;
        private final long createTime;
        
        public DeviceCollectionRequest(BsDevice device) {
            this.device = device;
            this.future = new CompletableFuture<>();
            this.createTime = System.currentTimeMillis();
        }
        
        public BsDevice getDevice() {
            return device;
        }
        
        public CompletableFuture<List<PropertyHistory>> getFuture() {
            return future;
        }
        
        public long getCreateTime() {
            return createTime;
        }
    }
}
