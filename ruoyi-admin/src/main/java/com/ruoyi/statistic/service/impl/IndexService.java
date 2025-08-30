package com.ruoyi.statistic.service.impl;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.basic.domain.BsCarbonEmission;
import com.ruoyi.business.basic.service.*;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class IndexService extends IndexBasicService {
    @Resource
    private RedisCache redisCache;
    @Resource
    private TDEngineDeviceDataServiceImpl deviceDataService;
    @Resource
    private IBsWaterCostService waterCostService;
    @Resource
    private IBsElectricityCostService electricityCostService;
    @Resource
    private IBsProductionRecordService productionRecordService;
    @Resource
    private IBsMaterialCostRecordService materialCostRecordService;
    @Resource
    private IBsDeviceStopRecordService deviceStopRecordService;
    @Resource
    private IBsDeviceService deviceService;
    @Resource
    private IBsEndCustomerService endCustomerService;
    @Resource
    private IBsAgentService agentService;
    @Resource
    private IBsCarbonEmissionService carbonEmissionService;
    @Resource
    private IBsElectricityTariffService electricityTariffService;
    @Resource
    private IBsWaterFeeService waterFeeService;


    /**
     * 获取能耗分析
     *
     * @param range
     * @return
     */
    public Map<String, Object> totalEnergyAnalysis(String range) {
        switch (range) {
            case "day":
                return totalDayEnergyAnalysis();
            case "week":
                return totalWeekEnergyAnalysis();
            case "month":
                return null;
            case "season":
                return null;
            case "year":
                return null;
            default:
                throw new ServiceException("不支持的时间范围: " + range);
        }
    }

    private Map<String, Object> totalWeekEnergyAnalysis() {
        // 查询水电费价格
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(getAgentId(), getCustomerId()))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取登录信息
        Authentication authentication = SecurityUtils.getAuthentication();
        // 获取本周数据
        List<String> currentWeek = getCurrentWeek();
        Double currentProduction = currentWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getProductionValueByDay)
                .sum();
        Double currentDewPoint = roundDouble(currentWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByDay)
                .average()
                .orElse(0.0), 2);
        Double currentElectricityCost = currentWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByDay)
                .sum();
        Double currentWaterCost = currentWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByDay)
                .sum();
        Double currentGasCost = currentWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByDay)
                .sum();
        Double currentUnitCost = roundDouble(currentProduction == 0.0 ? 0.0 : (electricityTariff * currentElectricityCost + waterFee * currentWaterCost) / currentProduction, 2);
        // 获取环比数据
        List<String> lastWeek = getLastWeek();
        Double lastProduction = lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getProductionValueByDay)
                .sum();
        Double lastDewPoint = roundDouble(lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByDay)
                .average()
                .orElse(0.0), 2);
        Double lastElectricityCost = lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByDay)
                .sum();
        Double lastWaterCost = lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByDay)
                .sum();
        Double lastGasCost = lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByDay)
                .sum();
        Double lastUnitCost = roundDouble(lastProduction == 0.0 ? 0.0 : (electricityTariff * lastElectricityCost + waterFee * lastWaterCost) / lastProduction, 2);
        // 计算环比增减百分比
        Double productionRate = lastProduction == 0.0 ? 0.0 : roundDouble((currentProduction - lastProduction) / lastProduction, 2);
        Double dewPointRate = lastDewPoint == 0.0 ? 0.0 : roundDouble((currentDewPoint - lastDewPoint) / lastDewPoint, 2);
        Double electricityRate = lastElectricityCost == 0.0 ? 0.0 : roundDouble((currentElectricityCost - lastElectricityCost) / lastElectricityCost, 2);
        Double waterRate = lastWaterCost == 0.0 ? 0.0 : roundDouble((currentWaterCost - lastWaterCost) / lastWaterCost, 2);
        Double gasRate = lastGasCost == 0.0 ? 0.0 : roundDouble((currentGasCost - lastGasCost) / lastGasCost, 2);
        Double unitRate = lastUnitCost == 0.0 ? 0.0 : roundDouble(lastProduction == 0.0 ? 0.0 : (currentUnitCost - lastUnitCost) / lastUnitCost, 2);
        return ImmutableMap.<String, Object>builder()
                .put("current", ImmutableMap.<String, Object>builder()
                        .put("production", currentProduction)
                        .put("dewPoint", currentDewPoint)
                        .put("electricity", currentElectricityCost)
                        .put("water", currentWaterCost)
                        .put("gas", currentGasCost)
                        .put("unitCost", currentUnitCost)
                        .build())
                .put("m2m", ImmutableMap.<String, Object>builder()
                        .put("production", productionRate)
                        .put("dewPoint", dewPointRate)
                        .put("electricity", electricityRate)
                        .put("water", waterRate)
                        .put("gas", gasRate)
                        .put("unitCost", unitRate)
                        .build())
                .build();
    }


    private Map<String, Object> totalDayEnergyAnalysis() {
        // 查询水电费价格
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(getAgentId(), getCustomerId()))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取当天数据
        String today = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        Double todayProduction = getProductionValueByDay(today);
        Double todayDewPoint = getDewPointByDay(today);
        Double todayElectricityCost = getElectricityCostByDay(today);
        Double todayWaterCost = getWaterCostByDay(today);
        Double todayGasCost = getGasCostByDay(today);
        Double todayUnitCost = roundDouble((electricityTariff * todayElectricityCost + waterFee * todayWaterCost) / todayProduction, 2);
        // 获取环比数据
        String yesterday = DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1));
        Double yesterdayProduction = getProductionValueByDay(yesterday);
        Double yesterdayDewPoint = getDewPointByDay(yesterday);
        Double yesterdayElectricityCost = getElectricityCostByDay(yesterday);
        Double yesterdayWaterCost = getWaterCostByDay(yesterday);
        Double yesterdayGasCost = getGasCostByDay(yesterday);
        Double yesterdayUnitCost = roundDouble((electricityTariff * yesterdayElectricityCost + waterFee * yesterdayWaterCost) / yesterdayProduction, 2);
        // 计算环比增减百分比
        Double productionRate = yesterdayProduction == 0.0 ? 0.0 : roundDouble((todayProduction - yesterdayProduction) / yesterdayProduction, 2);
        Double dewPointRate = yesterdayDewPoint == 0.0 ? 0.0 : roundDouble((todayDewPoint - yesterdayDewPoint) / yesterdayDewPoint, 2);
        Double electricityRate = yesterdayElectricityCost == 0.0 ? 0.0 : roundDouble((todayElectricityCost - yesterdayElectricityCost) / yesterdayElectricityCost, 2);
        Double waterRate = yesterdayWaterCost == 0.0 ? 0.0 : roundDouble((todayWaterCost - yesterdayWaterCost) / yesterdayWaterCost, 2);
        Double gasRate = yesterdayGasCost == 0.0 ? 0.0 : roundDouble((todayGasCost - yesterdayGasCost) / yesterdayGasCost, 2);
        Double unitRate = yesterdayUnitCost == 0.0 ? 0.0 : roundDouble((todayUnitCost - yesterdayUnitCost) / yesterdayUnitCost, 2);
        return ImmutableMap.<String, Object>builder()
                .put("current", ImmutableMap.<String, Object>builder()
                        .put("production", todayProduction)
                        .put("dewPoint", todayDewPoint)
                        .put("electricity", todayElectricityCost)
                        .put("water", todayWaterCost)
                        .put("gas", todayGasCost)
                        .put("unitCost", todayUnitCost)
                        .build())
                .put("m2m", ImmutableMap.<String, Object>builder()
                        .put("production", productionRate)
                        .put("dewPoint", dewPointRate)
                        .put("electricity", electricityRate)
                        .put("water", waterRate)
                        .put("gas", gasRate)
                        .put("unitCost", unitRate)
                        .build())
                .build();
    }

    /**
     * 获取能耗看板数据
     *
     * @return
     */
    public Map<String, Object> energyConsumption() {
        // 获取碳排放配置
        BsCarbonEmission carbonEmissionConfig = getCarbonEmissionConfig();
        Double electricityCoe = Optional.ofNullable(carbonEmissionConfig)
                .map(BsCarbonEmission::getElectricityCoefficient)
                .orElse(0.0);
        Double waterCoe = Optional.ofNullable(carbonEmissionConfig)
                .map(BsCarbonEmission::getWaterCoefficient)
                .orElse(0.0);
        // 查询水电费价格
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(getAgentId(), getCustomerId()))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取今日数据
        String today = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        Double todayElectricityCost = getElectricityCostByDay(today);
        Double todayWaterCost = getWaterCostByDay(today);
        Double todayGasCost = getGasCostByDay(today);
        Double todyCarbon = roundDouble(electricityCoe * todayElectricityCost + waterCoe * todayWaterCost, 2);
        Double todayProductionCost = roundDouble(electricityTariff * todayElectricityCost + waterFee * todayWaterCost, 2);
        // 获取昨日数据
        String yesterday = DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1));
        Double yesterdayElectricityCost = getElectricityCostByDay(yesterday);
        Double yesterdayWaterCost = getWaterCostByDay(yesterday);
        Double yesterdayGasCost = getGasCostByDay(yesterday);
        Double yesterdayCarbon = roundDouble(electricityCoe * yesterdayElectricityCost + waterCoe * yesterdayWaterCost, 2);
        Double yesterdayProductionCost = roundDouble(electricityTariff * yesterdayElectricityCost + waterFee * yesterdayWaterCost, 2);
        // 计算差值
        Double electricityDiff = roundDouble(todayElectricityCost - yesterdayElectricityCost, 2);
        Double waterDiff = roundDouble(todayWaterCost - yesterdayWaterCost, 2);
        Double gasDiff = roundDouble(todayGasCost - yesterdayGasCost, 2);
        Double carbonDiff = roundDouble(todyCarbon - yesterdayCarbon, 2);
        Double productionCostDiff = roundDouble(todayProductionCost - yesterdayProductionCost, 2);
        // 计算差值百分比
        Double electricityPercent = yesterdayElectricityCost == 0.0 ? 100 : roundDouble((electricityDiff / yesterdayElectricityCost) * 100, 2);
        Double waterPercent = yesterdayWaterCost == 0.0 ? 100 : roundDouble((waterDiff / yesterdayWaterCost) * 100, 2);
        Double gasPercent = yesterdayGasCost == 0.0 ? 100 : roundDouble((gasDiff / yesterdayGasCost) * 100, 2);
        Double carbonPercent = yesterdayCarbon == 0.0 ? 100 : roundDouble((carbonDiff / yesterdayCarbon) * 100, 2);
        Double productionCostPercent = yesterdayProductionCost == 0.0 ? 100 : roundDouble((productionCostDiff / yesterdayProductionCost) * 100, 2);
        return ImmutableMap.<String, Object>builder()
                .put("electricity", ImmutableMap.of(
                        "today", todayElectricityCost,
                        "yesterday", yesterdayElectricityCost,
                        "diff", electricityDiff,
                        "percent", electricityPercent
                ))
                .put("water", ImmutableMap.of(
                        "today", todayWaterCost,
                        "yesterday", yesterdayWaterCost,
                        "diff", waterDiff,
                        "percent", waterPercent
                ))
                .put("gas", ImmutableMap.of(
                        "today", todayGasCost,
                        "yesterday", yesterdayGasCost,
                        "diff", gasDiff,
                        "percent", gasPercent
                ))
                .put("carbon", ImmutableMap.of(
                        "today", todyCarbon,
                        "yesterday", yesterdayCarbon,
                        "diff", carbonDiff,
                        "percent", carbonPercent
                ))
                .put("productionCost", ImmutableMap.of(
                        "today", todayProductionCost,
                        "yesterday", yesterdayProductionCost,
                        "diff", productionCostDiff,
                        "percent", productionCostPercent
                ))
                .build();
    }


    public BsCarbonEmission getCarbonEmissionConfig() {
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        return carbonEmissionService.getCurrentCarbonEmissionConfig(customerId, agentId);
    }

}
