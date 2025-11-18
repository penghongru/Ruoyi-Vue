package com.ruoyi.business.android.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Android设备注册响应
 * 
 * @author hongru
 * @date 2025-01-17
 */
@ApiModel("设备注册响应")
public class DeviceRegResponse {
    
    /** 设备ID(网关ID) */
    @ApiModelProperty(value = "设备ID(网关ID)", required = true, example = "123456")
    private Long deviceId;

    public DeviceRegResponse() {
    }

    public DeviceRegResponse(Long deviceId) {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    @Override
    public String toString() {
        return "DeviceRegResponse{" +
                "deviceId=" + deviceId +
                '}';
    }
}

