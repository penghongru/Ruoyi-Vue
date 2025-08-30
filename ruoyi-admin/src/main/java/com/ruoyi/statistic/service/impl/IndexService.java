package com.ruoyi.statistic.service.impl;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.basic.domain.BsCarbonEmission;
import com.ruoyi.business.basic.domain.BsDeviceStopRecord;
import com.ruoyi.business.basic.domain.BsProductionRecord;
import com.ruoyi.business.basic.service.*;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.annotation.Nonnull;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

@Service
public class IndexService {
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
                return null;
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
        Double todayUnitCost = roundDouble(electricityTariff * todayElectricityCost + waterFee * todayWaterCost, 2);
        // 获取昨日数据
        String yesterday = DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1));
        Double yesterdayProduction = getProductionValueByDay(yesterday);
        Double yesterdayDewPoint = getDewPointByDay(yesterday);
        Double yesterdayElectricityCost = getElectricityCostByDay(yesterday);
        Double yesterdayWaterCost = getWaterCostByDay(yesterday);
        Double yesterdayGasCost = getGasCostByDay(yesterday);
        Double yesterdayUnitCost = roundDouble(electricityTariff * yesterdayElectricityCost + waterFee * yesterdayWaterCost, 2);
        // 计算增减百分比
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


    /**
     * 获取指定日期的停机率
     *
     * @param day
     * @return
     */
    public Double getDeviceStopRateByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:deviceStopRate", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumDeviceStopRateByDay)).orElse(0.0);
    }
    public Double getDeviceStopRateByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:deviceStopRate", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumDeviceStopRateByMonth)).orElse(0.0);
    }

    private Double sumDeviceStopRateByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::sumDeviceStopRateByDay)
                .average()
                .orElse(0.0);

    }

    private Double sumDeviceStopRateByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        List<BsDeviceStopRecord> records = Optional.ofNullable(deviceStopRecordService.selectBsDeviceStopRecordByRange(deviceIds, start, end)).orElse(Collections.emptyList());
        double totalStopRate = 0.0;
        for (Long deviceId : deviceIds) {
            long todayStopTime = records.stream()
                    .filter(record -> record.getDeviceId().equals(deviceId))
                    .mapToLong(record -> Optional.ofNullable(record.getEndTime()).map(Date::getTime).orElse(0L)
                            -
                            Optional.ofNullable(record.getStartTime()).map(Date::getTime).orElse(0L))
                    .sum();
            totalStopRate += todayStopTime / (24 * 60 * 60 * 1000.0);
        }
        return roundDouble(totalStopRate / deviceIds.size(), 4);
    }

    /**
     * 获取指定日期的物料损耗
     *
     * @param day
     * @return
     */
    public Double getMaterialCostByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:materialCost", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumMaterialCostByDay)).orElse(0.0);
    }

    public Double getMaterialCostByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:materialCost", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumMaterialCostByMonth)).orElse(0.0);
    }

    private Double sumMaterialCostByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::sumMaterialCostByDay)
                .sum();
    }

    private Double sumMaterialCostByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        return Optional.ofNullable(materialCostRecordService.getSumCostByTime(agentId, customerId, start, end))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }

    public Double getProductionValueByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:production", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumProductionValueByMonth))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }

    /**
     * 获取指定日期的产值
     *
     * @param day
     * @return
     */
    public Double getProductionValueByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:production", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumProductionValueByDay)).orElse(0.0);
    }


    private Double sumProductionValueByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::sumProductionValueByDay)
                .sum();

    }

    private Double sumProductionValueByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        BsProductionRecord query = new BsProductionRecord();
        query.setParams(ImmutableMap.of(
                "beginRecordDay", start,
                "endRecordDay", end
        ));
        query.setApprovalStatus("审批通过");
        return roundDouble(Optional.ofNullable(productionRecordService.selectBsProductionRecordList(query))
                .orElse(Collections.emptyList())
                .stream()
                .map(BsProductionRecord::getProductionValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .doubleValue(), 2);
    }


    public Double getDewPointByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:dewPoint", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumDewPointByMonth))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }

    /**
     * 获取指定日期的平均压力露点
     *
     * @param day
     * @return
     */
    public Double getDewPointByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:dewPoint", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumDewPointByDay))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }

    private Double sumDewPointByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::sumDewPointByDay)
                .average()
                .orElse(0.0);
    }

    private Double sumDewPointByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceDataService.getPropertyAvg("压力露点", deviceIds, start, end))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }

    public Double getElectricityCostByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:electricityCost", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumElectricityCostByMonth))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }


    /**
     * 获取指定日期的电耗
     *
     * @param day YYYY-MM-DD
     * @return
     */
    public Double getElectricityCostByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:electricityCost", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumElectricityCostByDay)).orElse(0.0);
    }

    private Double sumElectricityCostByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::sumElectricityCostByDay)
                .sum();
    }

    private Double sumElectricityCostByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        Double handleCost = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, start, end))
                .orElse(0.0);
        Double purchaseCost = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, start, end))
                .orElse(0.0);
        return roundDouble(handleCost + purchaseCost, 2);
    }


    public Double getWaterCostByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:waterCost", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumWaterCostByMonth))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }

    /**
     * 获取指定日期的水耗
     *
     * @param day YYYY-MM-DD
     * @return
     */
    public Double getWaterCostByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:waterCost", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumWaterCostByDay))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }

    private Double sumWaterCostByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::sumWaterCostByDay)
                .sum();
    }

    private Double sumWaterCostByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        Double handleCost = Optional.ofNullable(waterCostService.sumWaterCost(agentId, customerId, start, end))
                .orElse(0.0);
        Double purchaseCost = Optional.ofNullable(deviceDataService.getPropertyDiff("总用水量", deviceIds, start, end))
                .orElse(0.0);
        return roundDouble(handleCost + purchaseCost, 2);
    }

    /**
     * 获取指定月份的气耗
     *
     * @param month YYYY-MM
     * @return
     */
    public Double getGasCostByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:gasCost", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumGasCostByMonth))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }

    private Double sumGasCostByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByDay)
                .sum();
    }

    /**
     * 获取指定日期的气耗
     *
     * @param day YYYY-MM-DD
     * @return
     */
    public Double getGasCostByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:gasCost", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumGasCostByDay))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }

    public Double sumGasCostByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceDataService.getPropertyDiff("累积流量", deviceIds, start, end))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
    }

    public List<Long> getDeviceIds() {
        Long deptId = getDeptId();
        String cacheKey = String.format("index_cache:%s:deviceIds", deptId);
        List<Long> deviceIds = redisCache.getCacheObject(cacheKey);
        if (deviceIds != null) {
            return deviceIds;
        }
        BsDevice deviceQuery = new BsDevice();
        deviceQuery.setCustomerId(getCustomerId());
        deviceQuery.setAgentId(getAgentId());
        deviceIds = Optional.ofNullable(deviceService.getBelongDeviceIds(deviceQuery)).orElseGet(ArrayList::new);
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        redisCache.setCacheObject(cacheKey, deviceIds, 3, TimeUnit.MINUTES);
        return deviceIds;
    }


    public Long getCustomerId() {
        Long deptId = getDeptId();
        if (deptId == null) {
            throw new ServiceException("当前用户没有关联部门");
        }
        Long userId = getUserId();
        if (userId == null) {
            throw new ServiceException("当前用户没有userId");
        }

        String cacheKey = String.format("index_cache:%s:customerId", userId);
        Long customerId = redisCache.getCacheObject(cacheKey);
        if (customerId != null) {
            return customerId;
        } else {
            boolean result = endCustomerService.containsCustomer(deptId);
            if (result) {
                redisCache.setCacheObject(cacheKey, deptId);
                return deptId;
            } else {
                return null;
            }
        }
    }

    public Long getAgentId() {
        Long deptId = getDeptId();
        if (deptId == null) {
            throw new ServiceException("当前用户没有关联部门");
        }
        Long userId = getUserId();
        if (userId == null) {
            throw new ServiceException("当前用户没有userId");
        }
        String cacheKey = String.format("index:%s:agentId", userId);
        Long customerId = redisCache.getCacheObject(cacheKey);
        if (customerId != null) {
            return customerId;
        } else {
            boolean result = agentService.containsAgent(deptId);
            if (result) {
                redisCache.setCacheObject(cacheKey, deptId);
                return deptId;
            } else {
                return null;
            }
        }
    }

    private Long getUserId() {
        return Optional.ofNullable(SecurityUtils.getLoginUser())
                .map(LoginUser::getUser)
                .map(SysUser::getUserId)
                .orElse(null);
    }


    private Long getDeptId() {
        return Optional.ofNullable(SecurityUtils.getLoginUser())
                .map(LoginUser::getUser)
                .map(SysUser::getDept)
                .map(SysDept::getDeptId)
                .orElse(null);
    }


    private static final Map<String, CompletableFuture<?>> computationCache = new ConcurrentHashMap<>();

    /**
     * 处理缓存逻辑
     *
     * @param day
     * @param cacheKey
     * @param handleStatistic
     * @param <T>
     * @return
     */
    private <T> T handleCacheDay(@Nonnull String day, @Nonnull String cacheKey, @Nonnull HandleStatistic<T> handleStatistic) {
        if (day.equals(DateUtils.parseDateToStr("yyyy-MM-dd", new Date()))) {
            return handleStatistic.handle(day);
        } else {
            T cacheCost = redisCache.getCacheObject(cacheKey);
            if (cacheCost != null) {
                return cacheCost;
            } else {
                T cost = concurrentSum(day, cacheKey, handleStatistic);
                redisCache.setCacheObject(cacheKey, cost);
                return cost;
            }
        }
    }

    /**
     * 处理缓存逻辑
     *
     * @param month
     * @param cacheKey
     * @param handleStatistic
     * @param <T>
     * @return
     */
    private <T> T handleCacheMonth(@Nonnull String month, @Nonnull String cacheKey, @Nonnull HandleStatistic<T> handleStatistic) {
        if (month.equals(DateUtils.parseDateToStr("yyyy-MM", new Date()))) {
            return handleStatistic.handle(month);
        } else {
            T cacheCost = redisCache.getCacheObject(cacheKey);
            if (cacheCost != null) {
                return cacheCost;
            } else {
                T cost = concurrentSum(month, cacheKey, handleStatistic);
                redisCache.setCacheObject(cacheKey, cost);
                return cost;
            }
        }
    }

    /**
     * 并发统计方法
     *
     * @param range
     * @param cacheKey
     * @param handleStatistic
     * @param <T>
     * @return
     */
    private <T> T concurrentSum(String range, String cacheKey, HandleStatistic<T> handleStatistic) {
        // 在主线程中获取安全上下文
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CompletableFuture<?> future = computationCache.get(cacheKey);
        if (future != null) {
            try {
                return (T) future.get();
            } catch (InterruptedException | ExecutionException e) {
                // 如果计算过程中出现异常，移除缓存并继续执行
                computationCache.remove(cacheKey);
                Thread.currentThread().interrupt(); // 重置中断状态
                throw new RuntimeException("获取运算结果时出错", e);
            }
        }
        CompletableFuture<?> newFuture = CompletableFuture.supplyAsync(() -> {
            // 在异步线程中设置安全上下文
            SecurityContextHolder.getContext().setAuthentication(authentication);
            try {
                return handleStatistic.handle(range);
            } catch (Exception e) {
                SecurityContextHolder.clearContext();
                return null;
            }
        });
        CompletableFuture<?> existingFuture = computationCache.putIfAbsent(cacheKey, newFuture);
        if (existingFuture != null) {
            // 如果其他线程已经创建了任务，使用已有任务
            try {
                return (T) existingFuture.get();
            } catch (InterruptedException | ExecutionException e) {
                computationCache.remove(cacheKey);
                Thread.currentThread().interrupt();
                throw new RuntimeException("获取缓存结果时出错", e);
            }
        }

        // 使用新创建的任务并等待结果
        try {
            return (T) newFuture.get();
        } catch (InterruptedException | ExecutionException e) {
            computationCache.remove(cacheKey);
            Thread.currentThread().interrupt();
            throw new RuntimeException("计算日期序列时出错", e);
        } finally {
            // 可选：计算完成后保留结果一段时间，然后移除Future
            // 但保留缓存键和实际结果可以提高后续访问性能
        }
    }


    public interface HandleStatistic<T> {
        T handle(String day);
    }

    /**
     * 时间范围转换成天序列
     *
     * @param startDate
     * @param endDate
     * @return
     */
    public static List<String> parseTimeRange2DaySerial(Date startDate, Date endDate) {
        List<String> dateSequence = new ArrayList<>();

        // 将Date转换为LocalDate以便处理
        LocalDate start = startDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate end = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        // 检查日期范围是否有效
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("开始日期不能晚于结束日期");
        }

        // 遍历日期范围并添加到序列中
        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
            dateSequence.add(date.toString());
        }

        return dateSequence;
    }

    /**
     * 将double值四舍五入到指定的小数位数（支持负数）
     *
     * @param value         要格式化的double值，可以是正数或负数
     * @param decimalPlaces 要保留的小数位数
     * @return 格式化后的double值
     * @throws IllegalArgumentException 如果decimalPlaces为负数
     */
    public static double roundDouble(double value, int decimalPlaces) {
        if (decimalPlaces < 0) {
            throw new IllegalArgumentException("小数位数不能为负数");
        }

        // 处理特殊情况：NaN和无穷大
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return value;
        }

        BigDecimal bd = new BigDecimal(Double.toString(value));
        bd = bd.setScale(decimalPlaces, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

    /**
     * 获取指定月份从第一天到当前日期的所有天数日期字符串集合
     *
     * @param yearMonth   年份和月份字符串，格式为"yyyy-MM"
     * @param currentDate 当前日期，格式为"yyyy-MM-dd"
     * @return 从该月第一天到当前日期的日期字符串列表，格式为"yyyy-MM-dd"
     */
    public static List<String> getDaysOfMonthUntilCurrent(String yearMonth, String currentDate) {
        List<String> daysList = new ArrayList<>();
        try {
            // 解析输入的年月字符串
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
            YearMonth month = YearMonth.parse(yearMonth, formatter);

            // 解析当前日期
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate current = LocalDate.parse(currentDate, dateFormatter);

            // 获取该月的第一天
            LocalDate firstDayOfMonth = month.atDay(1);

            // 如果当前日期早于月份的第一天，返回空列表
            if (current.isBefore(firstDayOfMonth)) {
                return daysList;
            }

            // 确定结束日期（当前日期或月份的最后一天，取较早的那个）
            LocalDate endDate = current.isBefore(month.atEndOfMonth()) ? current : month.atEndOfMonth();

            // 生成从第一天到结束日期的所有日期字符串
            LocalDate date = firstDayOfMonth;
            while (!date.isAfter(endDate)) {
                daysList.add(date.format(dateFormatter));
                date = date.plusDays(1);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid input format. yearMonth: " + yearMonth +
                    ", currentDate: " + currentDate +
                    ". Expected formats: yyyy-MM and yyyy-MM-dd", e);
        }

        return daysList;
    }

    /**
     * 重载方法：使用系统当前日期作为默认值
     *
     * @param yearMonth 年份和月份字符串，格式为"yyyy-MM"
     * @return 从该月第一天到当前日期的日期字符串列表，格式为"yyyy-MM-dd"
     */
    public static List<String> getDaysOfMonthUntilCurrent(String yearMonth) {
        String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        return getDaysOfMonthUntilCurrent(yearMonth, currentDate);
    }


}
