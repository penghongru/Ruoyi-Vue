package com.ruoyi.statistic.controller;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.service.IBsRepairBillService;
import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.domain.BsMaterialCostRecord;
import com.ruoyi.business.basic.domain.BsProductionRecord;
import com.ruoyi.business.basic.service.*;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.domain.wrapper.PropertyHistory;
import com.ruoyi.business.device.service.IBsDeviceAlertService;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.business.statistic.service.DataAnalysisCacheService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DeptCacheUtils;
import com.ruoyi.common.cache.DataDrillCacheManager;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.TimeSeriesUtils;
import com.ruoyi.common.utils.NumberFormatUtils;
import com.ruoyi.constants.BelongType;
import com.ruoyi.constants.ElectricityType;
import com.ruoyi.constants.UserDashboardFlag;
import com.ruoyi.statistic.service.impl.IndexService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import com.ruoyi.utils.TimeRangeUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Api(tags = "首页统计")
@RequestMapping("/index/v2")
@RestController
public class IndexV2Controller {
    @Resource
    private IndexService indexService;

    @ApiOperation("获取当前用户标识")
    @GetMapping("/current/user/flag")
    public AjaxResult getCurrentUserFlag() {
        return AjaxResult.success();
    }

    @ApiOperation("获取数据钻取数据")
    @PostMapping("/data/analysis")
    public AjaxResult getDataAnalysis(@RequestBody Map<String, String> params) {
        return AjaxResult.success();
    }



    @ApiOperation("获取地图数据")
    @GetMapping("/map/statistic")
    public AjaxResult getMapStatistic() {
        return AjaxResult.success();
    }


    @ApiOperation("获取售后数据")
    @GetMapping("/bill/status")
    public AjaxResult getBillStatistic() {
        return AjaxResult.success();
    }

    @ApiOperation("获取行业能源使用数据")
    @GetMapping("/industry/energy/use")
    public AjaxResult getEnergyCostByIndustry() {
        return AjaxResult.success();
    }


    @ApiOperation("获取各省的能耗数据")
    @GetMapping("/area/energy/cost")
    public AjaxResult getEnergyCostByProvince() {
        return AjaxResult.success();
    }

    @ApiOperation("获取设备分布情况")
    @GetMapping("/device/distributed")
    public AjaxResult getDeviceDistributed() {
        return AjaxResult.success();
    }

    @ApiOperation("获取压缩空气质量达标情况")
    @GetMapping("/air/quality")
    public AjaxResult getAirQualityResult() {
        return AjaxResult.success();
    }

    @ApiOperation("获取设备状态统计数据")
    @GetMapping("/device/status")
    public AjaxResult deviceStatus() {
        return AjaxResult.success();
    }

    @ApiOperation("获取能耗表格数据")
    @GetMapping("/energy/cost/table")
    public AjaxResult energyCostDateRange() {
        return AjaxResult.success();
    }

    @ApiOperation("获取能耗趋势")
    @GetMapping("/energy/cost/trend")
    public AjaxResult energyCostTrend() {
        return AjaxResult.success();
    }

    @ApiOperation("获取能耗分析")
    @GetMapping("/energy/total/analysis/{range}")
    public AjaxResult totalEnergyAnalysis(
            @ApiParam(name = "时间范围", example = "day:日,week:周,month:月,season:季,year:年")
            @PathVariable("range") String range) {
        return AjaxResult.success();
    }

    @ApiOperation("获取能耗看板数据")
    @GetMapping("/energy/consumption")
    public AjaxResult energyConsumption() {
        return AjaxResult.success();
    }

    /**
     * 获取首页实时数据统计
     */
    @ApiOperation("获取首页实时数据统计")
    @GetMapping("/realtimeStatistics")
    public AjaxResult getRealtimeStatistics() {
        return AjaxResult.success();
    }
}
