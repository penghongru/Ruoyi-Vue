package com.ruoyi.common.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 时间序列数据处理工具类
 * 用于补全时间序列中缺失的数据点
 * 
 * @author system
 * @date 2025-01-20
 */
public class TimeSeriesUtils {
    
    private static final Logger log = LoggerFactory.getLogger(TimeSeriesUtils.class);
    
    /**
     * 补全时间序列数据，确保每个时间点都有数据
     * 
     * @param originalData 原始数据列表，每个元素包含 time 和 value 字段
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param groupOption 时间分组选项：hour、day、month
     * @return 补全后的数据列表
     */
    public static List<Map<String, Object>> fillMissingTimePoints(
            List<Map<String, Object>> originalData, 
            Date startDate, 
            Date endDate, 
            String groupOption) {
        
        if (originalData == null) {
            originalData = new ArrayList<>();
        }
        
        // 生成完整的时间序列
        List<String> completeTimePoints = generateTimePoints(startDate, endDate, groupOption);
        
        // 将原始数据转换为Map，便于查找
        Map<String, Map<String, Object>> dataMap = originalData.stream()
                .collect(Collectors.toMap(
                    item -> (String) item.get("time"),
                    item -> item,
                    (existing, replacement) -> existing // 如果有重复，保留第一个
                ));
        
        // 补全缺失的时间点
        List<Map<String, Object>> result = new ArrayList<>();
        for (String timePoint : completeTimePoints) {
            Map<String, Object> dataItem = dataMap.get(timePoint);
            if (dataItem != null) {
                // 存在数据，直接使用
                result.add(dataItem);
            } else {
                // 缺失数据，创建默认值
                Map<String, Object> defaultItem = new HashMap<>();
                defaultItem.put("time", timePoint);
                defaultItem.put("value", 0.0);
                result.add(defaultItem);
                log.debug("补全缺失时间点: {}", timePoint);
            }
        }
        
        return result;
    }
    
    /**
     * 补全包含设备数据的时间序列
     *
     * @param originalData 原始数据列表，每个元素包含 time 和 data 字段，data 是设备数据列表
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param groupOption 时间分组选项：hour、day、month
     * @return 补全后的数据列表
     */
    public static List<Map<String, Object>> fillMissingTimePointsWithDeviceData(
            List<Map<String, Object>> originalData,
            Date startDate,
            Date endDate,
            String groupOption) {

        if (originalData == null) {
            originalData = new ArrayList<>();
        }

        // 生成完整的时间序列
        List<String> completeTimePoints = generateTimePoints(startDate, endDate, groupOption);

        // 将原始数据转换为Map，便于查找
        Map<String, Map<String, Object>> dataMap = originalData.stream()
                .collect(Collectors.toMap(
                    item -> (String) item.get("time"),
                    item -> item,
                    (existing, replacement) -> existing
                ));

        // 补全缺失的时间点
        List<Map<String, Object>> result = new ArrayList<>();
        for (String timePoint : completeTimePoints) {
            Map<String, Object> dataItem = dataMap.get(timePoint);
            if (dataItem != null) {
                // 存在数据，直接使用原始数据
                result.add(new HashMap<>(dataItem));
            } else {
                // 缺失数据，创建默认值
                Map<String, Object> defaultItem = new HashMap<>();
                defaultItem.put("time", timePoint);
                defaultItem.put("data", Collections.emptyList()); // 设备数据为空列表
                result.add(defaultItem);
                log.debug("补全缺失时间点（设备数据）: {}", timePoint);
            }
        }

        return result;
    }

