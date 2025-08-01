package com.ruoyi.statistic.strategy.impl;

import com.ruoyi.business.iot.service.impl.TDEngineDeviceDataServiceImpl;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.statistic.domain.DataAnalysisRequest;
import com.ruoyi.statistic.domain.TimeSeriesData;
import com.ruoyi.statistic.strategy.DataQueryStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 传感器数据查询策略（压力露点、供气压力等）
 *
 * @author system
 * @date 2025-01-20
 */
@Component
public class SensorDataQueryStrategy implements DataQueryStrategy {

    private static final Logger log = LoggerFactory.getLogger(SensorDataQueryStrategy.class);
    
    @Autowired
    private TDEngineDeviceDataServiceImpl deviceDataService;
    
    /**
     * 数据类型到属性名的映射
     */
    private static final Map<String, List<String>> DATA_TYPE_PROPERTY_MAP = Map.of(
        "压力露点", List.of("压力露点"),
        "供气压力", List.of("工作压力", "供气压力")
    );
    
    @Override
    public Set<String> getSupportedDataTypes() {
        return DATA_TYPE_PROPERTY_MAP.keySet();
    }
    
    @Override
    public List<TimeSeriesData> queryData(DataAnalysisRequest request, String dataType) {
        List<String> propertyNames = DATA_TYPE_PROPERTY_MAP.get(dataType);
        if (propertyNames == null || propertyNames.isEmpty()) {
            log.warn("不支持的传感器数据类型: {}", dataType);
            return Collections.emptyList();
        }
        
        try {
            if ("供气压力".equals(dataType)) {
                // 供气压力需要查询两个属性
                return querySupplyPressureData(request);
            } else {
                // 其他传感器数据
                return querySingleSensorData(request, propertyNames.get(0));
            }
            
        } catch (Exception e) {
            log.error("查询传感器数据失败，数据类型: {}", dataType, e);
            return Collections.emptyList();
        }
    }
    
    /**
     * 查询供气压力数据（包含工作压力和供气压力）
     */
    private List<TimeSeriesData> querySupplyPressureData(DataAnalysisRequest request) {
        // 查询工作压力
        List<Map<String, Object>> workPressureData = deviceDataService.getPropertyAvg(
            "工作压力", request.getDeviceIds(), request.getStartDate(), request.getEndDate(), request.getGroupOption());
        
        // 查询供气压力
        List<Map<String, Object>> supplyPressureData = deviceDataService.getPropertyAvg(
            "供气压力", request.getDeviceIds(), request.getStartDate(), request.getEndDate(), request.getGroupOption());
        
        // 合并数据并转换格式
        Map<String, TimeSeriesData> mergedData = new HashMap<>();
        
        // 处理工作压力数据
        if (workPressureData != null) {
            for (Map<String, Object> item : workPressureData) {
                String time = safeGetTimeString(item);
                Double value = parseDouble(item.get("value"));
                
                TimeSeriesData timeSeriesData = mergedData.computeIfAbsent(time, 
                    k -> new TimeSeriesData(k, null, null, new HashMap<>()));
                timeSeriesData.getMetadata().put("workPressure", value);
            }
        }
        
        // 处理供气压力数据
        if (supplyPressureData != null) {
            for (Map<String, Object> item : supplyPressureData) {
                String time = safeGetTimeString(item);
                Double value = parseDouble(item.get("value"));
                
                TimeSeriesData timeSeriesData = mergedData.computeIfAbsent(time, 
                    k -> new TimeSeriesData(k, null, null, new HashMap<>()));
                timeSeriesData.getMetadata().put("supplyPressure", value);
                timeSeriesData.setValue(value); // 主值使用供气压力
            }
        }
        
        // 生成完整的时间序列
        List<String> timePoints = generateTimePoints(request.getStartDate(), request.getEndDate(), request.getGroupOption());
        
        return timePoints.stream()
            .map(timePoint -> {
                TimeSeriesData data = mergedData.get(timePoint);
                if (data == null) {
                    // 创建默认数据
                    Map<String, Object> metadata = new HashMap<>();
                    metadata.put("workPressure", 0.0);
                    metadata.put("supplyPressure", 0.0);
                    return new TimeSeriesData(timePoint, 0.0, null, metadata);
                }
                return data;
            })
            .collect(Collectors.toList());
    }
    
    /**
     * 查询单个传感器数据
     */
    private List<TimeSeriesData> querySingleSensorData(DataAnalysisRequest request, String propertyName) {
        List<Map<String, Object>> rawData = deviceDataService.getPropertyAvg(
            propertyName, request.getDeviceIds(), request.getStartDate(), request.getEndDate(), request.getGroupOption());
        
        // 生成完整的时间序列
        List<String> timePoints = generateTimePoints(request.getStartDate(), request.getEndDate(), request.getGroupOption());
        
        // 将原始数据转换为Map便于查找
        Map<String, Double> dataMap = new HashMap<>();
        if (rawData != null) {
            for (Map<String, Object> item : rawData) {
                String time = safeGetTimeString(item);
                Double value = parseDouble(item.get("value"));
                dataMap.put(time, value);
            }
        }
        
        // 构建完整的时间序列数据
        return timePoints.stream()
            .map(timePoint -> {
                Double value = dataMap.getOrDefault(timePoint, 0.0);
                return TimeSeriesData.simple(timePoint, value);
            })
            .collect(Collectors.toList());
    }
    
    /**
     * 生成时间点列表
     */
    private List<String> generateTimePoints(Date startDate, Date endDate, String groupOption) {
        List<String> timePoints = new ArrayList<>();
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
     * 安全解析Double值
     */
    private Double parseDouble(Object value) {
        if (value == null) return 0.0;
        try {
            return Double.parseDouble(String.valueOf(value));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    @Override
    public int getPriority() {
        return 20; // 中等优先级
    }
    
    @Override
    public boolean supportsParallelQuery() {
        return true;
    }
    
    @Override
    public int getCacheExpireSeconds() {
        return 300; // 5分钟
    }
}
