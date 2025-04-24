package com.ruoyi.statistic.controller;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.basic.domain.BsElectricityTariff;
import com.ruoyi.business.basic.domain.BsWaterFee;
import com.ruoyi.business.basic.service.IBsCarbonEmissionService;
import com.ruoyi.business.basic.service.IBsElectricityTariffService;
import com.ruoyi.business.basic.service.IBsProductionRecordService;
import com.ruoyi.business.basic.service.IBsWaterFeeService;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.constants.BelongType;
import com.ruoyi.constants.ElectricityType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import com.ruoyi.utils.TimeRangeUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Api(tags = "首页统计")
@RequestMapping("/index")
@RestController
public class IndexController {
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private TDEngineDeviceDataServiceImpl deviceDataService;
    @Resource
    private IBsProductionRecordService productionRecordService;
    @Resource
    private IBsCarbonEmissionService carbonEmissionService;
    @Resource
    private IBsElectricityTariffService electricityTariffService;
    @Resource
    private IBsWaterFeeService waterFeeService;

    @ApiOperation("获取能耗趋势")
    @GetMapping("/energy/cost/trend")
    public AjaxResult energyCostTrend() {
        List<Long> deviceIds = Optional.ofNullable(belongUtil.getBelongDeviceList())
                .orElse(Collections.emptyList())
                .stream()
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        Map<String,Map<String,Double>> trend = deviceDataService.getEnergyCostTrend(deviceIds);
        for (Map.Entry<String, Map<String, Double>> entry : trend.entrySet()) {
            entry.getValue().put("production", Optional.ofNullable(productionRecordService.getSumProductionByTime(agentId, customerId, entry.getKey())).orElse(0.0));
            // todo 添加损耗率,能源利用率,设备利用率数据
        }
        return AjaxResult.success(trend);
    }

    @ApiOperation("获取能耗分析")
    @GetMapping("/energy/total/analysis/{range}")
    public AjaxResult totalEnergyAnalysis(
            @ApiParam(name = "时间范围", example = "day:日,week:周,month:月,season:季,year:年")
            @PathVariable("range") String range) {
        Map<String, String> timeRange = TimeRangeUtil.getTimeRange(range);
        // 当前时间范围
        String currentStart = timeRange.get("currentStart");
        String currentEnd = timeRange.get("currentEnd");
        // 环比时间范围
        String m2mStart = timeRange.get("m2mStart");
        String m2mEnd = timeRange.get("m2mEnd");
        // 同比时间范围
        String y2yStart = timeRange.get("y2yStart");
        String y2yEnd = timeRange.get("y2yEnd");
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        List<Long> deviceIds = Optional.ofNullable(belongUtil.getBelongDeviceList())
                .orElse(Collections.emptyList())
                .stream()
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        List<Long> lifeDeviceIds = Optional.ofNullable(belongUtil.getBelongDeviceList())
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> ElectricityType.LIFE.equals(device.getElectricityType()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        List<Long> officeDeviceIds = Optional.ofNullable(belongUtil.getBelongDeviceList())
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> ElectricityType.OFFICE.equals(device.getElectricityType()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        List<Long> productionDeviceIds = Optional.ofNullable(belongUtil.getBelongDeviceList())
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> ElectricityType.PRODUCTION.equals(device.getElectricityType()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        ImmutableMap<String, ImmutableMap<String, Double>> result = ImmutableMap.of(
                "current", ImmutableMap.of(
                        "production", Optional.ofNullable(productionRecordService.getSumProductionByTimeRange(agentId, customerId, currentStart, currentEnd)).orElse(0.0),
                        "dewPoint", deviceDataService.getPropertyAvg("压力露点", deviceIds, currentStart, currentEnd),
                        "electricityUse", deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, currentStart, currentEnd),
                        "waterUse", deviceDataService.getPropertyDiff("总用水量", deviceIds, currentStart, currentEnd),
                        "gasUse", 0.0
                ),
                "m2m", ImmutableMap.of(
                        "production", Optional.ofNullable(productionRecordService.getSumProductionByTimeRange(agentId, customerId, m2mStart, m2mEnd)).orElse(0.0),
                        "dewPoint", deviceDataService.getPropertyAvg("压力露点", deviceIds, m2mStart, m2mEnd),
                        "electricityUse", deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, m2mStart, m2mEnd),
                        "waterUse", deviceDataService.getPropertyDiff("总用水量", deviceIds, m2mStart, m2mEnd),
                        "gasUse", 0.0
                ),
                "y2y", ImmutableMap.of(
                        "production", Optional.ofNullable(productionRecordService.getSumProductionByTimeRange(agentId, customerId, y2yStart, y2yEnd)).orElse(0.0),
                        "dewPoint", deviceDataService.getPropertyAvg("压力露点", deviceIds, y2yStart, y2yEnd),
                        "electricityUse", deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, y2yStart, y2yEnd),
                        "waterUse", deviceDataService.getPropertyDiff("总用水量", deviceIds, y2yStart, y2yEnd),
                        "gasUse", 0.0
                ),
                "electricityAnalysis", ImmutableMap.of(
                        "lifeUse", deviceDataService.getPropertyDiff("当前总有功电能", lifeDeviceIds, currentStart, currentEnd),
                        "officeUse", deviceDataService.getPropertyDiff("当前总有功电能", officeDeviceIds, currentStart, currentEnd),
                        "productionUse", deviceDataService.getPropertyDiff("当前总有功电能", productionDeviceIds, currentStart, currentEnd)
                )
        );
        return AjaxResult.success(result);
    }


