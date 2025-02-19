package com.ruoyi.business.statistic.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 压缩空气能耗及质量统计报表对象 bs_statistic_air_compress
 * 
 * @author hongru
 * @date 2025-02-19
 */
@ApiModel(value = "压缩空气能耗及质量统计报表")
public class BsStatisticAirCompress extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "统计日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "统计日期")
    private Date statisticDate;

    @Excel(name = "代理商编号")
    @ApiModelProperty(value = "代理商编号")
    private Long agentId;

    @Excel(name = "代理商名称")
    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @Excel(name = "设备编号")
    @ApiModelProperty(value = "设备编号")
    private Long deviceId;

    @Excel(name = "设备名称")
    @ApiModelProperty(value = "设备名称")
    private String deviceName;

    @Excel(name = "PDP露点峰值")
    @ApiModelProperty(value = "PDP露点峰值")
    private BigDecimal pdpMax;

    @Excel(name = "PDP露点低值")
    @ApiModelProperty(value = "PDP露点低值")
    private BigDecimal pdpMin;

    @Excel(name = "PDP露点平均值")
    @ApiModelProperty(value = "PDP露点平均值")
    private BigDecimal pdpAvg;

    @Excel(name = "流量峰值")
    @ApiModelProperty(value = "流量峰值")
    private BigDecimal flowMax;

    @Excel(name = "最小流量低值")
    @ApiModelProperty(value = "最小流量低值")
    private BigDecimal flowMin;

    @Excel(name = "流量平均值")
    @ApiModelProperty(value = "流量平均值")
    private BigDecimal flowAvg;

    @Excel(name = "流量总量")
    @ApiModelProperty(value = "流量总量")
    private BigDecimal flowTotal;

    @Excel(name = "用电量峰值")
    @ApiModelProperty(value = "用电量峰值")
    private BigDecimal powerMax;

    @Excel(name = "用电量低值")
    @ApiModelProperty(value = "用电量低值")
    private BigDecimal powerMin;

    @Excel(name = "用电量平均值")
    @ApiModelProperty(value = "用电量平均值")
    private BigDecimal powerAvg;

    @Excel(name = "用电总量")
    @ApiModelProperty(value = "用电总量")
    private BigDecimal powerTotal;

    @Excel(name = "进气温度峰值")
    @ApiModelProperty(value = "进气温度峰值")
    private BigDecimal inAirTempMax;

    @Excel(name = "进气温度低值")
    @ApiModelProperty(value = "进气温度低值")
    private BigDecimal inAirTempMin;

    @Excel(name = "进气温度平均值")
    @ApiModelProperty(value = "进气温度平均值")
    private BigDecimal inAirTempAvg;

    @Excel(name = "工作压力")
    @ApiModelProperty(value = "工作压力")
    private BigDecimal workPressure;

    @Excel(name = "工作压力峰值")
    @ApiModelProperty(value = "工作压力峰值")
    private BigDecimal workPressureMax;

    @Excel(name = "工作压力低值")
    @ApiModelProperty(value = "工作压力低值")
    private BigDecimal workPressureMin;

    @Excel(name = "工作压力平均值")
    @ApiModelProperty(value = "工作压力平均值")
    private BigDecimal workPressureAvg;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setStatisticDate(Date statisticDate) {
        this.statisticDate = statisticDate;
    }

    public Date getStatisticDate() {
        return statisticDate;
    }
    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    public Long getAgentId() {
        return agentId;
    }
    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentName() {
        return agentName;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() {
        return deviceId;
    }
    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceName() {
        return deviceName;
    }
    public void setPdpMax(BigDecimal pdpMax) {
        this.pdpMax = pdpMax;
    }

    public BigDecimal getPdpMax() {
        return pdpMax;
    }
    public void setPdpMin(BigDecimal pdpMin) {
        this.pdpMin = pdpMin;
    }

    public BigDecimal getPdpMin() {
        return pdpMin;
    }
    public void setPdpAvg(BigDecimal pdpAvg) {
        this.pdpAvg = pdpAvg;
    }

    public BigDecimal getPdpAvg() {
        return pdpAvg;
    }
    public void setFlowMax(BigDecimal flowMax) {
        this.flowMax = flowMax;
    }

    public BigDecimal getFlowMax() {
        return flowMax;
    }
    public void setFlowMin(BigDecimal flowMin) {
        this.flowMin = flowMin;
    }

    public BigDecimal getFlowMin() {
        return flowMin;
    }
    public void setFlowAvg(BigDecimal flowAvg) {
        this.flowAvg = flowAvg;
    }

    public BigDecimal getFlowAvg() {
        return flowAvg;
    }
    public void setFlowTotal(BigDecimal flowTotal) {
        this.flowTotal = flowTotal;
    }

    public BigDecimal getFlowTotal() {
        return flowTotal;
    }
    public void setPowerMax(BigDecimal powerMax) {
        this.powerMax = powerMax;
    }

    public BigDecimal getPowerMax() {
        return powerMax;
    }
    public void setPowerMin(BigDecimal powerMin) {
        this.powerMin = powerMin;
    }

    public BigDecimal getPowerMin() {
        return powerMin;
    }
    public void setPowerAvg(BigDecimal powerAvg) {
        this.powerAvg = powerAvg;
    }

    public BigDecimal getPowerAvg() {
        return powerAvg;
    }
    public void setPowerTotal(BigDecimal powerTotal) {
        this.powerTotal = powerTotal;
    }

    public BigDecimal getPowerTotal() {
        return powerTotal;
    }
    public void setInAirTempMax(BigDecimal inAirTempMax) {
        this.inAirTempMax = inAirTempMax;
    }

    public BigDecimal getInAirTempMax() {
        return inAirTempMax;
    }
    public void setInAirTempMin(BigDecimal inAirTempMin) {
        this.inAirTempMin = inAirTempMin;
    }

    public BigDecimal getInAirTempMin() {
        return inAirTempMin;
    }
    public void setInAirTempAvg(BigDecimal inAirTempAvg) {
        this.inAirTempAvg = inAirTempAvg;
    }

    public BigDecimal getInAirTempAvg() {
        return inAirTempAvg;
    }
    public void setWorkPressure(BigDecimal workPressure) {
        this.workPressure = workPressure;
    }

    public BigDecimal getWorkPressure() {
        return workPressure;
    }
    public void setWorkPressureMax(BigDecimal workPressureMax) {
        this.workPressureMax = workPressureMax;
    }

    public BigDecimal getWorkPressureMax() {
        return workPressureMax;
    }
    public void setWorkPressureMin(BigDecimal workPressureMin) {
        this.workPressureMin = workPressureMin;
    }

    public BigDecimal getWorkPressureMin() {
        return workPressureMin;
    }
    public void setWorkPressureAvg(BigDecimal workPressureAvg) {
        this.workPressureAvg = workPressureAvg;
    }

    public BigDecimal getWorkPressureAvg() {
        return workPressureAvg;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("statisticDate", getStatisticDate())
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("deviceId", getDeviceId())
            .append("deviceName", getDeviceName())
            .append("pdpMax", getPdpMax())
            .append("pdpMin", getPdpMin())
            .append("pdpAvg", getPdpAvg())
            .append("flowMax", getFlowMax())
            .append("flowMin", getFlowMin())
            .append("flowAvg", getFlowAvg())
            .append("flowTotal", getFlowTotal())
            .append("powerMax", getPowerMax())
            .append("powerMin", getPowerMin())
            .append("powerAvg", getPowerAvg())
            .append("powerTotal", getPowerTotal())
            .append("inAirTempMax", getInAirTempMax())
            .append("inAirTempMin", getInAirTempMin())
            .append("inAirTempAvg", getInAirTempAvg())
            .append("workPressure", getWorkPressure())
            .append("workPressureMax", getWorkPressureMax())
            .append("workPressureMin", getWorkPressureMin())
            .append("workPressureAvg", getWorkPressureAvg())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
