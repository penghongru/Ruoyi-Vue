package com.ruoyi.iot.collector;

import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.iot.service.IDeviceDataCollectorService;
import com.ruoyi.iot.backup.DataBackupService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 设备数据缓冲区
 * 负责缓存和批量保存设备数据，减少数据库压力
 * 增强版本：支持多级缓冲、背压机制、性能监控
 */
@Component
public class DeviceDataBuffer {
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");

    // 使用专门的采集数据服务，而不是业务数据服务
    @Resource
    private IDeviceDataCollectorService deviceDataCollectorService;

    // 数据备份服务
    @Resource
    private DataBackupService dataBackupService;

    // 配置参数
    @Value("${iot.buffer.batchSize:500}")
    private int batchSize;

    @Value("${iot.buffer.capacity:50000}")  // 增加缓冲区容量
    private int bufferCapacity;

    @Value("${iot.buffer.flushInterval:3}")  // 减少刷新间隔
    private int flushIntervalSeconds;

    @Value("${iot.buffer.processorThreads:3}")  // 增加处理线程数
    private int processorThreads;

    @Value("${iot.buffer.overflowCapacity:20000}")  // 溢出缓冲区容量
    private int overflowCapacity;

    // 主数据缓冲队列
    private BlockingQueue<BsDeviceData> dataBuffer;

    // 溢出缓冲队列（当主缓冲区满时使用）
    private BlockingQueue<BsDeviceData> overflowBuffer;

    // 处理线程停止标志
    private final AtomicBoolean isRunning = new AtomicBoolean(true);

    // 处理线程池
    private ExecutorService processorExecutor;

    // 性能监控指标
    private final AtomicLong totalReceived = new AtomicLong(0);
    private final AtomicLong totalProcessed = new AtomicLong(0);
    private final AtomicLong totalDropped = new AtomicLong(0);
    private final AtomicLong lastReportTime = new AtomicLong(System.currentTimeMillis());
    
    /**
     * 初始化数据处理线程池和缓冲区
     */
    @PostConstruct
    public void init() {
        // 初始化主缓冲区和溢出缓冲区
        dataBuffer = new LinkedBlockingQueue<>(bufferCapacity);
        overflowBuffer = new LinkedBlockingQueue<>(overflowCapacity);

        // 初始化处理线程池
        processorExecutor = new ThreadPoolExecutor(
            processorThreads,
            processorThreads,
            60L, TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(100),
            new ThreadFactory() {
                private int counter = 0;
                @Override
                public Thread newThread(Runnable r) {
                    Thread t = new Thread(r, "device-data-processor-" + (++counter));
                    t.setDaemon(true);
                    return t;
                }
            },
            new ThreadPoolExecutor.CallerRunsPolicy()
        );

        // 启动处理线程
        for (int i = 0; i < processorThreads; i++) {
            processorExecutor.submit(this::processData);
        }

        // 启动性能监控线程
        processorExecutor.submit(this::monitorPerformance);

        LOGGER.info("设备数据缓冲区已初始化，主缓冲区容量={}, 溢出缓冲区容量={}, 批处理大小={}, 刷新间隔={}秒, 处理线程数={}",
                   bufferCapacity, overflowCapacity, batchSize, flushIntervalSeconds, processorThreads);
    }
    
    /**
     * 添加数据到缓冲区（增强版本，支持多级缓冲和背压机制）
     *
     * @param data 设备数据
     * @return 是否添加成功
     */
    public boolean addData(BsDeviceData data) {
        if (data == null) {
            return false;
        }

        totalReceived.incrementAndGet();

        // 尝试添加到主缓冲区
        boolean result = dataBuffer.offer(data);
        if (result) {
            return true;
        }

        // 主缓冲区满，尝试添加到溢出缓冲区
        result = overflowBuffer.offer(data);
        if (result) {
            LOGGER.warn("主缓冲区已满，数据已添加到溢出缓冲区，当前主缓冲区大小: {}, 溢出缓冲区大小: {}",
                       dataBuffer.size(), overflowBuffer.size());
            return true;
        }

        // 两个缓冲区都满，尝试备份到文件
        List<BsDeviceData> backupData = new ArrayList<>();
        backupData.add(data);

        if (dataBackupService.backupData(backupData)) {
            LOGGER.warn("缓冲区已满，数据已备份到文件。主缓冲区大小: {}, 溢出缓冲区大小: {}",
                       dataBuffer.size(), overflowBuffer.size());
            return true; // 备份成功，认为数据未丢失
        } else {
            // 备份也失败，记录丢失数据
            totalDropped.incrementAndGet();
            LOGGER.error("数据缓冲区已满且备份失败，数据丢失！主缓冲区大小: {}, 溢出缓冲区大小: {}, 总接收: {}, 总处理: {}, 总丢失: {}",
                        dataBuffer.size(), overflowBuffer.size(),
                        totalReceived.get(), totalProcessed.get(), totalDropped.get());
            return false;
        }
    }
    
