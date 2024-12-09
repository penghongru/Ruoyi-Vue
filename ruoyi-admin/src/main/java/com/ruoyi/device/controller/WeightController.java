package com.ruoyi.device.controller;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.adapter.service.GDPlatformService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.device.rsport.RS485Util;
import com.ruoyi.device.rsport.WeightReader;
import gnu.io.PortInUseException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "称重控制器")
@RequestMapping("/weight")
@RestController
public class WeightController {

    @Resource
    private WeightReader weightReader;

    @ApiOperation("获取当前端口列表")
    @GetMapping("/port/list")
    public AjaxResult findPort() {
        return AjaxResult.success(RS485Util.findPort());
    }

    @ApiOperation("打开端口")
    @PostMapping("/port/open/{portName}/{baudRate}")
    public AjaxResult openPort(@PathVariable("portName") String portName, @PathVariable("baudRate") Integer baudRate) throws PortInUseException {
        weightReader.setSerialPort(RS485Util.openPort(portName, baudRate));
        return AjaxResult.success();
    }

    @ApiOperation("关闭端口")
    @PostMapping("/port/close")
    public AjaxResult closePort() {
        RS485Util.closePort(weightReader.getSerialPort());
        return AjaxResult.success();
    }

    @ApiOperation("读取称重数据")
    @GetMapping("/data")
    public AjaxResult readWeight() {
        return AjaxResult.success(ImmutableMap.of(
                "weight", RS485Util.getCurrentWeight(),
                "unit", RS485Util.getCurrentUnit()
        ));
    }

}
