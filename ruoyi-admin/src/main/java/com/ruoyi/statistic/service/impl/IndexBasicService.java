package com.ruoyi.statistic.service.impl;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.business.basic.domain.BsCustomerInfoConfig;
import com.ruoyi.business.basic.domain.BsDeviceStopRecord;
import com.ruoyi.business.basic.domain.BsElectricityTariff;
import com.ruoyi.business.basic.service.*;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.service.IBsDeviceAlertService;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.business.iot.util.TDengineBizJdbcUtil;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import javax.annotation.Nonnull;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class IndexBasicService {
    public static final Integer DECIMAL_PLACES = 2;

    @Resource
    protected RedisCache redisCache;
    @Resource
    protected TDEngineDeviceDataServiceImpl deviceDataService;
    @Resource
    protected IBsWaterCostService waterCostService;
    @Resource
    protected IBsElectricityCostService electricityCostService;
    @Resource
    protected IBsProductionRecordService productionRecordService;
    @Resource
    protected IBsMaterialCostRecordService materialCostRecordService;
    @Resource
    protected IBsDeviceStopRecordService deviceStopRecordService;
    @Resource
    protected IBsDeviceService deviceService;
    @Resource
    protected IBsEndCustomerService endCustomerService;
    @Resource
    protected IBsAgentService agentService;
    @Resource
    private IBsCustomerInfoConfigService customerInfoConfigService;
    @Resource
    private IBsDeviceAlertService deviceAlertService;
    @Resource
    private IBsFqcRecordService fqcRecordService;
    @Resource
    private IBsElectricityTariffService electricityTariffService;
    @Resource
    protected TDengineBizJdbcUtil tdengineJdbcUtil;


    public double getOutAirCompressTodayByDeviceIds(List<Long> deviceIds) {
        String day = DateUtils.getDate();
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream().filter(device -> "1".equals(device.getIsExhaustPressure()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        return roundDouble((Optional.ofNullable(deviceDataService.getPropertyAvg("工作压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0) + Optional.ofNullable(deviceDataService.getPropertyAvg("压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0)) / 2.0,DECIMAL_PLACES);
    }

    public double getRealtimeFlowTodayByDeviceIds(List<Long> deviceIds) {
        String day = DateUtils.getDate();
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream().filter(device -> "1".equals(device.getIsTotalFlow()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        return Optional.ofNullable(deviceDataService.getPropertyAvg("瞬时流量", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public double getDewPointTodayByDeviceIds(List<Long> deviceIds) {
        String day = DateUtils.getDate();
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        // 过滤出开启了"是否压力露点统计"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsDewPointStat()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 如果没有符合条件的设备，添加-1避免SQL错误
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return Optional.ofNullable(deviceDataService.getPropertyAvg("压力露点", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 获取当天电压平均值
     *
     * @param deviceIds 设备ID列表
     * @return 电压平均值
     */
    public double getVoltageTodayByDeviceIds(List<Long> deviceIds) {
        String day = DateUtils.getDate();
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        return Optional.ofNullable(deviceDataService.getPropertyAvg("电压", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 获取当天末端压力平均值
     *
     * @param deviceIds 设备ID列表
     * @return 末端压力平均值
     */
    public double getTerminalPressureTodayByDeviceIds(List<Long> deviceIds) {
        String day = DateUtils.getDate();
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        // 过滤出开启了"是否末端压力"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsTerminalPressure()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        return roundDouble((Optional.ofNullable(deviceDataService.getPropertyAvg("工作压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0) + Optional.ofNullable(deviceDataService.getPropertyAvg("压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0)) / 2.0,DECIMAL_PLACES);
    }

    /**
     * 获取当天排气温度平均值
     *
     * @param deviceIds 设备ID列表
     * @return 排气温度平均值
     */
    public double getExhaustTemperatureTodayByDeviceIds(List<Long> deviceIds) {
        String day = DateUtils.getDate();
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        return Optional.ofNullable(deviceDataService.getPropertyAvg("进气温度", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    // ==================== 获取设备最新数据平均值的方法（用于空压系统数据展示） ====================

    /**
     * 获取电压最新数据平均值
     * 筛选条件：isAirPowerCost='1'（是否空压电耗统计）
     * 同时查询"电压"和"A相电压"两个属性
     *
     * @return 电压平均值，无数据时返回null
     */
    public Double getVoltageLatestAvg() {
        // 获取开启了"是否空压电耗统计"开关的设备
        BsDevice deviceQuery = new BsDevice();
        deviceQuery.setCustomerId(getCustomerId());
        deviceQuery.setAgentId(getAgentId());
        deviceQuery.setIsAirPowerCost("1");
        List<Long> deviceIds = Optional.ofNullable(deviceService.getBelongDeviceIds(deviceQuery))
                .orElse(Collections.emptyList());

        if (deviceIds.isEmpty()) {
            return null;
        }

        // 获取"电压"和"A相电压"的最新数据平均值
        Double voltageAvg = tdengineJdbcUtil.queryLatestPropertyAvgByDeviceIds(deviceIds, "电压");
        Double phaseAVoltageAvg = tdengineJdbcUtil.queryLatestPropertyAvgByDeviceIds(deviceIds, "A相电压");

        return calculateVoltageAvg(voltageAvg, phaseAVoltageAvg);
    }

    /**
     * 获取瞬时流量最新数据平均值
     * 筛选条件：isTotalFlow='1'（是否总流量统计）
     *
     * @return 瞬时流量平均值，无数据时返回null
     */
    public Double getInstantFlowLatestAvg() {
        // 获取开启了"是否总流量统计"开关的设备
        BsDevice deviceQuery = new BsDevice();
        deviceQuery.setCustomerId(getCustomerId());
        deviceQuery.setAgentId(getAgentId());
        deviceQuery.setIsTotalFlow("1");
        List<Long> deviceIds = Optional.ofNullable(deviceService.getBelongDeviceIds(deviceQuery))
                .orElse(Collections.emptyList());

        if (deviceIds.isEmpty()) {
            return null;
        }

        Double avgValue = tdengineJdbcUtil.queryLatestPropertyAvgByDeviceIds(deviceIds, "瞬时流量");
        return avgValue != null ? roundDouble(avgValue, DECIMAL_PLACES) : null;
    }

    /**
     * 获取排气温度最新数据平均值
     * 筛选条件：产品类型为"干燥机"
     *
     * @return 排气温度平均值，无数据时返回null
     */
    public Double getExhaustTemperatureLatestAvg() {
        // 获取所有干燥机设备
        List<Long> deviceIds = deviceService.selectDeviceIdsByProductFlag("干燥机", getCustomerId(), getAgentId());

        if (deviceIds == null || deviceIds.isEmpty()) {
            return null;
        }

        Double avgValue = tdengineJdbcUtil.queryLatestPropertyAvgByDeviceIds(deviceIds, "进气温度");
        return avgValue != null ? roundDouble(avgValue, DECIMAL_PLACES) : null;
    }

    /**
     * 获取排气压力最新数据平均值
     * 筛选条件：isExhaustPressure='1'（是否排气压力）
     *
     * @return 排气压力平均值，无数据时返回null
     */
    public Double getExhaustPressureLatestAvg() {
        // 获取开启了"是否排气压力"开关的设备
        BsDevice deviceQuery = new BsDevice();
        deviceQuery.setCustomerId(getCustomerId());
        deviceQuery.setAgentId(getAgentId());
        deviceQuery.setIsExhaustPressure("1");
        List<Long> deviceIds = Optional.ofNullable(deviceService.getBelongDeviceIds(deviceQuery))
                .orElse(Collections.emptyList());

        if (deviceIds.isEmpty()) {
            return null;
        }

        // 获取工作压力和压力的最新数据平均值
        Double workPressureAvg = tdengineJdbcUtil.queryLatestPropertyAvgByDeviceIds(deviceIds, "工作压力");
        Double pressureAvg = tdengineJdbcUtil.queryLatestPropertyAvgByDeviceIds(deviceIds, "压力");

        return calculatePressureAvg(workPressureAvg, pressureAvg);
    }

    /**
     * 获取末端压力最新数据平均值
     * 筛选条件：isTerminalPressure='1'（是否末端压力）
     *
     * @return 末端压力平均值，无数据时返回null
     */
    public Double getTerminalPressureLatestAvg() {
        // 获取开启了"是否末端压力"开关的设备
        BsDevice deviceQuery = new BsDevice();
        deviceQuery.setCustomerId(getCustomerId());
        deviceQuery.setAgentId(getAgentId());
        deviceQuery.setIsTerminalPressure("1");
        List<Long> deviceIds = Optional.ofNullable(deviceService.getBelongDeviceIds(deviceQuery))
                .orElse(Collections.emptyList());

        if (deviceIds.isEmpty()) {
            return null;
        }

        // 获取工作压力和压力的最新数据平均值
        Double workPressureAvg = tdengineJdbcUtil.queryLatestPropertyAvgByDeviceIds(deviceIds, "工作压力");
        Double pressureAvg = tdengineJdbcUtil.queryLatestPropertyAvgByDeviceIds(deviceIds, "压力");

        return calculatePressureAvg(workPressureAvg, pressureAvg);
    }

    /**
     * 计算压力平均值
     * - 两个属性都有数据：取平均值
     * - 只有一个属性有数据：使用该属性的值
     * - 都没有数据：返回null
     *
     * @param workPressureAvg 工作压力平均值（原始值，需要除以10）
     * @param pressureAvg 压力平均值（原始值，需要除以10）
     * @return 压力平均值，无数据时返回null
     */
    private Double calculatePressureAvg(Double workPressureAvg, Double pressureAvg) {
        boolean hasWorkPressure = workPressureAvg != null;
        boolean hasPressure = pressureAvg != null;

        // 都没有数据，返回null
        if (!hasWorkPressure && !hasPressure) {
            return null;
        }

        // 只有工作压力有数据
        if (hasWorkPressure && !hasPressure) {
            return roundDouble(workPressureAvg / 10.0, DECIMAL_PLACES);
        }

        // 只有压力有数据
        if (!hasWorkPressure && hasPressure) {
            return roundDouble(pressureAvg / 10.0, DECIMAL_PLACES);
        }

        // 两个都有数据，取平均值
        double workPressure = workPressureAvg / 10.0;
        double pressure = pressureAvg / 10.0;
        return roundDouble((workPressure + pressure) / 2.0, DECIMAL_PLACES);
    }

    /**
     * 计算电压平均值
     * - 两个属性都有数据：取平均值
     * - 只有一个属性有数据：使用该属性的值
     * - 都没有数据：返回null
     *
     * @param voltageAvg 电压平均值
     * @param phaseAVoltageAvg A相电压平均值
     * @return 电压平均值，无数据时返回null
     */
    private Double calculateVoltageAvg(Double voltageAvg, Double phaseAVoltageAvg) {
        boolean hasVoltage = voltageAvg != null;
        boolean hasPhaseAVoltage = phaseAVoltageAvg != null;

        // 都没有数据，返回null
        if (!hasVoltage && !hasPhaseAVoltage) {
            return null;
        }

        // 只有电压有数据
        if (hasVoltage && !hasPhaseAVoltage) {
            return roundDouble(voltageAvg, DECIMAL_PLACES);
        }

        // 只有A相电压有数据
        if (!hasVoltage && hasPhaseAVoltage) {
            return roundDouble(phaseAVoltageAvg, DECIMAL_PLACES);
        }

        // 两个都有数据，取平均值
        return roundDouble((voltageAvg + phaseAVoltageAvg) / 2.0, DECIMAL_PLACES);
    }

    public void clearFqcDayCache(String day) {
        String cacheKey = String.format("index_cache:%s:%s:fqc", getDeptId(), day);
        redisCache.deleteObject(cacheKey);
    }

    public Double getFqcByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:fqc", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumFqcByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumFqcByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        return Optional.of(fqcRecordService.calculateDefectRate(getCustomerId(), getAgentId(), start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 获取指定小时的不良率（带缓存）
     *
     * @param hour 小时 (yyyy-MM-dd HH)
     * @return 不良率
     */
    public Double getFqcByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:fqc", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumFqcByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 计算指定小时的不良率（实际计算逻辑）
     *
     * @param hour 小时 (yyyy-MM-dd HH)
     * @return 不良率
     */
    private Double sumFqcByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        return Optional.of(fqcRecordService.calculateDefectRate(getCustomerId(), getAgentId(), start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double getAlarmTrendByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:alarmTrend", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumAlarmTrendByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumAlarmTrendByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceAlertService.getAlarmCount(deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double getAlarmTrendByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:alarmTrend", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumAlarmTrendByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumAlarmTrendByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceAlertService.getAlarmCount(deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double getAirSupplierByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:airSupplier", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumAirSupplierByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 计算指定日期的排气压力平均值
     * 计算逻辑与首页看板保持一致：(工作压力/10 + 压力/10) / 2
     * 过滤条件：isExhaustPressure = '1'
     */
    private Double sumAirSupplierByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        // 过滤出开启了"是否排气压力"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsExhaustPressure()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 如果没有符合条件的设备，添加-1避免SQL错误
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return roundDouble((Optional.ofNullable(deviceDataService.getPropertyAvg("工作压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0) + Optional.ofNullable(deviceDataService.getPropertyAvg("压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0)) / 2.0, DECIMAL_PLACES);
    }

    public Double getAirSupplierByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:airSupplier", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumAirSupplierByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 计算指定小时的排气压力平均值
     * 计算逻辑与首页看板保持一致：(工作压力/10 + 压力/10) / 2
     * 过滤条件：isExhaustPressure = '1'
     */
    private Double sumAirSupplierByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        List<Long> deviceIds = getDeviceIds();
        // 过滤出开启了"是否排气压力"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsExhaustPressure()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 如果没有符合条件的设备，添加-1避免SQL错误
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return roundDouble((Optional.ofNullable(deviceDataService.getPropertyAvg("工作压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0) + Optional.ofNullable(deviceDataService.getPropertyAvg("压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0)) / 2.0, DECIMAL_PLACES);
    }

    public Double getAirWorkByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:airWork", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumAirWorkByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumAirWorkByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceDataService.getPropertyAvg("工作压力", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double getAirWorkByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:airWork", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumAirWorkByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumAirWorkByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceDataService.getPropertyAvg("工作压力", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public void clearDeviceStopDayCache(String day) {
        String cacheKey = String.format("index_cache:%s:%s:deviceStop", getDeptId(), day);
        redisCache.deleteObject(cacheKey);
    }

    /**
     * 获取指定日期的停机率
     *
     * @param day
     * @return
     */
    public Double getDeviceStopByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:deviceStop", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumDeviceStopByDay)).orElse(0.0);
    }

    public Double getDeviceStopByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:deviceStop", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumDeviceStopByMonth)).orElse(0.0);
    }

    public Double getDeviceStopByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:deviceStop", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumDeviceStopByHour)).orElse(0.0);
    }

    private Double sumDeviceStopByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::sumDeviceStopByDay)
                .average()
                .orElse(0.0);
    }

    private Double sumDeviceStopByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        List<BsDeviceStopRecord> records = Optional.ofNullable(deviceStopRecordService.selectBsDeviceStopRecordByRange(start, end)).orElse(Collections.emptyList());
        double totalStopTime = records.stream()
                .mapToLong(record -> (Optional.ofNullable(record.getEndTime()).map(Date::getTime).orElse(0L)
                        -
                        Optional.ofNullable(record.getStartTime()).map(Date::getTime).orElse(0L)) * (1 + Optional.ofNullable(record.getLinkCount()).orElse(0L)))
                .sum();
        return roundDouble(totalStopTime / 60 / 1000, DECIMAL_PLACES);
    }

    private Double sumDeviceStopByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        List<BsDeviceStopRecord> records = Optional.ofNullable(deviceStopRecordService.selectBsDeviceStopRecordByRange(start, end)).orElse(Collections.emptyList());
        double totalStopTime = records.stream()
                .mapToLong(record -> (Optional.ofNullable(record.getEndTime()).map(Date::getTime).orElse(0L)
                        -
                        Optional.ofNullable(record.getStartTime()).map(Date::getTime).orElse(0L)) * (1 + Optional.ofNullable(record.getLinkCount()).orElse(0L)))
                .sum();
        return roundDouble(totalStopTime, DECIMAL_PLACES);
    }

    public void clearMaterialCostDayCache(String day) {
        String cacheKey = String.format("index_cache:%s:%s:materialCost", getDeptId(), day);
        redisCache.deleteObject(cacheKey);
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

    public Double getMaterialCostByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:materialCost", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumMaterialCostByHour)).orElse(0.0);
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
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumMaterialCostByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        return Optional.ofNullable(materialCostRecordService.getSumCostByTime(agentId, customerId, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double getProductionValueByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:production", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumProductionValueByMonth))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public void clearProductionValueDayCache(String day) {
        String cacheKey = String.format("index_cache:%s:%s:production", getDeptId(), day);
        redisCache.deleteObject(cacheKey);
    }

    /**
     * 获取指定日期的产值
     *
     * @param day
     * @return
     */
    public Double getProductionValueByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:production", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumProductionValueByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double getProductionValueByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:production", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumProductionValueByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }


    private Double sumProductionValueByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getProductionValueByDay)
                .sum();

    }

    private Double sumProductionValueByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        return roundDouble(Optional.ofNullable(productionRecordService.getSumProductionByTimeRange(getAgentId(), getCustomerId(), start, end)).orElse(0.0), DECIMAL_PLACES);
    }

    private Double sumProductionValueByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        return roundDouble(Optional.ofNullable(productionRecordService.getSumProductionByTimeRange(getAgentId(), getCustomerId(), start, end)).orElse(0.0), DECIMAL_PLACES);
    }


    public Double getDewPointByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:dewPoint", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumDewPointByMonth))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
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
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumDewPointByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        // 过滤出开启了"是否压力露点统计"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsDewPointStat()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 如果没有符合条件的设备，添加-1避免SQL错误
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return Optional.ofNullable(deviceDataService.getPropertyAvg("压力露点", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 清除指定日期的末端压力缓存
     *
     * @param day 日期 (yyyy-MM-dd)
     */
    public void clearTerminalPressureDayCache(String day) {
        String cacheKey = String.format("index_cache:%s:%s:terminalPressure", getDeptId(), day);
        redisCache.deleteObject(cacheKey);
    }

    /**
     * 获取指定日期的末端压力平均值（带缓存）
     *
     * @param day 日期 (yyyy-MM-dd)
     * @return 末端压力平均值
     */
    public Double getTerminalPressureByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:terminalPressure", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumTerminalPressureByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 计算指定日期的末端压力平均值（实际计算逻辑）
     * 计算逻辑与首页看板保持一致：(工作压力/10 + 压力/10) / 2
     * 过滤条件：isTerminalPressure = '1'
     *
     * @param day 日期 (yyyy-MM-dd)
     * @return 末端压力平均值
     */
    private Double sumTerminalPressureByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        // 过滤出开启了"是否末端压力"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsTerminalPressure()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 如果没有符合条件的设备，添加-1避免SQL错误
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }

        return roundDouble((Optional.ofNullable(deviceDataService.getPropertyAvg("工作压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0) + Optional.ofNullable(deviceDataService.getPropertyAvg("压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0)) / 2.0, DECIMAL_PLACES);
    }

    /**
     * 获取指定小时的末端压力平均值（带缓存）
     *
     * @param hour 小时 (yyyy-MM-dd HH)
     * @return 末端压力平均值
     */
    public Double getTerminalPressureByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:terminalPressure", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumTerminalPressureByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 计算指定小时的末端压力平均值（实际计算逻辑）
     * 计算逻辑与首页看板保持一致：(工作压力/10 + 压力/10) / 2
     * 过滤条件：isTerminalPressure = '1'
     *
     * @param hour 小时 (yyyy-MM-dd HH)
     * @return 末端压力平均值
     */
    private Double sumTerminalPressureByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        List<Long> deviceIds = getDeviceIds();
        // 过滤出开启了"是否末端压力"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsTerminalPressure()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 如果没有符合条件的设备，添加-1避免SQL错误
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }

        return roundDouble((Optional.ofNullable(deviceDataService.getPropertyAvg("工作压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0) + Optional.ofNullable(deviceDataService.getPropertyAvg("压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0)) / 2.0, DECIMAL_PLACES);
    }

    /**
     * 清除指定日期的进气温度缓存
     *
     * @param day 日期 (yyyy-MM-dd)
     */
    public void clearExhaustTemperatureDayCache(String day) {
        String cacheKey = String.format("index_cache:%s:%s:exhaustTemperature", getDeptId(), day);
        redisCache.deleteObject(cacheKey);
    }

    /**
     * 获取指定日期的进气温度平均值（带缓存）
     *
     * @param day 日期 (yyyy-MM-dd)
     * @return 进气温度平均值
     */
    public Double getExhaustTemperatureByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:exhaustTemperature", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumExhaustTemperatureByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 计算指定日期的进气温度平均值（实际计算逻辑）
     *
     * @param day 日期 (yyyy-MM-dd)
     * @return 进气温度平均值
     */
    private Double sumExhaustTemperatureByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceDataService.getPropertyAvg("进气温度", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double getDewPointByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:dewPoint", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumDewPointByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumDewPointByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByDay)
                .average()
                .orElse(0.0);
    }

    private Double sumDewPointByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        List<Long> deviceIds = getDeviceIds();
        // 过滤出开启了"是否压力露点统计"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsDewPointStat()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 如果没有符合条件的设备，添加-1避免SQL错误
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return Optional.ofNullable(deviceDataService.getPropertyAvg("压力露点", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 获取指定小时的进气温度平均值（带缓存）
     *
     * @param hour 小时 (yyyy-MM-dd HH)
     * @return 进气温度平均值
     */
    public Double getExhaustTemperatureByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:exhaustTemperature", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumExhaustTemperatureByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 计算指定小时的进气温度平均值（实际计算逻辑）
     *
     * @param hour 小时 (yyyy-MM-dd HH)
     * @return 进气温度平均值
     */
    private Double sumExhaustTemperatureByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceDataService.getPropertyAvg("进气温度", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 获取指定月份的进气温度平均值（带缓存）
     *
     * @param month 月份 (yyyy-MM)
     * @return 进气温度平均值
     */
    public Double getExhaustTemperatureByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:exhaustTemperature", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumExhaustTemperatureByMonth))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 计算指定月份的进气温度平均值（实际计算逻辑 - 并行计算）
     *
     * @param month 月份 (yyyy-MM)
     * @return 进气温度平均值
     */
    private Double sumExhaustTemperatureByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        // 获取安全上下文用于并行流
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getExhaustTemperatureByDay)
                .average()
                .orElse(0.0);
    }

    public Double getAirReactByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:dewPoint", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumAirReactByMonth))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public void clearAirReactDayCache(String day) {
        String cacheKey = String.format("index_cache:%s:%s:dewPoint", getDeptId(), day);
        redisCache.deleteObject(cacheKey);
    }


    public Double getAirCompressorByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:airCompressor", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumAirCompressorByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }


    private Double sumAirCompressorByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        BsDevice query = new BsDevice();
        query.setIsAirPowerCost("1");
        List<Long> deviceIds = getDeviceIds(query);
        Double airCost = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, start, end))
                .orElse(0.0);
        query = new BsDevice();
        query.setIsDryerFlow("1");
        deviceIds = getDeviceIds(query);
        Double dryCost = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, start, end))
                .orElse(0.0);
        return roundDouble(airCost + dryCost, DECIMAL_PLACES);
    }

    /**
     * 获取指定日期的平均再生气耗
     *
     * @param day
     * @return
     */
    public Double getAirReactByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:airReact", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumAirReactByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double getAirReactByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:airReact", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumAirReactByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumAirReactByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::sumAirReactByDay)
                .average()
                .orElse(0.0);
    }

    private Double sumAirReactByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceDataService.getPropertyAvg("再生气耗", deviceIds, start, end, 10000000, 0))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumAirReactByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceDataService.getPropertyAvg("再生气耗", deviceIds, start, end, 10000000, 0))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double getElectricityBillByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:electricityBill", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumElectricityBillByMonth))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumElectricityBillByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityBillByHour)
                .sum();
    }

    /**
     * 获取指定日期的电费
     *
     * @param day
     * @return
     */
    public Double getElectricityBillByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:electricityBill", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumElectricityBillByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }


    private Double sumElectricityBillByDay(String day) {
        BsElectricityTariff electricityTariffBelong = electricityTariffService.getElectricityTariffBelong(getAgentId(), getCustomerId());
        String tieredConfig = electricityTariffBelong.getTieredConfig();
        if (StringUtils.isEmpty(tieredConfig)) {
            return 0.0;
        }
        JSONArray tieredArray = JSONArray.parseArray(tieredConfig);
        double totalCost = 0.0;
        for (Object item : tieredArray) {
            JSONObject tiered = JSONObject.from(item);
            String start = day + " " + tiered.getString("startTime") + ":00";
            String end = day + " " + tiered.getString("endTime") + ":00";
            double price = tiered.getDouble("price");
            BsDevice query = new BsDevice();
            query.setIsTotalPowerCost("1");
            List<Long> deviceIds = getDeviceIds(query);
            Long customerId = getCustomerId();
            Long agentId = getAgentId();
            Double handleCost = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, start, end))
                    .orElse(0.0);
            Double purchaseCost = Optional.ofNullable(
                            deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, start, end))
                    .orElse(0.0);
            totalCost = totalCost + (handleCost + purchaseCost) * price;
        }
        return roundDouble(totalCost, DECIMAL_PLACES);
    }

    public Double getElectricityBillByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:electricityBill", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumElectricityBillByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumElectricityBillByHour(String hour) {
        BsElectricityTariff electricityTariffBelong = electricityTariffService.getElectricityTariffBelong(getAgentId(), getCustomerId());
        String tieredConfig = electricityTariffBelong.getTieredConfig();
        if (StringUtils.isEmpty(tieredConfig)) {
            return 0.0;
        }

        JSONArray tieredArray = JSONArray.parseArray(tieredConfig);
        double totalCost = 0.0;

        // hour 格式: "yyyy-MM-dd HH", 例如 "2025-11-04 08"
        // 提取日期部分和小时部分
        String datePrefix = hour.substring(0, 11); // "2025-11-04 "
        String hourPart = hour.substring(11); // "08"

        // 当前小时的时间范围: HH:00 到 HH:59
        String hourStartTime = hourPart + ":00"; // "08:00"
        String hourEndTime = hourPart + ":59"; // "08:59"

        for (Object item : tieredArray) {
            JSONObject tiered = JSONObject.from(item);
            String zoneStartTime = tiered.getString("startTime"); // 例如 "06:00"
            String zoneEndTime = tiered.getString("endTime");     // 例如 "21:00"
            double price = tiered.getDouble("price");

            // 计算时间范围的交集
            TimeRange intersection = calculateTimeIntersection(hourStartTime, hourEndTime, zoneStartTime, zoneEndTime);

            // 如果没有交集，跳过当前时区
            if (intersection == null) {
                continue;
            }

            // 构建完整的查询时间范围
            String start = datePrefix + intersection.start + ":00"; // "2025-11-04 08:00:00"
            String end = datePrefix + intersection.end + ":59";     // "2025-11-04 08:59:59"

            // 查询设备和电耗数据
            BsDevice query = new BsDevice();
            query.setIsTotalPowerCost("1");
            List<Long> deviceIds = getDeviceIds(query);
            Long customerId = getCustomerId();
            Long agentId = getAgentId();

            Double handleCost = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, start, end))
                    .orElse(0.0);
            Double purchaseCost = Optional.ofNullable(
                            deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, start, end))
                    .orElse(0.0);

            // 累加当前时区的电费
            totalCost = totalCost + (handleCost + purchaseCost) * price;
        }

        return roundDouble(totalCost, DECIMAL_PLACES);
    }

    /**
     * 时间范围类，用于表示 HH:mm 格式的时间范围
     */
    private static class TimeRange {
        String start; // HH:mm 格式
        String end;   // HH:mm 格式

        TimeRange(String start, String end) {
            this.start = start;
            this.end = end;
        }
    }

    /**
     * 计算两个时间范围的交集
     *
     * @param hourStart 小时开始时间，格式 "HH:mm"，例如 "08:00"
     * @param hourEnd   小时结束时间，格式 "HH:mm"，例如 "08:59"
     * @param zoneStart 时区开始时间，格式 "HH:mm"，例如 "06:00"
     * @param zoneEnd   时区结束时间，格式 "HH:mm"，例如 "21:00" 或 "24:00"
     * @return 交集时间范围，如果没有交集返回 null
     */
    private TimeRange calculateTimeIntersection(String hourStart, String hourEnd, String zoneStart, String zoneEnd) {
        // 将时间转换为分钟数进行比较
        int hourStartMin = timeToMinutes(hourStart);
        int hourEndMin = timeToMinutes(hourEnd);
        int zoneStartMin = timeToMinutes(zoneStart);
        int zoneEndMin = timeToMinutes(zoneEnd);

        // 处理 24:00 的特殊情况
        if (zoneEndMin == 1440) { // 24:00 = 24*60 = 1440
            zoneEndMin = 1439; // 转换为 23:59
        }

        // 判断是否有交集（前闭后开原则）
        // 无交集的情况：hourEnd < zoneStart 或 hourStart >= zoneEnd
        if (hourEndMin < zoneStartMin || hourStartMin >= zoneEndMin) {
            return null; // 没有交集
        }

        // 计算交集的开始和结束时间
        int intersectionStart = Math.max(hourStartMin, zoneStartMin);
        int intersectionEnd = Math.min(hourEndMin, zoneEndMin);

        // 将分钟数转换回 HH:mm 格式
        String startTime = minutesToTime(intersectionStart);
        String endTime = minutesToTime(intersectionEnd);

        return new TimeRange(startTime, endTime);
    }

    /**
     * 将 HH:mm 格式的时间转换为分钟数
     *
     * @param time 时间字符串，格式 "HH:mm"
     * @return 从 00:00 开始的分钟数
     */
    private int timeToMinutes(String time) {
        String[] parts = time.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        return hours * 60 + minutes;
    }

    /**
     * 将分钟数转换为 HH:mm 格式的时间
     *
     * @param minutes 从 00:00 开始的分钟数
     * @return 时间字符串，格式 "HH:mm"
     */
    private String minutesToTime(int minutes) {
        int hours = minutes / 60;
        int mins = minutes % 60;
        return String.format("%02d:%02d", hours, mins);
    }

    public Double getElectricityCostByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:electricityCost", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumElectricityCostByMonth))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumElectricityCostByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByHour)
                .sum();
    }

    public void clearElectricityCostDayCache(String day) {
        String cacheKey = String.format("index_cache:%s:%s:electricityCost", getDeptId(), day);
        redisCache.deleteObject(cacheKey);
    }


    /**
     * 获取指定日期的电耗
     *
     * @param day YYYY-MM-DD
     * @return
     */
    public Double getElectricityCostByDay(String day) {
        String cacheKey = String.format("index_cache:%s:%s:electricityCost", getDeptId(), day);
        return Optional.ofNullable(handleCacheDay(day, cacheKey, this::sumElectricityCostByDay))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumElectricityCostByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        BsDevice deviceQuery = new BsDevice();
        BsDevice query = new BsDevice();
        query.setIsTotalPowerCost("1");
        List<Long> deviceIds = getDeviceIds(query);
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        Double handleCost = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, start, end))
                .orElse(0.0);
        Double purchaseCost = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, start, end))
                .orElse(0.0);
        return roundDouble(handleCost + purchaseCost, DECIMAL_PLACES);
    }

    public Double getElectricityCostByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:electricityCost", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumElectricityCostByHour)).orElse(0.0);
    }

    private Double sumElectricityCostByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        BsDevice query = new BsDevice();
        query.setIsTotalPowerCost("1");
        List<Long> deviceIds = getDeviceIds(query);
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        Double handleCost = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, start, end))
                .orElse(0.0);
        Double purchaseCost = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, start, end))
                .orElse(0.0);
        return roundDouble(handleCost + purchaseCost, DECIMAL_PLACES);
    }

    /**
     * 获取指定15分钟时间段的电耗
     *
     * @param minute15 格式为 "yyyy-MM-dd HH:mm"，分钟部分为 00、15、30、45
     * @return 电耗值
     */
    public Double getElectricityCostByMinute15(String minute15) {
        String cacheKey = String.format("index_cache:%s:%s:electricityCost", getDeptId(), minute15);
        return Optional.ofNullable(handleCacheMinute15(minute15, cacheKey, this::sumElectricityCostByMinute15)).orElse(0.0);
    }

    private Double sumElectricityCostByMinute15(String minute15) {
        // minute15 格式为 "yyyy-MM-dd HH:mm"，例如 "2025-11-28 00:00"
        String start = minute15 + ":00";
        // 计算结束时间：加14分59秒
        String end = calculateMinute15End(minute15);
        BsDevice query = new BsDevice();
        query.setIsTotalPowerCost("1");
        List<Long> deviceIds = getDeviceIds(query);
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        Double handleCost = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, start, end))
                .orElse(0.0);
        Double purchaseCost = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, start, end))
                .orElse(0.0);
        return roundDouble(handleCost + purchaseCost, DECIMAL_PLACES);
    }

    /**
     * 计算15分钟时间段的结束时间
     * 例如：输入 "2025-11-28 00:00" 返回 "2025-11-28 00:14:59"
     */
    private String calculateMinute15End(String minute15) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Date startDate = sdf.parse(minute15);
            Calendar cal = Calendar.getInstance();
            cal.setTime(startDate);
            cal.add(Calendar.MINUTE, 14);
            cal.add(Calendar.SECOND, 59);
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(cal.getTime());
        } catch (Exception e) {
            // 解析失败时返回默认值
            return minute15 + ":59";
        }
    }

    /**
     * 处理15分钟级别的缓存
     */
    private Double handleCacheMinute15(String minute15, String cacheKey, java.util.function.Function<String, Double> calculator) {
        // 检查是否是当前15分钟时间段
        String currentMinute15 = getCurrentMinute15();
        if (minute15.equals(currentMinute15)) {
            // 当前时间段不缓存，直接计算
            return calculator.apply(minute15);
        }
        // 历史时间段使用缓存
        Double cachedValue = redisCache.getCacheObject(cacheKey);
        if (cachedValue != null) {
            return cachedValue;
        }
        Double value = calculator.apply(minute15);
        if (value != null) {
            // 缓存1小时
            redisCache.setCacheObject(cacheKey, value, 1, TimeUnit.HOURS);
        }
        return value;
    }

    /**
     * 获取当前15分钟时间段的字符串表示
     */
    private String getCurrentMinute15() {
        Calendar cal = Calendar.getInstance();
        int minute = cal.get(Calendar.MINUTE);
        int alignedMinute = (minute / 15) * 15;
        cal.set(Calendar.MINUTE, alignedMinute);
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(cal.getTime());
    }

    /**
     * 获取指定15分钟时间段的水耗
     *
     * @param minute15 格式为 "yyyy-MM-dd HH:mm"，分钟部分为 00、15、30、45
     * @return 水耗值
     */
    public Double getWaterCostByMinute15(String minute15) {
        String cacheKey = String.format("index_cache:%s:%s:waterCost", getDeptId(), minute15);
        return Optional.ofNullable(handleCacheMinute15(minute15, cacheKey, this::sumWaterCostByMinute15))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumWaterCostByMinute15(String minute15) {
        String start = minute15 + ":00";
        String end = calculateMinute15End(minute15);
        List<Long> deviceIds = getDeviceIds();
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        Double handleCost = Optional.ofNullable(waterCostService.sumWaterCost(agentId, customerId, start, end))
                .orElse(0.0);
        Double purchaseCost = Optional.ofNullable(deviceDataService.getPropertyDiff("总用水量", deviceIds, start, end))
                .orElse(0.0);
        return roundDouble(handleCost + purchaseCost, DECIMAL_PLACES);
    }

    /**
     * 获取指定15分钟时间段的气耗
     *
     * @param minute15 格式为 "yyyy-MM-dd HH:mm"，分钟部分为 00、15、30、45
     * @return 气耗值
     */
    public Double getGasCostByMinute15(String minute15) {
        String cacheKey = String.format("index_cache:%s:%s:gasCost", getDeptId(), minute15);
        return Optional.ofNullable(handleCacheMinute15(minute15, cacheKey, this::sumGasCostByMinute15))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumGasCostByMinute15(String minute15) {
        String start = minute15 + ":00";
        String end = calculateMinute15End(minute15);
        BsDevice query = new BsDevice();
        query.setIsTotalFlow("1");
        List<Long> deviceIds = getDeviceIds(query);
        return Optional.ofNullable(deviceDataService.getPropertyDiff("累积流量", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 获取指定15分钟时间段的压力露点
     *
     * @param minute15 格式为 "yyyy-MM-dd HH:mm"，分钟部分为 00、15、30、45
     * @return 压力露点值
     */
    public Double getDewPointByMinute15(String minute15) {
        String cacheKey = String.format("index_cache:%s:%s:dewPoint", getDeptId(), minute15);
        return Optional.ofNullable(handleCacheMinute15(minute15, cacheKey, this::sumDewPointByMinute15))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumDewPointByMinute15(String minute15) {
        String start = minute15 + ":00";
        String end = calculateMinute15End(minute15);
        List<Long> deviceIds = getDeviceIds();
        // 过滤出开启了"是否压力露点统计"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsDewPointStat()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 如果没有符合条件的设备，添加-1避免SQL错误
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return Optional.ofNullable(deviceDataService.getPropertyAvg("压力露点", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 获取指定15分钟时间段的排气压力
     *
     * @param minute15 格式为 "yyyy-MM-dd HH:mm"，分钟部分为 00、15、30、45
     * @return 排气压力值
     */
    public Double getAirSupplierByMinute15(String minute15) {
        String cacheKey = String.format("index_cache:%s:%s:airSupplier", getDeptId(), minute15);
        return Optional.ofNullable(handleCacheMinute15(minute15, cacheKey, this::sumAirSupplierByMinute15))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumAirSupplierByMinute15(String minute15) {
        String start = minute15 + ":00";
        String end = calculateMinute15End(minute15);
        List<Long> deviceIds = getDeviceIds();
        // 过滤出开启了"是否排气压力"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsExhaustPressure()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 如果没有符合条件的设备，添加-1避免SQL错误
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return roundDouble((Optional.ofNullable(deviceDataService.getPropertyAvg("工作压力", deviceIds, start, end))
                .orElse(0.0) / 10 + Optional.ofNullable(deviceDataService.getPropertyAvg("压力", deviceIds, start, end))
                .orElse(0.0) / 10) / 2, DECIMAL_PLACES);
    }

    /**
     * 获取指定15分钟时间段的排气温度
     *
     * @param minute15 格式为 "yyyy-MM-dd HH:mm"，分钟部分为 00、15、30、45
     * @return 排气温度值
     */
    public Double getExhaustTemperatureByMinute15(String minute15) {
        String cacheKey = String.format("index_cache:%s:%s:exhaustTemperature", getDeptId(), minute15);
        return Optional.ofNullable(handleCacheMinute15(minute15, cacheKey, this::sumExhaustTemperatureByMinute15))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumExhaustTemperatureByMinute15(String minute15) {
        String start = minute15 + ":00";
        String end = calculateMinute15End(minute15);
        List<Long> deviceIds = getDeviceIds();
        return Optional.ofNullable(deviceDataService.getPropertyAvg("进气温度", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    /**
     * 获取指定15分钟时间段的末端压力
     *
     * @param minute15 格式为 "yyyy-MM-dd HH:mm"，分钟部分为 00、15、30、45
     * @return 末端压力值
     */
    public Double getTerminalPressureByMinute15(String minute15) {
        String cacheKey = String.format("index_cache:%s:%s:terminalPressure", getDeptId(), minute15);
        return Optional.ofNullable(handleCacheMinute15(minute15, cacheKey, this::sumTerminalPressureByMinute15))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumTerminalPressureByMinute15(String minute15) {
        String start = minute15 + ":00";
        String end = calculateMinute15End(minute15);
        List<Long> deviceIds = getDeviceIds();
        // 过滤出开启了"是否末端压力"开关的设备
        deviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsTerminalPressure()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 如果没有符合条件的设备，添加-1避免SQL错误
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return roundDouble((Optional.ofNullable(deviceDataService.getPropertyAvg("工作压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0) + Optional.ofNullable(deviceDataService.getPropertyAvg("压力", deviceIds, start, end))
                .map(v -> v / 10.0)
                .orElse(0.0)) / 2.0, DECIMAL_PLACES);
    }

    /**
     * 获取指定15分钟时间段的电费
     *
     * @param minute15 格式为 "yyyy-MM-dd HH:mm"，分钟部分为 00、15、30、45
     * @return 电费值
     */
    public Double getElectricityBillByMinute15(String minute15) {
        String cacheKey = String.format("index_cache:%s:%s:electricityBill", getDeptId(), minute15);
        return Optional.ofNullable(handleCacheMinute15(minute15, cacheKey, this::sumElectricityBillByMinute15))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumElectricityBillByMinute15(String minute15) {
        String start = minute15 + ":00";
        String end = calculateMinute15End(minute15);
        BsDevice query = new BsDevice();
        query.setIsTotalPowerCost("1");
        List<Long> deviceIds = getDeviceIds(query);
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        // 获取手动录入的电费
        Double handleCost = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, start, end))
                .orElse(0.0);
        // 获取设备采集的电量
        Double purchaseCost = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, start, end))
                .orElse(0.0);
        // 获取电价
        Double electricityPrice = getElectricityPriceByMinute15(minute15);
        return roundDouble(handleCost + purchaseCost * electricityPrice, DECIMAL_PLACES);
    }

    /**
     * 根据时间获取电价（基于分时电价配置）
     * @param minute15 格式为 "yyyy-MM-dd HH:mm"
     * @return 电价
     */
    private Double getElectricityPriceByMinute15(String minute15) {
        try {
            BsElectricityTariff electricityTariffBelong = electricityTariffService.getElectricityTariffBelong(getAgentId(), getCustomerId());
            if (electricityTariffBelong == null) {
                return 0.0;
            }
            String tieredConfig = electricityTariffBelong.getTieredConfig();
            if (StringUtils.isEmpty(tieredConfig)) {
                return 0.0;
            }

            JSONArray tieredArray = JSONArray.parseArray(tieredConfig);
            // minute15 格式: "yyyy-MM-dd HH:mm", 例如 "2025-11-04 08:15"
            // 提取时间部分
            String timePart = minute15.substring(11); // "08:15"

            for (Object item : tieredArray) {
                JSONObject tiered = JSONObject.from(item);
                String zoneStartTime = tiered.getString("startTime"); // 例如 "06:00"
                String zoneEndTime = tiered.getString("endTime");     // 例如 "21:00"
                double price = tiered.getDouble("price");

                // 检查当前时间是否在该时区内
                if (isTimeInRange(timePart, zoneStartTime, zoneEndTime)) {
                    return price;
                }
            }
            return 0.0;
        } catch (Exception e) {
            // 解析失败时返回默认电价0
            return 0.0;
        }
    }

    /**
     * 判断时间是否在指定范围内
     */
    private boolean isTimeInRange(String time, String startTime, String endTime) {
        // 将时间转换为分钟数进行比较
        int timeMinutes = parseTimeToMinutes(time);
        int startMinutes = parseTimeToMinutes(startTime);
        int endMinutes = parseTimeToMinutes(endTime);

        if (startMinutes <= endMinutes) {
            // 正常时间范围，如 06:00 - 21:00
            return timeMinutes >= startMinutes && timeMinutes <= endMinutes;
        } else {
            // 跨午夜时间范围，如 21:00 - 06:00
            return timeMinutes >= startMinutes || timeMinutes <= endMinutes;
        }
    }

    /**
     * 将时间字符串转换为分钟数
     */
    private int parseTimeToMinutes(String time) {
        String[] parts = time.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        return hours * 60 + minutes;
    }

    public void clearWaterCostDayCache(String day) {
        String cacheKey = String.format("index_cache:%s:%s:waterCost", getDeptId(), day);
        redisCache.deleteObject(cacheKey);
    }

    public Double getWaterCostByMonth(String month) {
        String cacheKey = String.format("index_cache:%s:%s:waterCost", getDeptId(), month);
        return Optional.ofNullable(handleCacheMonth(month, cacheKey, this::sumWaterCostByMonth))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumWaterCostByMonth(String month) {
        List<String> daysOfMonth = getDaysOfMonthUntilCurrent(month);
        Authentication authentication = SecurityUtils.getAuthentication();
        return daysOfMonth.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByDay)
                .sum();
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
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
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
        return roundDouble(handleCost + purchaseCost, DECIMAL_PLACES);
    }

    public Double getWaterCostByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:waterCost", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumWaterCostByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    private Double sumWaterCostByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        List<Long> deviceIds = getDeviceIds();
        Long customerId = getCustomerId();
        Long agentId = getAgentId();
        Double handleCost = Optional.ofNullable(waterCostService.sumWaterCost(agentId, customerId, start, end))
                .orElse(0.0);
        Double purchaseCost = Optional.ofNullable(deviceDataService.getPropertyDiff("总用水量", deviceIds, start, end))
                .orElse(0.0);
        return roundDouble(handleCost + purchaseCost, DECIMAL_PLACES);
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
                .map(v -> roundDouble(v, DECIMAL_PLACES))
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

    public void clearGasCostDayCache(String day) {
        String cacheKey = String.format("index_cache:%s:%s:gasCost", getDeptId(), day);
        redisCache.deleteObject(cacheKey);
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
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double sumGasCostByDay(String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";
        BsDevice query = new BsDevice();
        query.setIsTotalFlow("1");
        List<Long> deviceIds = getDeviceIds(query);
        return Optional.ofNullable(deviceDataService.getPropertyDiff("累积流量", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double getGasCostByHour(String hour) {
        String cacheKey = String.format("index_cache:%s:%s:gasCost", getDeptId(), hour);
        return Optional.ofNullable(handleCacheHour(hour, cacheKey, this::sumGasCostByHour))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public Double sumGasCostByHour(String hour) {
        String start = hour + ":00:00";
        String end = hour + ":59:59";
        BsDevice query = new BsDevice();
        query.setIsTotalFlow("1");
        List<Long> deviceIds = getDeviceIds(query);
        return Optional.ofNullable(deviceDataService.getPropertyDiff("累积流量", deviceIds, start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
    }

    public List<Long> getDeviceIds(BsDevice deviceQuery) {
        if (deviceQuery == null) {
            deviceQuery = new BsDevice();
        }
        List<Long> deviceIds;
        deviceQuery.setCustomerId(getCustomerId());
        deviceQuery.setAgentId(getAgentId());
        deviceIds = Optional.ofNullable(deviceService.getBelongDeviceIds(deviceQuery)).orElseGet(ArrayList::new);
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return deviceIds;
    }

    public List<Long> getDeviceIds() {
        return getDeviceIds(null);
    }

    public List<Long> getLiftUseDeviceIds() {
        return getDeviceIdsByType("0");
    }

    public List<Long> getOfficeUseDeviceIds() {
        return getDeviceIdsByType("1");
    }

    public List<Long> getProductionUseDeviceIds() {
        return getDeviceIdsByType("2");
    }

    public List<Long> getDeviceIdsByType(String type) {
        Long deptId = getDeptId();
        String cacheKey = String.format("index_cache:%s:%s", deptId, type);
        List<Long> deviceIds = redisCache.getCacheObject(cacheKey);
        if (deviceIds != null) {
            return deviceIds;
        }
        BsDevice deviceQuery = new BsDevice();
        deviceQuery.setCustomerId(getCustomerId());
        deviceQuery.setAgentId(getAgentId());
        deviceQuery.setElectricityType(type);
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


    public Long getDeptId() {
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
     * @param month
     * @param cacheKey
     * @param handleStatistic
     * @param <T>
     * @return
     */
    private <T> T handleCacheMonth(@Nonnull String month, @Nonnull String cacheKey, @Nonnull HandleStatistic<T> handleStatistic) {
        return handleCache(month, "yyyy-MM", cacheKey, handleStatistic);
    }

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
        return handleCache(day, "yyyy-MM-dd", cacheKey, handleStatistic);
    }

    /**
     * 处理缓存逻辑
     *
     * @param hour
     * @param cacheKey
     * @param handleStatistic
     * @param <T>
     * @return
     */
    private <T> T handleCacheHour(@Nonnull String hour, @Nonnull String cacheKey, @Nonnull HandleStatistic<T> handleStatistic) {
        return handleCache(hour, "yyyy-MM-dd HH", cacheKey, handleStatistic);
    }


    private <T> T handleCache(@Nonnull String date, @Nonnull String format, @Nonnull String cacheKey, @Nonnull HandleStatistic<T> handleStatistic) {
        if (date.equals(DateUtils.parseDateToStr(format, new Date()))) {
            String currentCacheKey = cacheKey + ":current";
            T cost = redisCache.getCacheObject(currentCacheKey);
            if (cost != null) {
                return cost;
            }
            cost = handleStatistic.handle(date);
            if (cost != null) {
                redisCache.setCacheObject(currentCacheKey, cost, 1, TimeUnit.MINUTES);
            }
            return cost;
        } else {
            T cacheCost = redisCache.getCacheObject(cacheKey);
            if (cacheCost != null) {
                return cacheCost;
            } else {
                T cost = concurrentSum(date, cacheKey, handleStatistic);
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
                Thread.currentThread().interrupt(); // 重置中断状态
                throw new RuntimeException("获取运算结果时出错", e);
            } finally {
                computationCache.remove(cacheKey);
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
            } finally {
                computationCache.remove(cacheKey);
            }
        });
        CompletableFuture<?> existingFuture = computationCache.putIfAbsent(cacheKey, newFuture);
        if (existingFuture != null) {
            // 如果其他线程已经创建了任务，使用已有任务
            try {
                return (T) existingFuture.get();
            } catch (InterruptedException | ExecutionException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("获取缓存结果时出错", e);
            } finally {
                computationCache.remove(cacheKey);
            }
        }

        // 使用新创建的任务并等待结果
        try {
            return (T) newFuture.get();
        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("计算日期序列时出错", e);
        } finally {
            computationCache.remove(cacheKey);
        }
    }


    public interface HandleStatistic<T> {
        T handle(String day);
    }

    /**
     * 生成两个日期之间的小时时间序列（可指定格式）
     *
     * @param start  开始时间
     * @param end    结束时间
     * @param format 时间格式（如："yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:00"等）
     * @return 小时时间序列的字符串列表
     */
    public static List<String> parseTimeRange2HourSerial(Date start, Date end, String format) {
        List<String> timeSeries = new ArrayList<>();

        // 验证输入参数
        if (start == null || end == null) {
            throw new IllegalArgumentException("开始时间和结束时间不能为null");
        }

        if (start.after(end)) {
            throw new IllegalArgumentException("开始时间不能晚于结束时间");
        }

        // 设置日期时间格式化器
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);

        // 将Date转换为LocalDateTime
        LocalDateTime startDateTime = start.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime endDateTime = end.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();

        // 将开始时间对齐到整点小时
        LocalDateTime currentHour = startDateTime.withMinute(0).withSecond(0).withNano(0);

        // 如果开始时间不是整点，则从下一个整点小时开始
        if (startDateTime.getMinute() > 0 || startDateTime.getSecond() > 0 || startDateTime.getNano() > 0) {
            currentHour = currentHour.plusHours(1);
        }

        // 生成时间序列
        while (!currentHour.isAfter(endDateTime)) {
            timeSeries.add(currentHour.format(formatter));
            currentHour = currentHour.plusHours(1);
        }

        return timeSeries;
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
     * 生成两个日期之间的15分钟时间序列
     *
     * @param start 开始时间
     * @param end   结束时间
     * @return 15分钟时间序列的字符串列表，格式为 "yyyy-MM-dd HH:mm"
     */
    public static List<String> parseTimeRange2Minute15Serial(Date start, Date end) {
        List<String> timeSeries = new ArrayList<>();

        // 验证输入参数
        if (start == null || end == null) {
            throw new IllegalArgumentException("开始时间和结束时间不能为null");
        }

        if (start.after(end)) {
            throw new IllegalArgumentException("开始时间不能晚于结束时间");
        }

        // 设置日期时间格式化器
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        // 将Date转换为LocalDateTime
        LocalDateTime startDateTime = start.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime endDateTime = end.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();

        // 将开始时间对齐到15分钟边界（0、15、30、45）
        int minute = startDateTime.getMinute();
        int alignedMinute = (minute / 15) * 15;
        LocalDateTime currentTime = startDateTime.withMinute(alignedMinute).withSecond(0).withNano(0);

        // 如果对齐后的时间早于开始时间，则移动到下一个15分钟边界
        if (currentTime.isBefore(startDateTime)) {
            currentTime = currentTime.plusMinutes(15);
        }

        // 生成时间序列
        while (!currentTime.isAfter(endDateTime)) {
            timeSeries.add(currentTime.format(formatter));
            currentTime = currentTime.plusMinutes(15);
        }

        return timeSeries;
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


    public List<String> getLastWeek() {
        List<String> lastWeekDates = new ArrayList<>();
        // 解析当前日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate today = LocalDate.now();

        // 获取上一周的同一日
        LocalDate lastWeekSameDay = today.minusWeeks(1);

        // 获取上一周的周一
        LocalDate monday = lastWeekSameDay.with(DayOfWeek.MONDAY);

        // 获取上一周的周日
        LocalDate sunday = lastWeekSameDay.with(DayOfWeek.SUNDAY);

        // 生成从周一到周日的所有日期字符串
        LocalDate date = monday;
        while (!date.isAfter(sunday)) {
            lastWeekDates.add(date.format(formatter));
            date = date.plusDays(1);
        }
        return lastWeekDates;
    }


    public List<String> getCurrentWeek() {
        List<String> weekDates = new ArrayList<>();
        // 解析当前日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date = LocalDate.now();

        // 获取本周的周一
        LocalDate monday = date.with(DayOfWeek.MONDAY);

        // 获取本周的周日
        LocalDate sunday = date.with(DayOfWeek.SUNDAY);

        // 生成从周一到周日的所有日期字符串
        LocalDate current = monday;
        while (!current.isAfter(sunday) && !current.isAfter(date)) {
            weekDates.add(current.format(formatter));
            current = current.plusDays(1);
        }
        return weekDates;
    }

    public List<String> getCurrentSeasonLastYear() {
        List<String> quarterMonths = new ArrayList<>();
        // 解析当前日期
        LocalDate today = LocalDate.now();

        // 获取当前月份
        int currentMonth = today.getMonthValue();

        // 计算季度开始月份
        int quarterStartMonth = ((currentMonth - 1) / 3) * 3 + 1;

        // 计算季度结束月份
        int quarterEndMonth = quarterStartMonth + 2;

        // 生成上一年同一季度的所有月份字符串
        int lastYear = today.getYear() - 1;
        for (int month = quarterStartMonth; month <= quarterEndMonth; month++) {
            YearMonth yearMonth = YearMonth.of(lastYear, month);
            quarterMonths.add(yearMonth.format(DateTimeFormatter.ofPattern("yyyy-MM")));
        }
        return quarterMonths;
    }

    public List<String> getLastSeason() {
        List<String> quarterMonths = new ArrayList<>();

        // 解析当前日期
        LocalDate today = LocalDate.now();

        // 获取当前月份
        int currentMonth = today.getMonthValue();

        // 计算上一季度的开始月份
        int lastQuarterStartMonth = ((currentMonth - 1) / 3) * 3 + 1 - 3;

        // 调整年份和月份（如果上一季度跨年）
        int year = today.getYear();
        if (lastQuarterStartMonth < 1) {
            lastQuarterStartMonth += 12;
            year -= 1;
        }

        // 计算上一季度的结束月份
        int lastQuarterEndMonth = lastQuarterStartMonth + 2;

        // 生成上一季度的所有月份字符串
        for (int month = lastQuarterStartMonth; month <= lastQuarterEndMonth; month++) {
            YearMonth yearMonth = YearMonth.of(year, month);
            quarterMonths.add(yearMonth.format(DateTimeFormatter.ofPattern("yyyy-MM")));
        }
        return quarterMonths;
    }

    public List<String> getCurrentSeason() {
        List<String> quarterMonths = new ArrayList<>();
        // 解析当前日期
        LocalDate today = LocalDate.now();

        // 获取当前月份
        int currentMonth = today.getMonthValue();

        // 计算季度开始月份
        int quarterStartMonth = ((currentMonth - 1) / 3) * 3 + 1;

        // 计算季度结束月份
        int quarterEndMonth = quarterStartMonth + 2;

        // 生成完整季度的所有月份字符串
        for (int month = quarterStartMonth; month <= quarterEndMonth; month++) {
            YearMonth yearMonth = YearMonth.of(today.getYear(), month);
            quarterMonths.add(yearMonth.format(DateTimeFormatter.ofPattern("yyyy-MM")));
        }
        return quarterMonths;
    }

    public List<String> getCurrentYear() {
        List<String> pastMonths = new ArrayList<>();
        // 解析当前日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate today = LocalDate.now();

        // 获取当前月份
        int currentMonth = today.getMonthValue();

        // 生成从1月到当前月份的所有月份字符串
        for (int month = 1; month <= currentMonth; month++) {
            YearMonth yearMonth = YearMonth.of(today.getYear(), month);
            pastMonths.add(yearMonth.format(DateTimeFormatter.ofPattern("yyyy-MM")));
        }
        return pastMonths;
    }

    public List<String> getLastYear() {
        List<String> lastYearMonths = new ArrayList<>();
        // 解析当前日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate today = LocalDate.now();

        // 获取上一年
        int lastYear = today.getYear() - 1;

        // 生成上一年所有月份字符串
        for (int month = 1; month <= 12; month++) {
            YearMonth yearMonth = YearMonth.of(lastYear, month);
            lastYearMonths.add(yearMonth.format(DateTimeFormatter.ofPattern("yyyy-MM")));
        }
        return lastYearMonths;
    }

    public List<String> getCurrentWeekTotal() {
        List<String> weekDates = new ArrayList<>();
        // 解析当前日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date = LocalDate.now();

        // 获取本周的周一
        LocalDate monday = date.with(DayOfWeek.MONDAY);

        // 获取本周的周日
        LocalDate sunday = date.with(DayOfWeek.SUNDAY);

        // 生成从周一到周日的所有日期字符串
        LocalDate current = monday;
        while (!current.isAfter(sunday)) {
            weekDates.add(current.format(formatter));
            current = current.plusDays(1);
        }
        return weekDates;
    }

    public boolean isAfterToday(String day) {
        LocalDate now = LocalDate.now();
        LocalDate parse = LocalDate.parse(day, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        return parse.isAfter(now);
    }

    public BsCustomerInfoConfig getCustomerInfoConfig() {
        return customerInfoConfigService.selectBsCustomerInfoConfigByAuthorized(getAgentId(), getCustomerId());
    }

    /**
     * 获取缩放比例值，如果为空或小于等于0则返回默认值
     * @param scale 缩放比例
     * @param defaultValue 默认值
     * @return 有效的缩放比例
     */
    protected double getScaleOrDefault(java.math.BigDecimal scale, double defaultValue) {
        return java.util.Optional.ofNullable(scale)
                .map(java.math.BigDecimal::doubleValue)
                .filter(v -> v > 0)
                .orElse(defaultValue);
    }

    /**
     * 获取材料损耗率缩放比例（默认1）
     */
    public double getMaterialLossRateScale() {
        return getScaleOrDefault(
                java.util.Optional.ofNullable(getCustomerInfoConfig())
                        .map(BsCustomerInfoConfig::getMaterialLossRateScale).orElse(null), 1.0);
    }

    /**
     * 获取不良率缩放比例（默认10）
     */
    public double getDefectRateScale() {
        return getScaleOrDefault(
                java.util.Optional.ofNullable(getCustomerInfoConfig())
                        .map(BsCustomerInfoConfig::getDefectRateScale).orElse(null), 10.0);
    }

    /**
     * 获取单位生产能耗缩放比例（默认1）
     */
    public double getUnitEnergyCostScale() {
        return getScaleOrDefault(
                java.util.Optional.ofNullable(getCustomerInfoConfig())
                        .map(BsCustomerInfoConfig::getUnitEnergyCostScale).orElse(null), 1.0);
    }

    /**
     * 获取产值缩放比例（默认1）
     */
    public double getProductionValueScale() {
        return getScaleOrDefault(
                java.util.Optional.ofNullable(getCustomerInfoConfig())
                        .map(BsCustomerInfoConfig::getProductionValueScale).orElse(null), 1.0);
    }

    /**
     * 获取总气量缩放比例（默认1）
     */
    public double getTotalGasScale() {
        return getScaleOrDefault(
                java.util.Optional.ofNullable(getCustomerInfoConfig())
                        .map(BsCustomerInfoConfig::getTotalGasScale).orElse(null), 1.0);
    }

    /**
     * 获取故障停机时间缩放比例（默认60）
     */
    public double getDeviceStopTimeScale() {
        return getScaleOrDefault(
                java.util.Optional.ofNullable(getCustomerInfoConfig())
                        .map(BsCustomerInfoConfig::getDeviceStopTimeScale).orElse(null), 60.0);
    }

    public List<String> getLast30Days() {
        List<String> last30Days = new ArrayList<>();
        // 解析当前日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate today = LocalDate.now();

        // 生成过去三十天的日期序列（不包括今天）
        for (int i = 30; i >= 1; i--) {
            LocalDate date = today.minusDays(i);
            last30Days.add(date.format(formatter));
        }
        return last30Days;
    }

    public List<String> getLast7Days() {
        List<String> last7Days = new ArrayList<>();
        // 解析当前日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate today = LocalDate.now();

        // 生成过去七天的日期序列（包括今天）
        for (int i = 6; i >= 0; i--) {
            LocalDate date = today.minusDays(i);
            last7Days.add(date.format(formatter));
        }
        return last7Days;
    }

    // ==================== 参考值读取方法（只读缓存，由定时任务计算） ====================

    @Resource
    private EnergyReferenceCalculator referenceCalculator;

    /**
     * 获取用电参考值（只读缓存）
     * 参考值由定时任务每天凌晨计算，此方法只读取缓存
     *
     * @return 用电参考值
     */
    public Double getElectricityReference() {
        return referenceCalculator.getElectricityReference(getCustomerId(), getAgentId());
    }

    /**
     * 获取用水参考值（只读缓存）
     * 参考值由定时任务每天凌晨计算，此方法只读取缓存
     *
     * @return 用水参考值
     */
    public Double getWaterReference() {
        return referenceCalculator.getWaterReference(getCustomerId(), getAgentId());
    }

    /**
     * 获取碳排放参考值（优先读缓存，无缓存则实时计算）
     *
     * @param electricityCoe 电力碳排放系数（用于实时计算）
     * @param waterCoe       用水碳排放系数（用于实时计算）
     * @return 碳排放参考值
     */
    public Double getCarbonReference(Double electricityCoe, Double waterCoe) {
        return referenceCalculator.getCarbonReference(getCustomerId(), getAgentId(), electricityCoe, waterCoe);
    }

}
