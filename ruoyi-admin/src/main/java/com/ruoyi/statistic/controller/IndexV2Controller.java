package com.ruoyi.statistic.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.statistic.service.impl.IndexService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Api(tags = "首页统计")
@RequestMapping("/index/v2")
@RestController
public class IndexV2Controller {
    @Resource
    private IndexService indexService;

    @ApiOperation("获取组态设备运行状态")
    @PostMapping("/material/device/status")
    public AjaxResult getMetrialDeviceStatus(@RequestBody List<Long> deviceIds) {
        return AjaxResult.success(indexService.getMetrialDeviceStatus(deviceIds));
    }

    @ApiOperation("获取当前用户标识")
    @GetMapping("/current/user/flag")
    public AjaxResult getCurrentUserFlag() {
        return AjaxResult.success();
    }

    @ApiOperation("获取数据钻取数据")
    @PostMapping("/data/analysis")
    public AjaxResult getDataAnalysis(@RequestBody Map<String, String> params) {
        return AjaxResult.success(indexService.getDataAnalysis(params));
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

    @ApiOperation("获取气量电表数据")
    @GetMapping("/gas/electricity/use/data")
    public AjaxResult getGasUseData() {
        return AjaxResult.success(indexService.getGasUseData());
    }

    @ApiOperation("获取单位能耗数据")
    @GetMapping("/unit/cost/trend")
    public AjaxResult getUnitCost() {
        return AjaxResult.success(indexService.getUnitCost());
    }

    @ApiOperation("非计划停机时间分析")
    @GetMapping("/device/running/analysis")
    public AjaxResult deviceRunningAnalysis() {
        return AjaxResult.success(indexService.deviceRunningAnalysis());
    }

    @ApiOperation("材料损耗率分析")
    @GetMapping("/material/cost/analysis")
    public AjaxResult materialCostAnalysis() {
        return AjaxResult.success(indexService.materialCostAnalysis());
    }

    @ApiOperation("获取能源利用率分析")
    @GetMapping("/energy/use/rate/analysis")
    public AjaxResult energyUseRateAnalysis() {
        return AjaxResult.success(indexService.energyUseRateAnalysis());
    }

    @ApiOperation("获取综合用电分析")
    @GetMapping("/energy/electricity/cost/category")
    public AjaxResult electricityCostCategory() {
        return AjaxResult.success(indexService.electricityCostCategory());
    }

    @ApiOperation("获取能耗分析")
    @GetMapping("/energy/total/analysis/{range}")
    public AjaxResult totalEnergyAnalysis(
            @ApiParam(name = "时间范围", example = "day:日,week:周,month:月,season:季,year:年")
            @PathVariable("range") String range) {
        return AjaxResult.success(indexService.totalEnergyAnalysis(range));
    }

    @ApiOperation("获取能耗看板数据")
    @GetMapping("/energy/consumption")
    public AjaxResult energyConsumption() {
        return AjaxResult.success(indexService.energyConsumption());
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
