package com.ruoyi.statistic.controller;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.constants.BelongType;
import com.ruoyi.statistic.domain.DataAnalysisRequest;
import com.ruoyi.statistic.domain.DataAnalysisResult;
import com.ruoyi.statistic.domain.TimeSeriesData;
import com.ruoyi.statistic.service.DataAnalysisService;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import com.ruoyi.business.statistic.service.DataAnalysisCacheService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 数据钻取控制器 V2 - 重构版本
 * 
 * @author system
 * @date 2025-01-20
 */
@Api(tags = "数据钻取接口V2")
@RestController
@RequestMapping("/index/v2")
public class IndexControllerV2 extends BaseController {
    private static final Logger log = LoggerFactory.getLogger(IndexControllerV2.class);
    
    @Autowired
    private DataAnalysisService dataAnalysisService;
    
    @Autowired
    private DataAnalysisCacheService dataAnalysisCacheService;
    
    @Autowired
    private BelongUtil belongUtil;
    
    /**
     * 支持的时间分组选项
     */
    private static final Set<String> SUPPORTED_GROUP_OPTIONS = Set.of("hour", "day", "month");
    
    @ApiOperation("获取数据钻取数据 - 重构版本")
    @PostMapping("/data/analysis")
    public AjaxResult getDataAnalysis(@RequestBody Map<String, String> params) {
        long startTime = System.currentTimeMillis();
        
        try {
            // 构建数据分析请求
            DataAnalysisRequest request = buildDataAnalysisRequest(params);
            
            // 执行数据分析
            DataAnalysisResult result = dataAnalysisService.analyzeData(request);
            
            // 检查是否有错误
            if (result.hasErrors()) {
                log.warn("数据分析部分失败，错误信息: {}", result.getErrors());
            }
            
            // 转换为前端兼容的格式
            Map<String, Object> responseData = convertToLegacyFormat(result);
            
            long endTime = System.currentTimeMillis();
            log.info("数据钻取完成，总耗时: {}ms, 缓存命中率: {:.2f}%, 并行查询: {}, 串行查询: {}", 
                endTime - startTime, 
                result.getStats().getCacheHitRate() * 100,
                result.getStats().getParallelQueries(),
                result.getStats().getSerialQueries());
            
            return AjaxResult.success(responseData);
            
        } catch (Exception e) {
            log.error("数据钻取执行失败", e);
            return AjaxResult.error("数据钻取执行失败: " + e.getMessage());
        }
    }
    
    /**
     * 构建数据分析请求
     */
    private DataAnalysisRequest buildDataAnalysisRequest(Map<String, String> params) {
        // 参数验证和解析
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
        
        // 构建请求对象
        DataAnalysisRequest request = new DataAnalysisRequest();
        request.setStartDate(DateUtils.parseDate(timeStartParam + " 00:00:00"));
        request.setEndDate(DateUtils.parseDate(timeEndParam + " 23:59:59"));
        request.setGroupOption(groupOption);
        request.setDataFlags(Arrays.stream(dataFlags.split(","))
            .map(String::trim)
            .collect(Collectors.toSet()));
        request.setDeptId(SecurityUtils.getDeptId());
        request.setForceRefresh("true".equals(params.get("forceRefresh")));
        
        // 获取设备ID列表
        List<Long> deviceIds = dataAnalysisCacheService.getCachedDeviceIds(request.getDeptId());
        if (deviceIds == null || deviceIds.isEmpty()) {
            log.warn("部门{}没有找到设备列表", request.getDeptId());
            deviceIds = List.of(-1L); // 使用占位符
        }
        request.setDeviceIds(deviceIds);
        
        // 获取归属信息
        Belong belong = belongUtil.getBelong();
        if (belong != null) {
            if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
                request.setCustomerId(belong.getEndCustomer().getId());
            } else if (BelongType.AGENT.equals(belong.getBelongType())) {
                request.setAgentId(belong.getAgent().getId());
            }
        }
        
        log.info("数据钻取请求 - 部门: {}, 时间: {} ~ {}, 分组: {}, 数据类型: {}, 设备数量: {}", 
            request.getDeptId(), timeStartParam, timeEndParam, groupOption, 
            request.getDataFlags(), request.getDeviceIds().size());
        
