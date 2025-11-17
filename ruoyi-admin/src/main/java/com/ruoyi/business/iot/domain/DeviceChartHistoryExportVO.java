package com.ruoyi.business.iot.domain;

import com.ruoyi.common.annotation.Excel;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 设备图表历史数据导出VO(横向格式)
 * 
 * @author system
 * @date 2025-11-17
 */
public class DeviceChartHistoryExportVO {

    @Excel(name = "时间")
    private String time;

    /**
     * 动态参数值映射
     * key: 参数名称
     * value: 参数值
     */
    private Map<String, String> propertyValues = new LinkedHashMap<>();

    public DeviceChartHistoryExportVO() {
    }

    public DeviceChartHistoryExportVO(String time) {
        this.time = time;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Map<String, String> getPropertyValues() {
        return propertyValues;
    }

    public void setPropertyValues(Map<String, String> propertyValues) {
        this.propertyValues = propertyValues;
    }

    /**
     * 添加参数值
     */
    public void addPropertyValue(String propertyName, String value) {
        this.propertyValues.put(propertyName, value);
    }

    /**
     * 获取参数值
     */
    public String getPropertyValue(String propertyName) {
        return this.propertyValues.get(propertyName);
    }
}

