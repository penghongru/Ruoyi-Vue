package com.ruoyi.utils;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.constants.TimeRange;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class TimeRangeUtil {

    public static Map<String,String> getTimeRange(String range) {
        Map<String, String> result = new HashMap<>();
        if (TimeRange.DAY.equals(range)) {
            Date nowDate = DateUtils.getNowDate();
            result.put("currentStart", DateUtils.parseDateToStr("yyyy-MM-dd", nowDate) + " 00:00:00");
            result.put("currentEnd", DateUtils.parseDateToStr("yyyy-MM-dd", nowDate) + " 23:59:59");
            Date yeaterdayDate = new Date(DateUtils.getNowDate().getTime() - 24 * 60 * 60 * 1000);
            result.put("m2mStart", DateUtils.parseDateToStr("yyyy-MM-dd", yeaterdayDate) + " 00:00:00");
            result.put("m2mEnd", DateUtils.parseDateToStr("yyyy-MM-dd", yeaterdayDate) + " 23:59:59");
            Calendar cal = Calendar.getInstance();
            cal.setTime(nowDate);
            cal.set(Calendar.YEAR,cal.get(Calendar.YEAR) - 1);
            Date y2yDate = cal.getTime();
            result.put("y2yStart", DateUtils.parseDateToStr("yyyy-MM-dd", y2yDate) + " 00:00:00");
            result.put("y2yEnd", DateUtils.parseDateToStr("yyyy-MM-dd", y2yDate) + " 23:59:59");
        } else if (TimeRange.WEEK.equals(range)) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(DateUtils.getNowDate());
            cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
            Date weekStartDate = cal.getTime();
            result.put("currentStart", DateUtils.parseDateToStr("yyyy-MM-dd", weekStartDate) + " 00:00:00");
            cal.add(Calendar.WEEK_OF_YEAR, 1);
            cal.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
            result.put("currentEnd", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 23:59:59");
            cal.setTime(DateUtils.getNowDate());
            cal.add(Calendar.WEEK_OF_YEAR, -1);
            cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
            result.put("m2mStart", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 00:00:00");
            cal.add(Calendar.WEEK_OF_YEAR, 1);
            cal.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
            result.put("m2mEnd", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 23:59:59");
            cal.setTime(DateUtils.getNowDate());
            cal.add(Calendar.YEAR, -1);
            cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
            result.put("y2yStart", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 00:00:00");
            cal.add(Calendar.WEEK_OF_YEAR, 1);
            cal.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
            result.put("y2yEnd", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 23:59:59");
        } else if (TimeRange.MONTH.equals(range)) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(DateUtils.getNowDate());
            cal.set(Calendar.DAY_OF_MONTH, 1);
            result.put("currentStart", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 00:00:00");
            cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
            result.put("currentEnd", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 23:59:59");
            cal.setTime(DateUtils.getNowDate());
            cal.add(Calendar.MONTH, -1);
            cal.set(Calendar.DAY_OF_MONTH, 1);
            result.put("m2mStart", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 00:00:00");
            cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
            result.put("m2mEnd", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 23:59:59");
            cal.setTime(DateUtils.getNowDate());
            cal.add(Calendar.YEAR, -1);
            cal.set(Calendar.DAY_OF_MONTH, 1);
            result.put("y2yStart", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 00:00:00");
            cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
            result.put("y2yEnd", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 23:59:59");
        } else if (TimeRange.SEASON.equals(range)) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(DateUtils.getNowDate());
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            int seasonStartMonth;
            int seasonEndMonth;
            if (month < 3) {
                seasonStartMonth = 0;
                seasonEndMonth = 2;
            } else if (month < 6) {
                seasonStartMonth = 3;
                seasonEndMonth = 5;
            } else if (month < 9) {
                seasonStartMonth = 6;
                seasonEndMonth = 8;
            } else {
                seasonStartMonth = 9;
                seasonEndMonth = 11;
            }
            cal.set(Calendar.YEAR, year);
            cal.set(Calendar.MONTH, seasonStartMonth);
            cal.set(Calendar.DAY_OF_MONTH, 1);
            result.put("currentStart", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 00:00:00");
            cal.set(Calendar.MONTH, seasonEndMonth);
            cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
            result.put("currentEnd", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 23:59:59");
            cal.add(Calendar.YEAR,-1);
            cal.set(Calendar.MONTH, seasonStartMonth);
            cal.set(Calendar.DAY_OF_MONTH, 1);
            result.put("m2mStart", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 00:00:00");
            result.put("y2yStart", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 00:00:00");
            cal.set(Calendar.MONTH, seasonEndMonth);
            cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
            result.put("m2mEnd", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 23:59:59");
            result.put("y2yEnd", DateUtils.parseDateToStr("yyyy-MM-dd", cal.getTime()) + " 23:59:59");
        }
        return result;
    }


}
