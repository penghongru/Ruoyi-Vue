package com.ruoyi.business.android.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 设备签到响应
 * 
 * @author ruoyi
 * @date 2025-01-07
 */
@ApiModel("设备签到响应")
public class DeviceSignResponse
{
    /** 设备Logo图片URL */
    @ApiModelProperty(value = "设备Logo图片URL")
    private String devicePhotoLogo;

    /** 设备背景图片URL */
    @ApiModelProperty(value = "设备背景图片URL")
    private String devicePhotoBg;

    /** 设备IMEI (未使用，返回空字符串) */
    @ApiModelProperty(value = "设备IMEI")
    private String deviceImei = "";

    /** 设备名称 (未使用，返回空字符串) */
    @ApiModelProperty(value = "设备名称")
    private String deviceName = "";

    /** 设备位置 (未使用，返回空字符串) */
    @ApiModelProperty(value = "设备位置")
    private String deviceLocation = "";

    /** 设备信号 (未使用，返回0) */
    @ApiModelProperty(value = "设备信号")
    private Integer deviceSignal = 0;

    /** 设备CCID (未使用，返回空字符串) */
    @ApiModelProperty(value = "设备CCID")
    private String deviceCcid = "";

    /** 设备状态 (未使用，返回0) */
    @ApiModelProperty(value = "设备状态")
    private Integer deviceStatus = 0;

    /** 设备读取间隔 (未使用，返回0) */
    @ApiModelProperty(value = "设备读取间隔")
    private Integer deviceReadInterval = 0;

    /** 设备正常读取间隔 (未使用，返回0) */
    @ApiModelProperty(value = "设备正常读取间隔")
    private Integer deviceReadIntervalNormal = 0;

    /** 设备实时读取间隔 (未使用，返回0) */
    @ApiModelProperty(value = "设备实时读取间隔")
    private Integer deviceReadIntervalRealtime = 0;

    /** 设备实时读取间隔时间 (未使用，返回0) */
    @ApiModelProperty(value = "设备实时读取间隔时间")
    private Integer deviceReadIntervalRealtimeTime = 0;

    /** 设备实时读取间隔时间单位 (未使用，返回空字符串) */
    @ApiModelProperty(value = "设备实时读取间隔时间单位")
    private String deviceReadIntervalRealtimeTimeUnit = "";

    /** 设备实时读取间隔时间单位名称 (未使用，返回空字符串) */
    @ApiModelProperty(value = "设备实时读取间隔时间单位名称")
    private String deviceReadIntervalRealtimeTimeUnitName = "";

    public String getDevicePhotoLogo()
    {
        return devicePhotoLogo;
    }

    public void setDevicePhotoLogo(String devicePhotoLogo)
    {
        this.devicePhotoLogo = devicePhotoLogo;
    }

    public String getDevicePhotoBg()
    {
        return devicePhotoBg;
    }

    public void setDevicePhotoBg(String devicePhotoBg)
    {
        this.devicePhotoBg = devicePhotoBg;
    }

    public String getDeviceImei()
    {
        return deviceImei;
    }

    public void setDeviceImei(String deviceImei)
    {
        this.deviceImei = deviceImei;
    }

    public String getDeviceName()
    {
        return deviceName;
    }

    public void setDeviceName(String deviceName)
    {
        this.deviceName = deviceName;
    }

    public String getDeviceLocation()
    {
        return deviceLocation;
    }

    public void setDeviceLocation(String deviceLocation)
    {
        this.deviceLocation = deviceLocation;
    }

    public Integer getDeviceSignal()
    {
        return deviceSignal;
    }

    public void setDeviceSignal(Integer deviceSignal)
    {
        this.deviceSignal = deviceSignal;
    }

    public String getDeviceCcid()
    {
        return deviceCcid;
    }

    public void setDeviceCcid(String deviceCcid)
    {
        this.deviceCcid = deviceCcid;
    }

    public Integer getDeviceStatus()
    {
        return deviceStatus;
    }

    public void setDeviceStatus(Integer deviceStatus)
    {
        this.deviceStatus = deviceStatus;
    }

    public Integer getDeviceReadInterval()
    {
        return deviceReadInterval;
    }

    public void setDeviceReadInterval(Integer deviceReadInterval)
    {
        this.deviceReadInterval = deviceReadInterval;
    }

    public Integer getDeviceReadIntervalNormal()
    {
        return deviceReadIntervalNormal;
    }

    public void setDeviceReadIntervalNormal(Integer deviceReadIntervalNormal)
    {
        this.deviceReadIntervalNormal = deviceReadIntervalNormal;
    }

    public Integer getDeviceReadIntervalRealtime()
    {
        return deviceReadIntervalRealtime;
    }

    public void setDeviceReadIntervalRealtime(Integer deviceReadIntervalRealtime)
    {
        this.deviceReadIntervalRealtime = deviceReadIntervalRealtime;
    }

    public Integer getDeviceReadIntervalRealtimeTime()
    {
        return deviceReadIntervalRealtimeTime;
    }

    public void setDeviceReadIntervalRealtimeTime(Integer deviceReadIntervalRealtimeTime)
    {
        this.deviceReadIntervalRealtimeTime = deviceReadIntervalRealtimeTime;
    }

    public String getDeviceReadIntervalRealtimeTimeUnit()
    {
        return deviceReadIntervalRealtimeTimeUnit;
    }

    public void setDeviceReadIntervalRealtimeTimeUnit(String deviceReadIntervalRealtimeTimeUnit)
    {
        this.deviceReadIntervalRealtimeTimeUnit = deviceReadIntervalRealtimeTimeUnit;
    }

    public String getDeviceReadIntervalRealtimeTimeUnitName()
    {
        return deviceReadIntervalRealtimeTimeUnitName;
    }

    public void setDeviceReadIntervalRealtimeTimeUnitName(String deviceReadIntervalRealtimeTimeUnitName)
    {
        this.deviceReadIntervalRealtimeTimeUnitName = deviceReadIntervalRealtimeTimeUnitName;
    }
}

