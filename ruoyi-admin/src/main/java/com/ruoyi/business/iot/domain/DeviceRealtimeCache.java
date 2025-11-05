package com.ruoyi.business.iot.domain;

import com.ruoyi.business.device.domain.wrapper.PropertyHistory;

import java.util.Date;
import java.util.List;

/**
 * 设备实时数据缓存
 * 
 * @author system
 * @date 2025-11-05
 */
public class DeviceRealtimeCache {
    /**
     * 设备ID
     */
    private Long deviceId;
    
    /**
     * 实时数据
     */
    private List<PropertyHistory> data;
    
    /**
     * 数据采集时间戳（毫秒）
     */
    private long collectTime;
    
    /**
     * 缓存创建时间戳（毫秒）
     */
    private long cacheTime;
    
    public DeviceRealtimeCache() {
    }
    
    public DeviceRealtimeCache(Long deviceId, List<PropertyHistory> data) {
        this.deviceId = deviceId;
        this.data = data;
        this.collectTime = System.currentTimeMillis();
        this.cacheTime = System.currentTimeMillis();
    }
    
    /**
     * 获取缓存年龄（秒）
     */
    public long getAgeInSeconds() {
        return (System.currentTimeMillis() - collectTime) / 1000;
    }
    
    /**
     * 获取采集时间
     */
    public Date getCollectDate() {
        return new Date(collectTime);
    }
    
    // Getters and Setters
    public Long getDeviceId() {
        return deviceId;
    }
    
    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }
    
    public List<PropertyHistory> getData() {
        return data;
    }
    
    public void setData(List<PropertyHistory> data) {
        this.data = data;
    }
    
    public long getCollectTime() {
        return collectTime;
    }
    
    public void setCollectTime(long collectTime) {
        this.collectTime = collectTime;
    }
    
    public long getCacheTime() {
        return cacheTime;
    }
    
    public void setCacheTime(long cacheTime) {
        this.cacheTime = cacheTime;
    }
}

