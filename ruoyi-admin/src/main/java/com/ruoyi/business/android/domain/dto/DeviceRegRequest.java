package com.ruoyi.business.android.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Android设备注册请求
 * 
 * @author hongru
 * @date 2025-01-17
 */
@ApiModel("设备注册请求")
public class DeviceRegRequest {
    
    /** 设备类型(包名) */
    @ApiModelProperty(value = "设备类型(包名)", example = "com.subei.bt")
    private String deviceType;
    
    /** 设备子类型 */
    @ApiModelProperty(value = "设备子类型", example = "00000000")
    private String deviceTypeSub;
    
    /** 设备编号(IMEI) */
    @ApiModelProperty(value = "设备编号(IMEI)", required = true, example = "801610110349644")
    private String deviceNumber;
    
    /** 设备版本 */
    @ApiModelProperty(value = "设备版本", example = "23060510")
    private String deviceVersion;
    
    /** 设备SCM版本 */
    @ApiModelProperty(value = "设备SCM版本", example = "1.0.0")
    private String deviceVersionSCM;
    
    /** 设备包名 */
    @ApiModelProperty(value = "设备包名", example = "com.subei.bt")
    private String devicePackage;
    
    /** 设备IP地址 */
    @ApiModelProperty(value = "设备IP地址", example = "192.168.1.100")
    private String deviceIp;

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getDeviceTypeSub() {
        return deviceTypeSub;
    }

    public void setDeviceTypeSub(String deviceTypeSub) {
        this.deviceTypeSub = deviceTypeSub;
    }

    public String getDeviceNumber() {
        return deviceNumber;
    }

    public void setDeviceNumber(String deviceNumber) {
        this.deviceNumber = deviceNumber;
    }

    public String getDeviceVersion() {
        return deviceVersion;
    }

    public void setDeviceVersion(String deviceVersion) {
        this.deviceVersion = deviceVersion;
    }

    public String getDeviceVersionSCM() {
        return deviceVersionSCM;
    }

    public void setDeviceVersionSCM(String deviceVersionSCM) {
        this.deviceVersionSCM = deviceVersionSCM;
    }

    public String getDevicePackage() {
        return devicePackage;
    }

    public void setDevicePackage(String devicePackage) {
        this.devicePackage = devicePackage;
    }

    public String getDeviceIp() {
        return deviceIp;
    }

    public void setDeviceIp(String deviceIp) {
        this.deviceIp = deviceIp;
    }

    @Override
    public String toString() {
        return "DeviceRegRequest{" +
                "deviceType='" + deviceType + '\'' +
                ", deviceTypeSub='" + deviceTypeSub + '\'' +
                ", deviceNumber='" + deviceNumber + '\'' +
                ", deviceVersion='" + deviceVersion + '\'' +
                ", deviceVersionSCM='" + deviceVersionSCM + '\'' +
                ", devicePackage='" + devicePackage + '\'' +
                ", deviceIp='" + deviceIp + '\'' +
                '}';
    }
}

