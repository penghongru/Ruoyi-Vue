package com.ruoyi.business.android.controller;

import com.ruoyi.business.android.domain.dto.AndroidResponse;
import com.ruoyi.business.android.service.IAndroidDeviceService;
import com.ruoyi.common.annotation.Anonymous;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Android设备IoT接口Controller
 * 对应域名: https://iot.subei88.com/api/
 *
 * @author hongru
 * @date 2025-01-07
 */
@Api(tags = "Android设备IoT接口")
@RestController
@RequestMapping("/DeviceIot")
@Anonymous
public class AndroidDeviceIotController {

    @Autowired
    private IAndroidDeviceService androidDeviceService;

    /**
     * 设备日志上传（Err和Info）
     * 根据请求体中的type字段区分错误日志和信息日志
     */
    @ApiOperation("设备日志上传")
    @PostMapping("/DevicePost")
    public AndroidResponse<Void> devicePost(
            @RequestParam String imei,
            @RequestBody Map<String, Object> body) {
        
        // 获取日志类型和内容
        String type = (String) body.get("type");
        String content = (String) body.get("content");
        
        if (content == null) {
            content = body.toString();
        }
        
        // 根据type区分错误日志和信息日志
        if ("Err".equalsIgnoreCase(type)) {
            return androidDeviceService.devicePostErr(imei, content);
        } else {
            return androidDeviceService.devicePostInfo(imei, content);
        }
    }
}

