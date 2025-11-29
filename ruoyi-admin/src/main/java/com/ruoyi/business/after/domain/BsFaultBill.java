package com.ruoyi.business.after.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.IDataBelong;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 故障管理对象 bs_fault_bill
 * 
 * @author hongru
 * @date 2025-02-19
 */
@ApiModel(value = "故障管理")
public class BsFaultBill extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "设备ID")
    @ApiModelProperty(value = "设备ID")
    private Long deviceId;

    @Excel(name = "设备编号")
    @ApiModelProperty(value = "设备编号")
    private String deviceCode;

    @Excel(name = "设备名称")
    @ApiModelProperty(value = "设备名称")
    private String deviceName;

    @Excel(name = "产品属性ID")
    @ApiModelProperty(value = "产品属性ID")
    private Long propertyId;

    @Excel(name = "产品属性名称")
    @ApiModelProperty(value = "产品属性名称")
    private String propertyName;

    @Excel(name = "告警级别")
    @ApiModelProperty(value = "告警级别(1/2/3)")
    private String alertLevel;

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

    @Excel(name = "项目编号")
    @ApiModelProperty(value = "项目编号")
    private Long projectId;

    @Excel(name = "项目名称")
    @ApiModelProperty(value = "项目名称")
    private String projectName;

    @Excel(name = "故障描述")
    @ApiModelProperty(value = "故障描述")
    private String description;

    @Excel(name = "故障状态")
    @ApiModelProperty(value = "故障状态")
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "故障开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "故障开始时间")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "故障结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "故障结束时间")
    private Date endTime;

    @Excel(name = "故障持续时间")
    @ApiModelProperty(value = "故障持续时间")
    private Long duration;

    @Excel(name = "故障类型")
    @ApiModelProperty(value = "故障类型")
    private String type;

    @Excel(name = "故障图片")
    @ApiModelProperty(value = "故障图片")
    private String faultImg;

    @Excel(name = "维修单编号")
    @ApiModelProperty(value = "维修单编号")
    private Long fixId;

    @Excel(name = "维修单号")
    @ApiModelProperty(value = "维修单号")
    private String fixCode;

    @Excel(name = "维修类型")
    @ApiModelProperty(value = "维修类型")
    private String fixType;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public Long getDeviceId() {
        return deviceId;
    }
    public void setDeviceCode(String deviceCode) {
        this.deviceCode = deviceCode;
    }

    public String getDeviceCode() {
        return deviceCode;
    }
    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceName() {
        return deviceName;
    }
    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }

    public Long getPropertyId() {
        return propertyId;
    }
    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public String getPropertyName() {
        return propertyName;
    }
    public void setAlertLevel(String alertLevel) {
        this.alertLevel = alertLevel;
    }

    public String getAlertLevel() {
        return alertLevel;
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
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getProjectId() {
        return projectId;
    }
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectName() {
        return projectName;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getStartTime() {
        return startTime;
    }
    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public Date getEndTime() {
        return endTime;
    }
    public void setDuration(Long duration) {
        this.duration = duration;
    }

    public Long getDuration() {
        return duration;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setFaultImg(String faultImg) {
        this.faultImg = faultImg;
    }

    public String getFaultImg() {
        return faultImg;
    }
    public void setFixId(Long fixId) {
        this.fixId = fixId;
    }

    public Long getFixId() {
        return fixId;
    }
    public void setFixCode(String fixCode) {
        this.fixCode = fixCode;
    }

    public String getFixCode() {
        return fixCode;
    }
    public void setFixType(String fixType) {
        this.fixType = fixType;
    }

    public String getFixType() {
        return fixType;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    /** 销售人员用户ID（查询参数，不持久化到数据库） */
    private Long salesUserId;

    @Override
    public void setSalesUserId(Long salesUserId) {
        this.salesUserId = salesUserId;
    }

    @Override
    public Long getSalesUserId() {
        return salesUserId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("deviceId", getDeviceId())
            .append("deviceCode", getDeviceCode())
            .append("deviceName", getDeviceName())
            .append("propertyId", getPropertyId())
            .append("propertyName", getPropertyName())
            .append("alertLevel", getAlertLevel())
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("projectId", getProjectId())
            .append("projectName", getProjectName())
            .append("description", getDescription())
            .append("status", getStatus())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("duration", getDuration())
            .append("type", getType())
            .append("faultImg", getFaultImg())
            .append("fixId", getFixId())
            .append("fixCode", getFixCode())
            .append("fixType", getFixType())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
