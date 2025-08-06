package com.ruoyi.common.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.sql.Date;

/**
 * 时间范围优化工具类
 * 用于将离散的时间点合并为连续的时间范围，减少数据库查询次数
 * 
 * @author system
 */
public class TimeRangeOptimizer {
    
    private static final DateTimeFormatter DAY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter HOUR_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH");
    
    /**
     * 时间范围类
     */
    public static class TimeRange {
        private final Date startDate;
        private final Date endDate;
        private final String startTime;
        private final String endTime;
        
        public TimeRange(Date startDate, Date endDate, String startTime, String endTime) {
            this.startDate = startDate;
            this.endDate = endDate;
            this.startTime = startTime;
            this.endTime = endTime;
        }
        
        public Date getStartDate() { return startDate; }
        public Date getEndDate() { return endDate; }
        public String getStartTime() { return startTime; }
        public String getEndTime() { return endTime; }
        
        @Override
        public String toString() {
            return String.format("TimeRange{%s to %s}", startTime, endTime);
        }
    }
    
    /**
     * 将缺失的时间点合并为最小的连续时间范围
     * 
     * @param missingTimePoints 缺失的时间点列表
     * @param groupOption 聚合选项
     * @return 合并后的时间范围列表
     */
    public static List<TimeRange> mergeToTimeRanges(List<String> missingTimePoints, String groupOption) {
        if (missingTimePoints == null || missingTimePoints.isEmpty()) {
            return Collections.emptyList();
        }
        
        // 按聚合选项处理
        switch (groupOption.toLowerCase()) {
            case "day":
                return mergeDayTimePoints(missingTimePoints);
            case "hour":
                return mergeHourTimePoints(missingTimePoints);
            case "month":
                return mergeMonthTimePoints(missingTimePoints);
            default:
                throw new IllegalArgumentException("不支持的聚合选项: " + groupOption);
        }
    }
    
    /**
     * 合并天级时间点
     */
    private static List<TimeRange> mergeDayTimePoints(List<String> timePoints) {
        List<LocalDate> dates = timePoints.stream()
                .map(tp -> LocalDate.parse(tp, DAY_FORMATTER))
                .sorted()
                .collect(Collectors.toList());
        
        List<TimeRange> ranges = new ArrayList<>();
        if (dates.isEmpty()) {
            return ranges;
        }
        
        LocalDate rangeStart = dates.get(0);
        LocalDate rangeEnd = dates.get(0);
        
        for (int i = 1; i < dates.size(); i++) {
            LocalDate current = dates.get(i);
            
            // 如果当前日期与范围结束日期连续，扩展范围
            if (current.equals(rangeEnd.plusDays(1))) {
                rangeEnd = current;
            } else {
                // 否则，结束当前范围，开始新范围
                ranges.add(createDayTimeRange(rangeStart, rangeEnd));
                rangeStart = current;
                rangeEnd = current;
            }
        }
        
        // 添加最后一个范围
        ranges.add(createDayTimeRange(rangeStart, rangeEnd));
        
        return ranges;
    }
    
    /**
     * 合并小时级时间点
     */
    private static List<TimeRange> mergeHourTimePoints(List<String> timePoints) {
        List<LocalDateTime> dateTimes = timePoints.stream()
                .map(tp -> LocalDateTime.parse(tp, HOUR_FORMATTER))
                .sorted()
                .collect(Collectors.toList());
        
        List<TimeRange> ranges = new ArrayList<>();
        if (dateTimes.isEmpty()) {
            return ranges;
        }
        
        LocalDateTime rangeStart = dateTimes.get(0);
        LocalDateTime rangeEnd = dateTimes.get(0);
        
        for (int i = 1; i < dateTimes.size(); i++) {
            LocalDateTime current = dateTimes.get(i);
            
            // 如果当前时间与范围结束时间连续，扩展范围
            if (current.equals(rangeEnd.plusHours(1))) {
                rangeEnd = current;
            } else {
                // 否则，结束当前范围，开始新范围
                ranges.add(createHourTimeRange(rangeStart, rangeEnd));
                rangeStart = current;
                rangeEnd = current;
            }
        }
        
        // 添加最后一个范围
        ranges.add(createHourTimeRange(rangeStart, rangeEnd));
        
        return ranges;
    }
    
