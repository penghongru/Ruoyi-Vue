package com.ruoyi.business.basic.controller;

import com.ruoyi.business.basic.service.PlatformActionService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Api(tags = "平台操作")
@RequestMapping("/platform/action")
@RestController
public class PlatformActionController {
    @Resource
    private PlatformActionService platformActionService;

    @ApiOperation("上报称重信息")
    @PostMapping("/weight/upload/{recordId}")
    public AjaxResult uploadWeightInfo(@PathVariable("recordId")long recordId) {
        return AjaxResult.success(platformActionService.uploadWeightInfo(recordId));
    }

    @ApiOperation("取消上报称重信息")
    @PostMapping("/weight/cancel/{recordId}")
    public AjaxResult cancelWeightInfo(@PathVariable("recordId")long recordId) {
        return AjaxResult.success(platformActionService.cancelWeightInfo(recordId));
    }

    @ApiOperation("打印数字化标签-江西,湖南,安徽平台")
    @PostMapping("/label/print/{recordId}")
    public AjaxResult printLabel(@PathVariable("recordId")long recordId) {
        return AjaxResult.success(platformActionService.printLabel(recordId));
    }


}
