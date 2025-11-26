package com.ruoyi.business.iot.cache;

import com.ruoyi.business.device.domain.wrapper.PropertyHistory;

import java.util.Date;
import java.util.List;

/**
 * 设备数据缓存实体
 * 用于Redis缓存存储，使用JSON序列化
 *
 * @author system
 * @date 2025-01-20
 */
public class DeviceDataCache {

    /**
     * 设备ID
     */
    private Long deviceId;

    /**
     * 实时数据列表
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

    /**
     * 无参构造函数（JSON反序列化需要）
     */
    public DeviceDataCache() {
    }

    /**
     * 构造函数
     *
     * @param deviceId 设备ID
     * @param data     实时数据列表
     */
    public DeviceDataCache(Long deviceId, List<PropertyHistory> data) {
        this.deviceId = deviceId;
        this.data = data;
        this.collectTime = System.currentTimeMillis();
        this.cacheTime = System.currentTimeMillis();
    }

    /**
     * 获取缓存年龄（秒）
     *
     * @return 缓存年龄
     */
    public long getAgeInSeconds() {
        return (System.currentTimeMillis() - collectTime) / 1000;
    }

    /**
     * 判断缓存是否足够新
     *
     * @param thresholdSeconds 新鲜度阈值（秒）
     * @return 是否足够新
     */
    public boolean isFresh(int thresholdSeconds) {
        return getAgeInSeconds() < thresholdSeconds;
    }

    /**
     * 获取采集时间
     *
     * @return 采集时间
     */
    public Date getCollectDate() {
        return new Date(collectTime);
    }

    // ==================== Getters and Setters ====================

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

    @Override
    public String toString() {
        return "DeviceDataCache{" +
            "deviceId=" + deviceId +
            ", dataSize=" + (data != null ? data.size() : 0) +
            ", collectTime=" + collectTime +
            ", ageInSeconds=" + getAgeInSeconds() +
            '}';
    }
}

