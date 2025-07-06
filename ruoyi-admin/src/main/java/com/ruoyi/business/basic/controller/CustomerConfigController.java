package com.ruoyi.business.basic.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@ApiOperation("客户配置控制器")
@RestController("/customer/config")
public class CustomerConfigController {

    @ApiOperation("查询客户配置")
    @GetMapping("/info")
    public AjaxResult getCustomerConfig() {
        return AjaxResult.success();
    }

    @ApiOperation("设置客户配置")
    @PostMapping("/settle")
    public AjaxResult setCustomerConfig() {
        return AjaxResult.success();
    }


}
