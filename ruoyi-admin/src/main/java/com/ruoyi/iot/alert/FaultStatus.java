package com.ruoyi.iot.alert;

import java.util.Date;

/**
 * 故障状态跟踪对象
 * 用于跟踪设备属性的故障状态
 * 
 * @author system
 * @date 2025-09-06
 */
public class FaultStatus {
    
    /** 设备ID */
    private Long deviceId;
    
    /** 设备名称 */
    private String deviceName;
    
    /** 属性ID */
    private Long propertyId;
    
    /** 属性编码 */
    private String propertyCode;
    
    /** 属性名称 */
    private String propertyName;
    
    /** 故障管理单ID */
    private Long faultBillId;
    
    /** 故障开始时间 */
    private Date startTime;
    
    /** 最后告警时间 */
    private Date lastAlertTime;
    
    /** 告警级别 */
    private String alertLevel;
    
    /** 告警描述 */
    private String alertDesc;
    
    /** 触发告警的值 */
    private String triggerValue;
    
    /** 是否正在故障中 */
    private boolean inFault;
    
    public FaultStatus() {
    }
    
    public FaultStatus(Long deviceId, String deviceName, Long propertyId, String propertyCode, String propertyName) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.propertyId = propertyId;
        this.propertyCode = propertyCode;
        this.propertyName = propertyName;
        this.inFault = false;
    }
    
    /**
     * 开始故障
     * 
     * @param alertLevel 告警级别
     * @param alertDesc 告警描述
     * @param triggerValue 触发值
     */
    public void startFault(String alertLevel, String alertDesc, String triggerValue) {
        this.inFault = true;
        this.startTime = new Date();
        this.lastAlertTime = new Date();
        this.alertLevel = alertLevel;
        this.alertDesc = alertDesc;
        this.triggerValue = triggerValue;
    }
    
    /**
     * 更新最后告警时间
     */
    public void updateLastAlertTime() {
        this.lastAlertTime = new Date();
    }
    
    /**
     * 结束故障
     */
    public void endFault() {
        this.inFault = false;
    }
    
    /**
     * 获取故障持续时间（毫秒）
     * 
     * @return 故障持续时间
     */
    public long getFaultDuration() {
        if (startTime == null) {
            return 0;
        }
        return System.currentTimeMillis() - startTime.getTime();
    }
    
    /**
     * 生成缓存键
     *
     * @return 缓存键
     */
    public String getCacheKey() {
        return deviceId + "_" + propertyId;
    }

    /**
     * 生成缓存键（静态方法）
     *
     * @param deviceId 设备ID
     * @param propertyId 属性ID
     * @return 缓存键
     */
    public static String getCacheKey(Long deviceId, Long propertyId) {
        return deviceId + "_" + propertyId;
    }

    // Getter and Setter methods
    public Long getDeviceId() {
        return deviceId;
    }
    
    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }
    
    public String getDeviceName() {
        return deviceName;
    }
    
    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }
    
    public Long getPropertyId() {
        return propertyId;
    }
    
    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }
    
    public String getPropertyCode() {
        return propertyCode;
    }
    
    public void setPropertyCode(String propertyCode) {
        this.propertyCode = propertyCode;
    }
    
    public String getPropertyName() {
        return propertyName;
    }
    
    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }
    
    public Long getFaultBillId() {
        return faultBillId;
    }
    
    public void setFaultBillId(Long faultBillId) {
        this.faultBillId = faultBillId;
    }
    
    public Date getStartTime() {
        return startTime;
    }
    
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }
    
    public Date getLastAlertTime() {
        return lastAlertTime;
    }
    
    public void setLastAlertTime(Date lastAlertTime) {
        this.lastAlertTime = lastAlertTime;
    }
    
    public String getAlertLevel() {
        return alertLevel;
    }
    
    public void setAlertLevel(String alertLevel) {
        this.alertLevel = alertLevel;
    }
    
    public String getAlertDesc() {
        return alertDesc;
    }
    
    public void setAlertDesc(String alertDesc) {
        this.alertDesc = alertDesc;
    }
    
    public String getTriggerValue() {
        return triggerValue;
    }
    
    public void setTriggerValue(String triggerValue) {
        this.triggerValue = triggerValue;
    }
    
    public boolean isInFault() {
        return inFault;
    }
    
    public void setInFault(boolean inFault) {
        this.inFault = inFault;
    }
    
    @Override
    public String toString() {
        return "FaultStatus{" +
                "deviceId=" + deviceId +
                ", deviceName='" + deviceName + '\'' +
                ", propertyId=" + propertyId +
                ", propertyCode='" + propertyCode + '\'' +
                ", propertyName='" + propertyName + '\'' +
                ", faultBillId=" + faultBillId +
                ", startTime=" + startTime +
                ", lastAlertTime=" + lastAlertTime +
                ", alertLevel='" + alertLevel + '\'' +
                ", alertDesc='" + alertDesc + '\'' +
                ", triggerValue='" + triggerValue + '\'' +
                ", inFault=" + inFault +
                '}';
    }
}
