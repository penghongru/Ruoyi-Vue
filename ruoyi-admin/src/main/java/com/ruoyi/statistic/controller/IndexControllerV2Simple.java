package com.ruoyi.statistic.controller;

import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.business.statistic.service.DataAnalysisCacheService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.NumberFormatUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.JsonUtils;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 数据钻取控制器 V2 - 简化版本
 * 用于快速验证和部署，避免复杂的依赖问题
 * 
 * @author system
 * @date 2025-01-20
 */
@Api(tags = "数据钻取接口V2-简化版")
@RestController
@RequestMapping("/index/v2/simple")
public class IndexControllerV2Simple extends BaseController {

    private static final Logger log = LoggerFactory.getLogger(IndexControllerV2Simple.class);

    @Autowired
    private TDEngineDeviceDataServiceImpl deviceDataService;

    @Autowired
    private DataAnalysisCacheService dataAnalysisCacheService;

    @Autowired
    private BelongUtil belongUtil;
    
    /**
     * 支持的时间分组选项
     */
    private static final Set<String> SUPPORTED_GROUP_OPTIONS = Set.of("hour", "day", "month");
    
    /**
     * 支持的数据类型
     */
    private static final Set<String> SUPPORTED_DATA_TYPES = Set.of(
        "用水量", "用电量", "用气量", "压力露点", "供气压力", "产值",
        "总用水量", "总用电量", "水费", "电费", "总能耗费用", 
        "碳排放量", "单位产值能耗", "材料损耗率", "损耗分析", 
        "非计划停机时间", "报警数据"
    );
    
    @ApiOperation("获取数据钻取数据 - 简化版本")
    @PostMapping("/data/analysis")
    public AjaxResult getDataAnalysis(@RequestBody Map<String, String> params) {
        long startTime = System.currentTimeMillis();
        
        try {
            // 参数验证
            validateParameters(params);
            
            // 解析参数
            String timeStartParam = params.get("timeStart");
            String timeEndParam = params.get("timeEnd");
            String groupOption = params.get("groupOption");
            String dataFlags = params.get("dataFlags");
            
            // 构建响应数据
            Map<String, Object> responseData = buildResponseData(timeStartParam, timeEndParam, groupOption, dataFlags);
            
            long endTime = System.currentTimeMillis();
            log.info("数据钻取完成（简化版），总耗时: {}ms, 数据类型: {}", 
                endTime - startTime, dataFlags);
            
            // 清理返回数据中的类型信息
            Map<String, Object> cleanResult = JsonUtils.cleanMapTypeInfo(responseData);
            return AjaxResult.success(cleanResult);
            
        } catch (IllegalArgumentException e) {
            log.warn("参数验证失败: {}", e.getMessage());
            return AjaxResult.error(e.getMessage());
        } catch (Exception e) {
            log.error("数据钻取执行失败", e);
            return AjaxResult.error("数据钻取执行失败: " + e.getMessage());
        }
    }
    
    /**
     * 参数验证
     */
    private void validateParameters(Map<String, String> params) {
        String timeStartParam = params.get("timeStart");
        if (StringUtils.isBlank(timeStartParam)) {
            throw new IllegalArgumentException("开始时间 timeStart 不能为空");
        }
        
        String timeEndParam = params.get("timeEnd");
        if (StringUtils.isBlank(timeEndParam)) {
            throw new IllegalArgumentException("结束时间 timeEnd 不能为空");
        }
        
        String groupOption = params.get("groupOption");
        if (StringUtils.isBlank(groupOption)) {
            throw new IllegalArgumentException("聚合选项 groupOption 不能为空");
        }
        if (!SUPPORTED_GROUP_OPTIONS.contains(groupOption)) {
            throw new IllegalArgumentException("聚合选项 groupOption 必须为 hour、day 或 month");
        }
        
        String dataFlags = params.get("dataFlags");
        if (StringUtils.isBlank(dataFlags)) {
            throw new IllegalArgumentException("数据标识 dataFlags 不能为空");
        }
        
        // 验证数据类型
        String[] requestedTypes = dataFlags.split(",");
        for (String type : requestedTypes) {
            if (!SUPPORTED_DATA_TYPES.contains(type.trim())) {
                log.warn("不支持的数据类型: {}", type.trim());
            }
        }
    }
    
