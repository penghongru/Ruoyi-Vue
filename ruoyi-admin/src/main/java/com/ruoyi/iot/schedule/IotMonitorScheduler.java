package com.ruoyi.iot.schedule;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.iot.collector.DeviceDataBuffer;
import com.ruoyi.iot.collector.DeviceDataCollector;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import com.ruoyi.iot.service.IDataCleanupService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * IOT监控调度器
 * 负责协调网关、设备数据采集和调度任务
 */
@Component("iotMonitor")
public class IotMonitorScheduler {
    private static final Logger LOGGER = LoggerFactory.getLogger("iot-collector");
    
    // 读取计数Map，用于控制采集频率
    private static final Map<String, Long> READ_COUNT_MAP = new ConcurrentHashMap<>();

    // 网关并发采集线程池
    private ExecutorService gatewayCollectorExecutor;

    @Value("${iot.port}")
    private int port;
    @Value("${iot.purchase.enable:true}")
    private boolean purchaseEnable;

    // 网关并发采集线程池配置
    @Value("${iot.gateway.collector.core-pool-size:5}")
    private int gatewayCollectorCorePoolSize;
    @Value("${iot.gateway.collector.max-pool-size:10}")
    private int gatewayCollectorMaxPoolSize;
    @Value("${iot.gateway.collector.queue-capacity:100}")
    private int gatewayCollectorQueueCapacity;
    @Value("${iot.gateway.collector.timeout-seconds:300}")
    private int gatewayCollectorTimeoutSeconds;
    
    @Resource
    private GatewayCacheManager gatewayCacheManager;
    
    @Resource
    private DeviceDataCollector deviceDataCollector;
    
    @Resource
    private DeviceDataBuffer deviceDataBuffer;
    
    // 使用专门的数据清理服务，而不是业务数据服务
    @Resource
    private IDataCleanupService dataCleanupService;

    /**
     * 初始化线程池
     */
    @PostConstruct
    public void init() {
        // 创建网关并发采集线程池
        gatewayCollectorExecutor = new ThreadPoolExecutor(
                gatewayCollectorCorePoolSize,
                gatewayCollectorMaxPoolSize,
                60L,
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(gatewayCollectorQueueCapacity),
                new ThreadFactory() {
                    private int count = 0;
                    @Override
                    public Thread newThread(Runnable r) {
                        Thread thread = new Thread(r);
                        thread.setName("gateway-collector-" + (++count));
                        return thread;
                    }
                },
                new ThreadPoolExecutor.CallerRunsPolicy()
        );

        LOGGER.info("网关并发采集线程池已初始化: corePoolSize={}, maxPoolSize={}, queueCapacity={}",
                gatewayCollectorCorePoolSize, gatewayCollectorMaxPoolSize, gatewayCollectorQueueCapacity);
    }

    /**
     * 清理过期数据
     *
     * @param dayOffset 清理dayOffset天前的数据
     */
    public void cleanExpireData(Integer dayOffset) {
        String result = dataCleanupService.cleanExpireData(dayOffset);
        LOGGER.info("数据清理结果：{}", result);
    }
    
    /**
     * 获取网关缓存
     * @return 网关缓存
     */
    public Map<String, BsGateway> getGatewayCache() {
        return gatewayCacheManager.getGatewayCache();
    }
    