    /**
     * 补全设备数据时间序列，保持设备数据结构完整
     * 对于缺失的时间点，为每个已知设备创建value=0的数据
     *
     * @param originalData 原始数据列表
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param groupOption 时间分组选项
     * @return 补全后的数据列表
     */
    public static List<Map<String, Object>> fillMissingTimePointsWithCompleteDeviceData(
            List<Map<String, Object>> originalData,
            Date startDate,
            Date endDate,
            String groupOption) {

        if (originalData == null) {
            originalData = new ArrayList<>();
        }

        // 如果原始数据为空，直接返回空数据结构的时间序列
        if (originalData.isEmpty()) {
            return fillMissingTimePointsWithDeviceData(originalData, startDate, endDate, groupOption);
        }

        // 生成完整的时间序列
        List<String> completeTimePoints = generateTimePoints(startDate, endDate, groupOption);

        // 收集所有出现过的设备信息
        Set<String> allDeviceIds = new HashSet<>();
        Map<String, String> deviceIdToNameMap = new HashMap<>();

        for (Map<String, Object> timeData : originalData) {
            List<Map<String, Object>> deviceDataList = (List<Map<String, Object>>) timeData.get("data");
            if (deviceDataList != null) {
                for (Map<String, Object> deviceData : deviceDataList) {
                    String deviceId = String.valueOf(deviceData.get("deviceId"));
                    String deviceName = (String) deviceData.get("deviceName");
                    allDeviceIds.add(deviceId);
                    if (deviceName != null) {
                        deviceIdToNameMap.put(deviceId, deviceName);
                    }
                }
            }
        }

        // 将原始数据转换为Map，便于查找
        Map<String, Map<String, Object>> dataMap = originalData.stream()
                .collect(Collectors.toMap(
                    item -> (String) item.get("time"),
                    item -> item,
                    (existing, replacement) -> existing
                ));

        // 补全缺失的时间点
        List<Map<String, Object>> result = new ArrayList<>();
        for (String timePoint : completeTimePoints) {
            Map<String, Object> dataItem = dataMap.get(timePoint);
            if (dataItem != null) {
                // 存在数据，直接使用原始数据
                result.add(new HashMap<>(dataItem));
            } else {
                // 缺失数据，为每个设备创建value=0的数据
                List<Map<String, Object>> defaultDeviceData = new ArrayList<>();
                for (String deviceId : allDeviceIds) {
                    Map<String, Object> deviceData = new HashMap<>();
                    deviceData.put("deviceId", deviceId);
                    deviceData.put("deviceName", deviceIdToNameMap.get(deviceId));
                    deviceData.put("value", 0.0);
                    defaultDeviceData.add(deviceData);
                }

                Map<String, Object> defaultItem = new HashMap<>();
                defaultItem.put("time", timePoint);
                defaultItem.put("data", defaultDeviceData);
                result.add(defaultItem);
                log.debug("补全缺失时间点（完整设备数据）: {}，设备数量: {}", timePoint, allDeviceIds.size());
            }
        }

        return result;
    }

    /**
     * 补全设备数据时间序列，使用提供的设备ID列表
     * 当原始数据为空时，使用设备ID列表创建默认的设备数据
     *
     * @param originalData 原始数据列表
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param groupOption 时间分组选项
     * @param deviceIds 设备ID列表
     * @return 补全后的数据列表
     */
    public static List<Map<String, Object>> fillMissingTimePointsWithCompleteDeviceDataAndDeviceList(
            List<Map<String, Object>> originalData,
            Date startDate,
            Date endDate,
            String groupOption,
            List<Long> deviceIds) {

        if (originalData == null) {
            originalData = new ArrayList<>();
        }

        // 生成完整的时间序列
        List<String> completeTimePoints = generateTimePoints(startDate, endDate, groupOption);

        // 收集所有出现过的设备信息
        Set<String> allDeviceIds = new HashSet<>();
        Map<String, String> deviceIdToNameMap = new HashMap<>();

        // 从原始数据中收集设备信息
        for (Map<String, Object> timeData : originalData) {
            List<Map<String, Object>> deviceDataList = (List<Map<String, Object>>) timeData.get("data");
            if (deviceDataList != null) {
                for (Map<String, Object> deviceData : deviceDataList) {
                    String deviceId = String.valueOf(deviceData.get("deviceId"));
                    String deviceName = String.valueOf(deviceData.get("deviceName"));
                    allDeviceIds.add(deviceId);
                    deviceIdToNameMap.put(deviceId, deviceName);
                }
            }
        }

        // 如果原始数据中没有设备信息，使用提供的设备ID列表
        if (allDeviceIds.isEmpty() && deviceIds != null && !deviceIds.isEmpty()) {
            for (Long deviceId : deviceIds) {
                if (deviceId != null && deviceId > 0) { // 排除-1这样的占位符
                    allDeviceIds.add(String.valueOf(deviceId));
                    deviceIdToNameMap.put(String.valueOf(deviceId), "设备" + deviceId);
                }
            }
            log.debug("使用提供的设备ID列表创建默认设备信息，设备数量: {}", allDeviceIds.size());
        }

        // 将原始数据转换为Map，便于查找
        Map<String, Map<String, Object>> dataMap = originalData.stream()
                .collect(Collectors.toMap(
                    item -> (String) item.get("time"),
                    item -> item,
                    (existing, replacement) -> existing
                ));

        // 补全缺失的时间点
        List<Map<String, Object>> result = new ArrayList<>();
        for (String timePoint : completeTimePoints) {
            Map<String, Object> dataItem = dataMap.get(timePoint);
            if (dataItem != null) {
                // 存在数据，直接使用原始数据
                result.add(new HashMap<>(dataItem));
            } else {
                // 缺失数据，为每个设备创建value=0的数据
                List<Map<String, Object>> defaultDeviceData = new ArrayList<>();
                for (String deviceId : allDeviceIds) {
                    Map<String, Object> deviceData = new HashMap<>();
                    deviceData.put("deviceId", deviceId);
                    deviceData.put("deviceName", deviceIdToNameMap.get(deviceId));
                    deviceData.put("value", 0.0);
                    defaultDeviceData.add(deviceData);
                }

                Map<String, Object> defaultItem = new HashMap<>();
                defaultItem.put("time", timePoint);
                defaultItem.put("data", defaultDeviceData);
                result.add(defaultItem);
                log.debug("补全缺失时间点（使用设备列表）: {}，设备数量: {}", timePoint, allDeviceIds.size());
            }
        }

        return result;
    }

