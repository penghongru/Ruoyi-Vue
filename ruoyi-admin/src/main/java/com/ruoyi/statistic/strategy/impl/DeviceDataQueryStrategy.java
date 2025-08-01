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
import java.util.stream.Stream;

/**
 * 设备数据查询策略（用水量、用电量、用气量）
 *
 * @author system
 * @date 2025-01-20
 */
@Component
public class DeviceDataQueryStrategy implements DataQueryStrategy {

    private static final Logger log = LoggerFactory.getLogger(DeviceDataQueryStrategy.class);
    
    @Autowired
    private TDEngineDeviceDataServiceImpl deviceDataService;
    
    /**
     * 数据类型到属性名的映射
     */
    private static final Map<String, String> DATA_TYPE_PROPERTY_MAP = Map.of(
        "用水量", "总用水量",
        "用电量", "当前总有功电能", 
        "用气量", "累积流量"
    );
    
    @Override
    public Set<String> getSupportedDataTypes() {
        return DATA_TYPE_PROPERTY_MAP.keySet();
    }
    
    @Override
    public List<TimeSeriesData> queryData(DataAnalysisRequest request, String dataType) {
        String propertyName = DATA_TYPE_PROPERTY_MAP.get(dataType);
        if (propertyName == null) {
            log.warn("不支持的数据类型: {}", dataType);
            return Collections.emptyList();
        }
        
        try {
            // 查询原始设备数据
            List<Map<String, Object>> rawData = deviceDataService.getPropertyDiffByDevice(
                propertyName, 
                request.getDeviceIds(), 
                request.getStartDate(), 
                request.getEndDate(), 
                request.getGroupOption()
            );
            
            // 转换为统一的时间序列格式
            return convertToTimeSeriesData(rawData, request);
            
        } catch (Exception e) {
            log.error("查询设备数据失败，数据类型: {}", dataType, e);
            return Collections.emptyList();
        }
    }
    
    /**
     * 转换为统一的时间序列数据格式
     */
    private List<TimeSeriesData> convertToTimeSeriesData(List<Map<String, Object>> rawData, DataAnalysisRequest request) {
        if (rawData == null || rawData.isEmpty()) {
            return generateEmptyTimeSeriesWithDevices(request);
        }
        
        // 生成完整的时间序列
        List<String> timePoints = generateTimePoints(request.getStartDate(), request.getEndDate(), request.getGroupOption());
        
        // 将原始数据按时间分组
        Map<String, List<Map<String, Object>>> dataByTime = rawData.stream()
            .collect(Collectors.groupingBy(item -> safeGetTimeString(item)));
        
        // 构建时间序列数据
        List<TimeSeriesData> result = new ArrayList<>();
        for (String timePoint : timePoints) {
            List<Map<String, Object>> timeData = dataByTime.get(timePoint);
            
            if (timeData != null && !timeData.isEmpty()) {
                // 有数据的时间点
                List<TimeSeriesData.DeviceData> deviceDataList = timeData.stream()
                    .flatMap(item -> {
                        List<Map<String, Object>> devices = (List<Map<String, Object>>) item.get("data");
                        if (devices == null) return Stream.empty();
                        
                        return devices.stream().map(device -> new TimeSeriesData.DeviceData(
                            String.valueOf(device.get("deviceId")),
                            String.valueOf(device.get("deviceName")),
                            parseDouble(device.get("value")),
                            null
                        ));
                    })
                    .collect(Collectors.toList());
                
                result.add(TimeSeriesData.withDevices(timePoint, deviceDataList));
            } else {
                // 无数据的时间点，创建默认设备数据
                List<TimeSeriesData.DeviceData> defaultDeviceData = request.getDeviceIds().stream()
                    .filter(deviceId -> deviceId > 0) // 排除占位符
                    .map(deviceId -> new TimeSeriesData.DeviceData(
                        String.valueOf(deviceId),
                        "设备" + deviceId,
                        0.0,
                        null
                    ))
                    .collect(Collectors.toList());
                
                result.add(TimeSeriesData.withDevices(timePoint, defaultDeviceData));
            }
        }
        
        return result;
    }
    
    /**
     * 生成空的时间序列数据（包含设备信息）
     */
    private List<TimeSeriesData> generateEmptyTimeSeriesWithDevices(DataAnalysisRequest request) {
        List<String> timePoints = generateTimePoints(request.getStartDate(), request.getEndDate(), request.getGroupOption());
        
        return timePoints.stream()
            .map(timePoint -> {
                List<TimeSeriesData.DeviceData> deviceDataList = request.getDeviceIds().stream()
                    .filter(deviceId -> deviceId > 0)
                    .map(deviceId -> new TimeSeriesData.DeviceData(
                        String.valueOf(deviceId),
                        "设备" + deviceId,
                        0.0,
                        null
                    ))
                    .collect(Collectors.toList());
                
                return TimeSeriesData.withDevices(timePoint, deviceDataList);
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
        return 10; // 高优先级，基础数据
    }
    
    @Override
    public boolean supportsParallelQuery() {
        return true;
    }
    
    @Override
    public int getCacheExpireSeconds() {
        return 600; // 10分钟
    }
}
