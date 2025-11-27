package com.ruoyi.statistic.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DeptCacheUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.statistic.service.impl.IndexService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Api(tags = "首页统计")
@RequestMapping("/index/v2")
@RestController
public class IndexV2Controller {
    private static final Logger log = LoggerFactory.getLogger(IndexV2Controller.class);

    @Resource
    private IndexService indexService;
    @Resource
    private DeptCacheUtils deptCacheUtils;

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
    public AjaxResult deviceRunningAnalysis(
            @ApiParam(name = "开始日期", example = "2025-11-14") @RequestParam(required = false) String startDate,
            @ApiParam(name = "结束日期", example = "2025-11-20") @RequestParam(required = false) String endDate) {
        return AjaxResult.success(indexService.deviceRunningAnalysis(startDate, endDate));
    }

    @ApiOperation("材料损耗率分析")
    @GetMapping("/material/cost/analysis")
    public AjaxResult materialCostAnalysis(
            @ApiParam(name = "开始日期", example = "2025-11-14") @RequestParam(required = false) String startDate,
            @ApiParam(name = "结束日期", example = "2025-11-20") @RequestParam(required = false) String endDate) {
        return AjaxResult.success(indexService.materialCostAnalysis(startDate, endDate));
    }

    @ApiOperation("获取能源利用率分析")
    @GetMapping("/energy/use/rate/analysis")
    public AjaxResult energyUseRateAnalysis(
            @ApiParam(name = "开始日期", example = "2025-11-14") @RequestParam(required = false) String startDate,
            @ApiParam(name = "结束日期", example = "2025-11-20") @RequestParam(required = false) String endDate) {
        return AjaxResult.success(indexService.energyUseRateAnalysis(startDate, endDate));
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

    /**
     * 获取当天平均值数据
     * 变更说明：电压、瞬时流量、排气温度、排气压力、末端压力改为获取设备最新数据的平均值
     * - 电压：获取isAirPowerCost='1'设备的最新数据平均值
     * - 瞬时流量：获取isTotalFlow='1'设备的最新数据平均值
     * - 排气温度：获取干燥机设备的最新数据平均值
     * - 排气压力：获取isExhaustPressure='1'设备的最新数据平均值
     * - 末端压力：获取isTerminalPressure='1'设备的最新数据平均值
     * - 无数据时返回null，前端显示'--'
     */
    @ApiOperation("获取当天平均值数据")
    @GetMapping("/panel/today/avg")
    public AjaxResult getPanelTodayAvg() {
        Long deptId = SecurityUtils.getDeptId();
        // 先清除旧缓存，确保使用新逻辑（临时方案，后续可移除）
        deptCacheUtils.evict(deptId, "getPanelTodayAvg", "");

        Map<String, Object> result = deptCacheUtils.getOrSet(deptId, "getPanelTodayAvg", () -> {
            String today = com.ruoyi.common.utils.DateUtils.getDate(); // 获取当天日期 yyyy-MM-dd

            Map<String, Object> data = new HashMap<>();

            try {
                // 使用新的获取最新数据平均值的方法
                data.put("voltage", indexService.getVoltageLatestAvg());
                data.put("instantFlow", indexService.getInstantFlowLatestAvg());
                data.put("terminalPressure", indexService.getTerminalPressureLatestAvg());
                data.put("exhaustPressure", indexService.getExhaustPressureLatestAvg());
                data.put("exhaustTemperature", indexService.getExhaustTemperatureLatestAvg());
            } catch (Exception e) {
                log.error("获取空压系统最新数据失败: {}", e.getMessage(), e);
                // 出错时设置为null，前端显示'--'
                data.put("voltage", null);
                data.put("instantFlow", null);
                data.put("terminalPressure", null);
                data.put("exhaustPressure", null);
                data.put("exhaustTemperature", null);
            }

            // 新增: 总电耗
            Double totalElectricity = indexService.getElectricityCostByDay(today);
            data.put("totalElectricity", totalElectricity);

            // 新增: 总气量
            Double totalGas = indexService.getGasCostByDay(today);
            data.put("totalGas", totalGas);

            // 新增: 气电比 = 总电耗 / 总气量
            Double gasElectricRatio = (totalGas == null || totalGas == 0.0) ? 0.0 :
                indexService.roundDouble(totalElectricity / totalGas, indexService.DECIMAL_PLACES);
            data.put("gasElectricRatio", gasElectricRatio);

            return data;
        });
        return AjaxResult.success(result);
    }

    /**
     * 按天统计时间范围数据
     */
    @ApiOperation("按天统计时间范围数据")
    @GetMapping("/panel/range/daily")
    public AjaxResult getPanelRangeDaily(
            @ApiParam(value = "开始日期", required = true, example = "2025-01-01")
            @RequestParam String startDate,
            @ApiParam(value = "结束日期", required = true, example = "2025-01-07")
            @RequestParam String endDate) {

        try {
            // 解析日期
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date start = sdf.parse(startDate);
            Date end = sdf.parse(endDate);

            // 生成日期序列
            List<String> dateList = com.ruoyi.statistic.service.impl.IndexBasicService.parseTimeRange2DaySerial(start, end);

            // 获取安全上下文（用于并行流）
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            // 获取总气量缩放配置
            double totalGasScale = indexService.getTotalGasScale();

            // 并行统计每天的数据
            List<Map<String, Object>> result = dateList.parallelStream()
                    .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                    .map(day -> {
                        Map<String, Object> dayData = new HashMap<>();
                        dayData.put("date", day);
                        // 总气量缩放: 显示值 = 原始值 / 比例
                        Double totalGas = indexService.getGasCostByDay(day);
                        dayData.put("totalGas", indexService.roundDouble(totalGas / totalGasScale, indexService.DECIMAL_PLACES));
                        dayData.put("terminalPressure", indexService.getTerminalPressureByDay(day));
                        dayData.put("dewPoint", indexService.getDewPointByDay(day));
                        return dayData;
                    })
                    .collect(Collectors.toList());

            return AjaxResult.success(result);

        } catch (Exception e) {
            log.error("按天统计时间范围数据失败", e);
            return AjaxResult.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取看板数据缩放配置
     */
    @ApiOperation("获取看板数据缩放配置")
    @GetMapping("/scale/config")
    public AjaxResult getScaleConfig() {
        try {
            Map<String, Double> scaleConfig = new HashMap<>();
            scaleConfig.put("materialLossRateScale", indexService.getMaterialLossRateScale());
            scaleConfig.put("defectRateScale", indexService.getDefectRateScale());
            scaleConfig.put("unitEnergyCostScale", indexService.getUnitEnergyCostScale());
            scaleConfig.put("productionValueScale", indexService.getProductionValueScale());
            scaleConfig.put("totalGasScale", indexService.getTotalGasScale());
            scaleConfig.put("deviceStopTimeScale", indexService.getDeviceStopTimeScale());
            return AjaxResult.success(scaleConfig);
        } catch (Exception e) {
            log.error("获取缩放配置失败", e);
            return AjaxResult.error("获取缩放配置失败：" + e.getMessage());
        }
    }
}