    /**
     * 生成完整的时间点列表
     *
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param groupOption 时间分组选项：minute15、hour、day、month
     * @return 时间点列表
     */
    private static List<String> generateTimePoints(Date startDate, Date endDate, String groupOption) {
        List<String> timePoints = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(startDate);

        SimpleDateFormat formatter = getDateFormatter(groupOption);

        while (!calendar.getTime().after(endDate)) {
            String timePoint = formatter.format(calendar.getTime());
            timePoints.add(timePoint);

            // 根据分组选项增加时间
            switch (groupOption.toLowerCase()) {
                case "minute15":
                    calendar.add(Calendar.MINUTE, 15);
                    break;
                case "hour":
                    calendar.add(Calendar.HOUR_OF_DAY, 1);
                    break;
                case "day":
                    calendar.add(Calendar.DAY_OF_MONTH, 1);
                    break;
                case "month":
                    calendar.add(Calendar.MONTH, 1);
                    break;
                default:
                    log.warn("未知的分组选项: {}, 使用默认的天分组", groupOption);
                    calendar.add(Calendar.DAY_OF_MONTH, 1);
                    break;
            }
        }

        return timePoints;
    }
    
    /**
     * 根据分组选项获取日期格式化器
     *
     * @param groupOption 时间分组选项
     * @return 日期格式化器
     */
    private static SimpleDateFormat getDateFormatter(String groupOption) {
        switch (groupOption.toLowerCase()) {
            case "minute15":
                return new SimpleDateFormat("yyyy-MM-dd HH:mm");
            case "hour":
                return new SimpleDateFormat("yyyy-MM-dd HH:00");
            case "day":
                return new SimpleDateFormat("yyyy-MM-dd");
            case "month":
                return new SimpleDateFormat("yyyy-MM");
            default:
                log.warn("未知的分组选项: {}, 使用默认的天格式", groupOption);
                return new SimpleDateFormat("yyyy-MM-dd");
        }
    }
    
    /**
     * 验证时间序列数据的完整性
     * 
     * @param data 时间序列数据
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param groupOption 时间分组选项
     * @return 是否完整
     */
    public static boolean isTimeSeriesComplete(
            List<Map<String, Object>> data, 
            Date startDate, 
            Date endDate, 
            String groupOption) {
        
        if (data == null || data.isEmpty()) {
            return false;
        }
        
        List<String> expectedTimePoints = generateTimePoints(startDate, endDate, groupOption);
        Set<String> actualTimePoints = data.stream()
                .map(item -> (String) item.get("time"))
                .collect(Collectors.toSet());
        
        return actualTimePoints.containsAll(expectedTimePoints);
    }
    
    /**
     * 获取时间序列中缺失的时间点
     * 
     * @param data 时间序列数据
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param groupOption 时间分组选项
     * @return 缺失的时间点列表
     */
    public static List<String> getMissingTimePoints(
            List<Map<String, Object>> data, 
            Date startDate, 
            Date endDate, 
            String groupOption) {
        
        List<String> expectedTimePoints = generateTimePoints(startDate, endDate, groupOption);
        Set<String> actualTimePoints = data != null ? 
                data.stream().map(item -> (String) item.get("time")).collect(Collectors.toSet()) :
                Collections.emptySet();
        
        return expectedTimePoints.stream()
                .filter(timePoint -> !actualTimePoints.contains(timePoint))
                .collect(Collectors.toList());
    }
}
