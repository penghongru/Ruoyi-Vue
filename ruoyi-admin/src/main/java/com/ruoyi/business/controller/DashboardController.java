package com.ruoyi.business.controller;

import com.ruoyi.business.service.DashboardService;
import com.ruoyi.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.text.ParseException;

@Api(tags = "图表控制器")
@RequestMapping("/dashboard")
@RestController
public class DashboardController {
    @Resource
    private DashboardService dashboardService;


    @ApiOperation("实时存贮量")
    @GetMapping("/realtime/storage")
    public AjaxResult realtimeStorage() {
        return AjaxResult.success(dashboardService.realtimeStorage());
    }

    @ApiOperation("图表数据")
    @GetMapping("/chart/data/{timeType}")
    public AjaxResult chartData(@ApiParam(name = "时间类型: 0-日;1-周;2-月;3-年") @PathVariable("timeType") String timeType) throws ParseException {
        return AjaxResult.success(dashboardService.chartData(timeType));
    }


}
