package com.ruoyi.iot.schedule;

import com.ruoyi.business.device.service.IBsDeviceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 设备状态检测定时任务
 *
 * 功能说明：
 * 1. 每分钟检查一次所有设备的最后数据时间
 * 2. 离线判断逻辑：最后数据时间超过 180 秒（3分钟）则判定为离线
 * 3. 即使设备离线，系统仍会继续向设备发送采集指令
 * 4. 当设备重新响应数据时，采集器会自动将设备状态更新为"运行"
 *
 * @author hongru
 * @date 2025-01-15
 */
@Component
public class DeviceStatusCheckTask {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(DeviceStatusCheckTask.class);
    
    /**
     * 设备离线超时阈值（秒）
     * 3分钟 = 180秒
     */
    private static final int DEVICE_TIMEOUT_SECONDS = 180;

    @Resource
    private IBsDeviceService deviceService;
    
    /**
     * 检查设备离线超时
     * 每分钟执行一次
     */
    @Scheduled(cron = "30 * * * * ?")
    public void checkDeviceStatus() {
        try {
            LOGGER.info("[设备状态检测] 开始检查设备离线超时");
            
            // 先查询超时设备数量
            int timeoutCount = deviceService.countTimeoutDevices(DEVICE_TIMEOUT_SECONDS);
            
            if (timeoutCount == 0) {
                LOGGER.info("[设备状态检测] 本次检查完成，没有超时设备需要更新");
                return;
            }
            
            LOGGER.info("[设备状态检测] 发现 {} 个设备超时，开始批量更新为离线状态", timeoutCount);
            
            // 批量更新超时设备为离线状态
            int updatedCount = deviceService.updateOfflineDevicesByTimeout(DEVICE_TIMEOUT_SECONDS);
            
            LOGGER.info("[设备状态检测] 本次检查完成，共 {} 个设备因超时被设置为离线", updatedCount);
            
        } catch (Exception e) {
            LOGGER.error("[设备状态检测] 检查设备状态时发生异常: {}", e.getMessage(), e);
        }
    }
}