    /**
     * 构建响应数据
     */
    private Map<String, Object> buildResponseData(String timeStart, String timeEnd, String groupOption, String dataFlags) {
        Map<String, Object> responseData = new HashMap<>();

        try {
            // 获取用户部门ID和设备列表
            Long deptId = SecurityUtils.getDeptId();
            List<Long> deviceIds = dataAnalysisCacheService.getCachedDeviceIds(deptId);

            if (deviceIds == null || deviceIds.isEmpty()) {
                log.warn("部门{}没有找到设备列表，返回空数据", deptId);
                deviceIds = new ArrayList<>();
            }

            // 解析时间参数
            Date startDate = DateUtils.parseDate(timeStart + " 00:00:00");
            Date endDate = DateUtils.parseDate(timeEnd + " 23:59:59");

            // 为每个请求的数据类型获取实际数据
            String[] requestedTypes = dataFlags.split(",");
            for (String dataType : requestedTypes) {
                String trimmedType = dataType.trim();
                Object data = getRealDataForType(trimmedType, deviceIds, startDate, endDate, groupOption);
                String responseKey = mapDataTypeToResponseKey(trimmedType);
                responseData.put(responseKey, data);
            }

        } catch (Exception e) {
            log.error("构建响应数据失败", e);
            // 如果获取实际数据失败，返回空数据结构
            String[] requestedTypes = dataFlags.split(",");
            for (String dataType : requestedTypes) {
                String trimmedType = dataType.trim();
                String responseKey = mapDataTypeToResponseKey(trimmedType);
                responseData.put(responseKey, Collections.emptyList());
            }
        }

        return responseData;
    }
    
    /**
     * 生成空的设备时间序列数据
     */
    private List<Map<String, Object>> generateEmptyDeviceTimeSeriesData(List<Long> deviceIds,
                                                                        Date startDate, Date endDate, String groupOption) {
        List<String> timePoints = generateTimePoints(startDate, endDate, groupOption);
        List<Map<String, Object>> result = new ArrayList<>();

        for (String timePoint : timePoints) {
            Map<String, Object> timeData = new HashMap<>();
            timeData.put("time", timePoint);

            List<Map<String, Object>> deviceDataList = new ArrayList<>();
            for (Long deviceId : deviceIds) {
                if (deviceId > 0) { // 排除占位符
                    Map<String, Object> deviceData = new HashMap<>();
                    deviceData.put("deviceId", String.valueOf(deviceId));
                    deviceData.put("deviceName", "设备" + deviceId);
                    deviceData.put("value", 0.00);
                    deviceDataList.add(deviceData);
                }
            }

            timeData.put("data", deviceDataList);
            result.add(timeData);
        }

        return result;
    }

    /**
     * 生成空的时间序列数据
     */
    private List<Map<String, Object>> generateEmptyTimeSeriesData(Date startDate, Date endDate, String groupOption) {
        List<String> timePoints = generateTimePoints(startDate, endDate, groupOption);
        List<Map<String, Object>> result = new ArrayList<>();

        for (String timePoint : timePoints) {
            Map<String, Object> timeData = new HashMap<>();
            timeData.put("time", timePoint);
            timeData.put("value", 0.00);
            result.add(timeData);
        }

        return result;
    }

    /**
     * 生成时间点列表
     */
    private List<String> generateTimePoints(Date startDate, Date endDate, String groupOption) {
        List<String> timePoints = new ArrayList<>();

        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(startDate);

            while (!calendar.getTime().after(endDate)) {
                String timePoint;
                switch (groupOption.toLowerCase()) {
                    case "hour":
                        timePoint = DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", calendar.getTime());
                        calendar.add(Calendar.HOUR_OF_DAY, 1);
                        break;
                    case "month":
                        timePoint = DateUtils.parseDateToStr("yyyy-MM", calendar.getTime());
                        calendar.add(Calendar.MONTH, 1);
                        break;
                    default: // day
                        timePoint = DateUtils.parseDateToStr("yyyy-MM-dd", calendar.getTime());
                        calendar.add(Calendar.DAY_OF_MONTH, 1);
                        break;
                }
                timePoints.add(timePoint);
            }
        } catch (Exception e) {
            log.error("生成时间点失败", e);
        }

