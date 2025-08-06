package com.ruoyi.common.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.time.Instant;
import java.time.ZoneId;

/**
 * 时间点工具类
 * 用于数据钻取缓存的时间点生成和解析
 * 
 * @author system
 */
public class TimePointUtils {
    
    private static final DateTimeFormatter DAY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter HOUR_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH");
    private static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM");
    
    /**
     * 根据时间范围和聚合选项生成时间点列表
     * 
     * @param startDate 开始时间
     * @param endDate 结束时间  
     * @param groupOption 聚合选项：day、hour、month
     * @return 时间点字符串列表
     */
    public static List<String> generateTimePoints(Date startDate, Date endDate, String groupOption) {
        List<String> timePoints = new ArrayList<>();
        
        LocalDate start = startDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate end = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        
        switch (groupOption.toLowerCase()) {
            case "day":
                generateDayTimePoints(start, end, timePoints);
                break;
            case "hour":
                generateHourTimePoints(start, end, timePoints);
                break;
            case "month":
                generateMonthTimePoints(start, end, timePoints);
                break;
            default:
                throw new IllegalArgumentException("不支持的聚合选项: " + groupOption);
        }
        
        return timePoints;
    }
    
    /**
     * 生成天级时间点
     */
    private static void generateDayTimePoints(LocalDate start, LocalDate end, List<String> timePoints) {
        LocalDate current = start;
        while (!current.isAfter(end)) {
            timePoints.add(current.format(DAY_FORMATTER));
            current = current.plusDays(1);
        }
    }
    
    /**
     * 生成小时级时间点
     */
    private static void generateHourTimePoints(LocalDate start, LocalDate end, List<String> timePoints) {
        LocalDateTime current = start.atStartOfDay();
        LocalDateTime endDateTime = end.atTime(23, 59, 59);
        
        while (!current.isAfter(endDateTime)) {
            timePoints.add(current.format(HOUR_FORMATTER));
            current = current.plusHours(1);
        }
    }
    
    /**
     * 生成月级时间点
     */
    private static void generateMonthTimePoints(LocalDate start, LocalDate end, List<String> timePoints) {
        LocalDate current = start.withDayOfMonth(1);
        LocalDate endOfMonth = end.withDayOfMonth(1);
        
        while (!current.isAfter(endOfMonth)) {
            timePoints.add(current.format(MONTH_FORMATTER));
            current = current.plusMonths(1);
        }
    }
    
    /**
     * 解析时间点字符串为LocalDate
     * 
     * @param timePoint 时间点字符串
     * @param groupOption 聚合选项
     * @return LocalDate对象
     */
    public static LocalDate parseTimePoint(String timePoint, String groupOption) {
        switch (groupOption.toLowerCase()) {
            case "day":
                return LocalDate.parse(timePoint, DAY_FORMATTER);
            case "hour":
                return LocalDateTime.parse(timePoint, HOUR_FORMATTER).toLocalDate();
            case "month":
                return LocalDate.parse(timePoint + "-01", DAY_FORMATTER);
            default:
                throw new IllegalArgumentException("不支持的聚合选项: " + groupOption);
        }
    }
    
    /**
     * 判断时间点是否为历史数据（今天之前）
     * 
     * @param timePoint 时间点字符串
     * @param groupOption 聚合选项
     * @return true表示是历史数据
     */
    public static boolean isHistoricalData(String timePoint, String groupOption) {
        LocalDate today = LocalDate.now();
        LocalDate dataDate = parseTimePoint(timePoint, groupOption);
        return dataDate.isBefore(today);
    }
    
    /**
     * 判断时间点是否为今天的数据
     * 
     * @param timePoint 时间点字符串
     * @param groupOption 聚合选项
     * @return true表示是今天的数据
     */
    public static boolean isTodayData(String timePoint, String groupOption) {
        LocalDate today = LocalDate.now();
        LocalDate dataDate = parseTimePoint(timePoint, groupOption);
        return dataDate.equals(today);
    }
    
    /**
     * 生成缓存键
     * 
     * @param deptId 部门ID
     * @param dataFlag 数据标识
     * @param groupOption 聚合选项
     * @param timePoint 时间点
     * @return 缓存键
     */
    public static String generateCacheKey(Long deptId, String dataFlag, String groupOption, String timePoint) {
        return String.format("data_drill:%d:%s:%s:%s", deptId, dataFlag, groupOption, timePoint);
    }
    
    /**
     * 将时间点转换为时间范围（用于数据库查询）
     * 
     * @param timePoint 时间点字符串
     * @param groupOption 聚合选项
     * @return 时间范围数组 [开始时间, 结束时间]
     */
    public static String[] timePointToRange(String timePoint, String groupOption) {
        switch (groupOption.toLowerCase()) {
            case "day":
                return new String[]{
                    timePoint + " 00:00:00",
                    timePoint + " 23:59:59"
                };
            case "hour":
                // timePoint格式：2025-08-06-14
                String hourStart = timePoint.substring(0, 10) + " " + timePoint.substring(11) + ":00:00";
                String hourEnd = timePoint.substring(0, 10) + " " + timePoint.substring(11) + ":59:59";
                return new String[]{hourStart, hourEnd};
            case "month":
                LocalDate monthStart = LocalDate.parse(timePoint + "-01", DAY_FORMATTER);
                LocalDate monthEnd = monthStart.withDayOfMonth(monthStart.lengthOfMonth());
                return new String[]{
                    monthStart.format(DAY_FORMATTER) + " 00:00:00",
                    monthEnd.format(DAY_FORMATTER) + " 23:59:59"
                };
            default:
                throw new IllegalArgumentException("不支持的聚合选项: " + groupOption);
        }
    }
}
