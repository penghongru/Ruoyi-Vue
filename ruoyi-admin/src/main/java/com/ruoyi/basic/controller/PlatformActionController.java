package com.ruoyi.basic.controller;

import com.ruoyi.basic.service.PlatformActionService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.mapper.SysUserMapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Api(tags = "平台操作")
@RequestMapping("/platform/action")
@RestController
public class PlatformActionController {
    @Resource
    private PlatformActionService platformActionService;
    @Resource
    private SysUserMapper sysUserMapper;

    @ApiOperation("扫码入库")
    @PostMapping("/weight/storage/{recordId}")
    public AjaxResult wasteStorage(@PathVariable("recordId") long recordId) {
        return AjaxResult.success(platformActionService.wasteStorage(recordId));
    }

    @ApiOperation("获取所有用户名")
    @GetMapping("/user/all")
    public AjaxResult getAllUserName() {
        return AjaxResult.success(sysUserMapper.getAllUserName());
    }

    @ApiOperation("上报称重信息")
    @PostMapping("/weight/upload/{recordId}")
    public AjaxResult uploadWeightInfo(@PathVariable("recordId") long recordId) {
        return AjaxResult.success(platformActionService.uploadWeightInfo(recordId));
    }

    @ApiOperation("取消上报称重信息")
    @PostMapping("/weight/cancel/{recordId}")
    public AjaxResult cancelWeightInfo(@PathVariable("recordId") long recordId) {
        return AjaxResult.success(platformActionService.cancelWeightInfo(recordId));
    }

    @ApiOperation("打印数字化标签-江西,湖南,安徽平台")
    @PostMapping("/label/print/{recordId}")
    public AjaxResult printLabel(@PathVariable("recordId") long recordId) {
        return AjaxResult.success(platformActionService.printLabel(recordId));
    }


}
