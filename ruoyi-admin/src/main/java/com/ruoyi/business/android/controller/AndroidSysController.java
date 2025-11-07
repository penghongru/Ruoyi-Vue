package com.ruoyi.business.android.controller;

import com.ruoyi.business.android.domain.dto.AndroidResponse;
import com.ruoyi.business.android.domain.dto.GetDeviceResponse;
import com.ruoyi.business.android.domain.dto.PostDeviceHexsRequest;
import com.ruoyi.business.android.service.IAndroidDeviceService;
import com.ruoyi.common.annotation.Anonymous;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Android系统接口Controller
 * 对应域名: https://iot.biteman-iot.com/api/
 *
 * @author hongru
 * @date 2025-01-07
 */
@Api(tags = "Android系统接口")
@RestController
@RequestMapping("/sys")
@Anonymous
public class AndroidSysController {

    @Autowired
    private IAndroidDeviceService androidDeviceService;

    /**
     * 获取设备配置
     */
    @ApiOperation("获取设备配置")
    @PostMapping("/GetDevice")
    public AndroidResponse<GetDeviceResponse> getDevice(@RequestParam String deviceNo) {
        return androidDeviceService.getDevice(deviceNo);
    }

    /**
     * 上传设备Hex数据
     */
    @ApiOperation("上传设备Hex数据")
    @PostMapping("/PostDeviceHexs")
    public AndroidResponse<Void> postDeviceHexs(
            @RequestParam String deviceNo,
            @RequestBody List<PostDeviceHexsRequest> hexDataList) {
        return androidDeviceService.postDeviceHexs(deviceNo, hexDataList);
    }
}

