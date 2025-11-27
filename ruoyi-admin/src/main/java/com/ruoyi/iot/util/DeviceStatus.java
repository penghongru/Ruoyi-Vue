package com.ruoyi.iot.util;

/**
 * 设备状态常量
 * 
 * @author ruoyi
 */
public interface DeviceStatus {
    
    /** 运行状态 - 设备正常响应数据 */
    String RUNNING = "运行";
    
    /** 离线状态 - 设备超过3分钟未响应数据 */
    String OFFLINE = "离线";
}