    /**
     * 批量添加数据到缓冲区
     * 
     * @param dataList 设备数据列表
     * @return 成功添加的数据数量
     */
    public int addDataList(List<BsDeviceData> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            return 0;
        }
        
        int successCount = 0;
        for (BsDeviceData data : dataList) {
            if (addData(data)) {
                successCount++;
            }
        }
        
        return successCount;
    }
    
    /**
     * 数据处理线程的执行逻辑（增强版本）
     */
    private void processData() {
        String threadName = Thread.currentThread().getName();
        LOGGER.info("设备数据处理线程已启动: {}", threadName);

        while (isRunning.get()) {
            try {
                List<BsDeviceData> batch = new ArrayList<>(batchSize);

                // 优先处理主缓冲区数据
                BsDeviceData first = dataBuffer.poll(flushIntervalSeconds, TimeUnit.SECONDS);

                if (first != null) {
                    batch.add(first);
                    // 尝试一次性获取更多数据组成批量
                    dataBuffer.drainTo(batch, batchSize - 1);
                } else {
                    // 主缓冲区为空，尝试处理溢出缓冲区数据
                    first = overflowBuffer.poll(1, TimeUnit.SECONDS);
                    if (first != null) {
                        batch.add(first);
                        overflowBuffer.drainTo(batch, batchSize - 1);
                        LOGGER.info("处理溢出缓冲区数据，批次大小: {}", batch.size());
                    }
                }

                if (!batch.isEmpty()) {
                    // 批量保存数据 - 使用采集数据服务
                    try {
                        long startTime = System.currentTimeMillis();
                        int insertedCount = deviceDataCollectorService.insertDeviceDataBatch(batch);
                        long duration = System.currentTimeMillis() - startTime;

                        totalProcessed.addAndGet(insertedCount);

                        // 只有当批量较大或有异常时才记录日志
                        if (batch.size() > 50 || insertedCount != batch.size() || duration > 5000) {
                            LOGGER.info("[{}] 批量保存设备数据：{} 条，成功插入：{} 条，耗时：{}ms",
                                       threadName, batch.size(), insertedCount, duration);
                        }

                        // 如果插入失败，记录详细信息
                        if (insertedCount != batch.size()) {
                            LOGGER.warn("[{}] 数据插入不完整，预期: {}, 实际: {}", threadName, batch.size(), insertedCount);
                        }

                    } catch (Exception e) {
                        LOGGER.error("[{}] 批量保存设备数据失败，批次大小: {}, 错误: {}", threadName, batch.size(), e.getMessage(), e);

                        // 保存失败的数据可以考虑重新放回队列或记录到文件
                        // 这里暂时只记录日志，避免无限循环
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                LOGGER.warn("[{}] 设备数据处理线程被中断", threadName);
                break;
            } catch (Exception e) {
                LOGGER.error("[{}] 处理设备数据异常: {}", threadName, e.getMessage(), e);
                // 短暂休眠，避免异常情况下的忙等待
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        LOGGER.info("[{}] 设备数据处理线程已停止", threadName);
    }
    
    /**
     * 强制刷新缓冲区，保存所有待处理数据（增强版本）
     */
    public void flush() {
        LOGGER.info("开始刷新缓冲区，主缓冲区大小: {}, 溢出缓冲区大小: {}", dataBuffer.size(), overflowBuffer.size());

        // 刷新主缓冲区
        List<BsDeviceData> remainingData = new ArrayList<>(dataBuffer.size());
        dataBuffer.drainTo(remainingData);

        // 刷新溢出缓冲区
        List<BsDeviceData> overflowData = new ArrayList<>(overflowBuffer.size());
        overflowBuffer.drainTo(overflowData);

        // 合并数据
        remainingData.addAll(overflowData);

        if (!remainingData.isEmpty()) {
            try {
                int insertedCount = deviceDataCollectorService.insertDeviceDataBatch(remainingData);
                totalProcessed.addAndGet(insertedCount);
                LOGGER.info("刷新缓冲区完成，保存剩余设备数据：{} 条，成功插入：{} 条", remainingData.size(), insertedCount);
            } catch (Exception e) {
                LOGGER.error("刷新缓冲区保存数据失败，数据量: {}, 错误: {}", remainingData.size(), e.getMessage(), e);
            }
        } else {
            LOGGER.info("缓冲区为空，无需刷新");
        }
    }
    
    /**
     * 性能监控线程
     */
    private void monitorPerformance() {
        String threadName = Thread.currentThread().getName();
        LOGGER.info("性能监控线程已启动: {}", threadName);

        while (isRunning.get()) {
            try {
                Thread.sleep(30000); // 每30秒报告一次

                long currentTime = System.currentTimeMillis();
                long lastReport = lastReportTime.getAndSet(currentTime);
                long interval = currentTime - lastReport;

                if (interval > 0) {
                    long received = totalReceived.get();
                    long processed = totalProcessed.get();
                    long dropped = totalDropped.get();

                    int mainBufferSize = dataBuffer.size();
                    int overflowBufferSize = overflowBuffer.size();

                    double receiveRate = (received * 1000.0) / interval;
                    double processRate = (processed * 1000.0) / interval;

                    // 只有在有数据活动或缓冲区有积压时才报告
                    if (received > 0 || mainBufferSize > 0 || overflowBufferSize > 0) {
                        LOGGER.info("缓冲区性能报告 - 主缓冲区: {}/{}, 溢出缓冲区: {}/{}, " +
                                   "总接收: {}, 总处理: {}, 总丢失: {}, 接收速率: {:.1f}/s, 处理速率: {:.1f}/s",
                                   mainBufferSize, bufferCapacity, overflowBufferSize, overflowCapacity,
                                   received, processed, dropped, receiveRate, processRate);
                    }

                    // 检查是否需要告警
                    if (mainBufferSize > bufferCapacity * 0.8) {
                        LOGGER.warn("主缓冲区使用率过高: {:.1f}% ({}/{})",
                                   (mainBufferSize * 100.0) / bufferCapacity, mainBufferSize, bufferCapacity);
                    }

                    if (overflowBufferSize > 0) {
                        LOGGER.warn("溢出缓冲区正在使用: {}/{}", overflowBufferSize, overflowCapacity);
                    }

                    if (dropped > 0) {
                        LOGGER.error("检测到数据丢失: {} 条", dropped);
                    }
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                LOGGER.info("性能监控线程被中断: {}", threadName);
                break;
            } catch (Exception e) {
                LOGGER.error("性能监控异常: {}", e.getMessage(), e);
            }
        }

        LOGGER.info("性能监控线程已停止: {}", threadName);
    }

    /**
     * 获取缓冲区状态信息
     */
    public String getBufferStatus() {
        return String.format("主缓冲区: %d/%d, 溢出缓冲区: %d/%d, 总接收: %d, 总处理: %d, 总丢失: %d",
                           dataBuffer.size(), bufferCapacity,
                           overflowBuffer.size(), overflowCapacity,
                           totalReceived.get(), totalProcessed.get(), totalDropped.get());
    }

    /**
     * 停止数据处理线程池
     */
    @PreDestroy
    public void shutdown() {
        LOGGER.info("开始停止设备数据缓冲区...");
        isRunning.set(false);

        if (processorExecutor != null) {
            processorExecutor.shutdown();
            try {
                if (!processorExecutor.awaitTermination(10, TimeUnit.SECONDS)) {
                    LOGGER.warn("处理线程池未能在10秒内正常关闭，强制关闭");
                    processorExecutor.shutdownNow();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                processorExecutor.shutdownNow();
            }
        }

        // 刷新剩余数据
        flush();

        LOGGER.info("设备数据缓冲区已停止，最终状态: {}", getBufferStatus());
    }
}