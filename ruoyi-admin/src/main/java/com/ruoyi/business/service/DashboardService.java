package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.basic.service.IHwPlatformConfigService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {
    @Resource
    private IWarehouseRecordService warehouseRecordService;
    @Resource
    private IOutboundRecordService outboundRecordService;
    @Resource
    private IHwPlatformConfigService platformConfigService;


    public List<Map<String, Object>> realtimeStorage() {
        return warehouseRecordService.realTimeStorage(platformConfigService.getCurrentPlatformId());
    }

    public Map<String, Object> chartData(String timeType) throws ParseException {
        long platformConfigId = platformConfigService.getCurrentPlatformId();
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
        double totalGenerate = 0.0;
        List<Map<String, Object>> generates = warehouseRecordService.sumGenerate(start, end,platformConfigId);
        for (Map<String, Object> generate : generates) {
            totalGenerate += Double.parseDouble(String.valueOf(generate.get("weight")));
        }
        totalGenerate = Math.round(totalGenerate * 100.0) / 100.0;

        double totalWarehouse = 0.0;
        List<Map<String, Object>> warehouses = warehouseRecordService.sumWarehouse(start, end,platformConfigId);
        for (Map<String, Object> warehouse : warehouses) {
            totalWarehouse += Double.parseDouble(String.valueOf(warehouse.get("weight")));
        }
        totalWarehouse = Math.round(totalWarehouse * 100.0) / 100.0;

        double totalStorage = 0.0;
        List<Map<String, Object>> storages = warehouseRecordService.sumStorage(start, end,platformConfigId);
        for (Map<String, Object> storage : storages) {
            totalStorage += Double.parseDouble(String.valueOf(storage.get("weight")));
        }
        totalStorage = Math.round(totalStorage * 100.0) / 100.0;

        double totalOutbound = 0.0;
        List<Map<String, Object>> outbounds = outboundRecordService.sumOutBound(start, end,platformConfigId);
        for (Map<String, Object> outbound : outbounds) {
            totalOutbound += Double.parseDouble(String.valueOf(outbound.get("weight")));
        }
        totalOutbound = Math.round(totalOutbound * 100.0) / 100.0;

        return ImmutableMap.of(
                "generate", ImmutableMap.of(
                        "list",generates,
                        "total",totalGenerate
                ),
                "warehouse", ImmutableMap.of(
                        "list",warehouses,
                        "total",totalWarehouse
                ),
                "storage", ImmutableMap.of(
                        "list",storages,
                        "total",totalStorage
                ),
                "outbound", ImmutableMap.of(
                        "list",outbounds,
                        "total",totalOutbound
                )
        );
    }
}