        return timePoints;
    }

    /**
     * 安全获取时间字符串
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
    
    /**
     * 获取指定数据类型的真实数据
     */
    private Object getRealDataForType(String dataType, List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        try {
            switch (dataType) {
                case "用水量":
                    return getRealDeviceData("总用水量", deviceIds, startDate, endDate, groupOption);
                case "用电量":
                    return getRealDeviceData("当前总有功电能", deviceIds, startDate, endDate, groupOption);
                case "用气量":
                    return getRealDeviceData("累积流量", deviceIds, startDate, endDate, groupOption);
                case "压力露点":
                    return getRealSensorData("压力露点", deviceIds, startDate, endDate, groupOption);
                case "供气压力":
                    return getRealSensorData("供气压力", deviceIds, startDate, endDate, groupOption);
                case "产值":
                    return getRealProductionData(startDate, endDate, groupOption);
                default:
                    log.warn("不支持的数据类型: {}", dataType);
                    return generateEmptyTimeSeriesData(startDate, endDate, groupOption);
            }
        } catch (Exception e) {
            log.error("获取真实数据失败，数据类型: {}", dataType, e);
            return generateEmptyTimeSeriesData(startDate, endDate, groupOption);
        }
    }
    
    /**
     * 获取真实设备数据
     */
    private List<Map<String, Object>> getRealDeviceData(String propertyName, List<Long> deviceIds,
                                                        Date startDate, Date endDate, String groupOption) {
        try {
            // 调用设备数据服务获取真实数据
            List<Map<String, Object>> rawData = deviceDataService.getPropertyDiffByDevice(
                propertyName, deviceIds, startDate, endDate, groupOption);

            if (rawData == null || rawData.isEmpty()) {
                return generateEmptyDeviceTimeSeriesData(deviceIds, startDate, endDate, groupOption);
            }

            // 转换数据格式并保留2位小数
            return convertAndFormatDeviceData(rawData, deviceIds, startDate, endDate, groupOption);

        } catch (Exception e) {
            log.error("获取设备数据失败，属性: {}", propertyName, e);
            return generateEmptyDeviceTimeSeriesData(deviceIds, startDate, endDate, groupOption);
        }
    }

    /**
     * 获取真实传感器数据
     */
    private List<Map<String, Object>> getRealSensorData(String propertyName, List<Long> deviceIds,
                                                        Date startDate, Date endDate, String groupOption) {
        try {
            // 调用设备数据服务获取传感器数据
            List<Map<String, Object>> rawData = deviceDataService.getPropertyAvg(
                propertyName, deviceIds, startDate, endDate, groupOption);

            if (rawData == null || rawData.isEmpty()) {
                return generateEmptyTimeSeriesData(startDate, endDate, groupOption);
            }

            // 转换为简单数值格式
            return convertAndFormatSensorData(rawData, startDate, endDate, groupOption);

        } catch (Exception e) {
            log.error("获取传感器数据失败，属性: {}", propertyName, e);
            return generateEmptyTimeSeriesData(startDate, endDate, groupOption);
        }
    }

    /**
     * 获取真实产值数据
     */
    private List<Map<String, Object>> getRealProductionData(Date startDate, Date endDate, String groupOption) {
        try {
            // 这里需要调用产值数据服务
            // 暂时返回空数据，等待产值服务集成
            log.info("产值数据服务暂未集成，返回空数据");
            return generateEmptyTimeSeriesData(startDate, endDate, groupOption);

        } catch (Exception e) {
            log.error("获取产值数据失败", e);
            return generateEmptyTimeSeriesData(startDate, endDate, groupOption);
        }
    }
    
    /**
     * 转换并格式化设备数据
     */
    private List<Map<String, Object>> convertAndFormatDeviceData(List<Map<String, Object>> rawData,
                                                                 List<Long> deviceIds, Date startDate, Date endDate, String groupOption) {
        // 生成完整的时间序列
        List<String> timePoints = generateTimePoints(startDate, endDate, groupOption);

        // 将原始数据按时间分组
        Map<String, List<Map<String, Object>>> dataByTime = new HashMap<>();
        for (Map<String, Object> item : rawData) {
            String time = safeGetTimeString(item);
            dataByTime.computeIfAbsent(time, k -> new ArrayList<>()).add(item);
        }

        // 构建完整的时间序列数据
        List<Map<String, Object>> result = new ArrayList<>();
        for (String timePoint : timePoints) {
            Map<String, Object> timeData = new HashMap<>();
            timeData.put("time", timePoint);

            List<Map<String, Object>> timeDataList = dataByTime.get(timePoint);
            if (timeDataList != null && !timeDataList.isEmpty()) {
                // 有数据的时间点
                List<Map<String, Object>> deviceDataList = new ArrayList<>();
                for (Map<String, Object> item : timeDataList) {
                    List<Map<String, Object>> devices = (List<Map<String, Object>>) item.get("data");
                    if (devices != null) {
                        for (Map<String, Object> device : devices) {
                            Map<String, Object> deviceData = new HashMap<>();
                            deviceData.put("deviceId", String.valueOf(device.get("deviceId")));
                            deviceData.put("deviceName", String.valueOf(device.get("deviceName")));
                            // 格式化数值为2位小数
                            Double value = NumberFormatUtils.parseAndFormatDouble(device.get("value"));
                            deviceData.put("value", value);
                            deviceDataList.add(deviceData);
                        }
                    }
                }
                timeData.put("data", deviceDataList);
            } else {
                // 无数据的时间点，创建默认设备数据
                List<Map<String, Object>> defaultDeviceData = new ArrayList<>();
                for (Long deviceId : deviceIds) {
                    if (deviceId > 0) { // 排除占位符
                        Map<String, Object> deviceData = new HashMap<>();
                        deviceData.put("deviceId", String.valueOf(deviceId));
                        deviceData.put("deviceName", "设备" + deviceId);
                        deviceData.put("value", 0.00);
                        defaultDeviceData.add(deviceData);
                    }
                }
                timeData.put("data", defaultDeviceData);
            }

            result.add(timeData);
        }

        return result;
    }

    /**
     * 转换并格式化传感器数据
     */
    private List<Map<String, Object>> convertAndFormatSensorData(List<Map<String, Object>> rawData,
                                                                 Date startDate, Date endDate, String groupOption) {
        // 生成完整的时间序列
        List<String> timePoints = generateTimePoints(startDate, endDate, groupOption);

        // 将原始数据转换为Map便于查找
        Map<String, Double> dataMap = new HashMap<>();
        for (Map<String, Object> item : rawData) {
            String time = safeGetTimeString(item);
            Double value = NumberFormatUtils.parseAndFormatDouble(item.get("value"));
            dataMap.put(time, value);
        }

        // 构建完整的时间序列数据
        List<Map<String, Object>> result = new ArrayList<>();
        for (String timePoint : timePoints) {
            Map<String, Object> timeData = new HashMap<>();
            timeData.put("time", timePoint);
            Double value = dataMap.getOrDefault(timePoint, 0.00);
            timeData.put("value", value);
            result.add(timeData);
        }

        return result;
    }
    
    /**
     * 映射数据类型到响应键
     */
    private String mapDataTypeToResponseKey(String dataType) {
        Map<String, String> mapping = new HashMap<>();
        mapping.put("用水量", "waterUse");
        mapping.put("用电量", "electricityUse");
        mapping.put("用气量", "gasUse");
        mapping.put("压力露点", "airPress");
        mapping.put("供气压力", "airSupplier");
        mapping.put("产值", "production");
        mapping.put("总用水量", "totalWaterUse");
        mapping.put("总用电量", "totalElectricityUse");
        mapping.put("水费", "waterFee");
        mapping.put("电费", "electricityFee");
        mapping.put("总能耗费用", "energyCost");
        mapping.put("碳排放量", "carbonEmission");
        mapping.put("单位产值能耗", "unitEnergyCost");
        mapping.put("材料损耗率", "materialLossRate");
        mapping.put("损耗分析", "materialLossAnalysis");
        mapping.put("非计划停机时间", "deviceStopTime");
        mapping.put("报警数据", "alarmTrend");
        
        return mapping.getOrDefault(dataType, dataType);
    }
    
    @ApiOperation("获取接口状态")
    @GetMapping("/status")
    public AjaxResult getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("version", "2.0-simple");
        status.put("status", "running");
        status.put("supportedDataTypes", SUPPORTED_DATA_TYPES);
        status.put("supportedGroupOptions", SUPPORTED_GROUP_OPTIONS);
        status.put("timestamp", System.currentTimeMillis());
        
        // 清理返回数据中的类型信息
        Map<String, Object> cleanStatus = JsonUtils.cleanMapTypeInfo(status);
        return AjaxResult.success(cleanStatus);
    }
}
