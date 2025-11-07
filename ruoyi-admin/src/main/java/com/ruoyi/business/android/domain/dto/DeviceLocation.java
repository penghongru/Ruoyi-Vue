package com.ruoyi.business.android.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

/**
 * 设备定位数据
 * 
 * @author ruoyi
 * @date 2025-01-07
 */
@ApiModel("设备定位数据")
public class DeviceLocation
{
    /** 设备IMEI */
    @ApiModelProperty(value = "设备IMEI", required = true)
    private String locationImei;

    /** 定位坐标(经度,纬度) */
    @ApiModelProperty(value = "定位坐标(经度,纬度)", required = true)
    private String locationPoint;

    /** 定位时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "定位时间")
    private Date locationTime;

    public String getLocationImei()
    {
        return locationImei;
    }

    public void setLocationImei(String locationImei)
    {
        this.locationImei = locationImei;
    }

    public String getLocationPoint()
    {
        return locationPoint;
    }

    public void setLocationPoint(String locationPoint)
    {
        this.locationPoint = locationPoint;
    }

    public Date getLocationTime()
    {
        return locationTime;
    }

    public void setLocationTime(Date locationTime)
    {
        this.locationTime = locationTime;
    }

    /**
     * 获取设备IMEI(兼容方法)
     * 与getLocationImei()返回相同的值
     */
    public String getDeviceImei()
    {
        return locationImei;
    }
}

