package com.ruoyi.statistic.domain;

import java.util.List;
import java.util.Map;

/**
 * 统一的时间序列数据格式
 *
 * @author system
 * @date 2025-01-20
 */
public class TimeSeriesData {
    
    /**
     * 时间点（格式：yyyy-MM-dd 或 yyyy-MM-dd HH:mm:ss）
     */
    private String time;
    
    /**
     * 数值（可能是单个值或聚合值）
     */
    private Object value;
    
    /**
     * 设备数据列表（用于设备级别的数据）
     */
    private List<DeviceData> deviceData;
    
    /**
     * 扩展属性
     */
    private Map<String, Object> metadata;
    
    // 构造函数
    public TimeSeriesData() {
    }

    public TimeSeriesData(String time, Object value, List<DeviceData> deviceData, Map<String, Object> metadata) {
        this.time = time;
        this.value = value;
        this.deviceData = deviceData;
        this.metadata = metadata;
    }

    /**
     * 设备数据
     */
    public static class DeviceData {
        /**
         * 设备ID
         */
        private String deviceId;
        
        /**
         * 设备名称
         */
        private String deviceName;
        
        /**
         * 设备数值
         */
        private Double value;
        
        /**
         * 设备扩展属性
         */
        private Map<String, Object> properties;

        // 构造函数
        public DeviceData() {
        }

        public DeviceData(String deviceId, String deviceName, Double value, Map<String, Object> properties) {
            this.deviceId = deviceId;
            this.deviceName = deviceName;
            this.value = value;
            this.properties = properties;
        }

        // Getter and Setter methods
        public String getDeviceId() {
            return deviceId;
        }

        public void setDeviceId(String deviceId) {
            this.deviceId = deviceId;
        }

        public String getDeviceName() {
            return deviceName;
        }

        public void setDeviceName(String deviceName) {
            this.deviceName = deviceName;
        }

        public Double getValue() {
            return value;
        }

        public void setValue(Double value) {
            this.value = value;
        }

        public Map<String, Object> getProperties() {
            return properties;
        }

        public void setProperties(Map<String, Object> properties) {
            this.properties = properties;
        }
    }
    
    /**
     * 创建简单的时间序列数据
     */
    public static TimeSeriesData simple(String time, Object value) {
        return new TimeSeriesData(time, value, null, null);
    }
    
    /**
     * 创建设备级别的时间序列数据
     */
    public static TimeSeriesData withDevices(String time, List<DeviceData> deviceData) {
        return new TimeSeriesData(time, null, deviceData, null);
    }
    
    /**
     * 创建带元数据的时间序列数据
     */
    public static TimeSeriesData withMetadata(String time, Object value, Map<String, Object> metadata) {
        return new TimeSeriesData(time, value, null, metadata);
    }

    // Getter and Setter methods for TimeSeriesData
    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public List<DeviceData> getDeviceData() {
        return deviceData;
    }

    public void setDeviceData(List<DeviceData> deviceData) {
        this.deviceData = deviceData;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }
}
