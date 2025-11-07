package com.ruoyi.business.android.controller;

import com.ruoyi.business.android.domain.dto.AndroidResponse;
import com.ruoyi.business.android.domain.dto.DeviceLocation;
import com.ruoyi.business.android.domain.dto.DeviceSignRequest;
import com.ruoyi.business.android.domain.dto.DeviceSignResponse;
import com.ruoyi.business.android.service.IAndroidDeviceService;
import com.ruoyi.common.annotation.Anonymous;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Android设备基础接口Controller
 * 对应域名: https://iot.subei88.com/api/
 *
 * @author hongru
 * @date 2025-01-07
 */
@Api(tags = "Android设备基础接口")
@RestController
@RequestMapping("/DeviceBase")
@Anonymous
public class AndroidDeviceBaseController {

    @Autowired
    private IAndroidDeviceService androidDeviceService;

    /**
     * 设备签到
     */
    @ApiOperation("设备签到")
    @PostMapping("/DeviceSign")
    public AndroidResponse<DeviceSignResponse> deviceSign(@RequestBody DeviceSignRequest request) {
        return androidDeviceService.deviceSign(request);
    }

    /**
     * 设备心跳
     */
    @ApiOperation("设备心跳")
    @PostMapping("/DeviceHeartBeat")
    public AndroidResponse<DeviceSignResponse> deviceHeartBeat(@RequestBody DeviceSignRequest request) {
        return androidDeviceService.deviceHeartBeat(request);
    }

    /**
     * 设备定位上传（批量）
     */
    @ApiOperation("设备定位上传")
    @PostMapping("/DevicePostLocationJson")
    public AndroidResponse<Void> devicePostLocationJson(@RequestBody List<DeviceLocation> locations) {
        return androidDeviceService.devicePostLocationJson(locations);
    }
}

