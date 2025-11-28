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
@RequestMapping("/index")
@RestController
public class IndexController {

    private static final Logger log = LoggerFactory.getLogger(IndexController.class);
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private TDEngineDeviceDataServiceImpl deviceDataService;
    @Resource
    private DataAnalysisCacheService dataAnalysisCacheService;
    @Resource
    private IBsProductionRecordService productionRecordService;
    @Resource
    private IBsCarbonEmissionService carbonEmissionService;
    @Resource
    private IBsElectricityTariffService electricityTariffService;
    @Resource
    private IBsWaterFeeService waterFeeService;
    @Resource
    private IBsMaterialCostRecordService materialCostRecordService;
    @Resource
    private IBsDeviceStopRecordService deviceStopRecordService;
    @Resource
    private IBsDeviceService deviceService;
    @Resource
    private IBsGatewayService gatewayService;
    @Resource
    private IBsRepairBillService repairBillService;
    @Resource
    private ISysUserService sysUserService;
    @Resource
    private RedisCache redisCache;
    @Resource
    private IBsDeviceAlertService deviceAlertService;
    @Resource
    private IBsEndCustomerService endCustomerService;
    @Resource
    private IBsWaterCostService waterCostService;
    @Resource
    private IBsElectricityCostService electricityCostService;
    @Resource
    private DeptCacheUtils deptCacheUtils;

    @Resource
    private DataDrillCacheManager dataDrillCacheManager;
    @Resource
    private IBsHardwareService hardwareService;
    @Resource
    private IBsFqcRecordService fqcRecordService;

    private final Set<String> groupOptionSet = ImmutableSet.of("minute15", "hour", "day", "month");

    private Double getWaterCost(List<Long> deviceIds, String timeStart, String timeEnd) {
        Double waterCost = Optional.ofNullable(deviceDataService.getPropertyDiff("总用水量", deviceIds, timeStart, timeStart))
                .orElse(0.0);

        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        Double result = Optional.ofNullable(waterCostService.sumWaterCost(agentId, customerId, timeStart, timeEnd))
                .orElse(0.0);
        return waterCost + result;
    }

    private List<Map<String, Object>> getWaterCostByGroup(List<Long> deviceIds, Date timeStart, Date timeEnd, String groupOption) {
        List<Map<String, Object>> wasterCostMap = Optional.ofNullable(
                        deviceDataService.getPropertyDiffByDevice("总用水量", deviceIds, timeStart, timeEnd, groupOption))
                .orElse(Collections.emptyList());

        // 补全缺失的时间点，确保返回完整的时间序列
        wasterCostMap = TimeSeriesUtils.fillMissingTimePointsWithCompleteDeviceDataAndDeviceList(
                wasterCostMap, timeStart, timeEnd, groupOption, deviceIds);

        // 补全缺失的时间点，保持设备数据结构完整
        wasterCostMap = TimeSeriesUtils.fillMissingTimePointsWithCompleteDeviceData(wasterCostMap, timeStart, timeEnd, groupOption);

        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        for (Map<String, Object> data : wasterCostMap) {
            // 安全地获取时间字段
            Object timeObj = data.get("time");
            String timeStr;
            if (timeObj instanceof String) {
                timeStr = (String) timeObj;
            } else if (timeObj instanceof Date) {
                timeStr = DateUtils.parseDateToStr("yyyy-MM-dd", (Date) timeObj);
            } else {
                timeStr = String.valueOf(timeObj);
            }

            Date bucketStartDate = Optional.ofNullable(timeStr)
                    .map(DateUtils::parseDate)
                    .orElse(new Date());
            Date bucketEndDate;

            Calendar cal = Calendar.getInstance();
            cal.setTime(bucketStartDate);

            switch (groupOption) {
                case "hour":
                    cal.add(Calendar.HOUR_OF_DAY, 1);
                    bucketEndDate = cal.getTime();
                    break;
                case "day":
                    cal.add(Calendar.DAY_OF_YEAR, 1);
                    bucketEndDate = cal.getTime();
                    break;
                case "month":
                    cal.add(Calendar.MONTH, 1);
                    bucketEndDate = cal.getTime();
                    break;
                default:
                    // 不支持的时间分组选项，直接跳过
                    continue;
            }

            String bucketStartTimeStr = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, bucketStartDate);
            String bucketEndTimeStr = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, bucketEndDate);

            Double manualCost = Optional.ofNullable(waterCostService.sumWaterCost(agentId, customerId, bucketStartTimeStr, bucketEndTimeStr)).orElse(0.0);
            Double deviceCost = Optional.ofNullable(data.get("value")).map(String::valueOf).map(Double::parseDouble).orElse(0.0);

