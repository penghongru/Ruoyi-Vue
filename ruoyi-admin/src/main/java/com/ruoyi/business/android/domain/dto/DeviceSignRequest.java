package com.ruoyi.business.android.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 设备签到请求
 * 
 * @author ruoyi
 * @date 2025-01-07
 */
@ApiModel("设备签到请求")
public class DeviceSignRequest
{
    /** 设备IMEI */
    @ApiModelProperty(value = "设备IMEI", required = true)
    private String deviceImei;

    /** 设备位置 */
    @ApiModelProperty(value = "设备位置(经度,纬度)")
    private String deviceLocation;

    /** 信号强度 */
    @ApiModelProperty(value = "信号强度")
    private String deviceSignal;

    /** CCID */
    @ApiModelProperty(value = "CCID")
    private String deviceCcid;

    public String getDeviceImei()
    {
        return deviceImei;
    }

    public void setDeviceImei(String deviceImei)
    {
        this.deviceImei = deviceImei;
    }

    public String getDeviceLocation()
    {
        return deviceLocation;
    }

    public void setDeviceLocation(String deviceLocation)
    {
        this.deviceLocation = deviceLocation;
    }

    public String getDeviceSignal()
    {
        return deviceSignal;
    }

    public void setDeviceSignal(String deviceSignal)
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

    /**
     * 获取设备位置点(兼容方法)
     * 与getDeviceLocation()返回相同的值
     */
    public String getDeviceLocationPoint()
    {
        return deviceLocation;
    }
}