    /**
     * 执行终端数据查询, 通过定时任务框架 quartz 调用
     */
    @Scheduled(cron = "0/1 * * * * ?")
    public void monitor() {
        // 检查端口，非9000端口跳过采集
        if (!purchaseEnable) {
            LOGGER.debug("采集开关关闭, 跳过当前采集");
            return;
        }
        // 检查网关缓存是否正在加载
        if (gatewayCacheManager.isLoading()) {
            LOGGER.debug("网关缓存正在加载中, 跳过当前采集");
            return;
        }

        // 更新网关缓存
        gatewayCacheManager.updateCacheIfNeeded();

        // 获取需要采集的网关列表
        List<BsGateway> gatewaysToCollect = filterGatewaysForCollection();
        if (gatewaysToCollect.isEmpty()) {
            return;
        }

        // 并发采集数据
        // 说明：不同网关之间可以并发采集（因为不同网关有不同的信道）
        // 同一网关下的设备仍然是串行采集（受信道锁限制）
        List<BsDeviceData> dataList = new ArrayList<>();

        if (gatewaysToCollect.size() == 1) {
            // 只有一个网关，直接串行采集，避免线程池开销
            List<BsDeviceData> gatewayData = deviceDataCollector.collectDataFromGateway(gatewaysToCollect.get(0));
            if (gatewayData != null && !gatewayData.isEmpty()) {
                dataList.addAll(gatewayData);
            }
        } else {
            // 多个网关，使用线程池并发采集
            List<Future<List<BsDeviceData>>> futures = new ArrayList<>();

            for (BsGateway gateway : gatewaysToCollect) {
                Future<List<BsDeviceData>> future = gatewayCollectorExecutor.submit(() -> {
                    try {
                        return deviceDataCollector.collectDataFromGateway(gateway);
                    } catch (Exception e) {
                        LOGGER.error("网关[{} ({})]采集异常: {}",
                                gateway.getName(), gateway.getCode(), e.getMessage(), e);
                        return null;
                    }
                });
                futures.add(future);
            }

            // 收集所有网关的采集结果
            for (int i = 0; i < futures.size(); i++) {
                try {
                    List<BsDeviceData> gatewayData = futures.get(i).get(
                            gatewayCollectorTimeoutSeconds, TimeUnit.SECONDS);
                    if (gatewayData != null && !gatewayData.isEmpty()) {
                        dataList.addAll(gatewayData);
                    }
                } catch (TimeoutException e) {
                    BsGateway gateway = gatewaysToCollect.get(i);
                    LOGGER.error("网关[{} ({})]采集超时，超时时间: {}秒",
                            gateway.getName(), gateway.getCode(), gatewayCollectorTimeoutSeconds);
                } catch (Exception e) {
                    BsGateway gateway = gatewaysToCollect.get(i);
                    LOGGER.error("网关[{} ({})]采集结果获取异常: {}",
                            gateway.getName(), gateway.getCode(), e.getMessage(), e);
                }
            }
        }

        // 添加到数据缓冲区进行异步保存
        if (!dataList.isEmpty()) {
            int addedCount = deviceDataBuffer.addDataList(dataList);
            // 只有当数据量较大或有异常时才记录日志
            if (dataList.size() > 100 || addedCount != dataList.size()) {
                LOGGER.info("本次采集共 {} 条数据，成功添加到缓冲区 {} 条", dataList.size(), addedCount);
            }
        }
    }
    
    /**
     * 筛选需要采集数据的网关
     * 
     * @return 需要采集的网关列表
     */
    private List<BsGateway> filterGatewaysForCollection() {
        return gatewayCacheManager.getGatewayCache().values().stream()
                .filter(gateway -> "运行".equals(gateway.getGatewayStatus()))
                .filter(gateway -> {
                    Long readCount = getReadCount(gateway);
                    Long interval = gatewayCacheManager.getGatewayReadInterval(gateway.getCode());
                    
                    if (readCount % interval == 0) {
                        LOGGER.debug("网关: {} 开始读取数据", gateway.getName());
                        READ_COUNT_MAP.put(gateway.getCode(), 1L);
                        return true;
                    } else {
                        READ_COUNT_MAP.put(gateway.getCode(), readCount + 1);
                        return false;
                    }
                })
                .collect(Collectors.toList());
    }

    // 对采集起点进行随机漂移, 避免网关采集操作聚集
    public Long getReadCount(BsGateway gateway) {
        Long count = READ_COUNT_MAP.get(gateway.getCode());
        if (count == null) {
            Long startCount =  ThreadLocalRandom.current().nextLong(60L);
            READ_COUNT_MAP.put(gateway.getCode(), startCount);
            return startCount;
        }
        return count;
    }
    
    /**
     * 资源清理
     */
    @PreDestroy
    public void destroy() {
        // 关闭网关采集线程池
        if (gatewayCollectorExecutor != null) {
            gatewayCollectorExecutor.shutdown();
            try {
                if (!gatewayCollectorExecutor.awaitTermination(30, TimeUnit.SECONDS)) {
                    gatewayCollectorExecutor.shutdownNow();
                    LOGGER.warn("网关采集线程池强制关闭");
                } else {
                    LOGGER.info("网关采集线程池已正常关闭");
                }
            } catch (InterruptedException e) {
                gatewayCollectorExecutor.shutdownNow();
                Thread.currentThread().interrupt();
                LOGGER.error("网关采集线程池关闭时被中断");
            }
        }

        // 刷新数据缓冲区
        deviceDataBuffer.flush();

        LOGGER.info("IOT监控调度器已关闭");
    }
}