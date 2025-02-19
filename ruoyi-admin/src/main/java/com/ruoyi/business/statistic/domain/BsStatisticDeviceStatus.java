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
 * 设备状态统计报表对象 bs_statistic_device_status
 * 
 * @author hongru
 * @date 2025-02-19
 */
@ApiModel(value = "设备状态统计报表")
public class BsStatisticDeviceStatus extends BaseEntity {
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

    @Excel(name = "用气量")
    @ApiModelProperty(value = "用气量")
    private BigDecimal gasUse;

    @Excel(name = "用电量")
    @ApiModelProperty(value = "用电量")
    private BigDecimal powerUse;

    @Excel(name = "运行时长")
    @ApiModelProperty(value = "运行时长")
    private BigDecimal runningTime;

    @Excel(name = "空闲时长")
    @ApiModelProperty(value = "空闲时长")
    private BigDecimal idleTime;

    @Excel(name = "故障时长")
    @ApiModelProperty(value = "故障时长")
    private BigDecimal faultTime;

    @Excel(name = "离线时长")
    @ApiModelProperty(value = "离线时长")
    private BigDecimal offlineTime;

    @Excel(name = "温度-80℃到-70℃时长")
    @ApiModelProperty(value = "温度-80℃到-70℃时长")
    private BigDecimal temp1Time;

    @Excel(name = "温度-70℃到-40℃时长")
    @ApiModelProperty(value = "温度-70℃到-40℃时长")
    private BigDecimal temp2Time;

    @Excel(name = "温度-40℃到-20℃时长")
    @ApiModelProperty(value = "温度-40℃到-20℃时长")
    private BigDecimal temp3Time;

    @Excel(name = "温度-20℃到0℃时长")
    @ApiModelProperty(value = "温度-20℃到0℃时长")
    private BigDecimal temp4Time;

    @Excel(name = "温度0℃到10℃时长")
    @ApiModelProperty(value = "温度0℃到10℃时长")
    private BigDecimal temp5Time;

    @Excel(name = "温度大于10℃时长")
    @ApiModelProperty(value = "温度大于10℃时长")
    private BigDecimal temp6Time;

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
    public void setGasUse(BigDecimal gasUse) {
        this.gasUse = gasUse;
    }

    public BigDecimal getGasUse() {
        return gasUse;
    }
    public void setPowerUse(BigDecimal powerUse) {
        this.powerUse = powerUse;
    }

    public BigDecimal getPowerUse() {
        return powerUse;
    }
    public void setRunningTime(BigDecimal runningTime) {
        this.runningTime = runningTime;
    }

    public BigDecimal getRunningTime() {
        return runningTime;
    }
    public void setIdleTime(BigDecimal idleTime) {
        this.idleTime = idleTime;
    }

    public BigDecimal getIdleTime() {
        return idleTime;
    }
    public void setFaultTime(BigDecimal faultTime) {
        this.faultTime = faultTime;
    }

    public BigDecimal getFaultTime() {
        return faultTime;
    }
    public void setOfflineTime(BigDecimal offlineTime) {
        this.offlineTime = offlineTime;
    }

    public BigDecimal getOfflineTime() {
        return offlineTime;
    }
    public void setTemp1Time(BigDecimal temp1Time) {
        this.temp1Time = temp1Time;
    }

    public BigDecimal getTemp1Time() {
        return temp1Time;
    }
    public void setTemp2Time(BigDecimal temp2Time) {
        this.temp2Time = temp2Time;
    }

    public BigDecimal getTemp2Time() {
        return temp2Time;
    }
    public void setTemp3Time(BigDecimal temp3Time) {
        this.temp3Time = temp3Time;
    }

    public BigDecimal getTemp3Time() {
        return temp3Time;
    }
    public void setTemp4Time(BigDecimal temp4Time) {
        this.temp4Time = temp4Time;
    }

    public BigDecimal getTemp4Time() {
        return temp4Time;
    }
    public void setTemp5Time(BigDecimal temp5Time) {
        this.temp5Time = temp5Time;
    }

    public BigDecimal getTemp5Time() {
        return temp5Time;
    }
    public void setTemp6Time(BigDecimal temp6Time) {
        this.temp6Time = temp6Time;
    }

    public BigDecimal getTemp6Time() {
        return temp6Time;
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
            .append("gasUse", getGasUse())
            .append("powerUse", getPowerUse())
            .append("runningTime", getRunningTime())
            .append("idleTime", getIdleTime())
            .append("faultTime", getFaultTime())
            .append("offlineTime", getOfflineTime())
            .append("temp1Time", getTemp1Time())
            .append("temp2Time", getTemp2Time())
            .append("temp3Time", getTemp3Time())
            .append("temp4Time", getTemp4Time())
            .append("temp5Time", getTemp5Time())
            .append("temp6Time", getTemp6Time())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
