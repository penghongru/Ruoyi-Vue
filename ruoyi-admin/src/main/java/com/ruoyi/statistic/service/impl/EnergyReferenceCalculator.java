package com.ruoyi.statistic.service.impl;

import com.ruoyi.business.basic.service.IBsElectricityCostService;
import com.ruoyi.business.basic.service.IBsWaterCostService;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 能耗参考值计算器
 * 负责计算过去30天工作日的截尾平均值
 *
 * @author ruoyi
 */
@Component
public class EnergyReferenceCalculator {

    private static final Logger LOGGER = LoggerFactory.getLogger(EnergyReferenceCalculator.class);

    /**
     * 数据有效性阈值：小于此值的数据不纳入统计
     */
    private static final double REFERENCE_DATA_THRESHOLD = 10.0;

    /**
     * 截尾比例：去除头尾各20%
     */
    private static final double TRIM_PERCENTAGE = 0.2;

    /**
     * 统计天数：过去30天
     */
    private static final int REFERENCE_DAYS = 30;

    /**
     * 小数位数
     */
    private static final int DECIMAL_PLACES = 2;

    /**
     * 缓存Key前缀
     */
    private static final String CACHE_KEY_PREFIX = "reference_cache";

    @Resource
    private RedisCache redisCache;

    @Resource
    private IBsElectricityCostService electricityCostService;

    @Resource
    private IBsWaterCostService waterCostService;

    @Resource
    private IBsDeviceService deviceService;

    @Resource
    private TDEngineDeviceDataServiceImpl deviceDataService;

    /**
     * 计算并缓存参考值
     *
     * @param customerId     终端客户ID（可为null）
     * @param agentId        代理商ID
     * @param electricityCoe 电力碳排放系数
     * @param waterCoe       用水碳排放系数
     */
    public void calculateAndCacheReference(Long customerId, Long agentId, Double electricityCoe, Double waterCoe) {
        String today = DateUtils.getDate();
        String cacheKeyPrefix = buildCacheKeyPrefix(customerId, agentId, today);

        // 获取过去30天的工作日
        List<String> workdays = getWorkdaysInPastDays(REFERENCE_DAYS);
        LOGGER.debug("[能耗参考值] 客户[{}]/代理商[{}] 过去30天共有{}个工作日",
                customerId, agentId, workdays.size());

        // 计算用电参考值
        Double electricityRef = calculateElectricityReference(customerId, agentId, workdays);
        cacheReference(cacheKeyPrefix + ":electricity", electricityRef);

        // 计算用水参考值
        Double waterRef = calculateWaterReference(customerId, agentId, workdays);
        cacheReference(cacheKeyPrefix + ":water", waterRef);

        // 计算碳排放参考值
        Double carbonRef = calculateCarbonReference(customerId, agentId, workdays, electricityCoe, waterCoe);
        cacheReference(cacheKeyPrefix + ":carbon", carbonRef);

        LOGGER.info("[能耗参考值] 客户[{}]/代理商[{}] 参考值计算完成: 用电={}, 用水={}, 碳排放={}",
                customerId, agentId, electricityRef, waterRef, carbonRef);
    }

    /**
     * 构建缓存Key前缀
     */
    private String buildCacheKeyPrefix(Long customerId, Long agentId, String date) {
        // 使用 customerId_agentId 作为唯一标识
        String identifier = (customerId != null ? customerId : "null") + "_" + agentId;
        return String.format("%s:%s:%s", CACHE_KEY_PREFIX, identifier, date);
    }

    /**
     * 缓存参考值（到次日凌晨过期）
     */
    private void cacheReference(String cacheKey, Double value) {
        long secondsUntilMidnight = calculateSecondsUntilMidnight();
        int expireSeconds = (int) Math.max(secondsUntilMidnight, 60);
        redisCache.setCacheObject(cacheKey, value, expireSeconds, TimeUnit.SECONDS);
    }

