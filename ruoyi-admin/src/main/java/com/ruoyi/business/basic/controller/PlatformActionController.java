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
    @PostMapping("/weight/cancel")
    public AjaxResult cancelWeightInfo() {
        return AjaxResult.success(platformActionService.cancelWeightInfo());
    }

    @ApiOperation("上报入库信息")
    @PostMapping("/storage/upload")
    public AjaxResult uploadStorageInfo() {
        return AjaxResult.success(platformActionService.uploadStorageInfo());
    }


}
