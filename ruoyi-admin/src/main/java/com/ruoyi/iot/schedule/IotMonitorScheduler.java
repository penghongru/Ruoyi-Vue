package com.ruoyi.iot.schedule;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.iot.collector.DeviceDataBuffer;
import com.ruoyi.iot.collector.DeviceDataCollector;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

/**
 * IOT监控调度器
 * 负责协调网关、设备数据采集和调度任务
 */
@Component("iotMonitor")
public class IotMonitorScheduler {
    private static final Logger LOGGER = LoggerFactory.getLogger(IotMonitorScheduler.class);
    
    // 读取计数Map，用于控制采集频率
    private static final Map<String, Long> READ_COUNT_MAP = new ConcurrentHashMap<>();
    
    @Value("${iot.port}")
    private int port;
    @Value("${iot.purchase.enable:true}")
    private boolean purchaseEnable;
    
    @Resource
    private GatewayCacheManager gatewayCacheManager;
    
    @Resource
    private DeviceDataCollector deviceDataCollector;
    
    @Resource
    private DeviceDataBuffer deviceDataBuffer;
    
    @Resource(name = "bsDeviceDataServiceImpl")
    private IBsDeviceDataService deviceDataService;
    
    /**
     * 清理过期数据
     *
     * @param dayOffset 清理dayOffset天前的数据
     */
    public void cleanExpireData(Integer dayOffset) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.add(Calendar.DATE, -dayOffset);
        Date flagDate = cal.getTime();
        String flagDateStr = DateUtils.parseDateToStr("yyyy-MM-dd", flagDate) + " 00:00:00";
        int affect = deviceDataService.deleteDataBefore(DateUtils.parseDate(flagDateStr));
        LOGGER.info("清理 {} 条过期数据", affect);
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
    public void monitor() {
        // 检查端口，非9000端口跳过采集
        if (!purchaseEnable) {
            LOGGER.info("采集开关关闭, 跳过当前采集");
            return;
        }
        // 检查网关缓存是否正在加载
        if (gatewayCacheManager.isLoading()) {
            LOGGER.info("网关缓存正在加载中, 跳过当前采集");
            return;
        }
        
        // 更新网关缓存
        gatewayCacheManager.updateCacheIfNeeded();
        
        // 获取需要采集的网关列表
        List<BsGateway> gatewaysToCollect = filterGatewaysForCollection();
        if (gatewaysToCollect.isEmpty()) {
            LOGGER.debug("没有需要采集的网关");
            return;
        }
        
        // 采集数据
        List<BsDeviceData> dataList = new ArrayList<>();
        for (BsGateway gateway : gatewaysToCollect) {
            List<BsDeviceData> gatewayData = deviceDataCollector.collectDataFromGateway(gateway);
            if (gatewayData != null && !gatewayData.isEmpty()) {
                dataList.addAll(gatewayData);
            }
        }
        
        // 添加到数据缓冲区进行异步保存
        if (!dataList.isEmpty()) {
            int addedCount = deviceDataBuffer.addDataList(dataList);
            LOGGER.info("本次采集共 {} 条数据，成功添加到缓冲区 {} 条", dataList.size(), addedCount);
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
                    Long interval = Optional.of(gateway).map(BsGateway::getReadInterval).filter(v -> v != 0L).orElse(60L);
                    
                    if (readCount % interval == 0) {
                        LOGGER.info("网关: {} 开始读取数据", gateway.getName());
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
            Long startCount =  (gateway.getReadInterval() * ThreadLocalRandom.current().nextLong(gateway.getReadInterval() - 1) + 1);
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
        // 刷新数据缓冲区
        deviceDataBuffer.flush();
        
        // 关闭设备数据采集器
        deviceDataCollector.shutdown();
        
        LOGGER.info("IOT监控调度器已关闭");
    }
} 