    @ApiOperation("获取能耗看板数据")
    @GetMapping("/energy/consumption")
    public AjaxResult energyConsumption() {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        List<Long> deviceIds = Optional.ofNullable(belongUtil.getBelongDeviceList())
                .orElse(Collections.emptyList())
                .stream()
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        Date nowDate = DateUtils.getNowDate();
        String todayStart = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, nowDate) + " 00:00:00";
        String todayEnd = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, nowDate) + " 23:59:59";
        Date yesterdayDate = new Date(DateUtils.getNowDate().getTime() - 24 * 60 * 60 * 1000);
        String yesterdayStart = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, yesterdayDate) + " 00:00:00";
        String yesterdayEnd = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, yesterdayDate) + " 23:59:59";
        // 查询水电费配置
        BsElectricityTariff tariffQuery = new BsElectricityTariff();
        tariffQuery.setCustomerId(customerId);
        tariffQuery.setAgentId(agentId);
        BigDecimal electricityTariff = Optional.ofNullable(electricityTariffService.selectBsElectricityTariffList(tariffQuery))
                .orElse(Collections.emptyList())
                .stream().findFirst().map(BsElectricityTariff::getValue).orElse(BigDecimal.ONE);
        BsWaterFee waterFeeQuery = new BsWaterFee();
        waterFeeQuery.setCustomerId(customerId);
        waterFeeQuery.setAgentId(agentId);
        BigDecimal waterFee = Optional.ofNullable(waterFeeService.selectBsWaterFeeList(waterFeeQuery))
                .orElse(Collections.emptyList())
                .stream().findFirst().map(BsWaterFee::getValue).orElse(BigDecimal.ONE);
        // 获取能耗看板数据
        Double todayElectricityUse = deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, todayStart, todayEnd);
        Double todayWaterUse = deviceDataService.getPropertyDiff("总用水量", deviceIds, todayStart, todayEnd);
        Double todayProduction = todayElectricityUse * electricityTariff.doubleValue() + todayWaterUse * waterFee.doubleValue();
        Double yesterdayElectricityUse = deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, yesterdayStart, yesterdayEnd);
        Double yesterdayWaterUse = deviceDataService.getPropertyDiff("总用水量", deviceIds, yesterdayStart, yesterdayEnd);
        Double yesterdayProduction = yesterdayWaterUse * waterFee.doubleValue() + yesterdayElectricityUse * electricityTariff.doubleValue();
        // 获取碳排放比例
        Double carbonEmission = Optional.ofNullable(carbonEmissionService.getCarbonEmissionConfig(customerId, agentId)).orElse(0.374);
        return AjaxResult.success(ImmutableMap.of(
                "today", ImmutableMap.of(
                        "production", todayProduction,
                        "electricityUse", todayElectricityUse,
                        "waterUse", todayWaterUse,
                        "gasUse", 0.0,
                        "carbonEmission", carbonEmission * todayProduction
                ),
                "yesterday", ImmutableMap.of(
                        "production", yesterdayProduction,
                        "electricityUse", yesterdayElectricityUse,
                        "waterUse", yesterdayWaterUse,
                        "gasUse", 0.0,
                        "carbonEmission", carbonEmission * yesterdayProduction
                )
        ));
    }

}
