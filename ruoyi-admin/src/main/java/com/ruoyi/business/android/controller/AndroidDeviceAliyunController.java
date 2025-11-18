package com.ruoyi.business.android.controller;

import com.ruoyi.business.android.domain.dto.AndroidResponse;
import com.ruoyi.business.android.domain.dto.DeviceRegRequest;
import com.ruoyi.business.android.domain.dto.DeviceRegResponse;
import com.ruoyi.business.android.service.IAndroidDeviceService;
import com.ruoyi.common.annotation.Anonymous;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Android设备Aliyun接口Controller
 * 
 * @author hongru
 * @date 2025-01-17
 */
@Api(tags = "Android设备Aliyun接口")
@RestController
@RequestMapping("/DeviceAliyun")
@Anonymous
public class AndroidDeviceAliyunController {

    @Autowired
    private IAndroidDeviceService androidDeviceService;

    /**
     * 设备注册
     * 
     * @param request 注册请求
     * @return 注册响应
     */
    @ApiOperation("设备注册")
    @PostMapping("/DeviceReg")
    public AndroidResponse<DeviceRegResponse> deviceReg(@RequestBody DeviceRegRequest request) {
        return androidDeviceService.deviceReg(request);
    }
}

