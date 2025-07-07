package com.ruoyi.statistic.controller;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.service.IBsRepairBillService;
import com.ruoyi.business.basic.domain.BsMaterialCostRecord;
import com.ruoyi.business.basic.domain.BsProductionRecord;
import com.ruoyi.business.basic.service.*;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsDeviceAlertService;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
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
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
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
    private IBsDeviceAlertService deviceAlertService;
    @Resource
    private IBsEndCustomerService endCustomerService;
    @Resource
    private IBsWaterCostService waterCostService;
    @Resource
    private IBsElectricityCostService electricityCostService;

    private final Set<String> groupOptionSet = ImmutableSet.of("hour", "day", "month");

    private Double getWaterCost(List<Long> deviceIds, String timeStart, String timeEnd) {
        Double waterCost = deviceDataService.getPropertyDiff("总用水量", deviceIds, timeStart, timeStart);
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        Double result = waterCostService.sumWaterCost(agentId, customerId, timeStart, timeEnd);
        return waterCost + Optional.ofNullable(result).orElse(0.0);
    }

    private List<Map<String, Object>> getWaterCostByGroup(List<Long> deviceIds, Date timeStart, Date timeEnd, String groupOption) {
        List<Map<String, Object>> wasterCostMap = deviceDataService.getPropertyDiffByDevice("总用水量", deviceIds, timeStart, timeEnd, groupOption);

        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        for (Map<String, Object> data : wasterCostMap) {
            String timeStr = (String) data.get("time");
            Date bucketStartDate = DateUtils.parseDate(timeStr);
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
        Double electricityCost = deviceDataService.getPropertyDiff("当前总有功电能", deviceIds, timeStart, timeEnd);
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        Double result = electricityCostService.sumElectricityCost(agentId, customerId, timeStart, timeEnd);
        return electricityCost + Optional.ofNullable(result).orElse(0.0);
    }

    private List<Map<String, Object>> getElectricityCostByGroup(List<Long> deviceIds, Date timeStart, Date timeEnd, String groupOption) {
        List<Map<String, Object>> electricityCostMap = deviceDataService.getPropertyDiffByDevice("当前总有功电能", deviceIds, timeStart, timeEnd, groupOption);

        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        for (Map<String, Object> data : electricityCostMap) {
            String timeStr = (String) data.get("time");
            Date bucketStartDate = DateUtils.parseDate(timeStr);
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

            Double manualCost = Optional.ofNullable(electricityCostService.sumElectricityCost(agentId, customerId, bucketStartTimeStr, bucketEndTimeStr)).orElse(0.0);
            Double deviceCost = Optional.ofNullable(data.get("value")).map(String::valueOf).map(Double::parseDouble).orElse(0.0);

            data.put("value", deviceCost + manualCost);
        }
        return electricityCostMap;
    }

    @ApiOperation("获取当前用户标识")
    @GetMapping("/current/user/flag")
    public AjaxResult getCurrentUserFlag() {
        return AjaxResult.success(belongUtil.getUserDashboardFlag());
    }

    @ApiOperation("获取数据钻取数据")
    @PostMapping("/data/analysis")
    public AjaxResult getDataAnalysis(@RequestBody Map<String, String> params) {
        String timeStart = params.get("timeStart");
        if (StringUtils.isBlank(timeStart)) {
            return AjaxResult.error("开始时间 timeStart 不能为空");
        }
        Date startDate = DateUtils.parseDate(timeStart + " 00:00:00");
        String timeEnd = params.get("timeEnd");
        if (StringUtils.isBlank(timeEnd)) {
            return AjaxResult.error("结束时间 timeEnd 不能为空");
        }
        Date endDate = DateUtils.parseDate(timeEnd + " 23:59:59");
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
        Set<String> flagSet = ImmutableSet.copyOf(dataFlags.split(","));
        List<Long> deviceIds = belongUtil.getBelongDeviceIds();
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        HashMap<String, Object> result = new HashMap<>();
        if (flagSet.contains("用水量")) {
            result.put("waterUse", getWaterCostByGroup(deviceIds, startDate, endDate, groupOption));
        }
        if (flagSet.contains("用电量")) {
            result.put("electricityUse", getElectricityCostByGroup(deviceIds, startDate, endDate, groupOption));
        }
        if (flagSet.contains("用气量")) {
            result.put("gasUse", deviceDataService.getPropertyDiffByDevice("累积流量", deviceIds, startDate, endDate, groupOption));
        }
        if (flagSet.contains("压力露点")) {
            result.put("airPress", deviceDataService.getPropertyAvg("压力露点", deviceIds, startDate, endDate, groupOption));

        }
        if (flagSet.contains("供气压力")) {
            result.put("airWork", deviceDataService.getPropertyAvg("工作压力", deviceIds, startDate, endDate, groupOption));
            result.put("airSupplier", deviceDataService.getPropertyAvg("供气压力", deviceIds, startDate, endDate, groupOption));
        }
        if (flagSet.contains("产值") || flagSet.contains("单位产值能耗") || flagSet.contains("材料损耗率")) {
            BsProductionRecord query = new BsProductionRecord();
            BelongUtil.belongSet(query, belongUtil.getBelong());
            query.setParams(ImmutableMap.of(
                    "beginRecordDay", timeStart,
                    "endRecordDay", timeEnd
            ));
            query.setApprovalStatus("审批通过");
            result.put("production", productionRecordService.selectBsProductionRecordList(query));
        }
        if (flagSet.contains("总用水量") || flagSet.contains("水费") || flagSet.contains("总能耗费用")) {
            result.put("totalWaterUse", getWaterCostByGroup(deviceIds, startDate, endDate, groupOption));
        }
        if (flagSet.contains("总用电量") || flagSet.contains("电费") || flagSet.contains("总能耗费用")) {
            result.put("totalElectricityUse", getElectricityCostByGroup(deviceIds, startDate, endDate, groupOption));
        }
        if (flagSet.contains("电费") || flagSet.contains("总能耗费用")) {
            Double electricityTariff = electricityTariffService.getElectricityTariff(agentId, customerId);
            List<Map<String, Object>> totalElectricityUse = (List<Map<String, Object>>) result.get("totalElectricityUse");
            if (totalElectricityUse == null) {
                totalElectricityUse = getElectricityCostByGroup(deviceIds, startDate, endDate, groupOption);
            }
            for (Map<String, Object> data : totalElectricityUse) {
                data.put("value", Optional.of(data.get("value")).map(String::valueOf).map(Double::parseDouble).orElse(0.0) * electricityTariff);
            }
            result.put("electricityFee", totalElectricityUse);
        }
        if (flagSet.contains("水费") || flagSet.contains("总能耗费用")) {
            Double waterFee = waterFeeService.getWaterFee(agentId, customerId);
            List<Map<String, Object>> totalWaterUse = (List<Map<String, Object>>) result.get("totalWaterUse");
            if (totalWaterUse == null) {
                totalWaterUse = getWaterCostByGroup(deviceIds, startDate, endDate, groupOption);
            }
            for (Map<String, Object> data : totalWaterUse) {
                data.put("value", Optional.of(data.get("value")).map(String::valueOf).map(Double::parseDouble).orElse(0.0) * waterFee);
            }
            result.put("waterFee", totalWaterUse);
        }
        if (flagSet.contains("总能耗费用") || flagSet.contains("碳排放量") || flagSet.contains("单位产值能耗")) {
            List<Map<String, Object>> totalWaterUse = (List<Map<String, Object>>) result.get("totalWaterUse");
            if (totalWaterUse == null) {
                totalWaterUse = getWaterCostByGroup(deviceIds, startDate, endDate, groupOption);
            }
            List<Map<String, Object>> totalElectricityUse = (List<Map<String, Object>>) result.get("totalElectricityUse");
            if (totalElectricityUse == null) {
                totalElectricityUse = getElectricityCostByGroup(deviceIds, startDate, endDate, groupOption);
            }
            Double electricityTariff = electricityTariffService.getElectricityTariff(agentId, customerId);
            Double waterFee = waterFeeService.getWaterFee(agentId, customerId);
            Map<String, Object> waterUseMap = new HashMap<>();
            for (Map<String, Object> entry : totalWaterUse) {
                waterUseMap.put((String) entry.get("time"), entry.get("value"));
            }
            Map<String, Object> electricityUseMap = new HashMap<>();
            for (Map<String, Object> entry : totalElectricityUse) {
                electricityUseMap.put((String) entry.get("time"), entry.get("value"));
            }
            Set<String> timeSet = new HashSet<>();
            timeSet.addAll(waterUseMap.keySet());
            timeSet.addAll(electricityUseMap.keySet());
            List<Map<String, String>> energyCostResult = new ArrayList<>();
            for (String time : timeSet) {
                Double energyCost = Optional.of(waterUseMap.get(time)).map(String::valueOf).map(Double::parseDouble).orElse(0.0) * waterFee
                        + Optional.of(electricityUseMap.get(time)).map(String::valueOf).map(Double::parseDouble).orElse(0.0) * electricityTariff;
                Map<String, String> data = new HashMap<>();
                data.put("time", time);
                data.put("value", String.valueOf(energyCost));
                energyCostResult.add(data);
            }
            result.put("energyCost", energyCostResult);
        }
        if (flagSet.contains("碳排放量")) {
            // 获取碳排放比例
            Double carbonEmission = Optional.ofNullable(carbonEmissionService.getCarbonEmissionConfig(customerId, agentId)).orElse(0.374);
            List<Map<String, String>> energyCost = (List<Map<String, String>>) result.get("energyCost");
            for (Map<String, String> data : energyCost) {
                data.put("value", String.valueOf(Double.parseDouble(data.get("value")) * carbonEmission));
            }
            result.put("carbonEmission", energyCost);
        }
        if (flagSet.contains("单位产值能耗")) {
            List<BsProductionRecord> production = (List<BsProductionRecord>) result.get("production");
            Map<String, Double> productionMap = new HashMap<>();
            for (BsProductionRecord bsProductionRecord : production) {
                productionMap.put(DateUtils.parseDateToStr("yyyy-MM-dd", bsProductionRecord.getRecordDay()), bsProductionRecord.getProductionValue().doubleValue());
            }
            List<Map<String, String>> energyCost = (List<Map<String, String>>) result.get("energyCost");
            Map<String, Double> energyCostMap = new HashMap<>();
            for (Map<String, String> data : energyCost) {
                energyCostMap.put(data.get("time"), Double.parseDouble(data.get("value")));
            }
            List<Map<String, String>> unitEnergyCost = new ArrayList<>();
            for (Map.Entry<String, Double> entry : productionMap.entrySet()) {
                Map<String, String> data = new HashMap<>();
                data.put("time", entry.getKey());
                Double cost = energyCostMap.get(entry.getKey());
                Double productionValue = entry.getValue();
                if (productionValue == null || productionValue == 0) {
                    data.put("value", "0");
                } else {
                    data.put("value", String.valueOf(cost / productionValue));
                }
                unitEnergyCost.add(data);
            }
            result.put("unitEnergyCost", unitEnergyCost);
        }
        if (flagSet.contains("材料损耗率")) {
            List<BsProductionRecord> production = (List<BsProductionRecord>) result.get("production");
            List<Map<String, String>> materialLossResult = new ArrayList<>();
            for (BsProductionRecord record : production) {
                String day = DateUtils.parseDateToStr("yyyy-MM-dd", record.getRecordDay());
                // 获取材料损耗
                Double materialCost = materialCostRecordService.getSumCostByTime(agentId, customerId, day + " 00:00:00", day + " 23:59:59");

                // 计算材料损耗率（材料损耗/产量）
                double productionValue = record.getProductionValue().doubleValue();
                Double materialLossRate = productionValue > 0 && materialCost > 0 ? materialCost / productionValue : 0.0;
                Map<String, String> data = new HashMap<>();
                data.put("time", day);
                data.put("value", String.valueOf(materialLossRate));
                materialLossResult.add(data);
            }
            result.put("materialLossRate", materialLossResult);
        }
        if (flagSet.contains("损耗分析")) {
            BsMaterialCostRecord query = new BsMaterialCostRecord();
            query.setAgentId(agentId);
            query.setCustomerId(customerId);
            query.setParams(ImmutableMap.of(
                    "beginRecordDay", timeStart,
                    "endRecordDay", timeEnd
            ));
            result.put("materialLossAnalysis", materialCostRecordService.selectBsMaterialCostRecordList(query));
        }
        if (flagSet.contains("非计划停机时间")) {
            result.put("deviceStopTime", deviceStopRecordService.selectBsDeviceStopRecordByTimeRange(deviceIds, timeStart, timeEnd));
        }
        if (flagSet.contains("报警数据")) {
            result.put("alarmTrend", deviceAlertService.getAlarmTrend(deviceIds, timeStart, timeEnd));
        }
        return AjaxResult.success(result);
    }

    @ApiOperation("获取地图数据")
    @GetMapping("/map/statistic")
    public AjaxResult getMapStatistic() {
        List<Map<String, String>> result = new ArrayList<>();
        String dashboardFlag = belongUtil.getUserDashboardFlag();
        if (UserDashboardFlag.MANAGE.equals(dashboardFlag)) {
            result.addAll(sysUserService.getAgentUserCount(null));
            result.addAll(sysUserService.getCustomerUserCount(null));
        }
        if (UserDashboardFlag.AGENT.equals(dashboardFlag)) {
            List<Long> deviceIds = belongUtil.getBelongDeviceIds();
            result.addAll(sysUserService.getAgentUserCount(deviceIds));
            result.addAll(sysUserService.getCustomerUserCount(deviceIds));
        }
        return AjaxResult.success(result);
    }


    @ApiOperation("获取售后数据")
    @GetMapping("/bill/status")
    public AjaxResult getBillStatistic() {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        // 创建查询对象
        BsRepairBill query = new BsRepairBill();
        if (customerId != null) {
            query.setCustomerId(customerId);
        }
        if (agentId != null) {
            query.setAgentId(agentId);
        }

        // 查询所有符合条件的维修单
        List<BsRepairBill> repairBills = repairBillService.selectBsRepairBillList(query);

        // 定义所有可能的维修状态
        List<String> allRepairStatus = Arrays.asList(
                "待派工", "待接单", "维修中", "待验收", "已完成", "已取消"
        );

        // 定义所有可能的配件审核状态
        List<String> allPartApprovalStatus = Arrays.asList(
                "待审批", "已批准", "已拒绝", "无需配件"
        );

        // 初始化状态统计Map，确保所有状态都存在，默认数量为0
        Map<String, Long> repairStatusStatistic = new HashMap<>();
        for (String status : allRepairStatus) {
            repairStatusStatistic.put(status, 0L);
        }

        Map<String, Long> partApprovalStatusStatistic = new HashMap<>();
        for (String status : allPartApprovalStatus) {
            partApprovalStatusStatistic.put(status, 0L);
        }

        // 统计维修状态，更新已有状态的计数
        repairBills.stream()
                .filter(bill -> bill.getRepairStatus() != null && !bill.getRepairStatus().isEmpty())
                .forEach(bill -> {
                    String status = bill.getRepairStatus();
                    repairStatusStatistic.put(status, repairStatusStatistic.getOrDefault(status, 0L) + 1);
                });

        // 统计配件审核状态，更新已有状态的计数
        repairBills.stream()
                .filter(bill -> bill.getPartApprovalStatus() != null && !bill.getPartApprovalStatus().isEmpty())
                .forEach(bill -> {
                    String status = bill.getPartApprovalStatus();
                    partApprovalStatusStatistic.put(status, partApprovalStatusStatistic.getOrDefault(status, 0L) + 1);
                });

        // 返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("repairStatusStatistic", repairStatusStatistic);
        result.put("partApprovalStatusStatistic", partApprovalStatusStatistic);

        return AjaxResult.success(result);
    }

    @ApiOperation("获取行业能源使用数据")
    @GetMapping("/industry/energy/use")
    public AjaxResult getEnergyCostByIndustry() {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        // 获取所有设备列表
        List<BsDevice> deviceList = Optional.ofNullable(belongUtil.getBelongDeviceList())
                .orElse(Collections.emptyList());

        // 按行业分组
        Map<String, List<BsDevice>> industryDeviceMap = deviceList.stream()
                .filter(device -> device.getIndustry() != null && !device.getIndustry().isEmpty())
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
                    .collect(Collectors.toList());

            // 如果没有设备，跳过
            if (deviceIds.isEmpty()) {
                continue;
            }

            // 计算压力露点（平均值）
            Double dewPoint = deviceDataService.getPropertyAvg("压力露点", deviceIds, todayStart, todayEnd);

            // 计算电、水、气使用量
            Double electricityUse = getElectricityCost(deviceIds, todayStart, todayEnd);
            Double waterUse = getWaterCost(deviceIds, todayStart, todayEnd);
            Double gasUse = deviceDataService.getPropertyDiff("累积流量", deviceIds, todayStart, todayEnd);

            // 获取产量
            Double production = productionRecordService.getSumProductionByTimeRange(agentId, customerId, todayStart, todayEnd);

            // 查询水电费配置
            Double electricityTariff = electricityTariffService.getElectricityTariff(agentId, customerId);
            Double waterFee = waterFeeService.getWaterFee(agentId, customerId);

            // 计算能源成本
            Double energyCost = electricityUse * electricityTariff + waterUse * waterFee;

            // 计算能源利用率（产量/能源成本）
            Double energyEfficiency = production > 0 && energyCost > 0 ? production / energyCost : 0.0;

            // 获取材料损耗
            Double materialCost = materialCostRecordService.getSumCostByTime(agentId, customerId, todayStart, todayEnd);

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

        return AjaxResult.success(result);
    }

    @ApiOperation("获取各省的能耗数据")
    @GetMapping("/area/energy/cost")
    public AjaxResult getEnergyCostByProvince() {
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
                        query.setGatewayId(Long.valueOf(gateway.getId()));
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

        return AjaxResult.success(result);
    }

    @ApiOperation("获取设备分布情况")
    @GetMapping("/device/distributed")
    public AjaxResult getDeviceDistributed() {
        String dashboardFlag = belongUtil.getUserDashboardFlag();
        if (UserDashboardFlag.AGENT.equals(dashboardFlag)) {
            return AjaxResult.success(ImmutableMap.of(
                    "typeDistribute", deviceService.getDeviceTypeDistributed(belongUtil.getBelong().getAgent().getId()),
                    "industryDistribute", deviceService.getDeviceIndustryDistributed(belongUtil.getBelong().getAgent().getId())
            ));
        } else if (UserDashboardFlag.MANAGE.equals(dashboardFlag)) {
            return AjaxResult.success(ImmutableMap.of(
                    "typeDistribute", deviceService.getDeviceTypeDistributed(null),
                    "industryDistribute", deviceService.getDeviceIndustryDistributed(null)
            ));
        } else {
            throw new ServiceException("当前用户类型无权获取该接口数据");
        }
    }

    @ApiOperation("获取压缩空气质量达标情况")
    @GetMapping("/air/quality")
    public AjaxResult getAirQualityResult() {
        List<Long> deviceIds = belongUtil.getBelongBIDeviceIds();
        Map<String, Double> result = deviceDataService.getAirCompressPointData(deviceIds);
        Map<String, Object> statisticResult = new HashMap<>();
        statisticResult.put("leve_1", 0);
        statisticResult.put("leve_2", 0);
        statisticResult.put("leve_3", 0);
        statisticResult.put("leve_4", 0);
        statisticResult.put("leve_5", 0);
        statisticResult.put("leve_6", 0);
        if (result == null) {
            return AjaxResult.success(statisticResult);
        }
        for (Double value : result.values()) {
            if (-70 < value && value <= -40) {
                statisticResult.put("leve_1", (Long) statisticResult.get("leve_1") + 1);
            } else if (-40 < value && value <= -20) {
                statisticResult.put("leve_2", (Long) statisticResult.get("leve_2") + 1);
            } else if (-20 < value && value <= 3) {
                statisticResult.put("leve_3", (Long) statisticResult.get("leve_3") + 1);
            } else if (3 < value && value <= 7) {
                statisticResult.put("leve_4", (Long) statisticResult.get("leve_4") + 1);
            } else if (7 < value && value <= 10) {
                statisticResult.put("leve_5", (Long) statisticResult.get("leve_5") + 1);
            } else if (value > 10) {
                statisticResult.put("leve_6", (Long) statisticResult.get("leve_6") + 1);
            }
        }
        statisticResult.put("origin", result);
        return AjaxResult.success(statisticResult);
    }

    @ApiOperation("获取设备状态统计数据")
    @GetMapping("/device/status")
    public AjaxResult deviceStatus() {
        List<Long> deviceIds = belongUtil.getBelongBIDeviceIds();
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        return AjaxResult.success(deviceService.getDeviceStatus(deviceIds, customerId, agentId));
    }

    @ApiOperation("获取能耗表格数据")
    @GetMapping("/energy/cost/table")
    public AjaxResult energyCostDateRange() {
        List<Long> deviceIds = belongUtil.getBelongDeviceIds();
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        Map<String, Object> result = new HashMap<>();
        Calendar cal = Calendar.getInstance();
        cal.setTime(DateUtils.getNowDate());
        Double electricityTariff = electricityTariffService.getElectricityTariff(agentId, customerId);
        Double waterFee = waterFeeService.getWaterFee(agentId, customerId);
        for (int i = 0; i < 7; i++) {
            cal.add(Calendar.DAY_OF_YEAR, -i);
            String day = DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime());
            String dayStart = day + " 00:00:00";
            String dayEnd = day + " 23:59:59";
            Double electricityUse = getElectricityCost(deviceIds, dayStart, dayEnd);
            Double waterUse = getWaterCost(deviceIds, dayStart, dayEnd);
            Double production = productionRecordService.getSumProductionByTimeRange(agentId, customerId, dayStart, dayEnd);
            Double airReact = deviceDataService.getPropertyAvg("再生气耗", deviceIds, dayStart, dayEnd);
            result.put(day, ImmutableMap.of(
                    "gasUse", deviceDataService.getPropertyDiff("累积流量", deviceIds, dayStart, dayEnd),
                    "electricityUse", electricityUse,
                    "airReactCost", electricityUse * airReact,
                    "unitEnergyCost", (electricityUse * electricityTariff + waterUse * waterFee) / production
            ));
        }
        return AjaxResult.success(result);
    }

    @ApiOperation("获取能耗趋势")
    @GetMapping("/energy/cost/trend")
    public AjaxResult energyCostTrend() {
        List<Long> deviceIds = belongUtil.getBelongDeviceIds();
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        Double electricityTariff = electricityTariffService.getElectricityTariff(agentId, customerId);
        Double waterFee = waterFeeService.getWaterFee(agentId, customerId);
        Map<String, Map<String, Double>> trend = new TreeMap<>(deviceDataService.getEnergyCostTrend(deviceIds));
        for (Map.Entry<String, Map<String, Double>> entry : trend.entrySet()) {
            String timeStart = entry.getKey() + " 00:00:00";
            String timeEnd = entry.getKey() + " 23:59:59";
            Double production = Optional.ofNullable(productionRecordService.getSumProductionByTimeRange(agentId, customerId, timeStart, timeEnd)).orElse(0.0);
            entry.getValue().put("production", production);
            // 能耗
            double energyCost = Optional.ofNullable(entry.getValue().get("power_energy_diff")).orElse(0.0) * electricityTariff + Optional.ofNullable(entry.getValue().get("water_usage_diff")).orElse(0.0) * waterFee;
            entry.getValue().put("energyCost", energyCost);
            // 损耗
            Double materialCost = materialCostRecordService.getSumCostByTime(agentId, customerId, timeStart, timeEnd);
            entry.getValue().put("materialCost", materialCost);
            // 设备停机时间
            Long deviceStopTime = Optional.ofNullable(deviceStopRecordService.getDeviceStopTime(deviceIds, timeStart, timeEnd)).orElse(0L);
            entry.getValue().put("deviceStopTime", deviceStopTime.doubleValue());
            entry.getValue().put("deviceUsagePercent", 1.0 - deviceStopTime.doubleValue() / (24 * 60 * 60));
            entry.getValue().put("energyUsagePercent", (energyCost == 0 ? 0 : production / energyCost));
            entry.getValue().put("materialLossRate", (production == 0 ? 0 : materialCost / production));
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
        List<BsDevice> deviceList = belongUtil.getBelongDeviceList();
        List<Long> deviceIds = Optional.ofNullable(deviceList)
                .orElse(Collections.emptyList())
                .stream()
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        List<Long> lifeDeviceIds = Optional.ofNullable(deviceList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> ElectricityType.LIFE.equals(device.getElectricityType()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        List<Long> officeDeviceIds = Optional.ofNullable(deviceList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> ElectricityType.OFFICE.equals(device.getElectricityType()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        List<Long> productionDeviceIds = Optional.ofNullable(deviceList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> ElectricityType.PRODUCTION.equals(device.getElectricityType()))
                .map(BsDevice::getId)
                .collect(Collectors.toList());
        // 查询水电费配置
        Double electricityTariff = electricityTariffService.getElectricityTariff(agentId, customerId);
        Double waterFee = waterFeeService.getWaterFee(agentId, customerId);
        // 当前数据
        Double currentElectricityUse = getElectricityCost(deviceIds, currentStart, currentEnd);
        Double currentWaterUse = getWaterCost(deviceIds, currentStart, currentEnd);
        Double currentGasUse = deviceDataService.getPropertyDiff("累积流量", deviceIds, currentStart, currentEnd);
        Double currentProduction = productionRecordService.getSumProductionByTimeRange(agentId, customerId, currentStart, currentEnd);
        // 环比数据
        Double m2mElectricityUse = getElectricityCost(deviceIds, m2mStart, m2mEnd);
        Double m2mWaterUse = getWaterCost(deviceIds, m2mStart, m2mEnd);
        Double m2mGasUse = deviceDataService.getPropertyDiff("累积流量", deviceIds, m2mStart, m2mEnd);
        Double m2mProduction = productionRecordService.getSumProductionByTimeRange(agentId, customerId, m2mStart, m2mEnd);
        // 同比数据
        Double y2yElectricityUse = getElectricityCost(deviceIds, y2yStart, y2yEnd);
        Double y2yWaterUse = getWaterCost(deviceIds, y2yStart, y2yEnd);
        Double y2yGasUse = deviceDataService.getPropertyDiff("累积流量", deviceIds, y2yStart, y2yEnd);
        Double y2yProduction = productionRecordService.getSumProductionByTimeRange(agentId, customerId, y2yStart, y2yEnd);
        ImmutableMap<String, ImmutableMap<String, Double>> result = ImmutableMap.of(
                "current", ImmutableMap.<String, Double>builder()
                        .put("production", currentProduction)
                        .put("dewPoint", deviceDataService.getPropertyAvg("压力露点", deviceIds, currentStart, currentEnd))
                        .put("electricityUse", currentElectricityUse)
                        .put("waterUse", currentWaterUse)
                        .put("gasUse", currentGasUse)
                        .put("unitEnergyCost", (currentElectricityUse * electricityTariff + currentWaterUse * waterFee) / currentProduction)
                        .build(),
                "m2m", ImmutableMap.<String, Double>builder()
                        .put("production", productionRecordService.getSumProductionByTimeRange(agentId, customerId, m2mStart, m2mEnd))
                        .put("dewPoint", deviceDataService.getPropertyAvg("压力露点", deviceIds, m2mStart, m2mEnd))
                        .put("electricityUse", m2mElectricityUse)
                        .put("waterUse", m2mWaterUse)
                        .put("gasUse", m2mGasUse)
                        .put("unitEnergyCost", (m2mElectricityUse * electricityTariff + m2mWaterUse * waterFee) / m2mProduction)
                        .build(),
                "y2y", ImmutableMap.<String, Double>builder()
                        .put("production", Optional.ofNullable(productionRecordService.getSumProductionByTimeRange(agentId, customerId, y2yStart, y2yEnd)).orElse(0.0))
                        .put("dewPoint", deviceDataService.getPropertyAvg("压力露点", deviceIds, y2yStart, y2yEnd))
                        .put("electricityUse", y2yElectricityUse)
                        .put("waterUse", y2yWaterUse)
                        .put("gasUse", y2yGasUse)
                        .put("unitEnergyCost", (y2yElectricityUse * electricityTariff + y2yWaterUse * waterFee) / y2yProduction)
                        .build(),
                "electricityAnalysis", ImmutableMap.of(
                        "lifeUse", getElectricityCost(lifeDeviceIds, currentStart, currentEnd),
                        "officeUse", getElectricityCost(officeDeviceIds, currentStart, currentEnd),
                        "productionUse", getElectricityCost(productionDeviceIds, currentStart, currentEnd)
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
        List<Long> deviceIds = belongUtil.getBelongDeviceIds();
        Date nowDate = DateUtils.getNowDate();
        String todayStart = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, nowDate) + " 00:00:00";
        String todayEnd = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, nowDate) + " 23:59:59";
        Date yesterdayDate = new Date(DateUtils.getNowDate().getTime() - 24 * 60 * 60 * 1000);
        String yesterdayStart = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, yesterdayDate) + " 00:00:00";
        String yesterdayEnd = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, yesterdayDate) + " 23:59:59";
        // 查询水电费配置
        Double electricityTariff = electricityTariffService.getElectricityTariff(agentId, customerId);
        Double waterFee = waterFeeService.getWaterFee(agentId, customerId);
        // 获取能耗看板数据
        Double todayElectricityUse = getElectricityCost(deviceIds, todayStart, todayEnd);
        Double todayWaterUse = getWaterCost(deviceIds, todayStart, todayEnd);
        Double todayGasUse = deviceDataService.getPropertyDiff("累积流量", deviceIds, todayStart, todayEnd);
        Double todayProduction = todayElectricityUse * electricityTariff + todayWaterUse * waterFee;
        Double yesterdayElectricityUse = getElectricityCost(deviceIds, yesterdayStart, yesterdayEnd);
        Double yesterdayWaterUse = getWaterCost(deviceIds, yesterdayStart, yesterdayEnd);
        Double yesterdayGasUse = getElectricityCost(deviceIds, yesterdayStart, yesterdayEnd);
        Double yesterdayProduction = yesterdayWaterUse * waterFee + yesterdayElectricityUse * electricityTariff;
        // 获取碳排放比例
        Double carbonEmission = Optional.ofNullable(carbonEmissionService.getCarbonEmissionConfig(customerId, agentId)).orElse(0.374);
        return AjaxResult.success(ImmutableMap.of(
                "today", ImmutableMap.of(
                        "energyCost", todayProduction,
                        "electricityUse", todayElectricityUse,
                        "waterUse", todayWaterUse,
                        "gasUse", todayGasUse,
                        "carbonEmission", carbonEmission * todayProduction
                ),
                "yesterday", ImmutableMap.of(
                        "energyCost", yesterdayProduction,
                        "electricityUse", yesterdayElectricityUse,
                        "waterUse", yesterdayWaterUse,
                        "gasUse", yesterdayGasUse,
                        "carbonEmission", carbonEmission * yesterdayProduction
                )
        ));
    }

}
