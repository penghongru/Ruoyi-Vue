package com.ruoyi.statistic.service.impl;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.ruoyi.business.basic.domain.BsCarbonEmission;
import com.ruoyi.business.basic.domain.BsCustomerInfoConfig;
import com.ruoyi.business.basic.service.IBsCarbonEmissionService;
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
import java.text.SimpleDateFormat;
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
    private IBsWaterFeeService waterFeeService;


    private final Set<String> groupOptionSet = ImmutableSet.of("minute15", "hour", "day", "month");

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
            return AjaxResult.error("聚合选项 groupOption 必须为 minute15、hour、day 或 month");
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
        if ("minute15".equals(groupOption)) {
            timeSerial.addAll(parseTimeRange2Minute15Serial(startDate, endDate));
        } else if ("hour".equals(groupOption)) {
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
        // 查询水费价格
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取缩放配置
        double totalGasScale = getTotalGasScale();
        double productionValueScale = getProductionValueScale();
        double unitEnergyCostScale = getUnitEnergyCostScale();
        double materialLossRateScale = getMaterialLossRateScale();
        double defectRateScale = getDefectRateScale();
        double deviceStopTimeScale = getDeviceStopTimeScale();

        switch (dataFlag) {
            case "总水量（吨）":
                List<Map<String, Object>> waterUse = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", getWaterCostByMinute15(time));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", getWaterCostByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", getWaterCostByDay(time));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("waterUse", waterUse);
                break;
            case "总电量（kW·h）":
                List<Map<String, Object>> electricityUseData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", getElectricityCostByMinute15(time));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", getElectricityCostByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", getElectricityCostByDay(time));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("electricityUse", electricityUseData);
                break;
            case "总气量（m³）":
                List<Map<String, Object>> gasUseData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", roundDouble(getGasCostByMinute15(time) / totalGasScale, DECIMAL_PLACES));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", roundDouble(getGasCostByHour(time) / totalGasScale, DECIMAL_PLACES));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", roundDouble(getGasCostByDay(time) / totalGasScale, DECIMAL_PLACES));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("gasUse", gasUseData);
                break;
            case "压力露点（℃）":
                List<Map<String, Object>> airPressData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", getDewPointByMinute15(time));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", getDewPointByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", getDewPointByDay(time));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("airPress", airPressData);
                break;
            case "排气压力（MPa）":
                List<Map<String, Object>> airSupplierData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", getAirSupplierByMinute15(time));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", getAirSupplierByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", getAirSupplierByDay(time));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("airSupplier", airSupplierData);
                break;
            case "排气温度（℃）":
                List<Map<String, Object>> exhaustTemperatureData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", getExhaustTemperatureByMinute15(time));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", getExhaustTemperatureByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", getExhaustTemperatureByDay(time));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("exhaustTemperature", exhaustTemperatureData);
                break;
            case "末端压力（MPa）":
                List<Map<String, Object>> terminalPressureData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", getTerminalPressureByMinute15(time));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", getTerminalPressureByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", getTerminalPressureByDay(time));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("terminalPressure", terminalPressureData);
                break;
            case "产值（万元）":
                // 产值目前不支持15分钟聚合，因为产值是按天录入的
                List<Map<String, Object>> productionData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("hour".equals(group)) {
                                // 产值缩放: 显示值 = 原始值 / 10000 / 比例
                                dataMap.put("value", roundDouble(getProductionValueByHour(time) / 10000.0 / productionValueScale, DECIMAL_PLACES));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", roundDouble(getProductionValueByDay(time) / 10000.0 / productionValueScale, DECIMAL_PLACES));
                            } else {
                                // minute15 和其他情况返回0，因为产值是按天录入的
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("production", productionData);
                break;
            case "水费（元）":
                List<Map<String, Object>> waterFeeData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", roundDouble(getWaterCostByMinute15(time) * waterFee, DECIMAL_PLACES));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", roundDouble(getWaterCostByHour(time) * waterFee, DECIMAL_PLACES));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", roundDouble(getWaterCostByDay(time) * waterFee, DECIMAL_PLACES));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("waterFee", waterFeeData);
                break;
            case "电费（元）":
                List<Map<String, Object>> electricityFeeData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", roundDouble(getElectricityBillByMinute15(time), DECIMAL_PLACES));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", roundDouble(getElectricityBillByHour(time), DECIMAL_PLACES));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", roundDouble(getElectricityBillByDay(time), DECIMAL_PLACES));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("electricityFee", electricityFeeData);
                break;
            case "总能耗费用（元）":
                List<Map<String, Object>> energyCostData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", roundDouble(getWaterCostByMinute15(time) * waterFee + getElectricityBillByMinute15(time), DECIMAL_PLACES));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", roundDouble(getWaterCostByHour(time) * waterFee + getElectricityBillByHour(time), DECIMAL_PLACES));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", roundDouble(getWaterCostByDay(time) * waterFee + getElectricityBillByDay(time), DECIMAL_PLACES));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("energyCost", energyCostData);
                break;
            case "碳排放（kgCO2e）":
                List<Map<String, Object>> carbonEmissionData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("minute15".equals(group)) {
                                dataMap.put("value", roundDouble(getWaterCostByMinute15(time) * waterFee * waterCoe + getElectricityBillByMinute15(time) * electricityCoe, DECIMAL_PLACES));
                            } else if ("hour".equals(group)) {
                                dataMap.put("value", roundDouble(getWaterCostByHour(time) * waterFee * waterCoe + getElectricityBillByHour(time) * electricityCoe, DECIMAL_PLACES));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", roundDouble(getWaterCostByDay(time) * waterFee * waterCoe + getElectricityBillByDay(time) * electricityCoe, DECIMAL_PLACES));
                            } else {
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("carbonEmission", carbonEmissionData);
                break;
            case "单位生产能耗（kW·h/万元）":
                // 单位生产能耗不支持15分钟聚合，因为产值是按天录入的
                List<Map<String, Object>> unitEnergyCostData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("hour".equals(group)) {
                                Double production = getProductionValueByHour(time);
                                double value;
                                if (production == 0.0) {
                                    value = 0.0;
                                } else {
                                    // 单位生产能耗缩放: 显示值 = 原始值 / 比例
                                    value = roundDouble((getWaterCostByHour(time) * waterFee + getElectricityBillByHour(time)) / production / unitEnergyCostScale, DECIMAL_PLACES);
                                }
                                dataMap.put("value", value);
                            } else if ("day".equals(group)) {
                                Double production = getProductionValueByDay(time);
                                double value;
                                if (production == 0.0) {
                                    value = 0.0;
                                } else {
                                    value = roundDouble((getWaterCostByDay(time) * waterFee + getElectricityBillByDay(time)) / production / unitEnergyCostScale, DECIMAL_PLACES);
                                }
                                dataMap.put("value", value);
                            } else {
                                // minute15 和其他情况返回0，因为产值是按天录入的
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("unitEnergyCost", unitEnergyCostData);
                break;
            case "材料损耗率（‰）":
                // 材料损耗率不支持15分钟聚合，因为产值是按天录入的
                List<Map<String, Object>> materialLossRateData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("hour".equals(group)) {
                                Double production = getProductionValueByHour(time);
                                double value;
                                if (production == 0.0) {
                                    value = 0.0;
                                } else {
                                    // 材料损耗率缩放: 显示值 = 原始值 / 比例
                                    value = roundDouble(getMaterialCostByHour(time) / production / materialLossRateScale, DECIMAL_PLACES);
                                }
                                dataMap.put("value", value);
                            } else if ("day".equals(group)) {
                                Double production = getProductionValueByDay(time);
                                double value;
                                if (production == 0.0) {
                                    value = 0.0;
                                } else {
                                    value = roundDouble(getMaterialCostByDay(time) / production / materialLossRateScale, DECIMAL_PLACES);
                                }
                                dataMap.put("value", value);
                            } else {
                                // minute15 和其他情况返回0，因为产值是按天录入的
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("materialLossRate", materialLossRateData);
                break;
            case "不良率（‰）":
                // 不良率不支持15分钟聚合，因为FQC数据是按天录入的
                List<Map<String, Object>> defectRateData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("hour".equals(group)) {
                                // 不良率缩放: 显示值 = 原始值 / 比例
                                dataMap.put("value", roundDouble(getFqcByHour(time) / defectRateScale, DECIMAL_PLACES));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", roundDouble(getFqcByDay(time) / defectRateScale, DECIMAL_PLACES));
                            } else {
                                // minute15 和其他情况返回0，因为FQC数据是按天录入的
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("defectRate", defectRateData);
                break;
            case "故障停机时间（分钟）":
                // 故障停机时间不支持15分钟聚合，因为故障数据是按天统计的
                List<Map<String, Object>> deviceStopTimeData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("hour".equals(group)) {
                                // 故障停机时间缩放: 显示值 = 原始值 / 比例
                                dataMap.put("value", roundDouble(getDeviceStopByHour(time) / deviceStopTimeScale, DECIMAL_PLACES));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", roundDouble(getDeviceStopByDay(time) / deviceStopTimeScale, DECIMAL_PLACES));
                            } else {
                                // minute15 和其他情况返回0，因为故障数据是按天统计的
                                dataMap.put("value", 0.0);
                            }
                            return dataMap;
                        })
                        .toList();
                result.put("deviceStopTime", deviceStopTimeData);
                break;
            case "报警数据":
                // 报警数据不支持15分钟聚合
                List<Map<String, Object>> alarmTrendData = timeSerial.parallelStream()
                        .peek(flag -> SecurityContextHolder.getContext().setAuthentication(authentication))
                        .map(time -> {
                            Map<String, Object> dataMap = new HashMap<>();
                            dataMap.put("time", time);
                            if ("hour".equals(group)) {
                                dataMap.put("value", getAlarmTrendByHour(time));
                            } else if ("day".equals(group)) {
                                dataMap.put("value", getAlarmTrendByDay(time));
                            } else {
                                // minute15 和其他情况返回0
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
        return getLast7Days().stream().map(day -> {
                    Double electricityCost = getElectricityCostByDay(day);
                    Double gasCost = getGasCostByDay(day);
                    Double airReact = getAirReactByDay(day);
                    Double airCompressor = getAirCompressorByDay(day);
                    Double unitCost = roundDouble(gasCost == 0.0 ? 0.0 : electricityCost / gasCost, DECIMAL_PLACES);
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
        List<String> days = getLast7Days();
        List<Double> unitCosts = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            Double gasCost = getGasCostByDay(day);
            Double electricityCost = getElectricityCostByDay(day);
            Double unitCost = roundDouble(gasCost == 0.0 ? 0.0 : electricityCost / gasCost, DECIMAL_PLACES);
            unitCosts.add(unitCost);
        }
        return ImmutableMap.<String, Object>builder()
                .put("xAxis", days.stream().map(day -> day.substring(5)).collect(Collectors.toList()))
                .put("unitCost", unitCosts)
                .build();
    }


    public Map<String, Object> deviceRunningAnalysis(String startDate, String endDate) {
        // 获取时间序列 - 如果未传入参数,默认使用最近7天
        List<String> days;
        if (StringUtils.isEmpty(startDate) || StringUtils.isEmpty(endDate)) {
            days = getLast7Days();
        } else {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date start = sdf.parse(startDate);
                Date end = sdf.parse(endDate);
                days = parseTimeRange2DaySerial(start, end);
            } catch (Exception e) {
                LOGGER.error("日期解析失败: startDate={}, endDate={}", startDate, endDate, e);
                days = getLast7Days();
            }
        }

        // 获取缩放配置
        double productionValueScale = getProductionValueScale();
        double deviceStopTimeScale = getDeviceStopTimeScale();

        // 获取产值序列 - 产值缩放: 显示值 = 原始值 / 10000 / 比例
        List<Double> productions = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                Double production = getProductionValueByDay(day);
                productions.add(roundDouble(production / 10000.0 / productionValueScale, DECIMAL_PLACES));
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
        // 获取设备利用率 - 故障停机时间缩放: 显示值 = 原始值 / 比例
        List<Double> deviceStop = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                Double stopTime = getDeviceStopByDay(day);
                deviceStop.add(roundDouble(stopTime / deviceStopTimeScale, DECIMAL_PLACES));
            } else {
                deviceStop.add(0.0);
            }
        }
        // 获取环比数据
        Double todayDeviceStop = getDeviceStopByDay(DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        Double yesterdayDeviceStop = getDeviceStopByDay(DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1)));
        // 获取同行标杆数据
        BsCustomerInfoConfig customerInfoConfig = getCustomerInfoConfig();
        return ImmutableMap.<String, Object>builder()
                .put("todayDeviceRunRate", todayDeviceStop)
                .put("m2mDeviceRunRate", todayDeviceStop - yesterdayDeviceStop)
                .put("deviceRunRateStand", Optional.ofNullable(customerInfoConfig).map(BsCustomerInfoConfig::getEquipmentUtilizationStand)
                        .map(v -> {
                            double standRate = v.doubleValue();
                            double stopRate = 100.0 - standRate;
                            return roundDouble(stopRate * 24.0 * 60.0 * 60.0 / 100.0, DECIMAL_PLACES);
                        })
                        .orElse(0.0))
                .put("xAxis", days.stream().map(day -> day.substring(5)).collect(Collectors.toList()))
                .put("productions", productions)
                .put("dewPoints", dewPoints)
                .put("deviceRunRates", deviceStop)
                .build();
    }

    public Map<String, Object> materialCostAnalysis(String startDate, String endDate) {
        // 获取缩放配置
        double materialLossRateScale = getMaterialLossRateScale();
        double defectRateScale = getDefectRateScale();

        // 获取时间序列 - 如果未传入参数,默认使用最近7天
        List<String> days;
        if (StringUtils.isEmpty(startDate) || StringUtils.isEmpty(endDate)) {
            days = getLast7Days();
        } else {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date start = sdf.parse(startDate);
                Date end = sdf.parse(endDate);
                days = parseTimeRange2DaySerial(start, end);
            } catch (Exception e) {
                LOGGER.error("日期解析失败: startDate={}, endDate={}", startDate, endDate, e);
                days = getLast7Days();
            }
        }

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
        // 获取材料损耗率 - 缩放: 显示值 = 原始值 / 比例
        List<Double> materialLossRates = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                Double materialCost = getMaterialCostByDay(day);
                Double production = productions.get(i);
                double rawRate = production == 0.0 ? 0.0 : materialCost / production;
                materialLossRates.add(roundDouble(rawRate / materialLossRateScale, DECIMAL_PLACES));
            } else {
                materialLossRates.add(0.0);
            }
        }
        // 获取fqc不良率(‰) - 缩放: 显示值 = 原始值 / 比例
        List<Double> defectRates = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                Double defectRatePercent = getFqcByDay(day); // 获取的是百分比
                defectRates.add(roundDouble(defectRatePercent / defectRateScale, DECIMAL_PLACES));
            } else {
                defectRates.add(0.0);
            }
        }
        // 获取环比数据
        Double todayMaterialCost = getMaterialCostByDay(DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        Double todayProduction = getMaterialCostByDay(DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1)));
        Double todayMaterialLossRate = roundDouble(todayProduction == 0.0 ? 0.0 : todayMaterialCost / todayProduction, DECIMAL_PLACES);
        Double yesterdayMaterialCost = getMaterialCostByDay(DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        Double yesterdayProduction = getMaterialCostByDay(DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1)));
        Double yesterdayMaterialLossRate = roundDouble(yesterdayProduction == 0.0 ? 0.0 : yesterdayMaterialCost / yesterdayProduction, DECIMAL_PLACES);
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
                .put("defectRates", defectRates)
                .build();
    }

    public Map<String, Object> energyUseRateAnalysis(String startDate, String endDate) {
        // 获取缩放配置
        double unitEnergyCostScale = getUnitEnergyCostScale();
        double productionValueScale = getProductionValueScale();

        // 获取水价格信息
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取时间序列 - 如果未传入参数,默认使用最近7天
        List<String> days;
        if (StringUtils.isEmpty(startDate) || StringUtils.isEmpty(endDate)) {
            days = getLast7Days();
        } else {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date start = sdf.parse(startDate);
                Date end = sdf.parse(endDate);
                days = parseTimeRange2DaySerial(start, end);
            } catch (Exception e) {
                LOGGER.error("日期解析失败: startDate={}, endDate={}", startDate, endDate, e);
                days = getLast7Days();
            }
        }

        // 获取产值(万元)序列 - 缩放: 显示值 = 原始值 / 10000 / 比例
        List<Double> productionsWan = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                Double production = getProductionValueByDay(day);
                productionsWan.add(roundDouble(production / 10000.0 / productionValueScale, DECIMAL_PLACES));
            } else {
                productionsWan.add(0.0);
            }
        }

        // 获取单位生产能耗序列 - 缩放: 显示值 = 原始值 / 比例
        List<Double> productions = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            Double production = productionsWan.get(i);
            if (!isAfterToday(day)) {
                Double electricityBill = getElectricityBillByDay(day);
                Double waterCost = getWaterCostByDay(day);
                // 计算单位生产能耗: (电费 + 水费) / 产值
                Double unitCost = production == 0.0 ? 0.0 : (electricityBill) / production;
                productions.add(roundDouble(unitCost / unitEnergyCostScale, DECIMAL_PLACES));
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
        List<Double> electricityBills = new ArrayList<>();
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            if (!isAfterToday(day)) {
                electricityBills.add(getElectricityBillByDay(day));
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
                Double energyCost = electricityBills.get(i) + waters.get(i) * waterFee;
                Double productionOriginal = getProductionValueByDay(day); // 使用原始产值计算
                lossRates.add(roundDouble(energyCost == 0.0 ? 0.0 : productionOriginal / energyCost, DECIMAL_PLACES));
            } else {
                lossRates.add(0.0);
            }
        }
        // 获取产值环比数据
        Double todayProduction = getProductionValueByDay(DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));
        Double lastProduction = getProductionValueByDay(DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1)));
        Double m2mProduction = lastProduction == 0.0 ? 0.0 : roundDouble(todayProduction / lastProduction, DECIMAL_PLACES);
        // 获取同行标杆数据
        BsCustomerInfoConfig customerInfoConfig = getCustomerInfoConfig();
        return ImmutableMap.<String, Object>builder()
                .put("todayProduction", todayProduction)
                .put("m2mProduction", m2mProduction)
                .put("energyUseStand", Optional.ofNullable(customerInfoConfig).map(BsCustomerInfoConfig::getEnergyUseStand).orElse(BigDecimal.ZERO))
                .put("xAxis", days.stream().map(day -> day.substring(5)).collect(Collectors.toList()))
                .put("productions", productions)
                .put("productionsWan", productionsWan) // 产值(万元)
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
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
        Double officeUse = Optional.ofNullable(deviceDataService.getPropertyDiff("当前总有功电能", getOfficeUseDeviceIds(), start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
                .orElse(0.0);
        Double productionUse = Optional.ofNullable(deviceDataService.getPropertyDiff("当前总有功电能", getProductionUseDeviceIds(), start, end))
                .map(v -> roundDouble(v, DECIMAL_PLACES))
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
        Double currentDewPoint = roundDouble(current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByMonth)
                .average()
                .orElse(0.0), DECIMAL_PLACES);
        Double currentElectricityCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByMonth)
                .sum();
        Double currentElectricityBill = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityBillByMonth)
                .sum();
        Double currentWaterCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByMonth)
                .sum();
        Double currentGasCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByMonth)
                .sum();
        Double currentUnitCost = roundDouble(currentProduction == 0.0 ? 0.0 : (currentElectricityBill + waterFee * currentWaterCost) / currentProduction, DECIMAL_PLACES);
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
        Double m2mElectricityBill = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityBillByMonth)
                .sum();
        Double m2mWaterCost = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByMonth)
                .sum();
        Double m2mGasCost = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByMonth)
                .sum();
        Double m2mUnitCost = roundDouble(m2mProduction == 0.0 ? 0.0 : (m2mElectricityBill + waterFee * m2mWaterCost) / m2mProduction, DECIMAL_PLACES);
        // 计算环比增减百分比
        Double m2mProductionRate = roundDouble(m2mProduction == 0.0 ? 0.0 : (currentProduction - m2mProduction) / m2mProduction * 100, DECIMAL_PLACES);
        Double m2mDewPointRate = roundDouble(m2mDewPoint == 0.0 ? 0.0 : (currentDewPoint - m2mDewPoint) / m2mDewPoint * 100, DECIMAL_PLACES);
        Double m2mElectricityCostRate = roundDouble(m2mElectricityCost == 0.0 ? 0.0 : (currentElectricityCost - m2mElectricityCost) / m2mElectricityCost * 100, DECIMAL_PLACES);
        Double m2mWaterCostRate = roundDouble(m2mWaterCost == 0.0 ? 0.0 : (currentWaterCost - m2mWaterCost) / m2mWaterCost * 100, DECIMAL_PLACES);
        Double m2mGasCostRate = roundDouble(m2mGasCost == 0.0 ? 0.0 : (currentGasCost - m2mGasCost) / m2mGasCost * 100, DECIMAL_PLACES);
        Double m2mUnitCostRate = roundDouble(m2mUnitCost == 0.0 ? 0.0 : (currentUnitCost - m2mUnitCost) / m2mUnitCost * 100, DECIMAL_PLACES);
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
                        .put("production", m2mProductionRate)
                        .put("dewPoint", m2mDewPointRate)
                        .put("electricity", m2mElectricityCostRate)
                        .put("water", m2mWaterCostRate)
                        .put("gas", m2mGasCostRate)
                        .put("unitCost", m2mUnitCostRate)
                        .build())
                .build();
    }

    private Map<String, Object> getSeasonEnergyAnalysis() {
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
        Double currentDewPoint = roundDouble(current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByMonth)
                .average()
                .orElse(0.0), DECIMAL_PLACES);
        Double currentElectricityCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByMonth)
                .sum();
        Double currentElectricityBill = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityBillByMonth)
                .sum();
        Double currentWaterCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByMonth)
                .sum();
        Double currentGasCost = current.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByMonth)
                .sum();
        Double currentUnitCost = roundDouble(currentProduction == 0.0 ? 0.0 : (currentElectricityBill + waterFee * currentWaterCost) / currentProduction, DECIMAL_PLACES);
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
        Double m2mElectricityBill = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityBillByMonth)
                .sum();
        Double m2mWaterCost = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByMonth)
                .sum();
        Double m2mGasCost = m2m.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByMonth)
                .sum();
        Double m2mUnitCost = roundDouble(m2mProduction == 0.0 ? 0.0 : (m2mElectricityBill + waterFee * m2mWaterCost) / m2mProduction, DECIMAL_PLACES);
        // 计算环比增减百分比
        Double m2mProductionRate = roundDouble(m2mProduction == 0.0 ? 0.0 : (currentProduction - m2mProduction) / m2mProduction * 100, DECIMAL_PLACES);
        Double m2mDewPointRate = roundDouble(m2mDewPoint == 0.0 ? 0.0 : (currentDewPoint - m2mDewPoint) / m2mDewPoint * 100, DECIMAL_PLACES);
        Double m2mElectricityCostRate = roundDouble(m2mElectricityCost == 0.0 ? 0.0 : (currentElectricityCost - m2mElectricityCost) / m2mElectricityCost * 100, DECIMAL_PLACES);
        Double m2mWaterCostRate = roundDouble(m2mWaterCost == 0.0 ? 0.0 : (currentWaterCost - m2mWaterCost) / m2mWaterCost * 100, DECIMAL_PLACES);
        Double m2mGasCostRate = roundDouble(m2mGasCost == 0.0 ? 0.0 : (currentGasCost - m2mGasCost) / m2mGasCost * 100, DECIMAL_PLACES);
        Double m2mUnitCostRate = roundDouble(m2mUnitCost == 0.0 ? 0.0 : (currentUnitCost - m2mUnitCost) / m2mUnitCost * 100, DECIMAL_PLACES);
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
        Double y2yElectricityBill = y2y.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityBillByMonth)
                .sum();
        Double y2yWaterCost = y2y.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByMonth)
                .sum();
        Double y2yGasCost = y2y.parallelStream()
                .peek(month -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByMonth)
                .sum();
        Double y2yUnitCost = roundDouble(y2yProduction == 0.0 ? 0.0 : (y2yElectricityBill + waterFee * y2yWaterCost) / y2yProduction, DECIMAL_PLACES);
        // 计算同比增减百分比
        Double y2yProductionRate = roundDouble(y2yProduction == 0.0 ? 0.0 : (currentProduction - y2yProduction) / y2yProduction * 100, DECIMAL_PLACES);
        Double y2yDewPointRate = roundDouble(y2yDewPoint == 0.0 ? 0.0 : (currentDewPoint - y2yDewPoint) / y2yDewPoint * 100, DECIMAL_PLACES);
        Double y2yElectricityCostRate = roundDouble(y2yElectricityCost == 0.0 ? 0.0 : (currentElectricityCost - y2yElectricityCost) / y2yElectricityCost * 100, DECIMAL_PLACES);
        Double y2yWaterCostRate = roundDouble(y2yWaterCost == 0.0 ? 0.0 : (currentWaterCost - y2yWaterCost) / y2yWaterCost * 100, DECIMAL_PLACES);
        Double y2yGasCostRate = roundDouble(y2yGasCost == 0.0 ? 0.0 : (currentGasCost - y2yGasCost) / y2yGasCost * 100, DECIMAL_PLACES);
        Double y2yUnitCostRate = roundDouble(y2yUnitCost == 0.0 ? 0.0 : (currentUnitCost - y2yUnitCost) / y2yUnitCost * 100, DECIMAL_PLACES);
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
                        .put("production", m2mProductionRate)
                        .put("dewPoint", m2mDewPointRate)
                        .put("electricity", m2mElectricityCostRate)
                        .put("water", m2mWaterCostRate)
                        .put("gas", m2mGasCostRate)
                        .put("unitCost", m2mUnitCostRate)
                        .build())
                .put("y2y", ImmutableMap.<String, Object>builder()
                        .put("production", y2yProductionRate)
                        .put("dewPoint", y2yDewPointRate)
                        .put("electricity", y2yElectricityCostRate)
                        .put("water", y2yWaterCostRate)
                        .put("gas", y2yGasCostRate)
                        .put("unitCost", y2yUnitCostRate)
                        .build())
                .build();
    }

    private Map<String, Object> getMonthEnergyAnalysis() {
        // 查询水费价格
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
        Double currentElectricityBill = getElectricityBillByMonth(currentMonth);
        Double currentWaterCost = getWaterCostByMonth(currentMonth);
        Double currentGasCost = getGasCostByMonth(currentMonth);
        Double currentUnitCost = roundDouble(currentProduction == 0.0 ? 0.0 : (currentElectricityBill + waterFee * currentWaterCost) / currentProduction, DECIMAL_PLACES);
        // 获取环比数据
        String m2m = formatter.format(LocalDate.now().minusMonths(1));
        Double m2mProduction = getProductionValueByMonth(m2m);
        Double m2mDewPoint = getDewPointByMonth(m2m);
        Double m2mElectricityCost = getElectricityCostByMonth(m2m);
        Double m2mElectricityBill = getElectricityBillByMonth(m2m);
        Double m2mWaterCost = getWaterCostByMonth(m2m);
        Double m2mGasCost = getGasCostByMonth(m2m);
        Double m2mUnitCost = roundDouble(m2mProduction == 0.0 ? 0.0 : (m2mElectricityBill + waterFee * m2mWaterCost) / m2mProduction, DECIMAL_PLACES);
        // 计算环比增减百分比
        Double m2mProductionRate = roundDouble(m2mProduction == 0.0 ? 0.0 : (currentProduction - m2mProduction) / m2mProduction * 100, DECIMAL_PLACES);
        Double m2mDewPointRate = roundDouble(m2mDewPoint == 0.0 ? 0.0 : (currentDewPoint - m2mDewPoint) / m2mDewPoint * 100, DECIMAL_PLACES);
        Double m2mElectricityCostRate = roundDouble(m2mElectricityCost == 0.0 ? 0.0 : (currentElectricityCost - m2mElectricityCost) / m2mElectricityCost * 100, DECIMAL_PLACES);
        Double m2mWaterCostRate = roundDouble(m2mWaterCost == 0.0 ? 0.0 : (currentWaterCost - m2mWaterCost) / m2mWaterCost * 100, DECIMAL_PLACES);
        Double m2mGasCostRate = roundDouble(m2mGasCost == 0.0 ? 0.0 : (currentGasCost - m2mGasCost) / m2mGasCost * 100, DECIMAL_PLACES);
        Double m2mUnitCostRate = roundDouble(m2mUnitCost == 0.0 ? 0.0 : (currentUnitCost - m2mUnitCost) / m2mUnitCost * 100, DECIMAL_PLACES);
        // 获取同比数据
        String y2y = formatter.format(LocalDate.now().minusYears(1));
        Double y2yProduction = getProductionValueByMonth(y2y);
        Double y2yDewPoint = getDewPointByMonth(y2y);
        Double y2yElectricityCost = getElectricityCostByMonth(y2y);
        Double y2yElectricityBill = getElectricityBillByMonth(y2y);
        Double y2yWaterCost = getWaterCostByMonth(y2y);
        Double y2yGasCost = getGasCostByMonth(y2y);
        Double y2yUnitCost = roundDouble(y2yProduction == 0.0 ? 0.0 : (y2yElectricityBill + waterFee * y2yWaterCost) / y2yProduction, DECIMAL_PLACES);
        // 计算同比增减百分比
        Double y2yProductionRate = roundDouble(y2yProduction == 0.0 ? 0.0 : (currentProduction - y2yProduction) / y2yProduction * 100, DECIMAL_PLACES);
        Double y2yDewPointRate = roundDouble(y2yDewPoint == 0.0 ? 0.0 : (currentDewPoint - y2yDewPoint) / y2yDewPoint * 100, DECIMAL_PLACES);
        Double y2yElectricityCostRate = roundDouble(y2yElectricityCost == 0.0 ? 0.0 : (currentElectricityCost - y2yElectricityCost) / y2yElectricityCost * 100, DECIMAL_PLACES);
        Double y2yWaterCostRate = roundDouble(y2yWaterCost == 0.0 ? 0.0 : (currentWaterCost - y2yWaterCost) / y2yWaterCost * 100, DECIMAL_PLACES);
        Double y2yGasCostRate = roundDouble(y2yGasCost == 0.0 ? 0.0 : (currentGasCost - y2yGasCost) / y2yGasCost * 100, DECIMAL_PLACES);
        Double y2yUnitCostRate = roundDouble(y2yUnitCost == 0.0 ? 0.0 : (currentUnitCost - y2yUnitCost) / y2yUnitCost * 100, DECIMAL_PLACES);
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
                        .put("production", m2mProductionRate)
                        .put("dewPoint", m2mDewPointRate)
                        .put("electricity", m2mElectricityCostRate)
                        .put("water", m2mWaterCostRate)
                        .put("gas", m2mGasCostRate)
                        .put("unitCost", m2mUnitCostRate)
                        .build())
                .put("y2y", ImmutableMap.<String, Object>builder()
                        .put("production", y2yProductionRate)
                        .put("dewPoint", y2yDewPointRate)
                        .put("electricity", y2yElectricityCostRate)
                        .put("water", y2yWaterCostRate)
                        .put("gas", y2yGasCostRate)
                        .put("unitCost", y2yUnitCostRate)
                        .build())
                .build();
    }

    private Map<String, Object> totalWeekEnergyAnalysis() {
        // 查询水费价格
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
        Double currentDewPoint = currentWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByDay)
                .average()
                .orElse(0.0);
        Double currentElectricityCost = roundDouble(currentWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByDay)
                .sum(), DECIMAL_PLACES);
        Double currentElectricityBill = currentWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityBillByDay)
                .sum();
        Double currentWaterCost = currentWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByDay)
                .sum();
        Double currentGasCost = currentWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByDay)
                .sum();
        Double currentUnitCost = roundDouble(currentProduction == 0.0 ? 0.0 : (currentElectricityBill + waterFee * currentWaterCost) / currentProduction, DECIMAL_PLACES);
        // 获取环比数据
        List<String> lastWeek = getLastWeek();
        Double lastProduction = lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getProductionValueByDay)
                .sum();
        Double lastDewPoint = lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getDewPointByDay)
                .average()
                .orElse(0.0);
        Double lastElectricityCost = lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityCostByDay)
                .sum();
        Double lastElectricityBill = lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getElectricityBillByDay)
                .sum();
        Double lastWaterCost = lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getWaterCostByDay)
                .sum();
        Double lastGasCost = lastWeek.parallelStream()
                .peek(day -> SecurityContextHolder.getContext().setAuthentication(authentication))
                .mapToDouble(this::getGasCostByDay)
                .sum();
        Double lastUnitCost = roundDouble(lastProduction == 0.0 ? 0.0 : (lastElectricityBill + waterFee * lastWaterCost) / lastProduction, DECIMAL_PLACES);
        // 计算环比增减百分比
        Double productionRate = lastProduction == 0.0 ? 0.0 : roundDouble((currentProduction - lastProduction) / lastProduction, DECIMAL_PLACES);
        Double dewPointRate = lastDewPoint == 0.0 ? 0.0 : roundDouble((currentDewPoint - lastDewPoint) / lastDewPoint, DECIMAL_PLACES);
        Double electricityRate = lastElectricityCost == 0.0 ? 0.0 : roundDouble((currentElectricityCost - lastElectricityCost) / lastElectricityCost, DECIMAL_PLACES);
        Double waterRate = lastWaterCost == 0.0 ? 0.0 : roundDouble((currentWaterCost - lastWaterCost) / lastWaterCost, DECIMAL_PLACES);
        Double gasRate = lastGasCost == 0.0 ? 0.0 : roundDouble((currentGasCost - lastGasCost) / lastGasCost, DECIMAL_PLACES);
        Double unitRate = lastUnitCost == 0.0 ? 0.0 : roundDouble(lastProduction == 0.0 ? 0.0 : (currentUnitCost - lastUnitCost) / lastUnitCost, DECIMAL_PLACES);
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
        // 查询水费价格
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取当天数据
        String today = DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1));
        Double todayProduction = getProductionValueByDay(today);
        Double todayDewPoint = getDewPointByDay(today);
        Double todayElectricityCost = getElectricityCostByDay(today);
        Double todayElectricityBill = getElectricityBillByDay(today);
        Double todayWaterCost = getWaterCostByDay(today);
        Double todayGasCost = getGasCostByDay(today);
        Double todayUnitCost = roundDouble(todayProduction == 0.0 ? 0.0 : (todayElectricityBill + waterFee * todayWaterCost) / todayProduction, DECIMAL_PLACES);
        // 获取环比数据
        String yesterday = DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), DECIMAL_PLACES));
        Double yesterdayProduction = getProductionValueByDay(yesterday);
        Double yesterdayDewPoint = getDewPointByDay(yesterday);
        Double yesterdayElectricityCost = getElectricityCostByDay(yesterday);
        Double yesterdayElectricityBill = getElectricityBillByDay(yesterday);
        Double yesterdayWaterCost = getWaterCostByDay(yesterday);
        Double yesterdayGasCost = getGasCostByDay(yesterday);
        Double yesterdayUnitCost = roundDouble(yesterdayProduction == 0.0 ? 0.0 : (yesterdayElectricityBill + waterFee * yesterdayWaterCost) / yesterdayProduction, DECIMAL_PLACES);
        // 计算环比增减百分比
        Double productionRate = yesterdayProduction == 0.0 ? 0.0 : roundDouble((todayProduction - yesterdayProduction) / yesterdayProduction, DECIMAL_PLACES);
        Double dewPointRate = yesterdayDewPoint == 0.0 ? 0.0 : roundDouble((todayDewPoint - yesterdayDewPoint) / yesterdayDewPoint, DECIMAL_PLACES);
        Double electricityRate = yesterdayElectricityCost == 0.0 ? 0.0 : roundDouble((todayElectricityCost - yesterdayElectricityCost) / yesterdayElectricityCost, DECIMAL_PLACES);
        Double waterRate = yesterdayWaterCost == 0.0 ? 0.0 : roundDouble((todayWaterCost - yesterdayWaterCost) / yesterdayWaterCost, DECIMAL_PLACES);
        Double gasRate = yesterdayGasCost == 0.0 ? 0.0 : roundDouble((todayGasCost - yesterdayGasCost) / yesterdayGasCost, DECIMAL_PLACES);
        Double unitRate = yesterdayUnitCost == 0.0 ? 0.0 : roundDouble((todayUnitCost - yesterdayUnitCost) / yesterdayUnitCost, DECIMAL_PLACES);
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
        // 查询水费价格
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(getAgentId(), getCustomerId()))
                .orElse(0.0);
        // 获取今日数据
        String today = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        Double todayElectricityCost = getElectricityCostByDay(today);
        Double todayElectricityBill = getElectricityBillByDay(today);
        Double todayWaterCost = getWaterCostByDay(today);
        Double todayGasCost = getGasCostByDay(today);
        Double todyCarbon = roundDouble(electricityCoe * todayElectricityCost + waterCoe * todayWaterCost, DECIMAL_PLACES);
        Double todayProductionCost = roundDouble(todayElectricityBill + waterFee * todayWaterCost, DECIMAL_PLACES);
        // 获取昨日数据
        String yesterday = DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getDateBefore(new Date(), 1));
        Double yesterdayElectricityCost = getElectricityCostByDay(yesterday);
        Double yesterdayElectricityBill = getElectricityBillByDay(yesterday);
        Double yesterdayWaterCost = getWaterCostByDay(yesterday);
        Double yesterdayGasCost = getGasCostByDay(yesterday);
        Double yesterdayCarbon = roundDouble(electricityCoe * yesterdayElectricityCost + waterCoe * yesterdayWaterCost, DECIMAL_PLACES);
        Double yesterdayProductionCost = roundDouble(yesterdayElectricityBill + waterFee * yesterdayWaterCost, DECIMAL_PLACES);
        // 计算差值
        Double electricityDiff = roundDouble(todayElectricityCost - yesterdayElectricityCost, DECIMAL_PLACES);
        Double waterDiff = roundDouble(todayWaterCost - yesterdayWaterCost, DECIMAL_PLACES);
        Double gasDiff = roundDouble(todayGasCost - yesterdayGasCost, DECIMAL_PLACES);
        Double carbonDiff = roundDouble(todyCarbon - yesterdayCarbon, DECIMAL_PLACES);
        Double productionCostDiff = roundDouble(todayProductionCost - yesterdayProductionCost, DECIMAL_PLACES);
        // 计算差值百分比
        Double electricityPercent = yesterdayElectricityCost == 0.0 ? 100 : roundDouble((electricityDiff / yesterdayElectricityCost) * 100, DECIMAL_PLACES);
        Double waterPercent = yesterdayWaterCost == 0.0 ? 100 : roundDouble((waterDiff / yesterdayWaterCost) * 100, DECIMAL_PLACES);
        Double gasPercent = yesterdayGasCost == 0.0 ? 100 : roundDouble((gasDiff / yesterdayGasCost) * 100, DECIMAL_PLACES);
        Double carbonPercent = yesterdayCarbon == 0.0 ? 100 : roundDouble((carbonDiff / yesterdayCarbon) * 100, DECIMAL_PLACES);
        Double productionCostPercent = yesterdayProductionCost == 0.0 ? 100 : roundDouble((productionCostDiff / yesterdayProductionCost) * 100, DECIMAL_PLACES);
        // 获取参考值（过去30天工作日截尾平均）
        Double electricityReference = getElectricityReference();
        Double waterReference = getWaterReference();
        Double carbonReference = getCarbonReference(electricityCoe, waterCoe);
        return ImmutableMap.<String, Object>builder()
                .put("electricity", ImmutableMap.of(
                        "today", todayElectricityCost,
                        "yesterday", yesterdayElectricityCost,
                        "diff", electricityDiff,
                        "percent", electricityPercent,
                        "reference", electricityReference
                ))
                .put("water", ImmutableMap.of(
                        "today", todayWaterCost,
                        "yesterday", yesterdayWaterCost,
                        "diff", waterDiff,
                        "percent", waterPercent,
                        "reference", waterReference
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
                        "percent", carbonPercent,
                        "reference", carbonReference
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

        // 获取当前用户的归属信息
        Long customerId = getCustomerId();
        Long agentId = getAgentId();

        // 获取设备状态统计（按产品类型分组，基于用户归属，不受传入的deviceIds限制）
        // 注意：deviceIds 参数在此方法中已不再使用，保留是为了兼容前端调用
        Map<String, Object> deviceStatusStats = deviceService.getDeviceStatusByProductType(null, customerId, agentId);

        // 构建干燥机统计数据
        Map<String, Object> dryerStats = new HashMap<>();
        dryerStats.put("running", deviceStatusStats.getOrDefault("dryer_running", 0L));
        dryerStats.put("shutdown", deviceStatusStats.getOrDefault("dryer_shutdown", 0L));
        dryerStats.put("offline", deviceStatusStats.getOrDefault("dryer_offline", 0L));
        dryerStats.put("maintain", deviceStatusStats.getOrDefault("dryer_maintain", 0L));
        dryerStats.put("fault", deviceStatusStats.getOrDefault("dryer_fault", 0L));

        // 构建空压机统计数据
        Map<String, Object> compressorStats = new HashMap<>();
        compressorStats.put("running", deviceStatusStats.getOrDefault("compressor_running", 0L));
        compressorStats.put("shutdown", deviceStatusStats.getOrDefault("compressor_shutdown", 0L));
        compressorStats.put("offline", deviceStatusStats.getOrDefault("compressor_offline", 0L));
        compressorStats.put("maintain", deviceStatusStats.getOrDefault("compressor_maintain", 0L));
        compressorStats.put("fault", deviceStatusStats.getOrDefault("compressor_fault", 0L));

        return ImmutableMap.<String, Object>builder()
                .put("dewPoint", dewPoint)
                .put("realtimeFlow", realtimeFlow)
                .put("outAirCompress", outAirCompress)
                .put("dryer", dryerStats)
                .put("compressor", compressorStats)
                .build();
    }

}
