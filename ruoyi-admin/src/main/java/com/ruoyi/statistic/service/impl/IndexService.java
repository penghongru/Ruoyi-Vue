package com.ruoyi.statistic.service.impl;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.ruoyi.business.basic.domain.BsCarbonEmission;
import com.ruoyi.business.basic.domain.BsCustomerInfoConfig;
import com.ruoyi.business.basic.service.IBsCarbonEmissionService;
import com.ruoyi.business.basic.service.IBsElectricityTariffService;
import com.ruoyi.business.basic.service.IBsWaterFeeService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class IndexService extends IndexBasicService {
    private static final Logger LOGGER = LoggerFactory.getLogger(IndexService.class);

    @Resource
    private IBsCarbonEmissionService carbonEmissionService;
    @Resource
    private IBsElectricityTariffService electricityTariffService;
    @Resource
    private IBsWaterFeeService waterFeeService;


    private final Set<String> groupOptionSet = ImmutableSet.of("hour", "day");

    public Object getDataAnalysis(Map<String, String> params) {
        long startTime = System.currentTimeMillis();

        // 参数验证
        String timeStartParam = params.get("timeStart");
        if (StringUtils.isBlank(timeStartParam)) {
            return AjaxResult.error("开始时间 timeStart 不能为空");
        }
        String timeStart = timeStartParam + " 00:00:00";
        Date startDate = DateUtils.parseDate(timeStart);

        String timeEndParam = params.get("timeEnd");
        if (StringUtils.isBlank(timeEndParam)) {
            return AjaxResult.error("结束时间 timeEnd 不能为空");
        }
        String timeEnd = timeEndParam + " 23:59:59";
        Date endDate = DateUtils.parseDate(timeEnd);

        String groupOption = params.get("groupOption");
        if (StringUtils.isBlank(groupOption)) {
            return AjaxResult.error("聚合选项 groupOption 不能为空");
        }
        if (!groupOptionSet.contains(groupOption)) {
            return AjaxResult.error("聚合选项 groupOption 必须为 hour、day 或 month");
        }

        String dataFlags = params.get("dataFlags");
        if (StringUtils.isBlank(dataFlags)) {
            return AjaxResult.error("数据标识 dataFlags 不能为空");
        }

        // 检查时间范围，对于大时间范围进行优化
        long diffInMillies = endDate.getTime() - startDate.getTime();
        long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

        // 对于30天以上的查询，强制使用天级聚合
        if (diffInDays > 7 && "hour".equals(groupOption)) {
            LOGGER.warn("时间范围超过30天（{}天），自动调整聚合粒度从小时改为天", diffInDays);
            groupOption = "day";
        }
        Long deptId = getDeptId();
        LOGGER.info("数据钻取查询：时间范围{}天，聚合粒度：{}", diffInDays, groupOption);
        // 解析数据标识并独立处理每个数据类型
        Set<String> flagSet = ImmutableSet.copyOf(dataFlags.split(","));
        ConcurrentHashMap<String, Object> result = new ConcurrentHashMap<>();
        // 获取时间序列
        final List<String> timeSerial = new ArrayList<>();
        if ("hour".equals(groupOption)) {
            timeSerial.addAll(parseTimeRange2HourSerial(startDate, endDate, "yyyy-MM-dd HH"));
        } else if ("day".equals(groupOption)) {
            timeSerial.addAll(parseTimeRange2DaySerial(startDate, endDate));
        }
        final String group = groupOption;
        // 获取登录信息
        Authentication authentication = SecurityUtils.getAuthentication();
        flagSet.stream().parallel()
                .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .forEach(dataFlag -> {
                    result.putAll(getDataDrillData(dataFlag, group, timeSerial, authentication));
                });
        return result;
    }

    public Map<String, Object> getDataDrillData(String dataFlag, String group, List<String> timeSerial, Authentication authentication) {
        ConcurrentHashMap<String, Object> result = new ConcurrentHashMap<>();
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
        switch (dataFlag) {
            case "用水量":
                List<Map<String, Object>> waterUse = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getWaterCostByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getWaterCostByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("waterUse", waterUse);
                break;
            case "用电量":
                List<Map<String, Object>> electricityUseData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getElectricityCostByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getElectricityCostByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("electricityUse", electricityUseData);
                break;
            case "用气量":
                List<Map<String, Object>> gasUseData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getGasCostByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getGasCostByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("gasUse", gasUseData);
                break;
            case "压力露点":
                List<Map<String, Object>> airPressData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getDewPointByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getDewPointByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("airPress", airPressData);
                break;
            case "供气压力":
                List<Map<String, Object>> airWorkData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getAirWorkByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getAirWorkByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                List<Map<String, Object>> airSupplierData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getAirSupplierByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getAirSupplierByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("airWork", airWorkData);
                result.put("airSupplier", airSupplierData);
                break;
            case "产值":
                List<Map<String, Object>> productionData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getProductionValueByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getProductionValueByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("production", productionData);
                break;
            case "总用水量":
                List<Map<String, Object>> totalWaterUseData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getWaterCostByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getWaterCostByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("totalWaterUse", totalWaterUseData);
                break;
            case "总用电量":
                List<Map<String, Object>> totalElectricityUseData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getElectricityCostByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getElectricityCostByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("totalElectricityUse", totalElectricityUseData);
                break;
            case "水费":
                List<Map<String, Object>> waterFeeData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", roundDouble(getWaterCostByHour(time) * waterFee, 2));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", roundDouble(getWaterCostByDay(time) * waterFee, 2));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("waterFee", waterFeeData);
                break;
            case "电费":
                List<Map<String, Object>> electricityFeeData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", roundDouble(getElectricityCostByHour(time) * electricityTariff, 2));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", roundDouble(getElectricityCostByDay(time) * electricityTariff, 2));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("electricityFee", electricityFeeData);
                break;
            case "总能耗费用":
                List<Map<String, Object>> energyCostData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", roundDouble(getWaterCostByHour(time) * waterFee + getElectricityCostByHour(time) * electricityTariff, 2));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", roundDouble(getWaterCostByDay(time) * waterFee + getElectricityCostByDay(time) * electricityTariff, 2));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("energyCost", energyCostData);
                break;
            case "碳排放量":
                List<Map<String, Object>> carbonEmissionData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", roundDouble(getWaterCostByHour(time) * waterFee * waterCoe + getElectricityCostByHour(time) * electricityTariff * electricityCoe, 2));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", roundDouble(getWaterCostByDay(time) * waterFee * waterCoe + getElectricityCostByDay(time) * electricityTariff * electricityCoe, 2));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("carbonEmission", carbonEmissionData);
                break;
            case "单位产值能耗":
                List<Map<String, Object>> unitEnergyCostData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                Double production = getProductionValueByHour(time);
                                double value;
                                if (production == 0.0) {
                                    value = 0.0;
                                } else {
                                    value = roundDouble((getWaterCostByHour(time) * waterFee + getElectricityCostByHour(time) * electricityTariff) / production, 2);
                                }
                                dataMap.put("value", value);
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                Double production = getProductionValueByDay(time);
                                double value;
                                if (production == 0.0) {
                                    value = 0.0;
                                } else {
                                    value = roundDouble((getWaterCostByDay(time) * waterFee + getElectricityCostByDay(time) * electricityTariff) / production, 2);
                                }
                                dataMap.put("value", value);
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("unitEnergyCost", unitEnergyCostData);
                break;
            case "材料损耗率":
                List<Map<String, Object>> materialLossRateData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                Double production = getProductionValueByHour(time);
                                double value;
                                if (production == 0.0) {
                                    value = 0.0;
                                } else {
                                    value = roundDouble(getMaterialCostByHour(time) / production, 2);
                                }
                                dataMap.put("value", value);
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                Double production = getProductionValueByDay(time);
                                double value;
                                if (production == 0.0) {
                                    value = 0.0;
                                } else {
                                    value = roundDouble(getMaterialCostByDay(time) / production, 2);
                                }
                                dataMap.put("value", value);
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("materialLossRate", materialLossRateData);
                break;
            case "损耗分析":
                List<Map<String, Object>> materialLossAnalysisData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getMaterialCostByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getMaterialCostByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("materialLossAnalysis", materialLossAnalysisData);
                break;
            case "非计划停机时间":
                List<Map<String, Object>> deviceStopTimeData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getDeviceStopRateByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getDeviceStopRateByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("deviceStopTime", deviceStopTimeData);
                break;
            case "报警数据":
                List<Map<String, Object>> alarmTrendData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            if ("hour".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getAlarmTrendByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("time", time);
                                dataMap.put("value", getAlarmTrendByDay(time));
                            } else {
                                dataMap.put("time", time);
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("alarmTrend", alarmTrendData);
                break;
            default:
                LOGGER.warn("未知的数据标识: {}", dataFlag);
                break;
        }
        return result;
    }

    public List<Map<String, Object>> getGasUseData() {
        // 查询水电费价格
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(getAgentId(), getCustomerId()))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        return getLast7Days().stream().map(day -> {
                    Double production = getProductionValueByDay(day);
                    Double electricityCost = getElectricityCostByDay(day);
                    Double waterCost = getWaterCostByDay(day);
                    Double gasCost = getGasCostByDay(day);
                    Double airReact = getAirReactByDay(day);
                    Double airCompressor = getAirCompressorByDay(day);
                    Double unitCost = roundDouble(production == 0.0 ? 0.0 : (electricityTariff * electricityCost + waterFee * waterCost) / production, 2);
                    return ImmutableMap.<String, Object>builder()
                            .put("time", day.substring(5))
                            .put("electricityCost", electricityCost)
                            .put("gasUse", gasCost)
                            .put("airReact", airReact)
                            .put("airCompressor", airCompressor)
                            .put("unitCost", unitCost)
                            .build();
                })
                .sorted((before, after) -> after.get("time").toString().compareTo(before.get("time").toString()))
                .collect(Collectors.toList());
    }

    public Map<String, Object> getUnitCost() {
        // 查询水电费价格
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(getAgentId(), getCustomerId()))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        List<String> days = getLast7Days();
        List<Double> unitCosts = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            Double production = getProductionValueByDay(day);
            Double electricityCost = getElectricityCostByDay(day);
            Double waterCost = getWaterCostByDay(day);
            Double unitCost = roundDouble(production == 0.0 ? 0.0 : (electricityTariff * electricityCost + waterFee * waterCost) / production, 2);
            unitCosts.add(unitCost);
        }
        return ImmutableMap.<String, Object>builder()
                .put("xAxis", days.stream().map(day -> day.substring(5)).collect(Collectors.toList()))
                .put("unitCost", unitCosts)
                .build();
    }


    public Map<String, Object> deviceRunningAnalysis() {
        // 获取时间序列
        List<String> days = getLast7Days();
        // 获取产值序列
        List<Double> productions = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                productions.add(getProductionValueByDay(day));
            } else {
                productions.add(0.0);
            }
        }
        // 获取压力露点序列
        List<Double> dewPoints = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                dewPoints.add(getDewPointByDay(day));
            } else {
                dewPoints.add(0.0);
            }
        }
        // 获取设备利用率
        List<Double> deviceRunRates = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                deviceRunRates.add(1.0 - getDeviceStopRateByDay(day));
            } else {
                deviceRunRates.add(0.0);
            }
        }
        // 获取环比数据
        Double todayDeviceRunRate = 1.0 - getDeviceStopRateByDay(DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        Double yesterdayDeviceRunRate = 1.0 - getDeviceStopRateByDay(DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1)));
        // 获取同行标杆数据
        BsCustomerInfoConfig customerInfoConfig = getCustomerInfoConfig();
        return ImmutableMap.<String, Object>builder()
                .put("todayDeviceRunRate", todayDeviceRunRate)
                .put("m2mDeviceRunRate", todayDeviceRunRate - yesterdayDeviceRunRate)
                .put("deviceRunRateStand", Optional.ofNullable(customerInfoConfig).map(BsCustomerInfoConfig::getEquipmentUtilizationStand).orElse(BigDecimal.ZERO))
                .put("xAxis", days.stream().map(day -> day.substring(5)).collect(Collectors.toList()))
                .put("productions", productions)
                .put("dewPoints", dewPoints)
                .put("deviceRunRates", deviceRunRates)
                .build();
    }

    public Map<String, Object> materialCostAnalysis() {
        // 获取时间序列
        List<String> days = getLast7Days();
        // 获取产值序列
        List<Double> productions = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                productions.add(getProductionValueByDay(day));
            } else {
                productions.add(0.0);
            }
        }
        // 获取压力露点序列
        List<Double> dewPoints = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                dewPoints.add(getDewPointByDay(day));
            } else {
                dewPoints.add(0.0);
            }
        }
        // 获取材料损耗率
        List<Double> materialLossRates = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                Double materialCost = getMaterialCostByDay(day);
                Double production = productions.get(i);
                materialLossRates.add(roundDouble(production == 0.0 ? 0.0 : materialCost / production, 2));
            } else {
                materialLossRates.add(0.0);
            }
        }
        // 获取fqc不良率
        List<Double> fqcRates = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                fqcRates.add(getFqcByDay(day));
            } else {
                fqcRates.add(0.0);
            }
        }
        // 获取环比数据
        Double todayMaterialCost = getMaterialCostByDay(DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        Double todayProduction = getMaterialCostByDay(DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1)));
        Double todayMaterialLossRate = roundDouble(todayProduction == 0.0 ? 0.0 : todayMaterialCost / todayProduction, 2);
        Double yesterdayMaterialCost = getMaterialCostByDay(DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        Double yesterdayProduction = getMaterialCostByDay(DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1)));
        Double yesterdayMaterialLossRate = roundDouble(yesterdayProduction == 0.0 ? 0.0 : yesterdayMaterialCost / yesterdayProduction, 2);
        // 获取同行标杆数据
        BsCustomerInfoConfig customerInfoConfig = getCustomerInfoConfig();
        return ImmutableMap.<String, Object>builder()
                .put("materialCostStand", Optional.ofNullable(customerInfoConfig).map(BsCustomerInfoConfig::getMetrialCostStand).orElse(BigDecimal.ZERO))
                .put("todayMaterialLossRate", todayMaterialLossRate)
                .put("MaterialLossRate", todayMaterialCost - yesterdayMaterialCost)
                .put("xAxis", days.stream().map(day -> day.substring(5)).collect(Collectors.toList()))
                .put("productions", productions)
                .put("dewPoints", dewPoints)
                .put("materialLossRates", materialLossRates)
                .put("fqcRates", fqcRates)
                .build();
    }

    public Map<String, Object> energyUseRateAnalysis() {
        // 获取水电价格信息
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(getAgentId(), getCustomerId()))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取时间序列
        List<String> days = getLast7Days();
        // 获取产值序列
        List<Double> productions = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                productions.add(getProductionValueByDay(day));
            } else {
                productions.add(0.0);
            }
        }
        // 获取压力露点序列
        List<Double> dewPoints = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                dewPoints.add(getDewPointByDay(day));
            } else {
                dewPoints.add(0.0);
            }
        }
        // 获取用水序列
        List<Double> waters = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                waters.add(getWaterCostByDay(day));
            } else {
                waters.add(0.0);
            }
        }
        // 获取用电序列
        List<Double> electricitys = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                electricitys.add(getElectricityCostByDay(day));
            } else {
                electricitys.add(0.0);
            }
        }
        // 获取用气序列
        List<Double> gasses = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                gasses.add(getGasCostByDay(day));
            } else {
                gasses.add(0.0);
            }
        }
        // 获取损耗率序列
        List<Double> lossRates = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                Double energyCost = electricitys.get(i) * electricityTariff + waters.get(i) * waterFee;
                Double production = productions.get(i);
                lossRates.add(roundDouble(energyCost == 0.0 ? 0.0 : production / energyCost, 2));
            } else {
                lossRates.add(0.0);
            }
        }
        // 获取产值环比数据
        Double todayProduction = getProductionValueByDay(DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        Double lastProduction = getProductionValueByDay(DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1)));
        Double m2mProduction = lastProduction == 0.0 ? 0.0 : roundDouble(todayProduction / lastProduction, 2);
        // 获取同行标杆数据
        BsCustomerInfoConfig customerInfoConfig = getCustomerInfoConfig();
        return ImmutableMap.<String, Object>builder()
                .put("todayProduction", todayProduction)
                .put("m2mProduction", m2mProduction)
                .put("energyUseStand", Optional.ofNullable(customerInfoConfig).map(BsCustomerInfoConfig::getEnergyUseStand).orElse(BigDecimal.ZERO))
                .put("xAxis", days.stream().map(day -> day.substring(5)).collect(Collectors.toList()))
                .put("productions", productions)
                .put("dewPoints", dewPoints)
                .put("waters", waters)
                .put("electricitys", electricitys)
                .put("gasses", gasses)
                .put("lossRates", lossRates)
                .build();
    }

    public Map<String, Object> electricityCostCategory() {
        String start = LocalDate.now().withDayOfMonth(1).atStartOfDay().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String end = DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", new Date());
        Double lifeUse = Optional.ofNullable(deviceDataService.getPropertyDiff("当前总有功电能", getLiftUseDeviceIds(), start, end))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
        Double officeUse = Optional.ofNullable(deviceDataService.getPropertyDiff("当前总有功电能", getOfficeUseDeviceIds(), start, end))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
        Double productionUse = Optional.ofNullable(deviceDataService.getPropertyDiff("当前总有功电能", getProductionUseDeviceIds(), start, end))
                .map(v -> roundDouble(v, 2))
                .orElse(0.0);
        return ImmutableMap.of(
                "lifeUse", lifeUse,
                "officeUse", officeUse,
                "productionUse", productionUse
        );
    }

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
                return getMonthEnergyAnalysis();
            case "season":
                return getSeasonEnergyAnalysis();
            case "year":
                return getYearEnergyAnalysis();
            default:
                throw new ServiceException("不支持的时间范围: " + range);
        }
    }

    private Map<String, Object> getYearEnergyAnalysis() {
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(getAgentId(), getCustomerId()))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取登录信息
        Authentication authentication = SecurityUtils.getAuthentication();
        // 获取当前数据
        List<String> current = getCurrentYear();
        double currentProduction = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getProductionValueByMonth)
                .sum();
        Double currentDewPoint = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByMonth)
                .average()
                .orElse(0.0);
        Double currentElectricityCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByMonth)
                .sum();
        Double currentWaterCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByMonth)
                .sum();
        Double currentGasCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByMonth)
                .sum();
        Double currentUnitCost = roundDouble(currentProduction == 0.0 ? 0.0 : (electricityTariff * currentElectricityCost + waterFee * currentWaterCost) / currentProduction, 2);
        // 获取环比数据
        List<String> m2m = getLastYear();
        Double m2mProduction = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getProductionValueByMonth)
                .sum();
        Double m2mDewPoint = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByMonth)
                .average()
                .orElse(0.0);
        Double m2mElectricityCost = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByMonth)
                .sum();
        Double m2mWaterCost = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByMonth)
                .sum();
        Double m2mGasCost = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByMonth)
                .sum();
        Double m2mUnitCost = roundDouble(m2mProduction == 0.0 ? 0.0 : (electricityTariff * m2mElectricityCost + waterFee * m2mWaterCost) / m2mProduction, 2);
        // 计算环比增减百分比
        Double m2mProductionRate = roundDouble(m2mProduction == 0.0 ? 0.0 : (currentProduction - m2mProduction) / m2mProduction * 100, 2);
        Double m2mDewPointRate = roundDouble(m2mDewPoint == 0.0 ? 0.0 : (currentDewPoint - m2mDewPoint) / m2mDewPoint * 100, 2);
        Double m2mElectricityCostRate = roundDouble(m2mElectricityCost == 0.0 ? 0.0 : (currentElectricityCost - m2mElectricityCost) / m2mElectricityCost * 100, 2);
        Double m2mWaterCostRate = roundDouble(m2mWaterCost == 0.0 ? 0.0 : (currentWaterCost - m2mWaterCost) / m2mWaterCost * 100, 2);
        Double m2mGasCostRate = roundDouble(m2mGasCost == 0.0 ? 0.0 : (currentGasCost - m2mGasCost) / m2mGasCost * 100, 2);
        Double m2mUnitCostRate = roundDouble(m2mUnitCost == 0.0 ? 0.0 : (currentUnitCost - m2mUnitCost) / m2mUnitCost * 100, 2);
        return ImmutableMap.<String, Object>builder()
                .put("current", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(currentProduction))
                        .put("dewPoint", BigDecimal.valueOf(currentDewPoint))
                        .put("electricity", BigDecimal.valueOf(currentElectricityCost))
                        .put("water", BigDecimal.valueOf(currentWaterCost))
                        .put("gas", BigDecimal.valueOf(currentGasCost))
                        .put("unitCost", BigDecimal.valueOf(currentUnitCost))
                        .build())
                .put("m2m", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(m2mProductionRate))
                        .put("dewPoint", BigDecimal.valueOf(m2mDewPointRate))
                        .put("electricity", BigDecimal.valueOf(m2mElectricityCostRate))
                        .put("water", BigDecimal.valueOf(m2mWaterCostRate))
                        .put("gas", BigDecimal.valueOf(m2mGasCostRate))
                        .put("unitCost", BigDecimal.valueOf(m2mUnitCostRate))
                        .build())
                .build();
    }

    private Map<String, Object> getSeasonEnergyAnalysis() {
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(getAgentId(), getCustomerId()))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取登录信息
        Authentication authentication = SecurityUtils.getAuthentication();
        // 获取当前数据
        List<String> current = getCurrentSeason();
        double currentProduction = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getProductionValueByMonth)
                .sum();
        Double currentDewPoint = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByMonth)
                .average()
                .orElse(0.0);
        Double currentElectricityCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByMonth)
                .sum();
        Double currentWaterCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByMonth)
                .sum();
        Double currentGasCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByMonth)
                .sum();
        Double currentUnitCost = roundDouble(currentProduction == 0.0 ? 0.0 : (electricityTariff * currentElectricityCost + waterFee * currentWaterCost) / currentProduction, 2);
        // 获取环比数据
        List<String> m2m = getLastSeason();
        Double m2mProduction = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getProductionValueByMonth)
                .sum();
        Double m2mDewPoint = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByMonth)
                .average()
                .orElse(0.0);
        Double m2mElectricityCost = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByMonth)
                .sum();
        Double m2mWaterCost = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByMonth)
                .sum();
        Double m2mGasCost = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByMonth)
                .sum();
        Double m2mUnitCost = roundDouble(m2mProduction == 0.0 ? 0.0 : (electricityTariff * m2mElectricityCost + waterFee * m2mWaterCost) / m2mProduction, 2);
        // 计算环比增减百分比
        Double m2mProductionRate = roundDouble(m2mProduction == 0.0 ? 0.0 : (currentProduction - m2mProduction) / m2mProduction * 100, 2);
        Double m2mDewPointRate = roundDouble(m2mDewPoint == 0.0 ? 0.0 : (currentDewPoint - m2mDewPoint) / m2mDewPoint * 100, 2);
        Double m2mElectricityCostRate = roundDouble(m2mElectricityCost == 0.0 ? 0.0 : (currentElectricityCost - m2mElectricityCost) / m2mElectricityCost * 100, 2);
        Double m2mWaterCostRate = roundDouble(m2mWaterCost == 0.0 ? 0.0 : (currentWaterCost - m2mWaterCost) / m2mWaterCost * 100, 2);
        Double m2mGasCostRate = roundDouble(m2mGasCost == 0.0 ? 0.0 : (currentGasCost - m2mGasCost) / m2mGasCost * 100, 2);
        Double m2mUnitCostRate = roundDouble(m2mUnitCost == 0.0 ? 0.0 : (currentUnitCost - m2mUnitCost) / m2mUnitCost * 100, 2);
        // 获取同比数据
        List<String> y2y = getCurrentSeasonLastYear();
        Double y2yProduction = y2y.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getProductionValueByMonth)
                .sum();
        Double y2yDewPoint = y2y.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByMonth)
                .average()
                .orElse(0.0);
        Double y2yElectricityCost = y2y.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByMonth)
                .sum();
        Double y2yWaterCost = y2y.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByMonth)
                .sum();
        Double y2yGasCost = y2y.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByMonth)
                .sum();
        Double y2yUnitCost = roundDouble(y2yProduction == 0.0 ? 0.0 : (electricityTariff * y2yElectricityCost + waterFee * y2yWaterCost) / y2yProduction, 2);
        // 计算同比增减百分比
        Double y2yProductionRate = roundDouble(y2yProduction == 0.0 ? 0.0 : (currentProduction - y2yProduction) / y2yProduction * 100, 2);
        Double y2yDewPointRate = roundDouble(y2yDewPoint == 0.0 ? 0.0 : (currentDewPoint - y2yDewPoint) / y2yDewPoint * 100, 2);
        Double y2yElectricityCostRate = roundDouble(y2yElectricityCost == 0.0 ? 0.0 : (currentElectricityCost - y2yElectricityCost) / y2yElectricityCost * 100, 2);
        Double y2yWaterCostRate = roundDouble(y2yWaterCost == 0.0 ? 0.0 : (currentWaterCost - y2yWaterCost) / y2yWaterCost * 100, 2);
        Double y2yGasCostRate = roundDouble(y2yGasCost == 0.0 ? 0.0 : (currentGasCost - y2yGasCost) / y2yGasCost * 100, 2);
        Double y2yUnitCostRate = roundDouble(y2yUnitCost == 0.0 ? 0.0 : (currentUnitCost - y2yUnitCost) / y2yUnitCost * 100, 2);
        return ImmutableMap.<String, Object>builder()
                .put("current", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(currentProduction))
                        .put("dewPoint", BigDecimal.valueOf(currentDewPoint))
                        .put("electricity", BigDecimal.valueOf(currentElectricityCost))
                        .put("water", BigDecimal.valueOf(currentWaterCost))
                        .put("gas", BigDecimal.valueOf(currentGasCost))
                        .put("unitCost", BigDecimal.valueOf(currentUnitCost))
                        .build())
                .put("m2m", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(m2mProductionRate))
                        .put("dewPoint", BigDecimal.valueOf(m2mDewPointRate))
                        .put("electricity", BigDecimal.valueOf(m2mElectricityCostRate))
                        .put("water", BigDecimal.valueOf(m2mWaterCostRate))
                        .put("gas", BigDecimal.valueOf(m2mGasCostRate))
                        .put("unitCost", BigDecimal.valueOf(m2mUnitCostRate))
                        .build())
                .put("y2y", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(y2yProductionRate))
                        .put("dewPoint", BigDecimal.valueOf(y2yDewPointRate))
                        .put("electricity", BigDecimal.valueOf(y2yElectricityCostRate))
                        .put("water", BigDecimal.valueOf(y2yWaterCostRate))
                        .put("gas", BigDecimal.valueOf(y2yGasCostRate))
                        .put("unitCost", BigDecimal.valueOf(y2yUnitCostRate))
                        .build())
                .build();
    }

    private Map<String, Object> getMonthEnergyAnalysis() {
        // 查询水电费价格
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(getAgentId(), getCustomerId()))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取登录信息
        Authentication authentication = SecurityUtils.getAuthentication();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        // 获取当月数据
        String currentMonth = formatter.format(LocalDate.now());
        Double currentProduction = getProductionValueByMonth(currentMonth);
        Double currentDewPoint = getDewPointByMonth(currentMonth);
        Double currentElectricityCost = getElectricityCostByMonth(currentMonth);
        Double currentWaterCost = getWaterCostByMonth(currentMonth);
        Double currentGasCost = getGasCostByMonth(currentMonth);
        Double currentUnitCost = roundDouble(currentProduction == 0.0 ? 0.0 : (electricityTariff * currentElectricityCost + waterFee * currentWaterCost) / currentProduction, 2);
        // 获取环比数据
        String m2m = formatter.format(LocalDate.now().minusMonths(1));
        Double m2mProduction = getProductionValueByMonth(m2m);
        Double m2mDewPoint = getDewPointByMonth(m2m);
        Double m2mElectricityCost = getElectricityCostByMonth(m2m);
        Double m2mWaterCost = getWaterCostByMonth(m2m);
        Double m2mGasCost = getGasCostByMonth(m2m);
        Double m2mUnitCost = roundDouble(m2mProduction == 0.0 ? 0.0 : (electricityTariff * m2mElectricityCost + waterFee * m2mWaterCost) / m2mProduction, 2);
        // 计算环比增减百分比
        Double m2mProductionRate = roundDouble(m2mProduction == 0.0 ? 0.0 : (currentProduction - m2mProduction) / m2mProduction * 100, 2);
        Double m2mDewPointRate = roundDouble(m2mDewPoint == 0.0 ? 0.0 : (currentDewPoint - m2mDewPoint) / m2mDewPoint * 100, 2);
        Double m2mElectricityCostRate = roundDouble(m2mElectricityCost == 0.0 ? 0.0 : (currentElectricityCost - m2mElectricityCost) / m2mElectricityCost * 100, 2);
        Double m2mWaterCostRate = roundDouble(m2mWaterCost == 0.0 ? 0.0 : (currentWaterCost - m2mWaterCost) / m2mWaterCost * 100, 2);
        Double m2mGasCostRate = roundDouble(m2mGasCost == 0.0 ? 0.0 : (currentGasCost - m2mGasCost) / m2mGasCost * 100, 2);
        Double m2mUnitCostRate = roundDouble(m2mUnitCost == 0.0 ? 0.0 : (currentUnitCost - m2mUnitCost) / m2mUnitCost * 100, 2);
        // 获取同比数据
        String y2y = formatter.format(LocalDate.now().minusYears(1));
        Double y2yProduction = getProductionValueByMonth(y2y);
        Double y2yDewPoint = getDewPointByMonth(y2y);
        Double y2yElectricityCost = getElectricityCostByMonth(y2y);
        Double y2yWaterCost = getWaterCostByMonth(y2y);
        Double y2yGasCost = getGasCostByMonth(y2y);
        Double y2yUnitCost = roundDouble(y2yProduction == 0.0 ? 0.0 : (electricityTariff * y2yElectricityCost + waterFee * y2yWaterCost) / y2yProduction, 2);
        // 计算同比增减百分比
        Double y2yProductionRate = roundDouble(y2yProduction == 0.0 ? 0.0 : (currentProduction - y2yProduction) / y2yProduction * 100, 2);
        Double y2yDewPointRate = roundDouble(y2yDewPoint == 0.0 ? 0.0 : (currentDewPoint - y2yDewPoint) / y2yDewPoint * 100, 2);
        Double y2yElectricityCostRate = roundDouble(y2yElectricityCost == 0.0 ? 0.0 : (currentElectricityCost - y2yElectricityCost) / y2yElectricityCost * 100, 2);
        Double y2yWaterCostRate = roundDouble(y2yWaterCost == 0.0 ? 0.0 : (currentWaterCost - y2yWaterCost) / y2yWaterCost * 100, 2);
        Double y2yGasCostRate = roundDouble(y2yGasCost == 0.0 ? 0.0 : (currentGasCost - y2yGasCost) / y2yGasCost * 100, 2);
        Double y2yUnitCostRate = roundDouble(y2yUnitCost == 0.0 ? 0.0 : (currentUnitCost - y2yUnitCost) / y2yUnitCost * 100, 2);
        return ImmutableMap.<String, Object>builder()
                .put("current", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(currentProduction))
                        .put("dewPoint", BigDecimal.valueOf(currentDewPoint))
                        .put("electricity", BigDecimal.valueOf(currentElectricityCost))
                        .put("water", BigDecimal.valueOf(currentWaterCost))
                        .put("gas", BigDecimal.valueOf(currentGasCost))
                        .put("unitCost", BigDecimal.valueOf(currentUnitCost))
                        .build())
                .put("m2m", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(m2mProductionRate))
                        .put("dewPoint", BigDecimal.valueOf(m2mDewPointRate))
                        .put("electricity", BigDecimal.valueOf(m2mElectricityCostRate))
                        .put("water", BigDecimal.valueOf(m2mWaterCostRate))
                        .put("gas", BigDecimal.valueOf(m2mGasCostRate))
                        .put("unitCost", BigDecimal.valueOf(m2mUnitCostRate))
                        .build())
                .put("y2y", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(y2yProductionRate))
                        .put("dewPoint", BigDecimal.valueOf(y2yDewPointRate))
                        .put("electricity", BigDecimal.valueOf(y2yElectricityCostRate))
                        .put("water", BigDecimal.valueOf(y2yWaterCostRate))
                        .put("gas", BigDecimal.valueOf(y2yGasCostRate))
                        .put("unitCost", BigDecimal.valueOf(y2yUnitCostRate))
                        .build())
                .build();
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
                        .put("production", BigDecimal.valueOf(currentProduction))
                        .put("dewPoint", BigDecimal.valueOf(currentDewPoint))
                        .put("electricity", BigDecimal.valueOf(currentElectricityCost))
                        .put("water", BigDecimal.valueOf(currentWaterCost))
                        .put("gas", BigDecimal.valueOf(currentGasCost))
                        .put("unitCost", BigDecimal.valueOf(currentUnitCost))
                        .build())
                .put("m2m", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(productionRate))
                        .put("dewPoint", BigDecimal.valueOf(dewPointRate))
                        .put("electricity", BigDecimal.valueOf(electricityRate))
                        .put("water", BigDecimal.valueOf(waterRate))
                        .put("gas", BigDecimal.valueOf(gasRate))
                        .put("unitCost", BigDecimal.valueOf(unitRate))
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
        String today = DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1));
        Double todayProduction = getProductionValueByDay(today);
        Double todayDewPoint = getDewPointByDay(today);
        Double todayElectricityCost = getElectricityCostByDay(today);
        Double todayWaterCost = getWaterCostByDay(today);
        Double todayGasCost = getGasCostByDay(today);
        Double todayUnitCost = roundDouble(todayProduction == 0.0 ? 0.0 : (electricityTariff * todayElectricityCost + waterFee * todayWaterCost) / todayProduction, 2);
        // 获取环比数据
        String yesterday = DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 2));
        Double yesterdayProduction = getProductionValueByDay(yesterday);
        Double yesterdayDewPoint = getDewPointByDay(yesterday);
        Double yesterdayElectricityCost = getElectricityCostByDay(yesterday);
        Double yesterdayWaterCost = getWaterCostByDay(yesterday);
        Double yesterdayGasCost = getGasCostByDay(yesterday);
        Double yesterdayUnitCost = roundDouble(yesterdayProduction == 0.0 ? 0.0 : (electricityTariff * yesterdayElectricityCost + waterFee * yesterdayWaterCost) / yesterdayProduction, 2);
        // 计算环比增减百分比
        Double productionRate = yesterdayProduction == 0.0 ? 0.0 : roundDouble((todayProduction - yesterdayProduction) / yesterdayProduction, 2);
        Double dewPointRate = yesterdayDewPoint == 0.0 ? 0.0 : roundDouble((todayDewPoint - yesterdayDewPoint) / yesterdayDewPoint, 2);
        Double electricityRate = yesterdayElectricityCost == 0.0 ? 0.0 : roundDouble((todayElectricityCost - yesterdayElectricityCost) / yesterdayElectricityCost, 2);
        Double waterRate = yesterdayWaterCost == 0.0 ? 0.0 : roundDouble((todayWaterCost - yesterdayWaterCost) / yesterdayWaterCost, 2);
        Double gasRate = yesterdayGasCost == 0.0 ? 0.0 : roundDouble((todayGasCost - yesterdayGasCost) / yesterdayGasCost, 2);
        Double unitRate = yesterdayUnitCost == 0.0 ? 0.0 : roundDouble((todayUnitCost - yesterdayUnitCost) / yesterdayUnitCost, 2);
        return ImmutableMap.<String, Object>builder()
                .put("current", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(todayProduction))
                        .put("dewPoint", BigDecimal.valueOf(todayDewPoint))
                        .put("electricity", BigDecimal.valueOf(todayElectricityCost))
                        .put("water", BigDecimal.valueOf(todayWaterCost))
                        .put("gas", BigDecimal.valueOf(todayGasCost))
                        .put("unitCost", BigDecimal.valueOf(todayUnitCost))
                        .build())
                .put("m2m", ImmutableMap.<String, Object>builder()
                        .put("production", BigDecimal.valueOf(productionRate))
                        .put("dewPoint", BigDecimal.valueOf(dewPointRate))
                        .put("electricity", BigDecimal.valueOf(electricityRate))
                        .put("water", BigDecimal.valueOf(waterRate))
                        .put("gas", BigDecimal.valueOf(gasRate))
                        .put("unitCost", BigDecimal.valueOf(unitRate))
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

    public Map<String, Object> getMetrialDeviceStatus(List<Long> deviceIds) {
        double dewPoint = getDewPointTodayByDeviceIds(deviceIds);
        double realtimeFlow = getRealtimeFlowTodayByDeviceIds(deviceIds);
        double outAirCompress = getOutAirCompressTodayByDeviceIds(deviceIds);
        return ImmutableMap.of(
                "dewPoint", dewPoint,
                "realtimeFlow", realtimeFlow,
                "outAirCompress", outAirCompress
        );
    }

}
