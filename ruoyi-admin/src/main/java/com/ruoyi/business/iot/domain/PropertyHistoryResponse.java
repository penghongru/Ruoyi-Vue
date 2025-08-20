package com.ruoyi.business.iot.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * 设备参数历史数据响应
 *
 * @author system
 * @date 2025-01-20
 */
@ApiModel("设备参数历史数据响应")
public class PropertyHistoryResponse {

    @ApiModelProperty("历史数据列表")
    private List<PropertyHistoryData> data;

    @ApiModelProperty("统计信息")
    private Statistics statistics;

    public PropertyHistoryResponse() {
    }

    public PropertyHistoryResponse(List<PropertyHistoryData> data, Statistics statistics) {
        this.data = data;
        this.statistics = statistics;
    }

    public List<PropertyHistoryData> getData() {
        return data;
    }

    public void setData(List<PropertyHistoryData> data) {
        this.data = data;
    }

    public Statistics getStatistics() {
        return statistics;
    }

    public void setStatistics(Statistics statistics) {
        this.statistics = statistics;
    }

    /**
     * 历史数据点
     */
    @ApiModel("历史数据点")
    public static class PropertyHistoryData {

        @ApiModelProperty("时间（HH:mm格式）")
        private String time;

        @ApiModelProperty("数值")
        private BigDecimal value;

        @ApiModelProperty("完整时间戳")
        private String timestamp;

        public PropertyHistoryData() {
        }

        public PropertyHistoryData(String time, BigDecimal value, String timestamp) {
            this.time = time;
            this.value = value;
            this.timestamp = timestamp;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public BigDecimal getValue() {
            return value;
        }

        public void setValue(BigDecimal value) {
            this.value = value;
        }

        public String getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(String timestamp) {
            this.timestamp = timestamp;
        }
    }

    /**
     * 统计信息
     */
    @ApiModel("统计信息")
    public static class Statistics {

        @ApiModelProperty("最大值")
        private BigDecimal max;

        @ApiModelProperty("最小值")
        private BigDecimal min;

        @ApiModelProperty("平均值")
        private BigDecimal average;

        @ApiModelProperty("数据点总数")
        private Integer count;

        public Statistics() {
        }

        public Statistics(BigDecimal max, BigDecimal min, BigDecimal average, Integer count) {
            this.max = max;
            this.min = min;
            this.average = average;
            this.count = count;
        }

        public BigDecimal getMax() {
            return max;
        }

        public void setMax(BigDecimal max) {
            this.max = max;
        }

        public BigDecimal getMin() {
            return min;
        }

        public void setMin(BigDecimal min) {
            this.min = min;
        }

        public BigDecimal getAverage() {
            return average;
        }

        public void setAverage(BigDecimal average) {
            this.average = average;
        }

        public Integer getCount() {
            return count;
        }

        public void setCount(Integer count) {
            this.count = count;
        }
    }
}