    /**
     * 合并月级时间点
     */
    private static List<TimeRange> mergeMonthTimePoints(List<String> timePoints) {
        List<LocalDate> months = timePoints.stream()
                .map(tp -> LocalDate.parse(tp + "-01", DAY_FORMATTER))
                .sorted()
                .collect(Collectors.toList());
        
        List<TimeRange> ranges = new ArrayList<>();
        if (months.isEmpty()) {
            return ranges;
        }
        
        LocalDate rangeStart = months.get(0);
        LocalDate rangeEnd = months.get(0);
        
        for (int i = 1; i < months.size(); i++) {
            LocalDate current = months.get(i);
            
            // 如果当前月份与范围结束月份连续，扩展范围
            if (current.equals(rangeEnd.plusMonths(1))) {
                rangeEnd = current;
            } else {
                // 否则，结束当前范围，开始新范围
                ranges.add(createMonthTimeRange(rangeStart, rangeEnd));
                rangeStart = current;
                rangeEnd = current;
            }
        }
        
        // 添加最后一个范围
        ranges.add(createMonthTimeRange(rangeStart, rangeEnd));
        
        return ranges;
    }
    
    /**
     * 创建天级时间范围
     */
    private static TimeRange createDayTimeRange(LocalDate start, LocalDate end) {
        Date startDate = Date.valueOf(start);
        Date endDate = Date.valueOf(end);
        String startTime = start.toString() + " 00:00:00";
        String endTime = end.toString() + " 23:59:59";

        return new TimeRange(startDate, endDate, startTime, endTime);
    }
    
    /**
     * 创建小时级时间范围
     */
    private static TimeRange createHourTimeRange(LocalDateTime start, LocalDateTime end) {
        Date startDate = Date.valueOf(start.toLocalDate());
        Date endDate = Date.valueOf(end.toLocalDate());
        String startTime = start.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String endTime = end.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:59:59"));

        return new TimeRange(startDate, endDate, startTime, endTime);
    }
    
    /**
     * 创建月级时间范围
     */
    private static TimeRange createMonthTimeRange(LocalDate start, LocalDate end) {
        LocalDate monthStart = start.withDayOfMonth(1);
        LocalDate monthEnd = end.withDayOfMonth(end.lengthOfMonth());

        Date startDate = Date.valueOf(monthStart);
        Date endDate = Date.valueOf(monthEnd);
        String startTime = monthStart.toString() + " 00:00:00";
        String endTime = monthEnd.toString() + " 23:59:59";

        return new TimeRange(startDate, endDate, startTime, endTime);
    }
    
    /**
     * 计算时间范围的优化效果
     * 
     * @param originalCount 原始时间点数量
     * @param optimizedCount 优化后时间范围数量
     * @return 优化比例（百分比）
     */
    public static double calculateOptimizationRatio(int originalCount, int optimizedCount) {
        if (originalCount == 0) {
            return 0.0;
        }
        return (1.0 - (double) optimizedCount / originalCount) * 100;
    }
    
    /**
     * 判断是否值得进行范围合并优化
     * 
     * @param missingTimePoints 缺失的时间点
     * @param groupOption 聚合选项
     * @return true表示值得优化
     */
    public static boolean isWorthOptimizing(List<String> missingTimePoints, String groupOption) {
        if (missingTimePoints == null || missingTimePoints.size() <= 2) {
            return false;
        }
        
        List<TimeRange> ranges = mergeToTimeRanges(missingTimePoints, groupOption);
        double optimizationRatio = calculateOptimizationRatio(missingTimePoints.size(), ranges.size());
        
        // 如果能减少30%以上的查询次数，则认为值得优化
        return optimizationRatio >= 30.0;
    }
    
    /**
     * 获取时间范围的统计信息
     */
    public static Map<String, Object> getRangeStats(List<String> timePoints, String groupOption) {
        Map<String, Object> stats = new HashMap<>();
        
        if (timePoints == null || timePoints.isEmpty()) {
            stats.put("originalCount", 0);
            stats.put("optimizedCount", 0);
            stats.put("optimizationRatio", 0.0);
            stats.put("worthOptimizing", false);
            return stats;
        }
        
        List<TimeRange> ranges = mergeToTimeRanges(timePoints, groupOption);
        double optimizationRatio = calculateOptimizationRatio(timePoints.size(), ranges.size());
        boolean worthOptimizing = isWorthOptimizing(timePoints, groupOption);
        
        stats.put("originalCount", timePoints.size());
        stats.put("optimizedCount", ranges.size());
        stats.put("optimizationRatio", optimizationRatio);
        stats.put("worthOptimizing", worthOptimizing);
        stats.put("ranges", ranges);
        
        return stats;
    }
}
