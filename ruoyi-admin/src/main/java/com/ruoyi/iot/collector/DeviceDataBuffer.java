package com.ruoyi.iot.collector;

import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.iot.service.IDeviceDataCollectorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 设备数据缓冲区
 * 负责缓存和批量保存设备数据，减少数据库压力
 */
@Component
public class DeviceDataBuffer {
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");
    
    // 使用专门的采集数据服务，而不是业务数据服务
    @Resource
    private IDeviceDataCollectorService deviceDataCollectorService;
    
    // 配置参数
    @Value("${iot.buffer.batchSize:500}")
    private int batchSize;
    
    @Value("${iot.buffer.capacity:10000}")
    private int bufferCapacity;
    
    @Value("${iot.buffer.flushInterval:5}")
    private int flushIntervalSeconds;
    
    // 数据缓冲队列
    private BlockingQueue<BsDeviceData> dataBuffer;
    
    // 处理线程停止标志
    private final AtomicBoolean isRunning = new AtomicBoolean(true);
    
    // 处理线程
    private Thread processorThread;
    
    /**
     * 初始化数据处理线程
     */
    @PostConstruct
    public void init() {
        dataBuffer = new LinkedBlockingQueue<>(bufferCapacity);
        
        processorThread = new Thread(this::processData);
        processorThread.setName("device-data-processor");
        processorThread.setDaemon(true);
        processorThread.start();
        
        LOGGER.info("设备数据缓冲区已初始化，缓冲区容量={}, 批处理大小={}, 刷新间隔={}秒",
                   bufferCapacity, batchSize, flushIntervalSeconds);
    }
    
    /**
     * 添加数据到缓冲区
     * 
     * @param data 设备数据
     * @return 是否添加成功
     */
    public boolean addData(BsDeviceData data) {
        if (data == null) {
            return false;
        }
        
        boolean result = dataBuffer.offer(data);
        if (!result) {
            LOGGER.warn("数据缓冲区已满，数据可能丢失");
        }
        return result;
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
     * 数据处理线程的执行逻辑
     */
    private void processData() {
        LOGGER.info("设备数据处理线程已启动");
        
        while (isRunning.get()) {
            try {
                List<BsDeviceData> batch = new ArrayList<>(batchSize);
                
                // 尝试获取第一条数据，如果队列为空，最多等待一定时间
                BsDeviceData first = dataBuffer.poll(flushIntervalSeconds, TimeUnit.SECONDS);
                
                if (first != null) {
                    batch.add(first);
                    // 尝试一次性获取更多数据组成批量
                    dataBuffer.drainTo(batch, batchSize - 1);
                    
                    // 批量保存数据 - 使用采集数据服务
                    try {
                        int insertedCount = deviceDataCollectorService.insertDeviceDataBatch(batch);
                        // 只有当批量较大或有异常时才记录日志
                        if (batch.size() > 50 || insertedCount != batch.size()) {
                            LOGGER.info("批量保存设备数据：{} 条，成功插入：{} 条", batch.size(), insertedCount);
                        }
                    } catch (Exception e) {
                        LOGGER.error("批量保存设备数据失败: {}", e.getMessage(), e);
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                LOGGER.warn("设备数据处理线程被中断");
                break;
            } catch (Exception e) {
                LOGGER.error("处理设备数据异常: {}", e.getMessage(), e);
            }
        }
        
        LOGGER.info("设备数据处理线程已停止");
    }
    
    /**
     * 强制刷新缓冲区，保存所有待处理数据
     */
    public void flush() {
        List<BsDeviceData> remainingData = new ArrayList<>(dataBuffer.size());
        dataBuffer.drainTo(remainingData);
        
        if (!remainingData.isEmpty()) {
            try {
                int insertedCount = deviceDataCollectorService.insertDeviceDataBatch(remainingData);
                LOGGER.info("刷新缓冲区，保存剩余设备数据：{} 条，成功插入：{} 条", remainingData.size(), insertedCount);
            } catch (Exception e) {
                LOGGER.error("刷新缓冲区保存数据失败: {}", e.getMessage(), e);
            }
        }
    }
    
    /**
     * 资源清理
     */
    @PreDestroy
    public void shutdown() {
        isRunning.set(false);
        
        if (processorThread != null) {
            processorThread.interrupt();
            try {
                processorThread.join(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        flush();
    }
} 