            data.put("value", deviceCost + manualCost);
        }
        return wasterCostMap;
    }

    public Double getElectricityCost(List<Long> deviceIds, String timeStart, String timeEnd) {
        Double electricityCost = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, timeStart, timeEnd))
                .orElse(0.0);

        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        Double result = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, timeStart, timeEnd))
                .orElse(0.0);
        return electricityCost + result;
    }

    private List<Map<String, Object>> getElectricityCostByGroup(List<Long> deviceIds, Date timeStart, Date timeEnd, String groupOption) {
        List<Map<String, Object>> electricityCostMap = Optional.ofNullable(
                        deviceDataService.getPropertyDiffByDevice("当前总有功电能", deviceIds, timeStart, timeEnd, groupOption))
                .orElse(Collections.emptyList());

        // 补全缺失的时间点，保持设备数据结构完整
        electricityCostMap = TimeSeriesUtils.fillMissingTimePointsWithCompleteDeviceDataAndDeviceList(
                electricityCostMap, timeStart, timeEnd, groupOption, deviceIds);

        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        for (Map<String, Object> data : electricityCostMap) {
            // 安全地获取时间字段
            Object timeObj = data.get("time");
            String timeStr;
            if (timeObj instanceof String) {
                timeStr = (String) timeObj;
            } else if (timeObj instanceof Date) {
                timeStr = DateUtils.parseDateToStr("yyyy-MM-dd", (Date) timeObj);
            } else {
                timeStr = String.valueOf(timeObj);
            }

            Date bucketStartDate = Optional.ofNullable(timeStr)
                    .map(DateUtils::parseDate)
                    .orElse(new Date());
            Date bucketEndDate;

            Calendar cal = Calendar.getInstance();
            cal.setTime(bucketStartDate);

            switch (groupOption) {
                case "minute15":
                    cal.add(Calendar.MINUTE, 15);
                    bucketEndDate = cal.getTime();
                    break;
                case "hour":
                    cal.add(Calendar.HOUR_OF_DAY, 1);
                    bucketEndDate = cal.getTime();
                    break;
                case "day":
                    cal.add(Calendar.DAY_OF_YEAR, 1);
                    bucketEndDate = cal.getTime();
                    break;
                case "month":
                    cal.add(Calendar.MONTH, 1);
                    bucketEndDate = cal.getTime();
                    break;
                default:
                    // 不支持的时间分组选项，直接跳过
                    continue;
            }

            String bucketStartTimeStr = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, bucketStartDate);
            String bucketEndTimeStr = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, bucketEndDate);

            Double manualCost = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, bucketStartTimeStr, bucketEndTimeStr)).orElse(0.0);
            Double deviceCost = Optional.ofNullable(data.get("value")).map(String::valueOf).map(Double::parseDouble).orElse(0.0);

            data.put("value", deviceCost + manualCost);
        }
        return electricityCostMap;
    }

    @ApiOperation("获取当前用户标识")
    @GetMapping("/current/user/flag")
    public AjaxResult getCurrentUserFlag() {
        Long deptId = SecurityUtils.getDeptId();
        String result = deptCacheUtils.getOrSet(deptId, "getCurrentUserFlag", () -> belongUtil.getUserDashboardFlag());
        return AjaxResult.success(result);
    }

    @ApiOperation("获取数据钻取数据")
    @PostMapping("/data/analysis")
    public AjaxResult getDataAnalysis(@RequestBody Map<String, String> params) {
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

        // 获取部门ID和设备列表
        Long deptId = SecurityUtils.getDeptId();
        List<Long> deviceIds = dataAnalysisCacheService.getCachedDeviceIds(deptId);
        if (deviceIds == null || deviceIds.isEmpty()) {
            log.warn("部门{}没有找到设备列表，返回空结果", deptId);
            Map<String, Object> emptyResult = createEmptyDataStructure(dataFlags);
            return AjaxResult.success(emptyResult);
        }

        // 获取归属信息（用于权限控制）
        Belong belong = belongUtil.getBelong();
        Long customerId = null;
        Long agentId = null;
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        // 检查时间范围，对于大时间范围进行优化
        long diffInMillies = endDate.getTime() - startDate.getTime();
        long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

        // 对于30天以上的查询，强制使用天级聚合
        if (diffInDays > 30 && "hour".equals(groupOption)) {
            log.warn("时间范围超过30天（{}天），自动调整聚合粒度从小时改为天", diffInDays);
            groupOption = "day";
        }

        log.info("数据钻取查询：时间范围{}天，聚合粒度：{}", diffInDays, groupOption);

        // 解析数据标识并独立处理每个数据类型
        Set<String> flagSet = ImmutableSet.copyOf(dataFlags.split(","));
        Map<String, Object> result = new HashMap<>();

        // 为每个数据类型独立获取数据（带1分钟缓存）
        for (String dataFlag : flagSet) {
            String trimmedFlag = dataFlag.trim();
            try {
                Object data = getDataByFlag(deptId, trimmedFlag, deviceIds, startDate, endDate, timeStart, timeEnd, groupOption, customerId, agentId);
                if (data != null) {
                    result.putAll((Map<String, Object>) data);
                }
            } catch (Exception e) {
                log.error("获取数据类型 {} 失败", trimmedFlag, e);
                // 为失败的数据类型创建空数据结构
                Map<String, Object> emptyData = createEmptyDataStructureForFlag(trimmedFlag, startDate, endDate, groupOption);
                result.putAll(emptyData);
            }
        }

        long endTime = System.currentTimeMillis();
        long responseTime = endTime - startTime;
        if (responseTime > 3000) {
            log.warn("数据分析接口响应时间过长: {}ms", responseTime);
        } else if (responseTime > 1000) {
            log.info("数据分析接口响应时间: {}ms", responseTime);
        }

        return AjaxResult.success(result);
    }

    /**
     * 根据数据标识获取对应的数据（使用智能时间点缓存）
     * 每个数据类型完全独立，不依赖其他数据类型的结果
     */
    private Map<String, Object> getDataByFlag(Long deptId, String dataFlag, List<Long> deviceIds,
                                              Date startDate, Date endDate, String timeStart, String timeEnd,
                                              String groupOption, Long customerId, Long agentId) {

        Map<String, Object> flagResult = new HashMap<>();

        switch (dataFlag) {
            case "总水量":
                List<Map<String, Object>> waterUseData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> getWaterUseData(deviceIds, startDate, endDate, groupOption));
                flagResult.put("waterUse", waterUseData);
                break;
            case "总电量":
                List<Map<String, Object>> electricityUseData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> getElectricityUseData(deviceIds, startDate, endDate, groupOption));
                flagResult.put("electricityUse", electricityUseData);
                break;
            case "总气量":
                List<Map<String, Object>> gasUseData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> getGasUseData(deviceIds, startDate, endDate, groupOption));
                flagResult.put("gasUse", gasUseData);
                break;
            case "碳排放":
                List<Map<String, Object>> carbonEmissionData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> convertToObjectList(getCarbonEmissionData(deviceIds, startDate, endDate, groupOption, customerId, agentId, timeStart, timeEnd)));
                flagResult.put("carbonEmission", carbonEmissionData);
                break;
            case "压力露点":
                List<Map<String, Object>> airPressData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> getAirPressData(deviceIds, startDate, endDate, groupOption));
                flagResult.put("airPress", airPressData);
                break;
            case "排气温度":
                List<Map<String, Object>> exhaustTemperatureData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> getExhaustTemperatureData(deviceIds, startDate, endDate, groupOption));
                flagResult.put("exhaustTemperature", exhaustTemperatureData);
                break;
            case "排气压力":
                List<Map<String, Object>> airSupplierData = dataDrillCacheManager.getTimeRangeData(
                    deptId, "供气压力", startDate, endDate, groupOption,
                    () -> {
                        List<Map<String, Object>> data = Optional.ofNullable(
                                deviceDataService.getPropertyAvg("供气压力", deviceIds, startDate, endDate, groupOption))
                            .orElse(Collections.emptyList());
                        return TimeSeriesUtils.fillMissingTimePoints(data, startDate, endDate, groupOption);
                    });
                flagResult.put("airSupplier", airSupplierData);
                break;
            case "末端压力":
                List<Map<String, Object>> terminalPressureData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> getTerminalPressureData(deviceIds, startDate, endDate, groupOption));
                flagResult.put("terminalPressure", terminalPressureData);
                break;
            case "产值":
                List<Map<String, Object>> productionData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> getProductionData(customerId, agentId, timeStart, timeEnd, startDate, endDate, groupOption));
                flagResult.put("production", productionData);
                break;
            case "材料损耗率":
                List<Map<String, Object>> materialLossRateData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> convertToObjectList(getMaterialLossRateData(customerId, agentId, timeStart, timeEnd, startDate, endDate, groupOption)));
                flagResult.put("materialLossRate", materialLossRateData);
                break;
            case "不良率":
                List<Map<String, Object>> defectRateData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> convertToObjectList(getDefectRateData(customerId, agentId, timeStart, timeEnd, startDate, endDate, groupOption)));
                flagResult.put("defectRate", defectRateData);
                break;
            case "单位生产能耗":
                List<Map<String, Object>> unitEnergyCostData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> convertToObjectList(getUnitEnergyCostData(deviceIds, startDate, endDate, groupOption, customerId, agentId, timeStart, timeEnd)));
                flagResult.put("unitEnergyCost", unitEnergyCostData);
                break;
            case "故障停机时间":
                List<Map<String, Object>> deviceStopTimeData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> getDeviceStopTimeData(deviceIds, timeStart, timeEnd, startDate, endDate, groupOption));
                flagResult.put("deviceStopTime", deviceStopTimeData);
                break;
            case "水费":
                List<Map<String, Object>> waterFeeData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> getWaterFeeData(deviceIds, startDate, endDate, groupOption, customerId, agentId, timeStart, timeEnd));
                flagResult.put("waterFee", waterFeeData);
                break;
            case "电费":
                List<Map<String, Object>> electricityFeeData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> getElectricityFeeData(deviceIds, startDate, endDate, groupOption, customerId, agentId, timeStart, timeEnd));
                flagResult.put("electricityFee", electricityFeeData);
                break;
            case "总能耗费用":
                List<Map<String, Object>> energyCostData = dataDrillCacheManager.getTimeRangeData(
                    deptId, dataFlag, startDate, endDate, groupOption,
                    () -> convertToObjectList(getEnergyCostData(deviceIds, startDate, endDate, groupOption, customerId, agentId, timeStart, timeEnd)));
                flagResult.put("energyCost", energyCostData);
                break;
            default:
                log.warn("未知的数据标识: {}", dataFlag);
                break;
        }

        return flagResult;
    }

    /**
     * 供气压力数据的缓存处理（包含两个数据系列）
     */
    private Map<String, Object> getAirPressureDataWithCache(Long deptId, List<Long> deviceIds,
                                                            Date startDate, Date endDate, String groupOption) {
        Map<String, Object> result = new HashMap<>();

        // 工作压力数据
        List<Map<String, Object>> airWorkData = dataDrillCacheManager.getTimeRangeData(
            deptId, "工作压力", startDate, endDate, groupOption,
            () -> {
                List<Map<String, Object>> data = Optional.ofNullable(
                        deviceDataService.getPropertyAvg("工作压力", deviceIds, startDate, endDate, groupOption))
                    .orElse(Collections.emptyList());
                return TimeSeriesUtils.fillMissingTimePoints(data, startDate, endDate, groupOption);
            });
        result.put("airWork", airWorkData);

        // 供气压力数据
        List<Map<String, Object>> airSupplierData = dataDrillCacheManager.getTimeRangeData(
            deptId, "供气压力", startDate, endDate, groupOption,
            () -> {
                List<Map<String, Object>> data = Optional.ofNullable(
                        deviceDataService.getPropertyAvg("供气压力", deviceIds, startDate, endDate, groupOption))
                    .orElse(Collections.emptyList());
                return TimeSeriesUtils.fillMissingTimePoints(data, startDate, endDate, groupOption);
            });
        result.put("airSupplier", airSupplierData);

        return result;
    }

    /**
     * 将Map<String, String>列表转换为Map<String, Object>列表
     * 用于兼容缓存管理器的泛型要求
     */
    @SuppressWarnings("unchecked")
    private List<Map<String, Object>> convertToObjectList(List<Map<String, String>> stringMapList) {
        if (stringMapList == null) {
            return Collections.emptyList();
        }

        List<Map<String, Object>> result = new ArrayList<>();
        for (Map<String, String> stringMap : stringMapList) {
            Map<String, Object> objectMap = new HashMap<>();
            objectMap.putAll(stringMap);
            result.add(objectMap);
        }
        return result;
    }



    /**
     * 获取用水量数据（独立实现）
     */
    private List<Map<String, Object>> getWaterUseData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        return getWaterCostByGroup(deviceIds, startDate, endDate, groupOption);
    }

    /**
     * 获取用电量数据（独立实现）
     */
    private List<Map<String, Object>> getElectricityUseData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        return getElectricityCostByGroup(deviceIds, startDate, endDate, groupOption);
    }

    /**
     * 获取用气量数据（独立实现）
     */
    private List<Map<String, Object>> getGasUseData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        List<Map<String, Object>> gasData = Optional.ofNullable(
                        deviceDataService.getPropertyDiffByDevice("累积流量", deviceIds, startDate, endDate, groupOption))
                .orElse(Collections.emptyList());
        // 补全缺失的时间点，保持设备数据结构完整
        return TimeSeriesUtils.fillMissingTimePointsWithCompleteDeviceDataAndDeviceList(
                gasData, startDate, endDate, groupOption, deviceIds);
    }

    /**
     * 获取压力露点数据（独立实现）
     */
    private List<Map<String, Object>> getAirPressData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        List<Map<String, Object>> airPressData = Optional.ofNullable(
                        deviceDataService.getPropertyAvg("压力露点", deviceIds, startDate, endDate, groupOption))
                .orElse(Collections.emptyList());
        // 补全缺失的时间点
        return TimeSeriesUtils.fillMissingTimePoints(airPressData, startDate, endDate, groupOption);
    }

    /**
     * 获取排气温度数据（独立实现）
     */
    private List<Map<String, Object>> getExhaustTemperatureData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        List<Map<String, Object>> exhaustTemperatureData = Optional.ofNullable(
                        deviceDataService.getPropertyAvg("排气温度", deviceIds, startDate, endDate, groupOption))
                .orElse(Collections.emptyList());
        // 补全缺失的时间点
        return TimeSeriesUtils.fillMissingTimePoints(exhaustTemperatureData, startDate, endDate, groupOption);
    }

    /**
     * 获取末端压力数据（独立实现）
     * 过滤出开启了"是否末端压力"开关的设备
     */
    private List<Map<String, Object>> getTerminalPressureData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        // 过滤出开启了"是否末端压力"开关的设备
        List<Long> terminalPressureDeviceIds = Optional.ofNullable(deviceService.selectBsDeviceByIds(deviceIds))
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> "1".equals(device.getIsTerminalPressure()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());

        // 如果没有符合条件的设备，返回空时间序列
        if (terminalPressureDeviceIds.isEmpty()) {
            return TimeSeriesUtils.fillMissingTimePoints(Collections.emptyList(), startDate, endDate, groupOption);
        }

        List<Map<String, Object>> terminalPressureData = Optional.ofNullable(
                        deviceDataService.getPropertyAvg("工作压力", terminalPressureDeviceIds, startDate, endDate, groupOption))
                .orElse(Collections.emptyList());
        // 补全缺失的时间点
        return TimeSeriesUtils.fillMissingTimePoints(terminalPressureData, startDate, endDate, groupOption);
    }

    /**
     * 获取供气压力数据（独立实现）
     */
    private Map<String, Object> getAirPressureData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        Map<String, Object> result = new HashMap<>();

        List<Map<String, Object>> airWorkData = Optional.ofNullable(
                        deviceDataService.getPropertyAvg("工作压力", deviceIds, startDate, endDate, groupOption))
                .orElse(Collections.emptyList());
        // 补全缺失的时间点
        airWorkData = TimeSeriesUtils.fillMissingTimePoints(airWorkData, startDate, endDate, groupOption);
        result.put("airWork", airWorkData);

        List<Map<String, Object>> airSupplierData = Optional.ofNullable(
                        deviceDataService.getPropertyAvg("供气压力", deviceIds, startDate, endDate, groupOption))
                .orElse(Collections.emptyList());
        // 补全缺失的时间点
        airSupplierData = TimeSeriesUtils.fillMissingTimePoints(airSupplierData, startDate, endDate, groupOption);
        result.put("airSupplier", airSupplierData);

        return result;
    }

    /**
     * 获取产值数据（独立实现）
     */
    private List<Map<String, Object>> getProductionData(Long customerId, Long agentId, String timeStart, String timeEnd,
                                                        Date startDate, Date endDate, String groupOption) {
        BsProductionRecord query = new BsProductionRecord();
        BelongUtil.belongSet(query, belongUtil.getBelong());
        query.setParams(ImmutableMap.of(
                "beginRecordDay", timeStart,
                "endRecordDay", timeEnd
        ));
        query.setApprovalStatus("审批通过");
        List<Map<String, Object>> productionData = Optional.ofNullable(productionRecordService.selectBsProductionRecordList(query))
                .orElse(Collections.emptyList())
                .stream()
                .map(record -> {
                    Map<String, Object> item = new HashMap<>();
                    item.put("data", record);
                    item.put("time", DateUtils.parseDateToStr("yyyy-MM-dd", record.getRecordDay()));
                    item.put("value", record.getProductionValue());
                    return item;
                })
                .collect(Collectors.toList());

        // 补全缺失的时间点，确保返回完整的时间序列
        return TimeSeriesUtils.fillMissingTimePoints(productionData, startDate, endDate, groupOption);
    }

    /**
     * 获取总用水量数据（独立实现）
     */
    private List<Map<String, Object>> getTotalWaterUseData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption,
                                                           Long customerId, Long agentId, String timeStart, String timeEnd) {
        return getWaterCostByGroup(deviceIds, startDate, endDate, groupOption);
    }

    /**
     * 获取总用电量数据（独立实现）
     */
    private List<Map<String, Object>> getTotalElectricityUseData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption,
                                                                 Long customerId, Long agentId, String timeStart, String timeEnd) {
        return getElectricityCostByGroup(deviceIds, startDate, endDate, groupOption);
    }

    /**
     * 获取水费数据（独立实现）
     */
    private List<Map<String, Object>> getWaterFeeData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption,
                                                      Long customerId, Long agentId, String timeStart, String timeEnd) {
        Double waterFee = Optional.ofNullable(waterFeeService.getWaterFee(agentId, customerId))
                .orElse(0.0);
        List<Map<String, Object>> totalWaterUse = getWaterCostByGroup(deviceIds, startDate, endDate, groupOption);

        for (Map<String, Object> data : totalWaterUse) {
            Double value = Optional.ofNullable(data.get("value"))
                    .map(String::valueOf)
                    .map(Double::parseDouble)
                    .orElse(0.0);
            data.put("value", value * waterFee);
        }
        return totalWaterUse;
    }

    /**
     * 获取电费数据（独立实现）
     */
    private List<Map<String, Object>> getElectricityFeeData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption,
                                                            Long customerId, Long agentId, String timeStart, String timeEnd) {
        Double electricityTariff = Optional.ofNullable(electricityTariffService.getElectricityTariff(agentId, customerId))
                .orElse(0.0);
        List<Map<String, Object>> totalElectricityUse = getElectricityCostByGroup(deviceIds, startDate, endDate, groupOption);

        for (Map<String, Object> data : totalElectricityUse) {
            Double value = Optional.ofNullable(data.get("value"))
                    .map(String::valueOf)
                    .map(Double::parseDouble)
                    .orElse(0.0);
            data.put("value", value * electricityTariff);
        }
        return totalElectricityUse;
    }

    /**
     * 获取总能耗费用数据（独立实现）
     */
    private List<Map<String, String>> getEnergyCostData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption,
                                                        Long customerId, Long agentId, String timeStart, String timeEnd) {
        List<Map<String, Object>> totalWaterUse = getWaterCostByGroup(deviceIds, startDate, endDate, groupOption);
        List<Map<String, Object>> totalElectricityUse = getElectricityCostByGroup(deviceIds, startDate, endDate, groupOption);

        Double electricityTariff = Optional.ofNullable(electricityTariffService.getElectricityTariff(agentId, customerId))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(waterFeeService.getWaterFee(agentId, customerId))
                .orElse(0.0);

        Map<String, Object> waterUseMap = new HashMap<>();
        for (Map<String, Object> entry : totalWaterUse) {
            String timeKey = safeGetTimeString(entry);
            waterUseMap.put(timeKey, entry.get("value"));
        }

        Map<String, Object> electricityUseMap = new HashMap<>();
        for (Map<String, Object> entry : totalElectricityUse) {
            String timeKey = safeGetTimeString(entry);
            electricityUseMap.put(timeKey, entry.get("value"));
        }

        Set<String> timeSet = new HashSet<>();
        timeSet.addAll(waterUseMap.keySet());
        timeSet.addAll(electricityUseMap.keySet());

        List<Map<String, String>> energyCostResult = new ArrayList<>();
        for (String time : timeSet) {
            Double waterValue = Optional.ofNullable(waterUseMap.get(time))
                    .map(String::valueOf)
                    .map(Double::parseDouble)
                    .orElse(0.0);
            Double electricityValue = Optional.ofNullable(electricityUseMap.get(time))
                    .map(String::valueOf)
                    .map(Double::parseDouble)
                    .orElse(0.0);
            Double energyCost = waterValue * waterFee + electricityValue * electricityTariff;

            Map<String, String> data = new HashMap<>();
            data.put("time", time);
            data.put("value", String.valueOf(energyCost));
            energyCostResult.add(data);
        }
        return energyCostResult;
    }

    /**
     * 获取碳排放量数据（独立实现）
     */
    private List<Map<String, String>> getCarbonEmissionData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption,
                                                            Long customerId, Long agentId, String timeStart, String timeEnd) {
        // 获取碳排放比例
        Double carbonEmission = Optional.ofNullable(carbonEmissionService.getCarbonEmissionConfig(customerId, agentId)).orElse(0.374);
        List<Map<String, String>> energyCost = getEnergyCostData(deviceIds, startDate, endDate, groupOption, customerId, agentId, timeStart, timeEnd);

        for (Map<String, String> data : energyCost) {
            Double value = Optional.ofNullable(data.get("value"))
                    .map(Double::parseDouble)
                    .orElse(0.0);
            data.put("value", String.valueOf(value * carbonEmission));
        }
        return energyCost;
    }

    /**
     * 获取单位生产能耗数据（独立实现）
     * 计算逻辑：总电量（kW·h）÷ 产值（万元）
     * 产值为零时，计算值为零
     */
    private List<Map<String, String>> getUnitEnergyCostData(List<Long> deviceIds, Date startDate, Date endDate, String groupOption,
                                                            Long customerId, Long agentId, String timeStart, String timeEnd) {
        // 获取产值数据
        List<Map<String, Object>> production = getProductionData(customerId, agentId, timeStart, timeEnd, startDate, endDate, groupOption);
        // 获取总电量数据（而不是总能耗费用）
        List<Map<String, Object>> electricityUse = getElectricityUseData(deviceIds, startDate, endDate, groupOption);

        // 构建产值映射表
        Map<String, Double> productionMap = new HashMap<>();
        for (Map<String, Object> productionItem : production) {
            String day = safeGetTimeString(productionItem);
            Double productionValue = Optional.ofNullable(productionItem.get("value"))
                    .map(val -> Double.parseDouble(String.valueOf(val)))
                    .orElse(0.0);
            productionMap.put(day, productionValue);
        }

        // 构建总电量映射表
        Map<String, Double> electricityUseMap = new HashMap<>();
        for (Map<String, Object> data : electricityUse) {
            String time = safeGetTimeString(data);
            Double value = Optional.ofNullable(data.get("value"))
                    .map(val -> Double.parseDouble(String.valueOf(val)))
                    .orElse(0.0);
            electricityUseMap.put(time, value);
        }

        // 计算单位生产能耗：总电量 ÷ 产值
        List<Map<String, String>> unitEnergyCost = new ArrayList<>();
        for (Map.Entry<String, Double> entry : productionMap.entrySet()) {
            Map<String, String> data = new HashMap<>();
            data.put("time", entry.getKey());
            Double electricityValue = electricityUseMap.get(entry.getKey());
            Double productionValue = entry.getValue();

            // 产值为零时，计算值为零
            if (productionValue == null || productionValue == 0) {
                data.put("value", "0");
            } else {
                Double unitCost = Optional.ofNullable(electricityValue).orElse(0.0) / productionValue;
                data.put("value", String.valueOf(unitCost));
            }
            unitEnergyCost.add(data);
        }
        return unitEnergyCost;
    }

    /**
     * 获取材料损耗率数据（独立实现）
     */
    private List<Map<String, String>> getMaterialLossRateData(Long customerId, Long agentId, String timeStart, String timeEnd,
                                                              Date startDate, Date endDate, String groupOption) {
        List<Map<String, Object>> production = getProductionData(customerId, agentId, timeStart, timeEnd, startDate, endDate, groupOption);

        List<Map<String, String>> materialLossResult = new ArrayList<>();
        for (Map<String, Object> productionItem : production) {
            String day = safeGetTimeString(productionItem);

            // 获取材料损耗
            Double materialCost = Optional.ofNullable(
                            materialCostRecordService.getSumCostByTime(agentId, customerId, day + " 00:00:00", day + " 23:59:59"))
                    .orElse(0.0);

            // 计算材料损耗率（材料损耗/产量）
            Double productionValue = Optional.ofNullable(productionItem.get("value"))
                    .map(val -> Double.parseDouble(String.valueOf(val)))
                    .orElse(0.0);
            Double materialLossRate = productionValue > 0 && materialCost > 0 ? materialCost / productionValue : 0.0;

            Map<String, String> data = new HashMap<>();
            data.put("time", day);
            data.put("value", String.valueOf(materialLossRate));
            materialLossResult.add(data);
        }
        return materialLossResult;
    }

    /**
     * 获取不良率数据（独立实现）
     * 调用FQC不良记录服务计算不良率
     */
    private List<Map<String, String>> getDefectRateData(Long customerId, Long agentId, String timeStart, String timeEnd,
                                                        Date startDate, Date endDate, String groupOption) {
        // 先创建一个空的数据列表，然后使用 fillMissingTimePoints 生成完整的时间序列
        List<Map<String, Object>> tempData = new ArrayList<>();

        // 使用 fillMissingTimePoints 生成完整的时间点列表
        List<Map<String, Object>> filledData = TimeSeriesUtils.fillMissingTimePoints(tempData, startDate, endDate, groupOption);

        List<Map<String, String>> defectRateResult = new ArrayList<>();
        for (Map<String, Object> item : filledData) {
            String timePoint = (String) item.get("time");

            // 根据聚合粒度计算时间范围
            String start, end;
            if ("day".equals(groupOption)) {
                start = timePoint + " 00:00:00";
                end = timePoint + " 23:59:59";
            } else if ("month".equals(groupOption)) {
                start = timePoint + "-01 00:00:00";
                // 获取当月最后一天
                Calendar cal = Calendar.getInstance();
                cal.setTime(DateUtils.parseDate(timePoint + "-01"));
                cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
                end = DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 23:59:59";
            } else {
                // 默认按天处理
                start = timePoint + " 00:00:00";
                end = timePoint + " 23:59:59";
            }

            // 调用FQC服务计算不良率
            Double defectRate = fqcRecordService.calculateDefectRate(customerId, agentId, start, end);

            Map<String, String> data = new HashMap<>();
            data.put("time", timePoint);
            data.put("value", String.valueOf(defectRate != null ? defectRate : 0.0));
            defectRateResult.add(data);
        }
        return defectRateResult;
    }

    /**
     * 获取损耗分析数据（独立实现）
     * 当没有数据时，为时间范围内的每一天创建空的记录结构
     */
    private List<Map<String, Object>> getMaterialLossAnalysisData(Long customerId, Long agentId, String timeStart, String timeEnd) {
        BsMaterialCostRecord query = new BsMaterialCostRecord();
        query.setAgentId(agentId);
        query.setCustomerId(customerId);
        query.setParams(ImmutableMap.of(
                "beginRecordDay", timeStart,
                "endRecordDay", timeEnd
        ));
        List<BsMaterialCostRecord> rawData = Optional.ofNullable(materialCostRecordService.selectBsMaterialCostRecordList(query))
                .orElse(Collections.emptyList());

        // 如果有数据，转换为Map格式并返回
        if (!rawData.isEmpty()) {
            return rawData.stream()
                    .map(record -> {
                        Map<String, Object> item = new HashMap<>();
                        item.put("id", record.getId());
                        item.put("code", record.getCode());
                        item.put("customerId", record.getCustomerId());
                        item.put("customerName", record.getCustomerName());
                        item.put("agentId", record.getAgentId());
                        item.put("agentName", record.getAgentName());
                        item.put("name", record.getName());
                        item.put("price", record.getPrice());
                        item.put("count", record.getCount());
                        item.put("reason", record.getReason());
                        item.put("day", record.getDay());
                        item.put("time", DateUtils.parseDateToStr("yyyy-MM-dd", record.getDay()));
                        item.put("value", record.getPrice() != null && record.getCount() != null ?
                                record.getPrice().doubleValue() * record.getCount() : 0.0);
                        return item;
                    })
                    .collect(Collectors.toList());
        }

        // 如果没有数据，创建空的时间序列结构
        Date startDate = DateUtils.parseDate(timeStart);
        Date endDate = DateUtils.parseDate(timeEnd);
        List<Map<String, Object>> emptyData = new ArrayList<>();

        Calendar cal = Calendar.getInstance();
        cal.setTime(startDate);

        while (!cal.getTime().after(endDate)) {
            Map<String, Object> emptyRecord = new HashMap<>();
            emptyRecord.put("id", null);
            emptyRecord.put("code", null);
            emptyRecord.put("customerId", customerId);
            emptyRecord.put("customerName", null);
            emptyRecord.put("agentId", agentId);
            emptyRecord.put("agentName", null);
            emptyRecord.put("name", "无损耗记录");
            emptyRecord.put("price", 0.0);
            emptyRecord.put("count", 0L);
            emptyRecord.put("reason", "无损耗");
            emptyRecord.put("day", cal.getTime());
            emptyRecord.put("time", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()));
            emptyRecord.put("value", 0.0);
            emptyData.add(emptyRecord);

            cal.add(Calendar.DAY_OF_MONTH, 1);
        }

        return emptyData;
    }

    /**
     * 获取非计划停机时间数据（独立实现）
     */
    private List<Map<String, Object>> getDeviceStopTimeData(List<Long> deviceIds, String timeStart, String timeEnd,
                                                            Date startDate, Date endDate, String groupOption) {
        List<Map<String, String>> rawDeviceStopTimeData = Optional.ofNullable(
                        deviceStopRecordService.selectBsDeviceStopRecordByTimeRange(deviceIds, timeStart, timeEnd))
                .orElse(Collections.emptyList());

        // 转换数据格式为Map<String, Object>以便使用时间序列补全工具
        List<Map<String, Object>> deviceStopTimeData = rawDeviceStopTimeData.stream()
                .map(item -> {
                    Map<String, Object> convertedItem = new HashMap<>();
                    convertedItem.put("time", item.get("time"));
                    convertedItem.put("value", item.get("value"));
                    return convertedItem;
                })
                .collect(Collectors.toList());

        // 补全缺失的时间点，确保返回完整的时间序列
        return TimeSeriesUtils.fillMissingTimePoints(deviceStopTimeData, startDate, endDate, groupOption);
    }

    /**
     * 获取报警数据（独立实现）
     */
    private List<Map<String, Object>> getAlarmTrendData(List<Long> deviceIds, String timeStart, String timeEnd,
                                                        Date startDate, Date endDate, String groupOption) {
        List<Map<String, Object>> alarmTrendData = Optional.ofNullable(
                        deviceAlertService.getAlarmTrend(deviceIds, timeStart, timeEnd))
                .orElse(Collections.emptyList());
        // 补全缺失的时间点，确保返回完整的时间序列
        return TimeSeriesUtils.fillMissingTimePoints(alarmTrendData, startDate, endDate, groupOption);
    }

    /**
     * 创建空的数据结构，确保前端能正常处理
     */
    private Map<String, Object> createEmptyDataStructure(String dataFlags) {
        Map<String, Object> emptyResult = new HashMap<>();
        Set<String> flagSet = ImmutableSet.copyOf(dataFlags.split(","));

        // 为每个请求的数据类型创建空的时间序列数据
        if (flagSet.contains("用水量")) {
            emptyResult.put("waterUse", Collections.emptyList());
        }
        if (flagSet.contains("用电量")) {
            emptyResult.put("electricityUse", Collections.emptyList());
        }
        if (flagSet.contains("用气量")) {
            emptyResult.put("gasUse", Collections.emptyList());
        }
        if (flagSet.contains("压力露点")) {
            emptyResult.put("airPress", Collections.emptyList());
        }
        if (flagSet.contains("供气压力")) {
            emptyResult.put("airWork", Collections.emptyList());
            emptyResult.put("airSupplier", Collections.emptyList());
        }
        if (flagSet.contains("产值")) {
            emptyResult.put("production", Collections.emptyList());
        }
        if (flagSet.contains("总用水量")) {
            emptyResult.put("totalWaterUse", Collections.emptyList());
        }
        if (flagSet.contains("总用电量")) {
            emptyResult.put("totalElectricityUse", Collections.emptyList());
        }
        if (flagSet.contains("水费")) {
            emptyResult.put("waterFee", Collections.emptyList());
        }
        if (flagSet.contains("电费")) {
            emptyResult.put("electricityFee", Collections.emptyList());
        }
        if (flagSet.contains("总能耗费用")) {
            emptyResult.put("energyCost", Collections.emptyList());
        }
        if (flagSet.contains("碳排放量")) {
            emptyResult.put("carbonEmission", Collections.emptyList());
        }
        if (flagSet.contains("单位产值能耗")) {
            emptyResult.put("unitEnergyCost", Collections.emptyList());
        }
        if (flagSet.contains("材料损耗率")) {
            emptyResult.put("materialLossRate", Collections.emptyList());
        }
        if (flagSet.contains("损耗分析")) {
            emptyResult.put("materialLossAnalysis", Collections.emptyList());
        }
        if (flagSet.contains("非计划停机时间")) {
            emptyResult.put("deviceStopTime", Collections.emptyList());
        }
        if (flagSet.contains("报警数据")) {
            emptyResult.put("alarmTrend", Collections.emptyList());
        }

        return emptyResult;
    }

    /**
     * 为单个数据类型创建空数据结构
     */
    private Map<String, Object> createEmptyDataStructureForFlag(String dataFlag, Date startDate, Date endDate, String groupOption) {
        Map<String, Object> emptyResult = new HashMap<>();
        List<Map<String, Object>> emptyTimeSeriesData = TimeSeriesUtils.fillMissingTimePoints(
                Collections.emptyList(), startDate, endDate, groupOption);

        switch (dataFlag) {
            case "用水量":
                emptyResult.put("waterUse", emptyTimeSeriesData);
                break;
            case "用电量":
                emptyResult.put("electricityUse", emptyTimeSeriesData);
                break;
            case "用气量":
                emptyResult.put("gasUse", emptyTimeSeriesData);
                break;
            case "压力露点":
                emptyResult.put("airPress", emptyTimeSeriesData);
                break;
            case "供气压力":
                emptyResult.put("airWork", emptyTimeSeriesData);
                emptyResult.put("airSupplier", emptyTimeSeriesData);
                break;
            case "产值":
                emptyResult.put("production", emptyTimeSeriesData);
                break;
            case "总用水量":
                emptyResult.put("totalWaterUse", emptyTimeSeriesData);
                break;
            case "总用电量":
                emptyResult.put("totalElectricityUse", emptyTimeSeriesData);
                break;
            case "水费":
                emptyResult.put("waterFee", emptyTimeSeriesData);
                break;
            case "电费":
                emptyResult.put("electricityFee", emptyTimeSeriesData);
                break;
            case "总能耗费用":
                emptyResult.put("energyCost", emptyTimeSeriesData);
                break;
            case "碳排放量":
                emptyResult.put("carbonEmission", emptyTimeSeriesData);
                break;
            case "单位产值能耗":
                emptyResult.put("unitEnergyCost", emptyTimeSeriesData);
                break;
            case "材料损耗率":
                emptyResult.put("materialLossRate", emptyTimeSeriesData);
                break;
            case "损耗分析":
                // 为损耗分析创建补全的空数据结构
                List<Map<String, Object>> emptyMaterialLossData = new ArrayList<>();
                Calendar cal = Calendar.getInstance();
                cal.setTime(startDate);

                while (!cal.getTime().after(endDate)) {
                    Map<String, Object> emptyRecord = new HashMap<>();
                    emptyRecord.put("id", null);
                    emptyRecord.put("code", null);
                    emptyRecord.put("customerId", null);
                    emptyRecord.put("customerName", null);
                    emptyRecord.put("agentId", null);
                    emptyRecord.put("agentName", null);
                    emptyRecord.put("name", "无损耗记录");
                    emptyRecord.put("price", 0.0);
                    emptyRecord.put("count", 0L);
                    emptyRecord.put("reason", "无损耗");
                    emptyRecord.put("day", cal.getTime());
                    emptyRecord.put("time", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()));
                    emptyRecord.put("value", 0.0);
                    emptyMaterialLossData.add(emptyRecord);

                    cal.add(Calendar.DAY_OF_MONTH, 1);
                }
                emptyResult.put("materialLossAnalysis", emptyMaterialLossData);
                break;
            case "非计划停机时间":
                emptyResult.put("deviceStopTime", emptyTimeSeriesData);
                break;
            case "报警数据":
                emptyResult.put("alarmTrend", emptyTimeSeriesData);
                break;
            default:
                log.warn("未知的数据标识: {}", dataFlag);
                break;
        }

        return emptyResult;
    }

    /**
     * 安全地从Map中获取时间字段，处理可能的Date类型转换
     */
    private String safeGetTimeString(Map<String, Object> dataMap) {
        Object timeObj = dataMap.get("time");
        if (timeObj instanceof String) {
            return (String) timeObj;
        } else if (timeObj instanceof Date) {
            return DateUtils.parseDateToStr("yyyy-MM-dd", (Date) timeObj);
        } else {
            return String.valueOf(timeObj);
        }
    }

    @ApiOperation("获取地图数据")
    @GetMapping("/map/statistic")
    public AjaxResult getMapStatistic() {
        Long deptId = SecurityUtils.getDeptId();
        List<Map<String, String>> result = deptCacheUtils.getOrSet(deptId, "getMapStatistic", () -> {
            List<Map<String, String>> cacheResult = new ArrayList<>();
            String dashboardFlag = belongUtil.getUserDashboardFlag();
            if (UserDashboardFlag.MANAGE.equals(dashboardFlag)) {
                cacheResult.addAll(sysUserService.getAgentUserCount(null));
                cacheResult.addAll(sysUserService.getCustomerUserCount(null));
            }
            if (UserDashboardFlag.AGENT.equals(dashboardFlag)) {
                List<Long> deviceIds = belongUtil.getBelongDeviceIds();
                cacheResult.addAll(sysUserService.getAgentUserCount(deviceIds));
                cacheResult.addAll(sysUserService.getCustomerUserCount(deviceIds));
            }
            return cacheResult;
        });
        return AjaxResult.success(result);
    }


    @ApiOperation("获取售后数据")
    @GetMapping("/bill/status")
    public AjaxResult getBillStatistic() {
        Long deptId = SecurityUtils.getDeptId();
        Map<String, Object> result = deptCacheUtils.getOrSet(deptId, "getBillStatistic", () -> {
            Long customerId = null;
            Long agentId = null;
            Belong belong = belongUtil.getBelong();
            if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
                customerId = Optional.ofNullable(belong.getEndCustomer())
                        .map(BsEndCustomer::getId)
                        .orElse(null);
            } else if (BelongType.AGENT.equals(belong.getBelongType())) {
                agentId = Optional.ofNullable(belong.getAgent())
                        .map(BsAgent::getId)
                        .orElse(null);
            }

            // 创建查询对象
            BsRepairBill query = new BsRepairBill();
            Optional.ofNullable(customerId).ifPresent(query::setCustomerId);
            Optional.ofNullable(agentId).ifPresent(query::setAgentId);

        // 查询所有符合条件的维修单
        List<BsRepairBill> repairBills = Optional.ofNullable(repairBillService.selectBsRepairBillList(query))
                .orElse(Collections.emptyList());

        // 定义所有可能的维修状态（与 BsRepairBillStatusService 中的常量保持一致）
        List<String> allRepairStatus = Arrays.asList(
                "待派工", "配件申请中", "已派工", "维修实施中", "客户验收", "已完成", "已取消"
        );

        // 定义所有可能的派工审核状态（只保留核心状态）
        List<String> allDispatchApprovalStatus = Arrays.asList(
                "无需审批", "审核中", "审核通过"
        );

        // 定义所有可能的配件审核状态
        List<String> allPartApprovalStatus = Arrays.asList(
                "无需配件", "配件申请中", "配件已到货"
        );

        // 初始化状态统计Map，确保所有状态都存在，默认数量为0
        Map<String, Long> repairStatusStatistic = new HashMap<>();
        for (String status : allRepairStatus) {
            repairStatusStatistic.put(status, 0L);
        }

        Map<String, Long> dispatchApprovalStatusStatistic = new HashMap<>();
        for (String status : allDispatchApprovalStatus) {
            dispatchApprovalStatusStatistic.put(status, 0L);
        }

        Map<String, Long> partApprovalStatusStatistic = new HashMap<>();
        for (String status : allPartApprovalStatus) {
            partApprovalStatusStatistic.put(status, 0L);
        }

        // 统计维修状态，更新已有状态的计数
        repairBills.stream()
                .filter(bill -> Optional.ofNullable(bill.getRepairStatus())
                        .map(status -> !status.isEmpty())
                        .orElse(false))
                .forEach(bill -> {
                    String status = bill.getRepairStatus();
                    repairStatusStatistic.put(status, repairStatusStatistic.getOrDefault(status, 0L) + 1);
                });

        // 统计派工审核状态，更新已有状态的计数
        repairBills.stream()
                .filter(bill -> Optional.ofNullable(bill.getDispatchApprovalStatus())
                        .map(status -> !status.isEmpty())
                        .orElse(false))
                .forEach(bill -> {
                    String status = bill.getDispatchApprovalStatus();
                    dispatchApprovalStatusStatistic.put(status, dispatchApprovalStatusStatistic.getOrDefault(status, 0L) + 1);
                });

        // 统计配件审核状态，更新已有状态的计数
        repairBills.stream()
                .filter(bill -> Optional.ofNullable(bill.getPartApprovalStatus())
                        .map(status -> !status.isEmpty())
                        .orElse(false))
                .forEach(bill -> {
                    String status = bill.getPartApprovalStatus();
                    partApprovalStatusStatistic.put(status, partApprovalStatusStatistic.getOrDefault(status, 0L) + 1);
                });

            // 返回结果
            Map<String, Object> cacheResult = new HashMap<>();
            cacheResult.put("repairStatusStatistic", repairStatusStatistic);
            cacheResult.put("dispatchApprovalStatusStatistic", dispatchApprovalStatusStatistic);
            cacheResult.put("partApprovalStatusStatistic", partApprovalStatusStatistic);

            return cacheResult;
        });
        return AjaxResult.success(result);
    }

    @ApiOperation("获取行业能源使用数据")
    @GetMapping("/industry/energy/use")
    public AjaxResult getEnergyCostByIndustry() {
        Long deptId = SecurityUtils.getDeptId();
        Map<String, Map<String, Object>> result = deptCacheUtils.getOrSet(deptId, "getEnergyCostByIndustry", () -> {
            return getEnergyCostByIndustryInternal();
        });
        return AjaxResult.success(result);
    }

    private Map<String, Map<String, Object>> getEnergyCostByIndustryInternal() {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        // 获取所有设备列表
        List<BsDevice> deviceList = Optional.ofNullable(belongUtil.getBelongDeviceList())
                .orElse(Collections.emptyList());

        // 按行业分组
        Map<String, List<BsDevice>> industryDeviceMap = deviceList.stream()
                .filter(device -> Optional.ofNullable(device.getIndustry())
                        .map(industry -> !industry.isEmpty())
                        .orElse(false))
                .collect(Collectors.groupingBy(BsDevice::getIndustry, Collectors.toList()));

        // 如果没有行业分组，添加一个默认分组"其他"
        if (industryDeviceMap.isEmpty() && !deviceList.isEmpty()) {
            industryDeviceMap.put("其他", deviceList);
        }

        // 获取统计时间范围（默认为当天）
        Date nowDate = DateUtils.getNowDate();
        String todayStart = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, nowDate) + " 00:00:00";
        String todayEnd = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, nowDate) + " 23:59:59";

        // 按行业统计数据
        Map<String, Map<String, Object>> result = new HashMap<>();
        for (Map.Entry<String, List<BsDevice>> entry : industryDeviceMap.entrySet()) {
            String industry = entry.getKey();
            List<BsDevice> industryDevices = entry.getValue();

            // 提取设备ID列表
            List<Long> deviceIds = industryDevices.stream()
                    .map(BsDevice::getId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

            // 如果没有设备，跳过
            if (deviceIds.isEmpty()) {
                continue;
            }

            // 计算压力露点（平均值）
            Double dewPoint = Optional.ofNullable(
                            deviceDataService.getPropertyAvg("压力露点", deviceIds, todayStart, todayEnd))
                    .orElse(0.0);

            // 计算电、水、气使用量
            Double electricityUse = getElectricityCost(deviceIds, todayStart, todayEnd);
            Double waterUse = getWaterCost(deviceIds, todayStart, todayEnd);
            Double gasUse = Optional.ofNullable(
                            deviceDataService.getPropertyDiff("累积流量", deviceIds, todayStart, todayEnd))
                    .orElse(0.0);

            // 获取产量
            Double production = Optional.ofNullable(
                            productionRecordService.getSumProductionByTimeRange(agentId, customerId, todayStart, todayEnd))
                    .orElse(0.0);

            // 查询水电费配置
            Double electricityTariff = Optional.ofNullable(
                            electricityTariffService.getElectricityTariff(agentId, customerId))
                    .orElse(0.0);
            Double waterFee = Optional.ofNullable(
                            waterFeeService.getWaterFee(agentId, customerId))
                    .orElse(0.0);

            // 计算能源成本
            Double energyCost = electricityUse * electricityTariff + waterUse * waterFee;

            // 计算能源利用率（产量/能源成本）
            Double energyEfficiency = production > 0 && energyCost > 0 ? production / energyCost : 0.0;

            // 获取材料损耗
            Double materialCost = Optional.ofNullable(
                            materialCostRecordService.getSumCostByTime(agentId, customerId, todayStart, todayEnd))
                    .orElse(0.0);

            // 计算材料损耗率（材料损耗/产量）
            Double materialLossRate = production > 0 && materialCost > 0 ? materialCost / production : 0.0;

            // 获取非正常停机时间（单位：分钟）
            Double deviceStopTime = Optional.ofNullable(
                            deviceStopRecordService.getDeviceStopTime(deviceIds, todayStart, todayEnd))
                    .map(Long::doubleValue).orElse(0.0);

            // 构建结果
            Map<String, Object> industryData = new HashMap<>();
            industryData.put("dewPoint", dewPoint);                     // 压力露点
            industryData.put("energyEfficiency", energyEfficiency);     // 能源利用率
            industryData.put("materialLossRate", materialLossRate);     // 材料损耗率
            industryData.put("deviceStopTime", deviceStopTime);         // 非正常停机时间(分钟)
            industryData.put("deviceCount", deviceIds.size());          // 设备数量

            // 添加额外的数据点，以便可能的进一步分析
            industryData.put("electricityUse", electricityUse);         // 用电量
            industryData.put("waterUse", waterUse);                     // 用水量
            industryData.put("gasUse", gasUse);                         // 用气量
            industryData.put("production", production);                 // 产量
            industryData.put("energyCost", energyCost);                 // 能源成本
            industryData.put("materialCost", materialCost);             // 材料损耗

            result.put(industry, industryData);
        }

        return result;
    }

    @ApiOperation("获取各省的能耗数据")
    @GetMapping("/area/energy/cost")
    public AjaxResult getEnergyCostByProvince() {
        Long deptId = SecurityUtils.getDeptId();
        Map<String, Map<String, Object>> result = deptCacheUtils.getOrSet(deptId, "getEnergyCostByProvince", () -> {
            return getEnergyCostByProvinceInternal();
        });
        return AjaxResult.success(result);
    }



    private Map<String, Map<String, Object>> getEnergyCostByProvinceInternal() {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        // 查询所有网关列表
        BsGateway queryGateway = new BsGateway();
        if (customerId != null) {
            queryGateway.setCustomerId(customerId);
        }
        if (agentId != null) {
            queryGateway.setAgentId(agentId);
        }

        List<BsGateway> gatewayList = gatewayService.selectBsGatewayList(queryGateway);

        // 按省份分组
        Map<String, List<BsGateway>> provinceGatewayMap = gatewayList.stream()
                .filter(gateway -> gateway.getProvince() != null && !gateway.getProvince().isEmpty())
                .collect(Collectors.groupingBy(BsGateway::getProvince));

        // 查询水电费配置
        Double electricityTariff = electricityTariffService.getElectricityTariff(agentId, customerId);
        Double waterFee = waterFeeService.getWaterFee(agentId, customerId);

        // 获取碳排放比例
        Double carbonEmission = Optional.ofNullable(carbonEmissionService.getCarbonEmissionConfig(customerId, agentId)).orElse(0.374);

        // 获取统计时间范围（默认为当天）
        Date nowDate = DateUtils.getNowDate();
        String todayStart = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, nowDate) + " 00:00:00";
        String todayEnd = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, nowDate) + " 23:59:59";

        // 按省份统计能耗数据
        Map<String, Map<String, Object>> result = new HashMap<>();
        for (Map.Entry<String, List<BsGateway>> entry : provinceGatewayMap.entrySet()) {
            String province = entry.getKey();
            List<BsGateway> gatewaysByProvince = entry.getValue();

            // 获取该省份下所有网关关联的设备ID
            List<Long> deviceIds = gatewaysByProvince.stream()
                    .flatMap(gateway -> {
                        BsDevice query = new BsDevice();
                        query.setGatewayId(gateway.getId());
                        return Optional.ofNullable(deviceService.selectBsDeviceList(query))
                                .orElse(Collections.emptyList())
                                .stream();
                    })
                    .map(BsDevice::getId)
                    .collect(Collectors.toList());

            // 如果没有设备，跳过
            if (deviceIds.isEmpty()) {
                continue;
            }

            // 计算该省份的能耗数据
            Double electricityUse = getElectricityCost(deviceIds, todayStart, todayEnd);
            Double waterUse = getWaterCost(deviceIds, todayStart, todayEnd);
            Double gasUse = deviceDataService.getPropertyDiff("累积流量", deviceIds, todayStart, todayEnd);

            // 计算总能耗成本
            Double energyCost = electricityUse * electricityTariff + waterUse * waterFee;

            // 计算碳排放量
            Double carbonEmissionValue = energyCost * carbonEmission;

            // 构建结果
            Map<String, Object> provinceData = new HashMap<>();
            provinceData.put("electricityUse", electricityUse);
            provinceData.put("waterUse", waterUse);
            provinceData.put("gasUse", gasUse);
            provinceData.put("energyCost", energyCost);
            provinceData.put("carbonEmission", carbonEmissionValue);
            provinceData.put("deviceCount", deviceIds.size());
            provinceData.put("gatewayCount", gatewaysByProvince.size());

            result.put(province, provinceData);
        }

        return result;
    }

    @ApiOperation("获取设备分布情况")
    @GetMapping("/device/distributed")
    public AjaxResult getDeviceDistributed() {
        Long deptId = SecurityUtils.getDeptId();
        Map<String, Object> result = deptCacheUtils.getOrSet(deptId, "getDeviceDistributed", () -> {
            String dashboardFlag = belongUtil.getUserDashboardFlag();
            if (UserDashboardFlag.AGENT.equals(dashboardFlag)) {
                return ImmutableMap.of(
                        "typeDistribute", deviceService.getDeviceTypeDistributed(belongUtil.getBelong().getAgent().getId()),
                        "industryDistribute", deviceService.getDeviceIndustryDistributed(belongUtil.getBelong().getAgent().getId())
                );
            } else if (UserDashboardFlag.MANAGE.equals(dashboardFlag)) {
                return ImmutableMap.of(
                        "typeDistribute", deviceService.getDeviceTypeDistributed(null),
                        "industryDistribute", deviceService.getDeviceIndustryDistributed(null)
                );
            } else {
                throw new ServiceException("当前用户类型无权获取该接口数据");
            }
        });
        return AjaxResult.success(result);
    }

    @ApiOperation("获取压缩空气质量达标情况")
    @GetMapping("/air/quality")
    public AjaxResult getAirQualityResult() {
        Long deptId = SecurityUtils.getDeptId();
        Map<String, Object> statisticResult = deptCacheUtils.getOrSet(deptId, "getAirQualityResult", () -> {
            List<Long> deviceIds = belongUtil.getBelongBIDeviceIds();
            Map<String, Double> result = deviceDataService.getAirCompressPointData(deviceIds);
            Map<String, Object> cacheResult = new HashMap<>();
            cacheResult.put("leve_1", 0);
            cacheResult.put("leve_2", 0);
            cacheResult.put("leve_3", 0);
            cacheResult.put("leve_4", 0);
            cacheResult.put("leve_5", 0);
            cacheResult.put("leve_6", 0);
            if (result == null) {
                return cacheResult;
            }
            for (Double value : result.values()) {
                if (-70 < value && value <= -40) {
                    cacheResult.put("leve_1", (Long) cacheResult.get("leve_1") + 1);
                } else if (-40 < value && value <= -20) {
                    cacheResult.put("leve_2", (Long) cacheResult.get("leve_2") + 1);
                } else if (-20 < value && value <= 3) {
                    cacheResult.put("leve_3", (Long) cacheResult.get("leve_3") + 1);
                } else if (3 < value && value <= 7) {
                    cacheResult.put("leve_4", (Long) cacheResult.get("leve_4") + 1);
                } else if (7 < value && value <= 10) {
                    cacheResult.put("leve_5", (Long) cacheResult.get("leve_5") + 1);
                } else if (value > 10) {
                    cacheResult.put("leve_6", (Long) cacheResult.get("leve_6") + 1);
                }
            }
            cacheResult.put("origin", result);
            return cacheResult;
        });
        return AjaxResult.success(statisticResult);
    }

    @ApiOperation("获取设备状态统计数据")
    @GetMapping("/device/status")
    public AjaxResult deviceStatus() {
        Long deptId = SecurityUtils.getDeptId();
        Object result = deptCacheUtils.getOrSet(deptId, "deviceStatus", () -> {
            List<Long> deviceIds = belongUtil.getBelongBIDeviceIds();
            Long customerId = null;
            Long agentId = null;
            Belong belong = belongUtil.getBelong();
            if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
                customerId = belong.getEndCustomer().getId();
            } else if (BelongType.AGENT.equals(belong.getBelongType())) {
                agentId = belong.getAgent().getId();
            }
            return deviceService.getDeviceStatus(deviceIds, customerId, agentId);
        });
        return AjaxResult.success(result);
    }

    @ApiOperation("获取能耗表格数据")
    @GetMapping("/energy/cost/table")
    public AjaxResult energyCostDateRange() {
        Long deptId = SecurityUtils.getDeptId();
        Map<String, Object> result = deptCacheUtils.getOrSet(deptId, "energyCostDateRange", () -> {
            return energyCostDateRangeInternal();
        });
        return AjaxResult.success(result);
    }

    private Map<String, Object> energyCostDateRangeInternal() {
        List<Long> deviceIds = Optional.ofNullable(belongUtil.getBelongDeviceIds())
                .orElse(Collections.emptyList());

        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        Map<String, Object> result = new HashMap<>();
        Calendar cal = Calendar.getInstance();
        cal.setTime(DateUtils.getNowDate());

        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(agentId, customerId))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(agentId, customerId))
                .orElse(0.0);

        for (int i = 0; i < 7; i++) {
            cal.add(Calendar.DAY_OF_YEAR, -i);
            String day = DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime());
            String dayStart = day + " 00:00:00";
            String dayEnd = day + " 23:59:59";

            Double electricityUse = getElectricityCost(deviceIds, dayStart, dayEnd);
            Double waterUse = getWaterCost(deviceIds, dayStart, dayEnd);
            Double production = Optional.ofNullable(
                            productionRecordService.getSumProductionByTimeRange(agentId, customerId, dayStart, dayEnd))
                    .orElse(0.0);
            Double airReact = Optional.ofNullable(
                            deviceDataService.getPropertyAvg("再生气耗", deviceIds, dayStart, dayEnd))
                    .orElse(0.0);
            Double gasUse = Optional.ofNullable(
                            deviceDataService.getPropertyDiff("累积流量", deviceIds, dayStart, dayEnd))
                    .orElse(0.0);

            Double unitEnergyCost = production > 0 ?
                    (electricityUse * electricityTariff + waterUse * waterFee) / production : 0.0;

            result.put(day, ImmutableMap.of(
                    "gasUse", gasUse,
                    "electricityUse", electricityUse,
                    "airReactCost", electricityUse * airReact,
                    "unitEnergyCost", unitEnergyCost
            ));
        }
        return result;
    }

    @ApiOperation("获取能耗趋势")
    @GetMapping("/energy/cost/trend")
    public AjaxResult energyCostTrend() {
        Long deptId = SecurityUtils.getDeptId();
        Map<String, Map<String, Double>> result = deptCacheUtils.getOrSet(deptId, "energyCostTrend", () -> {
            return energyCostTrendInternal();
        });
        return AjaxResult.success(result);
    }

    private Map<String, Map<String, Double>> energyCostTrendInternal() {
        List<Long> deviceIds = Optional.ofNullable(belongUtil.getBelongDeviceIds())
                .orElse(Collections.emptyList());

        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(agentId, customerId))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(agentId, customerId))
                .orElse(0.0);

        Map<String, Map<String, Double>> trend = new TreeMap<>(
                Optional.ofNullable(deviceDataService.getEnergyCostTrend(deviceIds))
                        .orElse(Collections.emptyMap()));

        for (Map.Entry<String, Map<String, Double>> entry : trend.entrySet()) {
            String timeStart = entry.getKey() + " 00:00:00";
            String timeEnd = entry.getKey() + " 23:59:59";

            Double production = Optional.ofNullable(
                            productionRecordService.getSumProductionByTimeRange(agentId, customerId, timeStart, timeEnd))
                    .orElse(0.0);
            entry.getValue().put("production", production);

            // 能耗
            double energyCost = Optional.ofNullable(entry.getValue().get("power_energy_diff")).orElse(0.0) * electricityTariff +
                    Optional.ofNullable(entry.getValue().get("water_usage_diff")).orElse(0.0) * waterFee;
            entry.getValue().put("energyCost", energyCost);

            // 损耗
            Double materialCost = Optional.ofNullable(
                            materialCostRecordService.getSumCostByTime(agentId, customerId, timeStart, timeEnd))
                    .orElse(0.0);
            entry.getValue().put("materialCost", materialCost);

            // 设备停机时间
            Long deviceStopTime = Optional.ofNullable(
                            deviceStopRecordService.getDeviceStopTime(deviceIds, timeStart, timeEnd))
                    .orElse(0L);

            entry.getValue().put("deviceStopTime", deviceStopTime.doubleValue());

            // 计算设备使用率（0-1之间的小数）
            Double deviceUsagePercent = 1.0 - deviceStopTime.doubleValue() / (24 * 60 * 60);
            entry.getValue().put("deviceUsagePercent", deviceUsagePercent);

            // 计算非计划停机率，转换为百分比格式，保留1位小数
            Double deviceStopPercent = (1.0 - deviceUsagePercent) * 100;
            entry.getValue().put("deviceStopPercent", NumberFormatUtils.formatDouble(deviceStopPercent, 1));

            entry.getValue().put("energyUsagePercent", (energyCost == 0 ? 0 : production / energyCost));
            entry.getValue().put("materialLossRate", (production == 0 ? 0 : materialCost / production));
        }

        // 格式化所有Double值，保留最多4位小数
        for (Map.Entry<String, Map<String, Double>> entry : trend.entrySet()) {
            Map<String, Double> dayData = entry.getValue();
            for (Map.Entry<String, Double> valueEntry : dayData.entrySet()) {
                Double formattedValue = NumberFormatUtils.getSafeNumber(valueEntry.getValue());
                valueEntry.setValue(formattedValue);
            }
        }

        return trend;
    }

    @ApiOperation("获取能耗分析")
    @GetMapping("/energy/total/analysis/{range}")
    public AjaxResult totalEnergyAnalysis(
            @ApiParam(name = "时间范围", example = "day:日,week:周,month:月,season:季,year:年")
            @PathVariable("range") String range) {
        Long deptId = SecurityUtils.getDeptId();
        Map<String, Object> result = deptCacheUtils.getOrSet(deptId, "totalEnergyAnalysis", range, () -> {
            return totalEnergyAnalysisInternal(range);
        });
        return AjaxResult.success(result);
    }

    private Map<String, Object> totalEnergyAnalysisInternal(String range) {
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
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        List<BsDevice> deviceList = Optional.ofNullable(belongUtil.getBelongDeviceList())
                .orElse(Collections.emptyList());

        List<Long> deviceIds = deviceList.stream()
                .map(BsDevice::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        List<Long> lifeDeviceIds = deviceList.stream()
                .filter(device -> ElectricityType.LIFE.equals(device.getElectricityType()))
                .map(BsDevice::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        List<Long> officeDeviceIds = deviceList.stream()
                .filter(device -> ElectricityType.OFFICE.equals(device.getElectricityType()))
                .map(BsDevice::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        List<Long> productionDeviceIds = deviceList.stream()
                .filter(device -> ElectricityType.PRODUCTION.equals(device.getElectricityType()))
                .map(BsDevice::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        // 查询水电费配置
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(agentId, customerId))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(agentId, customerId))
                .orElse(0.0);

        // 当前数据
        Double currentElectricityUse = getElectricityCost(deviceIds, currentStart, currentEnd);
        Double currentWaterUse = getWaterCost(deviceIds, currentStart, currentEnd);
        Double currentGasUse = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("累积流量", deviceIds, currentStart, currentEnd))
                .orElse(0.0);
        Double currentProduction = Optional.ofNullable(
                        productionRecordService.getSumProductionByTimeRange(agentId, customerId, currentStart, currentEnd))
                .orElse(0.0);

        // 环比数据
        Double m2mElectricityUse = getElectricityCost(deviceIds, m2mStart, m2mEnd);
        Double m2mWaterUse = getWaterCost(deviceIds, m2mStart, m2mEnd);
        Double m2mGasUse = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("累积流量", deviceIds, m2mStart, m2mEnd))
                .orElse(0.0);
        Double m2mProduction = Optional.ofNullable(
                        productionRecordService.getSumProductionByTimeRange(agentId, customerId, m2mStart, m2mEnd))
                .orElse(0.0);

        // 同比数据
        Double y2yElectricityUse = getElectricityCost(deviceIds, y2yStart, y2yEnd);
        Double y2yWaterUse = getWaterCost(deviceIds, y2yStart, y2yEnd);
        Double y2yGasUse = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("累积流量", deviceIds, y2yStart, y2yEnd))
                .orElse(0.0);
        Double y2yProduction = Optional.ofNullable(
                        productionRecordService.getSumProductionByTimeRange(agentId, customerId, y2yStart, y2yEnd))
                .orElse(0.0);

        // 计算单位产值能耗（安全除法）
        Double currentUnitEnergyCost = currentProduction > 0 ?
                (currentElectricityUse * electricityTariff + currentWaterUse * waterFee) / currentProduction : 0.0;
        Double m2mUnitEnergyCost = m2mProduction > 0 ?
                (m2mElectricityUse * electricityTariff + m2mWaterUse * waterFee) / m2mProduction : 0.0;
        Double y2yUnitEnergyCost = y2yProduction > 0 ?
                (y2yElectricityUse * electricityTariff + y2yWaterUse * waterFee) / y2yProduction : 0.0;

        Map<String, Object> result = new HashMap<>();

        Map<String, Object> currentData = new HashMap<>();
        currentData.put("production", currentProduction);
        currentData.put("dewPoint", Optional.ofNullable(
                        deviceDataService.getPropertyAvg("压力露点", deviceIds, currentStart, currentEnd))
                .orElse(0.0));
        currentData.put("electricityUse", currentElectricityUse);
        currentData.put("waterUse", currentWaterUse);
        currentData.put("gasUse", currentGasUse);
        currentData.put("unitEnergyCost", currentUnitEnergyCost);
        result.put("current", currentData);

        Map<String, Object> m2mData = new HashMap<>();
        m2mData.put("production", m2mProduction);
        m2mData.put("dewPoint", Optional.ofNullable(
                        deviceDataService.getPropertyAvg("压力露点", deviceIds, m2mStart, m2mEnd))
                .orElse(0.0));
        m2mData.put("electricityUse", m2mElectricityUse);
        m2mData.put("waterUse", m2mWaterUse);
        m2mData.put("gasUse", m2mGasUse);
        m2mData.put("unitEnergyCost", m2mUnitEnergyCost);
        result.put("m2m", m2mData);

        Map<String, Object> y2yData = new HashMap<>();
        y2yData.put("production", y2yProduction);
        y2yData.put("dewPoint", Optional.ofNullable(
                        deviceDataService.getPropertyAvg("压力露点", deviceIds, y2yStart, y2yEnd))
                .orElse(0.0));
        y2yData.put("electricityUse", y2yElectricityUse);
        y2yData.put("waterUse", y2yWaterUse);
        y2yData.put("gasUse", y2yGasUse);
        y2yData.put("unitEnergyCost", y2yUnitEnergyCost);
        result.put("y2y", y2yData);

        Map<String, Object> electricityAnalysisData = new HashMap<>();
        electricityAnalysisData.put("lifeUse", getElectricityCost(lifeDeviceIds, currentStart, currentEnd));
        electricityAnalysisData.put("officeUse", getElectricityCost(officeDeviceIds, currentStart, currentEnd));
        electricityAnalysisData.put("productionUse", getElectricityCost(productionDeviceIds, currentStart, currentEnd));
        result.put("electricityAnalysis", electricityAnalysisData);

        // 格式化所有Double值，保留最多4位小数
        formatResultDoubleValues(result);

        return result;
    }


    @ApiOperation("获取能耗看板数据")
    @GetMapping("/energy/consumption")
    public AjaxResult energyConsumption() {
        Long deptId = SecurityUtils.getDeptId();
        Map<String, Object> result = deptCacheUtils.getOrSet(deptId, "energyConsumption", () -> {
            return energyConsumptionInternal();
        });
        return AjaxResult.success(result);
    }

    private Map<String, Object> energyConsumptionInternal() {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        List<Long> deviceIds = Optional.ofNullable(belongUtil.getBelongDeviceIds())
                .orElse(Collections.emptyList());

        Date nowDate = DateUtils.getNowDate();
        String todayStart = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, nowDate) + " 00:00:00";
        String todayEnd = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, nowDate) + " 23:59:59";
        Date yesterdayDate = new Date(DateUtils.getNowDate().getTime() - 24 * 60 * 60 * 1000);
        String yesterdayStart = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, yesterdayDate) + " 00:00:00";
        String yesterdayEnd = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, yesterdayDate) + " 23:59:59";

        // 查询水电费配置
        Double electricityTariff = Optional.ofNullable(
                        electricityTariffService.getElectricityTariff(agentId, customerId))
                .orElse(0.0);
        Double waterFee = Optional.ofNullable(
                        waterFeeService.getWaterFee(agentId, customerId))
                .orElse(0.0);

        // 获取能耗看板数据
        Double todayElectricityUse = getElectricityCost(deviceIds, todayStart, todayEnd);
        Double todayWaterUse = getWaterCost(deviceIds, todayStart, todayEnd);
        Double todayGasUse = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("累积流量", deviceIds, todayStart, todayEnd))
                .orElse(0.0);
        Double todayProduction = todayElectricityUse * electricityTariff + todayWaterUse * waterFee;

        Double yesterdayElectricityUse = getElectricityCost(deviceIds, yesterdayStart, yesterdayEnd);
        Double yesterdayWaterUse = getWaterCost(deviceIds, yesterdayStart, yesterdayEnd);
        Double yesterdayGasUse = Optional.ofNullable(
                        deviceDataService.getPropertyDiff("累积流量", deviceIds, yesterdayStart, yesterdayEnd))
                .orElse(0.0);
        Double yesterdayProduction = yesterdayWaterUse * waterFee + yesterdayElectricityUse * electricityTariff;

        // 获取碳排放比例
        Double carbonEmission = Optional.ofNullable(
                        carbonEmissionService.getCarbonEmissionConfig(customerId, agentId))
                .orElse(0.374);

        Map<String, Object> result = new HashMap<>();

        Map<String, Object> todayData = new HashMap<>();
        todayData.put("energyCost", todayProduction);
        todayData.put("electricityUse", todayElectricityUse);
        todayData.put("waterUse", todayWaterUse);
        todayData.put("gasUse", todayGasUse);
        todayData.put("carbonEmission", carbonEmission * todayProduction);
        result.put("today", todayData);

        Map<String, Object> yesterdayData = new HashMap<>();
        yesterdayData.put("energyCost", yesterdayProduction);
        yesterdayData.put("electricityUse", yesterdayElectricityUse);
        yesterdayData.put("waterUse", yesterdayWaterUse);
        yesterdayData.put("gasUse", yesterdayGasUse);
        yesterdayData.put("carbonEmission", carbonEmission * yesterdayProduction);
        result.put("yesterday", yesterdayData);

        // 格式化所有Double值，保留最多4位小数
        formatResultDoubleValues(result);

        return result;
    }

    /**
     * 获取首页实时数据统计
     */
    @ApiOperation("获取首页实时数据统计")
    @GetMapping("/realtimeStatistics")
    public AjaxResult getRealtimeStatistics() {
        Long deptId = SecurityUtils.getDeptId();
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = Optional.ofNullable(belong.getEndCustomer())
                    .map(BsEndCustomer::getId)
                    .orElse(null);
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = Optional.ofNullable(belong.getAgent())
                    .map(BsAgent::getId)
                    .orElse(null);
        }

        // 生成缓存key
        String cacheKey = String.format("realtime_statistics:%s:%s:%s", deptId, customerId, agentId);

        try {
            // 先尝试从缓存获取
            Object cachedData = redisCache.getCacheObject(cacheKey);
            if (cachedData != null) {
                log.debug("从缓存获取实时统计数据");
                return AjaxResult.success(cachedData);
            }

            long startTime = System.currentTimeMillis();

            // 使用优化后的批量查询方法
            Map<String, Object> statistics = getRealtimeStatisticsOptimized(deptId, customerId, agentId);

            // 缓存结果1分钟
            redisCache.setCacheObject(cacheKey, statistics, 30, TimeUnit.SECONDS);

            long endTime = System.currentTimeMillis();
            log.info("实时统计数据查询耗时: {}ms", endTime - startTime);

            return AjaxResult.success(statistics);

        } catch (Exception e) {
            log.error("获取首页实时统计数据失败", e);
            return AjaxResult.error("获取实时统计数据失败：" + e.getMessage());
        }
    }

    /**
     * 优化后的实时统计数据获取方法
     */
    private Map<String, Object> getRealtimeStatisticsOptimized(Long deptId, Long customerId, Long agentId) {
        try {
            // 1. 批量获取所有设备信息
            List<BsDevice> allDevices = getUserDevices(deptId, customerId, agentId);

            if (allDevices.isEmpty()) {
                return createEmptyStatistics();
            }

            // 2. 按设备类型分组
            Map<String, List<BsDevice>> devicesByType = categorizeDevices(allDevices);

            // 3. 批量获取设备实时数据
            Map<Long, Map<String, Object>> deviceDataMap = batchGetDeviceData(allDevices);

            // 4. 并行处理各类型数据
            Map<String, Object> statistics = new HashMap<>();

            // 实时用水
            statistics.put("实时用水", processWaterData(devicesByType.get("water"), deviceDataMap));

            // 实时用电
            statistics.put("实时用电", processElectricityData(devicesByType.get("electricity"), deviceDataMap));

            // 实时用气
            statistics.put("实时用气", processGasData(devicesByType, deviceDataMap));

            // 实时露点
            statistics.put("实时露点", processDewPointData(devicesByType.get("dewpoint"), deviceDataMap));

            return statistics;

        } catch (Exception e) {
            log.error("优化查询实时统计数据失败", e);
            return createEmptyStatistics();
        }
    }

    /**
     * 获取用户设备列表（完整设备信息）
     */
    private List<BsDevice> getUserDevices(Long deptId, Long customerId, Long agentId) {
        try {
            BsDevice queryDevice = new BsDevice();
            if (customerId != null) {
                queryDevice.setCustomerId(customerId);
            }
            if (agentId != null) {
                queryDevice.setAgentId(agentId);
            }

            return deviceService.selectBsDeviceList(queryDevice);

        } catch (Exception e) {
            log.error("获取用户设备列表失败", e);
            return new ArrayList<>();
        }
    }

    /**
     * 获取用户设备ID列表
     */
    private List<Long> getUserDeviceIds(Long deptId, Long customerId, Long agentId) {
        try {
            BsDevice queryDevice = new BsDevice();
            if (customerId != null) {
                queryDevice.setCustomerId(customerId);
            }
            if (agentId != null) {
                queryDevice.setAgentId(agentId);
            }

            List<BsDevice> devices = deviceService.selectBsDeviceList(queryDevice);
            return devices.stream()
                    .map(BsDevice::getId)
                    .collect(Collectors.toList());

        } catch (Exception e) {
            log.error("获取用户设备列表失败", e);
            return new ArrayList<>();
        }
    }

    /**
     * 创建空的统计数据
     */
    private Map<String, Object> createEmptyStatistics() {
        Map<String, Object> empty = new HashMap<>();
        empty.put("实时用水", new ArrayList<>());
        empty.put("实时用电", new ArrayList<>());
        Map<String, Object> gasMap = new HashMap<>();
        gasMap.put("流量计", new ArrayList<>());
        gasMap.put("排气", new ArrayList<>());
        gasMap.put("末端", new ArrayList<>());
        empty.put("实时用气", gasMap);
        empty.put("实时露点", new ArrayList<>());
        return empty;
    }

    /**
     * 按设备类型分组
     */
    private Map<String, List<BsDevice>> categorizeDevices(List<BsDevice> devices) {
        Map<String, List<BsDevice>> categorized = new HashMap<>();
        categorized.put("water", new ArrayList<>());
        categorized.put("electricity", new ArrayList<>());
        categorized.put("flow", new ArrayList<>());
        categorized.put("exhaust", new ArrayList<>());
        categorized.put("terminal", new ArrayList<>());
        categorized.put("dewpoint", new ArrayList<>());

        for (BsDevice device : devices) {
            if (isWaterMeterDevice(device)) {
                categorized.get("water").add(device);
            }
            if (isElectricityMeterDevice(device)) {
                categorized.get("electricity").add(device);
            }
            if (isFlowMeterDevice(device)) {
                categorized.get("flow").add(device);
            }
            if (isDryerDevice(device) && "1".equals(device.getIsExhaustPressure())) {
                categorized.get("exhaust").add(device);
            }
            if (isPressureSensorDevice(device) && "1".equals(device.getIsTerminalPressure())) {
                categorized.get("terminal").add(device);
            }
            if (isDewPointDevice(device)) {
                categorized.get("dewpoint").add(device);
            }
        }

        return categorized;
    }

    /**
     * 批量获取设备实时数据（高性能版）
     */
    private Map<Long, Map<String, Object>> batchGetDeviceData(List<BsDevice> devices) {
        Map<Long, Map<String, Object>> deviceDataMap = new HashMap<>();

        if (devices.isEmpty()) {
            return deviceDataMap;
        }

        log.debug("开始批量获取{}个设备的实时数据", devices.size());
        long batchStartTime = System.currentTimeMillis();

        // 使用并行流处理，提高效率
        devices.parallelStream().forEach(device -> {
            try {
                Map<String, Object> deviceData = getLatestDeviceDataMap(device.getId());
                if (deviceData != null) {
                    synchronized (deviceDataMap) {
                        deviceDataMap.put(device.getId(), deviceData);
                    }
                }
            } catch (Exception e) {
                log.warn("获取设备{}数据失败: {}", device.getId(), e.getMessage());
            }
        });

        long batchEndTime = System.currentTimeMillis();
        log.debug("批量获取设备数据完成，耗时: {}ms，成功获取: {}/{}个设备",
                 batchEndTime - batchStartTime, deviceDataMap.size(), devices.size());

        return deviceDataMap;
    }

    /**
     * 处理用水数据（优化版）
     */
    private List<Map<String, Object>> processWaterData(List<BsDevice> waterDevices, Map<Long, Map<String, Object>> deviceDataMap) {
        List<Map<String, Object>> waterData = new ArrayList<>();

        if (waterDevices == null) return waterData;

        for (BsDevice device : waterDevices) {
            Map<String, Object> latestData = deviceDataMap.get(device.getId());
            if (latestData != null) {
                Object totalWaterUse = latestData.get("总用水量");
                if (totalWaterUse != null) {
                    Map<String, Object> waterItem = new HashMap<>();
                    waterItem.put("设备名称", device.getName());
                    waterItem.put("总用水量", totalWaterUse);
                    waterData.add(waterItem);
                }
            }
        }

        return waterData;
    }

    /**
     * 处理用电数据（优化版）
     */
    private List<Map<String, Object>> processElectricityData(List<BsDevice> electricityDevices, Map<Long, Map<String, Object>> deviceDataMap) {
        List<Map<String, Object>> electricityData = new ArrayList<>();

        if (electricityDevices == null) return electricityData;

        for (BsDevice device : electricityDevices) {
            Map<String, Object> latestData = deviceDataMap.get(device.getId());
            if (latestData != null) {
                Map<String, Object> electricityItem = new HashMap<>();
                electricityItem.put("设备名称", device.getName());

                // 电压 - 优先级：A相电压 > B相电压 > C相电压 > 电压
                Object voltage = getFirstAvailableValue(latestData,  "电压","A相电压", "B相电压", "C相电压");
                electricityItem.put("电压", voltage != null ? voltage : 0);

                // 总有功功率 - 优先级：总有功功率 > 有功功率
                Object totalPower = getFirstAvailableValue(latestData, "总有功功率", "有功功率");
                electricityItem.put("总有功功率", totalPower != null ? totalPower : 0);

                // 总有功电能 - 优先级：总有功电能 > 当前总有功电能
                Object totalEnergy = getFirstAvailableValue(latestData, "总有功电能", "当前总有功电能");
                electricityItem.put("总有功电能", totalEnergy != null ? totalEnergy : 0);

                electricityData.add(electricityItem);
            }
        }

        return electricityData;
    }

    /**
     * 处理用气数据（优化版）
     */
    private Map<String, Object> processGasData(Map<String, List<BsDevice>> devicesByType, Map<Long, Map<String, Object>> deviceDataMap) {
        Map<String, Object> gasData = new HashMap<>();

        // 流量计数据
        List<Map<String, Object>> flowMeterData = new ArrayList<>();
        List<BsDevice> flowDevices = devicesByType.get("flow");
        if (flowDevices != null) {
            for (BsDevice device : flowDevices) {
                Map<String, Object> latestData = deviceDataMap.get(device.getId());
                if (latestData != null) {
                    Map<String, Object> flowItem = new HashMap<>();
                    flowItem.put("设备名称", device.getName());

                    // 累计流量 - 优先级：累计流量 > 累积流量
                    Object cumulativeFlow = getFirstAvailableValue(latestData, "累计流量", "累积流量");
                    flowItem.put("累计流量", cumulativeFlow != null ? cumulativeFlow : 0);

                    Object instantFlow = latestData.get("瞬时流量");
                    flowItem.put("瞬时流量", instantFlow != null ? instantFlow : 0);

                    flowMeterData.add(flowItem);
                }
            }
        }

        // 排气压力数据
        List<Map<String, Object>> exhaustData = new ArrayList<>();
        List<BsDevice> exhaustDevices = devicesByType.get("exhaust");
        if (exhaustDevices != null) {
            for (BsDevice device : exhaustDevices) {
                Map<String, Object> latestData = deviceDataMap.get(device.getId());
                if (latestData != null) {
                    Map<String, Object> exhaustItem = new HashMap<>();
                    exhaustItem.put("设备名称", device.getName());

                    Object workPressure = latestData.get("工作压力");
                    exhaustItem.put("排气压力", workPressure != null ? workPressure : 0);

                    exhaustData.add(exhaustItem);
                }
            }
        }

        // 末端压力数据
        List<Map<String, Object>> terminalData = new ArrayList<>();
        List<BsDevice> terminalDevices = devicesByType.get("terminal");
        if (terminalDevices != null) {
            for (BsDevice device : terminalDevices) {
                Map<String, Object> latestData = deviceDataMap.get(device.getId());
                if (latestData != null) {
                    Map<String, Object> terminalItem = new HashMap<>();
                    terminalItem.put("设备名称", device.getName());

                    Object terminalPressure = latestData.get("末端压力");
                    terminalItem.put("末端压力", terminalPressure != null ? terminalPressure : 0);

                    terminalData.add(terminalItem);
                }
            }
        }

        gasData.put("流量计", flowMeterData);
        gasData.put("排气", exhaustData);
        gasData.put("末端", terminalData);

        return gasData;
    }

    /**
     * 处理露点数据（优化版）
     */
    private List<Map<String, Object>> processDewPointData(List<BsDevice> dewPointDevices, Map<Long, Map<String, Object>> deviceDataMap) {
        List<Map<String, Object>> dewPointData = new ArrayList<>();

        if (dewPointDevices == null) return dewPointData;

        for (BsDevice device : dewPointDevices) {
            Map<String, Object> latestData = deviceDataMap.get(device.getId());
            if (latestData != null) {
                Map<String, Object> dewPointItem = new HashMap<>();
                dewPointItem.put("设备名称", device.getName());

                Object inletTemp = latestData.get("进气温度");
                dewPointItem.put("进气温度", inletTemp != null ? inletTemp : 0);

                Object pressureDewPoint = latestData.get("压力露点");
                dewPointItem.put("压力露点", pressureDewPoint != null ? pressureDewPoint : 0);

                dewPointData.add(dewPointItem);
            }
        }

        return dewPointData;
    }

    /**
     * 获取实时用水数据
     */
    private List<Map<String, Object>> getRealtimeWaterData(List<Long> deviceIds) {
        List<Map<String, Object>> waterData = new ArrayList<>();

        try {
            // 获取水表设备的最新数据
            for (Long deviceId : deviceIds) {
                BsDevice device = deviceService.selectBsDeviceById(deviceId);
                if (device != null && isWaterMeterDevice(device)) {
                    Map<String, Object> latestData = getLatestDeviceDataMap(device.getId());

                    if (latestData != null) {
                        Object totalWaterUse = latestData.get("总用水量");
                        if (totalWaterUse != null) {
                            Map<String, Object> waterItem = new HashMap<>();
                            waterItem.put("设备名称", device.getName());
                            waterItem.put("总用水量", totalWaterUse);
                            waterData.add(waterItem);
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error("获取实时用水数据失败", e);
        }

        return waterData;
    }

    /**
     * 获取实时用电数据
     */
    private List<Map<String, Object>> getRealtimeElectricityData(List<Long> deviceIds) {
        List<Map<String, Object>> electricityData = new ArrayList<>();

        try {
            // 获取电表设备的最新数据
            for (Long deviceId : deviceIds) {
                BsDevice device = deviceService.selectBsDeviceById(deviceId);
                if (device != null && isElectricityMeterDevice(device)) {
                    Map<String, Object> latestData = getLatestDeviceDataMap(device.getId());

                    if (latestData != null) {
                        Map<String, Object> electricityItem = new HashMap<>();
                        electricityItem.put("设备名称", device.getName());

                        // 电压 - 优先级：A相电压 > B相电压 > C相电压 > 电压
                        Object voltage = getFirstAvailableValue(latestData, "A相电压", "B相电压", "C相电压", "电压");
                        electricityItem.put("电压", voltage != null ? voltage : 0);

                        // 总有功功率 - 优先级：总有功功率 > 有功功率
                        Object totalPower = getFirstAvailableValue(latestData, "总有功功率", "有功功率");
                        electricityItem.put("总有功功率", totalPower != null ? totalPower : 0);

                        // 总有功电能 - 优先级：总有功电能 > 当前总有功电能
                        Object totalEnergy = getFirstAvailableValue(latestData, "总有功电能", "当前总有功电能");
                        electricityItem.put("总有功电能", totalEnergy != null ? totalEnergy : 0);

                        electricityData.add(electricityItem);
                    }
                }
            }
        } catch (Exception e) {
            log.error("获取实时用电数据失败", e);
        }

        return electricityData;
    }

    /**
     * 获取实时用气数据
     */
    private Map<String, Object> getRealtimeGasData(List<Long> deviceIds, Long deptId, Long customerId) {
        Map<String, Object> gasData = new HashMap<>();
        List<Map<String, Object>> flowMeterData = new ArrayList<>();
        List<Map<String, Object>> exhaustData = new ArrayList<>();
        List<Map<String, Object>> terminalData = new ArrayList<>();

        try {
            // 获取流量计数据
            for (Long deviceId : deviceIds) {
                BsDevice device = deviceService.selectBsDeviceById(deviceId);
                if (device != null && isFlowMeterDevice(device)) {
                    Map<String, Object> latestData = getLatestDeviceDataMap(device.getId());

                    if (latestData != null) {
                        Map<String, Object> flowItem = new HashMap<>();
                        flowItem.put("设备名称", device.getName());

                        // 累计流量 - 优先级：累计流量 > 累积流量
                        Object cumulativeFlow = getFirstAvailableValue(latestData, "累计流量", "累积流量");
                        flowItem.put("累计流量", cumulativeFlow != null ? cumulativeFlow : 0);

                        Object instantFlow = latestData.get("瞬时流量");
                        flowItem.put("瞬时流量", instantFlow != null ? instantFlow : 0);

                        flowMeterData.add(flowItem);
                    }
                }
            }

            // 获取排气压力数据（干燥机设备，勾选了是否排气压力）
            List<BsDevice> exhaustDevices = getExhaustPressureDevices(deptId, customerId);
            for (BsDevice device : exhaustDevices) {
                Map<String, Object> latestData = getLatestDeviceDataMap(device.getId());

                if (latestData != null) {
                    Map<String, Object> exhaustItem = new HashMap<>();
                    exhaustItem.put("设备名称", device.getName());

                    Object workPressure = latestData.get("工作压力");
                    exhaustItem.put("排气压力", workPressure != null ? workPressure : 0);

                    exhaustData.add(exhaustItem);
                }
            }

            // 获取末端压力数据（压力传感器，勾选了是否末端压力）
            List<BsDevice> terminalDevices = getTerminalPressureDevices(deptId, customerId);
            for (BsDevice device : terminalDevices) {
                Map<String, Object> latestData = getLatestDeviceDataMap(device.getId());

                if (latestData != null) {
                    Map<String, Object> terminalItem = new HashMap<>();
                    terminalItem.put("设备名称", device.getName());

                    Object terminalPressure = latestData.get("末端压力");
                    terminalItem.put("末端压力", terminalPressure != null ? terminalPressure : 0);

                    terminalData.add(terminalItem);
                }
            }

        } catch (Exception e) {
            log.error("获取实时用气数据失败", e);
        }

        gasData.put("流量计", flowMeterData);
        gasData.put("排气", exhaustData);
        gasData.put("末端", terminalData);

        return gasData;
    }

    /**
     * 获取实时露点数据
     */
    private List<Map<String, Object>> getRealtimeDewPointData(List<Long> deviceIds) {
        List<Map<String, Object>> dewPointData = new ArrayList<>();

        try {
            // 获取露点设备的最新数据
            for (Long deviceId : deviceIds) {
                BsDevice device = deviceService.selectBsDeviceById(deviceId);
                if (device != null && isDewPointDevice(device)) {
                    Map<String, Object> latestData = getLatestDeviceDataMap(device.getId());

                    if (latestData != null) {
                        Map<String, Object> dewPointItem = new HashMap<>();
                        dewPointItem.put("设备名称", device.getName());

                        Object inletTemp = latestData.get("进气温度");
                        dewPointItem.put("进气温度", inletTemp != null ? inletTemp : 0);

                        Object pressureDewPoint = latestData.get("压力露点");
                        dewPointItem.put("压力露点", pressureDewPoint != null ? pressureDewPoint : 0);

                        dewPointData.add(dewPointItem);
                    }
                }
            }
        } catch (Exception e) {
            log.error("获取实时露点数据失败", e);
        }

        return dewPointData;
    }

    /**
     * 获取排气压力设备列表（干燥机设备且勾选了是否排气压力）
     */
    private List<BsDevice> getExhaustPressureDevices(Long deptId, Long customerId) {
        try {
            BsDevice queryDevice = new BsDevice();
            queryDevice.setCustomerId(customerId);
            queryDevice.setIsExhaustPressure("1"); // 勾选了排气压力

            List<BsDevice> allDevices = deviceService.selectBsDeviceList(queryDevice);

            // 过滤出干燥机设备
            return allDevices.stream()
                    .filter(this::isDryerDevice)
                    .collect(Collectors.toList());

        } catch (Exception e) {
            log.error("获取排气压力设备失败", e);
            return new ArrayList<>();
        }
    }

    /**
     * 获取末端压力设备列表（压力传感器且勾选了是否末端压力）
     */
    private List<BsDevice> getTerminalPressureDevices(Long deptId, Long customerId) {
        try {
            BsDevice queryDevice = new BsDevice();
            queryDevice.setCustomerId(customerId);
            queryDevice.setIsTerminalPressure("1"); // 勾选了末端压力

            List<BsDevice> allDevices = deviceService.selectBsDeviceList(queryDevice);

            // 过滤出压力传感器设备
            return allDevices.stream()
                    .filter(this::isPressureSensorDevice)
                    .collect(Collectors.toList());

        } catch (Exception e) {
            log.error("获取末端压力设备失败", e);
            return new ArrayList<>();
        }
    }

    /**
     * 获取设备硬件属性名称集合（带缓存）
     */
    private Set<String> getDevicePropertyNames(BsDevice device) {
        if (device == null || device.getHardwareId() == null) {
            return Collections.emptySet();
        }

        String cacheKey = "device_property_names:" + device.getHardwareId();

        try {
            // 先尝试从缓存获取
            Object cachedPropertyNames = redisCache.getCacheObject(cacheKey);
            if (cachedPropertyNames != null) {
                return (Set<String>) cachedPropertyNames;
            }

            // 从数据库获取硬件属性
            BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
            Set<String> propertyNames = new HashSet<>();

            if (hardware != null && hardware.getBsHardwarePropertyList() != null) {
                for (BsHardwareProperty property : hardware.getBsHardwarePropertyList()) {
                    if (property.getName() != null) {
                        propertyNames.add(property.getName());
                    }
                }
            }

            // 缓存5分钟（硬件属性变化不频繁）
            redisCache.setCacheObject(cacheKey, propertyNames, 5, TimeUnit.MINUTES);

            return propertyNames;

        } catch (Exception e) {
            log.error("获取设备{}硬件属性名称失败", device.getId(), e);
            return Collections.emptySet();
        }
    }

    /**
     * 获取设备最新数据并转换为Map格式（优化版，带缓存）
     */
    private Map<String, Object> getLatestDeviceDataMap(Long deviceId) {
        // 设备数据缓存key
        String deviceCacheKey = "device_realtime_data:" + deviceId;

        try {
            // 先尝试从缓存获取
            Object cachedDeviceData = redisCache.getCacheObject(deviceCacheKey);
            if (cachedDeviceData != null) {
                return (Map<String, Object>) cachedDeviceData;
            }

            List<PropertyHistory> realTimeData = deviceDataService.getRealTimeData(deviceId);
            if (realTimeData == null || realTimeData.isEmpty()) {
                return null;
            }

            Map<String, Object> dataMap = new HashMap<>();
            for (PropertyHistory propertyHistory : realTimeData) {
                if (propertyHistory.getConfig() != null) {
                    String propertyName = propertyHistory.getConfig().getName();

                    // 获取最新的历史数据
                    List<BsDeviceData> history = propertyHistory.getHistory();
                    if (history != null && !history.isEmpty()) {
                        BsDeviceData latestData = history.get(history.size() - 1);
                        Object value = latestData.getValue();
                        if (value != null) {
                            dataMap.put(propertyName, value);
                        }
                    }
                }
            }

            if (!dataMap.isEmpty()) {
                // 缓存设备数据30秒
                redisCache.setCacheObject(deviceCacheKey, dataMap, 30, TimeUnit.SECONDS);
            }

            return dataMap.isEmpty() ? null : dataMap;

        } catch (Exception e) {
            log.error("获取设备{}最新数据失败", deviceId, e);
            return null;
        }
    }

    /**
     * 获取第一个可用的值
     */
    private Object getFirstAvailableValue(Map<String, Object> data, String... keys) {
        for (String key : keys) {
            Object value = data.get(key);
            if (value != null) {
                return value;
            }
        }
        return null;
    }

    /**
     * 判断是否为水表设备（基于硬件属性）
     */
    private boolean isWaterMeterDevice(BsDevice device) {
        Set<String> propertyNames = getDevicePropertyNames(device);
        return propertyNames.contains("总用水量");
    }

    /**
     * 判断是否为电表设备（基于硬件属性）
     */
    private boolean isElectricityMeterDevice(BsDevice device) {
        Set<String> propertyNames = getDevicePropertyNames(device);
        return propertyNames.contains("A相电压") ||
               propertyNames.contains("B相电压") ||
               propertyNames.contains("C相电压") ||
               propertyNames.contains("电压") ||
               propertyNames.contains("总有功功率") ||
               propertyNames.contains("有功功率") ||
               propertyNames.contains("总有功电能") ||
               propertyNames.contains("当前总有功电能");
    }

    /**
     * 判断是否为流量计设备（基于硬件属性）
     */
    private boolean isFlowMeterDevice(BsDevice device) {
        Set<String> propertyNames = getDevicePropertyNames(device);
        return propertyNames.contains("累计流量") ||
               propertyNames.contains("累积流量") ||
               propertyNames.contains("瞬时流量");
    }

    /**
     * 判断是否为干燥机设备（基于硬件属性）
     */
    private boolean isDryerDevice(BsDevice device) {
        Set<String> propertyNames = getDevicePropertyNames(device);
        return propertyNames.contains("工作压力") ||
               propertyNames.contains("进气温度") ||
               propertyNames.contains("油温");
    }

    /**
     * 判断是否为压力传感器设备（基于硬件属性）
     */
    private boolean isPressureSensorDevice(BsDevice device) {
        Set<String> propertyNames = getDevicePropertyNames(device);
        return propertyNames.contains("末端压力") ||
               propertyNames.contains("工作压力");
    }

    /**
     * 判断是否为露点设备（基于硬件属性）
     */
    private boolean isDewPointDevice(BsDevice device) {
        Set<String> propertyNames = getDevicePropertyNames(device);
        return propertyNames.contains("进气温度") ||
               propertyNames.contains("压力露点");
    }

    /**
     * 格式化Map中的所有Double值，保留最多4位小数
     * 处理异常数值（无穷大、NaN、过大的科学计数法数值）
     */
    @SuppressWarnings("unchecked")
    private void formatMapDoubleValues(Map<String, Object> map) {
        if (map == null) {
            return;
        }

        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Double) {
                // 使用NumberFormatUtils处理异常数值并格式化为最多4位小数
                Double formattedValue = NumberFormatUtils.formatDouble((Double) value, 4);
                // 进一步检查是否为安全数值
                entry.setValue(NumberFormatUtils.getSafeNumber(formattedValue));
            } else if (value instanceof Map) {
                // 递归处理嵌套的Map
                formatMapDoubleValues((Map<String, Object>) value);
            }
        }
    }

    /**
     * 格式化包含多个Map的结果，保留最多4位小数
     */
    private void formatResultDoubleValues(Map<String, Object> result) {
        if (result == null) {
            return;
        }

        for (Map.Entry<String, Object> entry : result.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Map) {
                @SuppressWarnings("unchecked")
                Map<String, Object> mapValue = (Map<String, Object>) value;
                formatMapDoubleValues(mapValue);
            } else if (value instanceof Double) {
                // 直接处理Double值
                Double formattedValue = NumberFormatUtils.formatDouble((Double) value, 4);
                entry.setValue(NumberFormatUtils.getSafeNumber(formattedValue));
            }
        }
    }

}
