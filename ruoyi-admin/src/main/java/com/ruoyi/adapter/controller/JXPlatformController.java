package com.ruoyi.adapter.controller;

import com.ruoyi.adapter.service.JXPlatformService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Api(tags = "江西平台")
@RestController
@RequestMapping("/platform/jx")
public class JXPlatformController {
    @Resource
    private JXPlatformService jxPlatformService;


    @ApiOperation("打印标签")
    @GetMapping("/label/print")
    public AjaxResult printLabel() {
        return AjaxResult.success(jxPlatformService.printLabel());
    }

    @ApiOperation("取消称重")
    @PostMapping("/weight/cancel")
    public AjaxResult cancelWeight() {
        return AjaxResult.success(jxPlatformService.cancelWeight());
    }

    @ApiOperation("上报称重信息")
    @PostMapping("/weight/report")
    public AjaxResult reportWeight() {
        return AjaxResult.success(jxPlatformService.reportWeight());
    }


    @ApiOperation("刷新平台配置")
    @GetMapping("/refresh")
    public AjaxResult refreshConfig() {
        jxPlatformService.init();
        return AjaxResult.success();
    }


    @ApiOperation("获取危废列表")
    @GetMapping("/waste/list")
    public AjaxResult wasteList() {
        return AjaxResult.success(jxPlatformService.getWasteList());
    }

    @ApiOperation("贮存设施列表")
    @GetMapping("/storage/list")
    public AjaxResult storageList() {
        return AjaxResult.success(jxPlatformService.storageList());
    }

    @ApiOperation("产废设施列表")
    @GetMapping("/facility/list")
    public AjaxResult facilityList() {
        return AjaxResult.success(jxPlatformService.facilityList());
    }

}
