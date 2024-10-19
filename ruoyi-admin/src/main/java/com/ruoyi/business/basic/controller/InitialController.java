package com.ruoyi.business.basic.controller;

import com.ruoyi.business.basic.service.InitialService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Api(tags = "初始化接口")
@RestController
@RequestMapping("/initial")
public class InitialController {

    @Resource
    private InitialService initialService;


    @ApiOperation("从配置的省平台拉取危废信息")
    @GetMapping("/waste")
    public AjaxResult initialWasteController() {
        return AjaxResult.success(initialService.initialWaste());
    }


    @ApiOperation("从配置的省平台拉取危废产生源信息")
    @GetMapping("/waste/source")
    public AjaxResult initialWasteSourceController() {
        return AjaxResult.success(initialService.initialWasteSource());
    }


    @ApiOperation("从配置的省平台拉取贮废设备信息")
    @GetMapping("/waste/storage")
    public AjaxResult initialWasteStorageController() {
        return AjaxResult.success(initialService.initialWasteStorage());
    }

}