    /**
     * 计算到次日凌晨的秒数
     */
    private long calculateSecondsUntilMidnight() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime midnight = now.toLocalDate().plusDays(1).atStartOfDay();
        return Duration.between(now, midnight).getSeconds();
    }

    /**
     * 判断是否为工作日（周一到周五）
     */
    private boolean isWorkday(LocalDate date) {
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        return dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY;
    }

    /**
     * 获取过去N天的工作日列表（不包括今天）
     */
    private List<String> getWorkdaysInPastDays(int days) {
        List<String> workdays = new ArrayList<>();
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (int i = 1; i <= days; i++) {
            LocalDate date = today.minusDays(i);
            if (isWorkday(date)) {
                workdays.add(date.format(formatter));
            }
        }
        return workdays;
    }

    /**
     * 计算用电参考值
     */
    private Double calculateElectricityReference(Long customerId, Long agentId, List<String> workdays) {
        List<Double> values = workdays.stream()
                .map(day -> getElectricityCostByDay(customerId, agentId, day))
                .collect(Collectors.toList());
        return calculateTrimmedMean(values);
    }

    /**
     * 计算用水参考值
     */
    private Double calculateWaterReference(Long customerId, Long agentId, List<String> workdays) {
        List<Double> values = workdays.stream()
                .map(day -> getWaterCostByDay(customerId, agentId, day))
                .collect(Collectors.toList());
        return calculateTrimmedMean(values);
    }

    /**
     * 计算碳排放参考值
     */
    private Double calculateCarbonReference(Long customerId, Long agentId, List<String> workdays,
                                            Double electricityCoe, Double waterCoe) {
        List<Double> values = workdays.stream()
                .map(day -> {
                    Double electricity = getElectricityCostByDay(customerId, agentId, day);
                    Double water = getWaterCostByDay(customerId, agentId, day);
                    return electricityCoe * electricity + waterCoe * water;
                })
                .collect(Collectors.toList());
        return calculateTrimmedMean(values);
    }

    /**
     * 获取指定日期的用电量
     */
    private Double getElectricityCostByDay(Long customerId, Long agentId, String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";

        // 获取设备ID列表
        List<Long> deviceIds = getDeviceIds(customerId, agentId, "1");

        // 手动录入的电耗
        Double handleCost = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, start, end))
                .orElse(0.0);

        // 设备采集的电耗
        Double purchaseCost = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, start, end))
                .orElse(0.0);

        return roundDouble(handleCost + purchaseCost, DECIMAL_PLACES);
    }

    /**
     * 获取指定日期的用水量
     */
    private Double getWaterCostByDay(Long customerId, Long agentId, String day) {
        String start = day + " 00:00:00";
        String end = day + " 23:59:59";

        // 获取设备ID列表
        List<Long> deviceIds = getDeviceIds(customerId, agentId, null);

        // 手动录入的水耗
        Double handleCost = Optional.ofNullable(waterCostService.sumWaterCost(agentId, customerId, start, end))
                .orElse(0.0);

        // 设备采集的水耗
        Double purchaseCost = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("总用水量", deviceIds, start, end))
                .orElse(0.0);

        return roundDouble(handleCost + purchaseCost, DECIMAL_PLACES);
    }

    /**
     * 获取设备ID列表
     */
    private List<Long> getDeviceIds(Long customerId, Long agentId, String isTotalPowerCost) {
        BsDevice query = new BsDevice();
        query.setCustomerId(customerId);
        query.setAgentId(agentId);
        if (isTotalPowerCost != null) {
            query.setIsTotalPowerCost(isTotalPowerCost);
        }
        List<Long> deviceIds = Optional.ofNullable(deviceService.getBelongDeviceIds(query))
                .orElse(new ArrayList<>());
        if (deviceIds.isEmpty()) {
            deviceIds.add(-1L);
        }
        return deviceIds;
    }

    /**
     * 计算截尾平均数（去除最高20%和最低20%）
     */
    private Double calculateTrimmedMean(List<Double> values) {
        if (values == null || values.isEmpty()) {
            return 0.0;
        }

        // 过滤无效数据（null或小于阈值）
        List<Double> validValues = values.stream()
                .filter(v -> v != null && v >= REFERENCE_DATA_THRESHOLD)
                .sorted()
                .collect(Collectors.toList());

        if (validValues.isEmpty()) {
            return 0.0;
        }

        int size = validValues.size();

        // 如果数据量少于5条，不做截尾直接平均
        if (size < 5) {
            return roundDouble(validValues.stream()
                    .mapToDouble(Double::doubleValue)
                    .average()
                    .orElse(0.0), DECIMAL_PLACES);
        }

        // 计算需要截掉的数量（头尾各20%）
        int trimCount = (int) Math.ceil(size * TRIM_PERCENTAGE);

        // 确保截尾后至少保留1个数据
        if (trimCount * 2 >= size) {
            trimCount = (size - 1) / 2;
        }

        // 截尾后计算平均值
        return roundDouble(validValues.subList(trimCount, size - trimCount).stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0), DECIMAL_PLACES);
    }

    /**
     * 四舍五入
     */
    private Double roundDouble(Double value, int decimalPlaces) {
        if (value == null) {
            return 0.0;
        }
        double factor = Math.pow(10, decimalPlaces);
        return Math.round(value * factor) / factor;
    }

    /**
     * 前端适配系数：返回值需要除以此系数
     */
    private static final double FRONTEND_ADJUST_FACTOR = 0.7;

    // ==================== 公共读取方法 ====================

    /**
     * 获取用电参考值（优先读缓存，无缓存则实时计算）
     * 返回值已除以0.7适配前端逻辑
     */
    public Double getElectricityReference(Long customerId, Long agentId) {
        String today = DateUtils.getDate();
        String cacheKey = buildCacheKeyPrefix(customerId, agentId, today) + ":electricity";
        Double cached = redisCache.getCacheObject(cacheKey);

        if (cached == null) {
            // 缓存不存在，实时计算
            List<String> workdays = getWorkdaysInPastDays(REFERENCE_DAYS);
            cached = calculateElectricityReference(customerId, agentId, workdays);
            cacheReference(cacheKey, cached);
            LOGGER.info("[能耗参考值] 用电参考值缓存不存在，已实时计算: customerId={}, agentId={}, value={}",
                    customerId, agentId, cached);
        }

        // 除以0.7适配前端
        return roundDouble(cached / FRONTEND_ADJUST_FACTOR, DECIMAL_PLACES);
    }

    /**
     * 获取用水参考值（优先读缓存，无缓存则实时计算）
     * 返回值已除以0.7适配前端逻辑
     */
    public Double getWaterReference(Long customerId, Long agentId) {
        String today = DateUtils.getDate();
        String cacheKey = buildCacheKeyPrefix(customerId, agentId, today) + ":water";
        Double cached = redisCache.getCacheObject(cacheKey);

        if (cached == null) {
            // 缓存不存在，实时计算
            List<String> workdays = getWorkdaysInPastDays(REFERENCE_DAYS);
            cached = calculateWaterReference(customerId, agentId, workdays);
            cacheReference(cacheKey, cached);
            LOGGER.info("[能耗参考值] 用水参考值缓存不存在，已实时计算: customerId={}, agentId={}, value={}",
                    customerId, agentId, cached);
        }

        // 除以0.7适配前端
        return roundDouble(cached / FRONTEND_ADJUST_FACTOR, DECIMAL_PLACES);
    }

    /**
     * 获取碳排放参考值（优先读缓存，无缓存则实时计算）
     * 返回值已除以0.7适配前端逻辑
     *
     * @param customerId     终端客户ID
     * @param agentId        代理商ID
     * @param electricityCoe 电力碳排放系数（用于实时计算）
     * @param waterCoe       用水碳排放系数（用于实时计算）
     */
    public Double getCarbonReference(Long customerId, Long agentId, Double electricityCoe, Double waterCoe) {
        String today = DateUtils.getDate();
        String cacheKey = buildCacheKeyPrefix(customerId, agentId, today) + ":carbon";
        Double cached = redisCache.getCacheObject(cacheKey);

        if (cached == null) {
            // 缓存不存在，实时计算
            List<String> workdays = getWorkdaysInPastDays(REFERENCE_DAYS);
            cached = calculateCarbonReference(customerId, agentId, workdays, electricityCoe, waterCoe);
            cacheReference(cacheKey, cached);
            LOGGER.info("[能耗参考值] 碳排放参考值缓存不存在，已实时计算: customerId={}, agentId={}, value={}",
                    customerId, agentId, cached);
        }

        // 除以0.7适配前端
        return roundDouble(cached / FRONTEND_ADJUST_FACTOR, DECIMAL_PLACES);
    }

    /**
     * 获取碳排放参考值（无系数版本，用于只读场景）
     */
    public Double getCarbonReference(Long customerId, Long agentId) {
        String today = DateUtils.getDate();
        String cacheKey = buildCacheKeyPrefix(customerId, agentId, today) + ":carbon";
        Double cached = redisCache.getCacheObject(cacheKey);

        if (cached == null) {
            return 0.0;
        }

        // 除以0.7适配前端
        return roundDouble(cached / FRONTEND_ADJUST_FACTOR, DECIMAL_PLACES);
    }

    /**
     * 检查缓存是否存在
     */
    public boolean hasCache(Long customerId, Long agentId) {
        String today = DateUtils.getDate();
        String cacheKey = buildCacheKeyPrefix(customerId, agentId, today) + ":electricity";
        return redisCache.getCacheObject(cacheKey) != null;
    }
}
