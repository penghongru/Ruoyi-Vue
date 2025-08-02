package com.ruoyi.statistic.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.NumberFormatUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
            
            return AjaxResult.success(responseData);
            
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
        
        // 生成时间序列
        List<String> timePoints = generateTimePoints(timeStart, timeEnd, groupOption);
        
        // 为每个请求的数据类型生成数据
        String[] requestedTypes = dataFlags.split(",");
        for (String dataType : requestedTypes) {
            String trimmedType = dataType.trim();
            Object data = generateDataForType(trimmedType, timePoints);
            String responseKey = mapDataTypeToResponseKey(trimmedType);
            responseData.put(responseKey, data);
        }
        
        return responseData;
    }
    
    /**
     * 生成时间点列表
     */
    private List<String> generateTimePoints(String timeStart, String timeEnd, String groupOption) {
        List<String> timePoints = new ArrayList<>();
        
        try {
            Date startDate = DateUtils.parseDate(timeStart + " 00:00:00");
            Date endDate = DateUtils.parseDate(timeEnd + " 23:59:59");
            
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
            // 返回默认时间点
            timePoints.add(timeStart);
        }
        
        return timePoints;
    }
    
    /**
     * 为指定数据类型生成数据
     */
    private Object generateDataForType(String dataType, List<String> timePoints) {
        switch (dataType) {
            case "用水量":
            case "用电量":
            case "用气量":
                // 设备数据格式
                return generateDeviceData(timePoints);
                
            case "压力露点":
            case "供气压力":
            case "产值":
                // 简单数值格式
                return generateSimpleData(timePoints);
                
            default:
                // 默认简单格式
                return generateSimpleData(timePoints);
        }
    }
    
    /**
     * 生成设备数据格式
     */
    private List<Map<String, Object>> generateDeviceData(List<String> timePoints) {
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (String timePoint : timePoints) {
            Map<String, Object> timeData = new HashMap<>();
            timeData.put("time", timePoint);
            
            // 生成示例设备数据
            List<Map<String, Object>> deviceDataList = new ArrayList<>();
            for (int i = 1; i <= 3; i++) {
                Map<String, Object> deviceData = new HashMap<>();
                deviceData.put("deviceId", String.valueOf(i));
                deviceData.put("deviceName", "设备" + i);
                // 使用工具类保留2位小数
                double randomValue = Math.random() * 100;
                deviceData.put("value", NumberFormatUtils.formatDouble(randomValue));
                deviceDataList.add(deviceData);
            }
            
            timeData.put("data", deviceDataList);
            result.add(timeData);
        }
        
        return result;
    }
    
    /**
     * 生成简单数据格式
     */
    private List<Map<String, Object>> generateSimpleData(List<String> timePoints) {
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (String timePoint : timePoints) {
            Map<String, Object> timeData = new HashMap<>();
            timeData.put("time", timePoint);
            // 使用工具类保留2位小数
            double randomValue = Math.random() * 100;
            timeData.put("value", NumberFormatUtils.formatDouble(randomValue));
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
        
        return AjaxResult.success(status);
    }
}
