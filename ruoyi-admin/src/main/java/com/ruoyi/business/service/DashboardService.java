package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

@Service
public class DashboardService {
    @Resource
    private IWarehouseRecordService warehouseRecordService;
    @Resource
    private IOutboundRecordService outboundRecordService;


    public Map<String, Object> realtimeStorage() {
        return warehouseRecordService.realTimeStorage();
    }

    public Map<String, Object> chartData(String timeType) throws ParseException {
        Date start;
        Date end;
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        if ("0".equals(timeType)) {
            calendar.add(Calendar.DATE, 0);
            String today = dateFormat.format(calendar.getTime());
            start = DateUtils.parseDate(today + " 00:00:00", "yyyy-MM-dd hh:mm:ss");
            end = DateUtils.parseDate(today + " 24:00:00", "yyyy-MM-dd hh:mm:ss");
        } else if ("1".equals(timeType)) {
            calendar.setFirstDayOfWeek(Calendar.MONDAY);//设置周一为一周之内的第一天
            calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
            String monday = dateFormat.format(calendar.getTime()) + " 00:00:00";
            calendar.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
            String sunday = dateFormat.format(calendar.getTime()) + " 24:00:00";
            start = DateUtils.parseDate(monday, "yyyy-MM-dd hh:mm:ss");
            end = DateUtils.parseDate(sunday, "yyyy-MM-dd hh:mm:ss");
        } else if ("2".equals(timeType)) {
            calendar.add(Calendar.MONTH, 0);
            calendar.set(Calendar.DAY_OF_MONTH, 1);
            String firstDayOfMonth = dateFormat.format(calendar.getTime()) + " 00:00:00";
            calendar.add(Calendar.MONTH, 1);
            calendar.set(Calendar.DAY_OF_MONTH, 0);
            String lastDayOfMonth = dateFormat.format(calendar.getTime()) + " 24:00:00";
            start = DateUtils.parseDate(firstDayOfMonth, "yyyy-MM-dd hh:mm:ss");
            end = DateUtils.parseDate(lastDayOfMonth, "yyyy-MM-dd hh:mm:ss");
        } else {
            calendar.add(Calendar.YEAR, 0);
            calendar.set(Calendar.DAY_OF_YEAR, 1);
            String firstDayOfYear = dateFormat.format(calendar.getTime()) + " 00:00:00";
            calendar.add(Calendar.YEAR, 1);
            calendar.set(Calendar.DAY_OF_YEAR, 0);
            String lastDayOfYear = dateFormat.format(calendar.getTime()) + " 24:00:00";
            start = DateUtils.parseDate(firstDayOfYear, "yyyy-MM-dd hh:mm:ss");
            end = DateUtils.parseDate(lastDayOfYear, "yyyy-MM-dd hh:mm:ss");
        }
        return ImmutableMap.of(
                "generate", warehouseRecordService.sumGenerate(start, end),
                "warehouse", warehouseRecordService.sumWarehouse(start, end),
                "storage", warehouseRecordService.sumStorage(start, end),
                "outbound", outboundRecordService.sumOutBound(start, end)
        );
    }
}