        return request;
    }
    
    /**
     * 转换为前端兼容的格式
     */
    private Map<String, Object> convertToLegacyFormat(DataAnalysisResult result) {
        Map<String, Object> responseData = new HashMap<>();
        
        for (Map.Entry<String, List<TimeSeriesData>> entry : result.getData().entrySet()) {
            String dataType = entry.getKey();
            List<TimeSeriesData> timeSeriesData = entry.getValue();
            
            // 根据数据类型转换格式
            Object convertedData = convertDataTypeToLegacyFormat(dataType, timeSeriesData);
            responseData.put(mapDataTypeToResponseKey(dataType), convertedData);
        }
        
        return responseData;
    }
    
    /**
     * 转换数据类型为前端兼容格式
     */
    private Object convertDataTypeToLegacyFormat(String dataType, List<TimeSeriesData> timeSeriesData) {
        if (timeSeriesData == null || timeSeriesData.isEmpty()) {
            return Collections.emptyList();
        }
        
        // 根据数据类型决定转换方式
        switch (dataType) {
            case "用水量":
            case "用电量":
            case "用气量":
                // 设备数据格式
                return timeSeriesData.stream()
                    .map(this::convertToDeviceDataFormat)
                    .collect(Collectors.toList());
                    
            case "压力露点":
            case "供气压力":
                // 简单数值格式
                return timeSeriesData.stream()
                    .map(this::convertToSimpleFormat)
                    .collect(Collectors.toList());
                    
            default:
                // 默认简单格式
                return timeSeriesData.stream()
                    .map(this::convertToSimpleFormat)
                    .collect(Collectors.toList());
        }
    }
    
    /**
     * 转换为设备数据格式
     */
    private Map<String, Object> convertToDeviceDataFormat(TimeSeriesData timeSeriesData) {
        Map<String, Object> result = new HashMap<>();
        result.put("time", timeSeriesData.getTime());
        
        if (timeSeriesData.getDeviceData() != null) {
            List<Map<String, Object>> deviceDataList = timeSeriesData.getDeviceData().stream()
                .map(deviceData -> {
                    Map<String, Object> deviceMap = new HashMap<>();
                    deviceMap.put("deviceId", deviceData.getDeviceId());
                    deviceMap.put("deviceName", deviceData.getDeviceName());
                    deviceMap.put("value", deviceData.getValue());
                    return deviceMap;
                })
                .collect(Collectors.toList());
            result.put("data", deviceDataList);
        } else {
            result.put("data", Collections.emptyList());
        }
        
        return result;
    }
    
    /**
     * 转换为简单格式
     */
    private Map<String, Object> convertToSimpleFormat(TimeSeriesData timeSeriesData) {
        Map<String, Object> result = new HashMap<>();
        result.put("time", timeSeriesData.getTime());
        result.put("value", timeSeriesData.getValue() != null ? timeSeriesData.getValue() : 0.0);
        
        // 如果有元数据，也包含进去
        if (timeSeriesData.getMetadata() != null) {
            result.putAll(timeSeriesData.getMetadata());
        }
        
        return result;
    }
    
    /**
     * 映射数据类型到响应键
     */
    private String mapDataTypeToResponseKey(String dataType) {
        Map<String, String> mapping = Map.of(
            "用水量", "waterUse",
            "用电量", "electricityUse",
            "用气量", "gasUse",
            "压力露点", "airPress",
            "供气压力", "airSupplier",
            "产值", "production"
        );
        
        return mapping.getOrDefault(dataType, dataType);
    }
    
    @ApiOperation("清除缓存")
    @PostMapping("/cache/clear")
    public AjaxResult clearCache() {
        Long deptId = SecurityUtils.getDeptId();
        dataAnalysisService.clearCache(deptId);
        return AjaxResult.success("缓存已清除");
    }
    
    @ApiOperation("获取缓存统计")
    @GetMapping("/cache/stats")
    public AjaxResult getCacheStats() {
        Long deptId = SecurityUtils.getDeptId();
        Object stats = dataAnalysisService.getCacheStats(deptId);
        return AjaxResult.success(stats);
    }
}
