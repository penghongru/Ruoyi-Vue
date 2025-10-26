package com.ruoyi.business.after.domain;

import java.math.BigDecimal;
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
 * 维保耗材对象 bs_maintenance_consume
 * 
 * @author hongru
 * @date 2025-04-15
 */
@ApiModel(value = "维保耗材")
public class BsMaintenanceConsume extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "故障单编号")
    @ApiModelProperty(value = "故障单编号")
    private Long faultBillId;

    @Excel(name = "故障单号")
    @ApiModelProperty(value = "故障单号")
    private String faultBillCode;

    @Excel(name = "维修单编号")
    @ApiModelProperty(value = "维修单编号")
    private Long repairBillId;

    @Excel(name = "维修单号")
    @ApiModelProperty(value = "维修单号")
    private String repairBillCode;

    @Excel(name = "项目编号")
    @ApiModelProperty(value = "项目编号")
    private Long projectId;

    @Excel(name = "项目名称")
    @ApiModelProperty(value = "项目名称")
    private String projectName;

    @Excel(name = "设备编号")
    @ApiModelProperty(value = "设备编号")
    private Long deviceId;

    @Excel(name = "设备名称")
    @ApiModelProperty(value = "设备名称")
    private String deviceName;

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

    @Excel(name = "客户联系人")
    @ApiModelProperty(value = "客户联系人")
    private String customerContract;

    @Excel(name = "客户联系电话")
    @ApiModelProperty(value = "客户联系电话")
    private String customerPhone;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "报修时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "报修时间")
    private Date repairDate;

    @Excel(name = "配件编号")
    @ApiModelProperty(value = "配件编号")
    private String partCode;

    @Excel(name = "配件名称")
    @ApiModelProperty(value = "配件名称")
    private String partName;

    @Excel(name = "配件数量")
    @ApiModelProperty(value = "配件数量")
    private String partNum;

    @Excel(name = "配件金额")
    @ApiModelProperty(value = "配件金额")
    private BigDecimal partAmount;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setFaultBillId(Long faultBillId) {
        this.faultBillId = faultBillId;
    }

    public Long getFaultBillId() {
        return faultBillId;
    }
    public void setFaultBillCode(String faultBillCode) {
        this.faultBillCode = faultBillCode;
    }

    public String getFaultBillCode() {
        return faultBillCode;
    }
    public void setRepairBillId(Long repairBillId) {
        this.repairBillId = repairBillId;
    }

    public Long getRepairBillId() {
        return repairBillId;
    }
    public void setRepairBillCode(String repairBillCode) {
        this.repairBillCode = repairBillCode;
    }

    public String getRepairBillCode() {
        return repairBillCode;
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
    public void setCustomerContract(String customerContract) {
        this.customerContract = customerContract;
    }

    public String getCustomerContract() {
        return customerContract;
    }
    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }
    public void setRepairDate(Date repairDate) {
        this.repairDate = repairDate;
    }

    public Date getRepairDate() {
        return repairDate;
    }
    public void setPartCode(String partCode) {
        this.partCode = partCode;
    }

    public String getPartCode() {
        return partCode;
    }
    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getPartName() {
        return partName;
    }
    public void setPartNum(String partNum) {
        this.partNum = partNum;
    }

    public String getPartNum() {
        return partNum;
    }
    public void setPartAmount(BigDecimal partAmount) {
        this.partAmount = partAmount;
    }

    public BigDecimal getPartAmount() {
        return partAmount;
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
            .append("faultBillId", getFaultBillId())
            .append("faultBillCode", getFaultBillCode())
            .append("repairBillId", getRepairBillId())
            .append("repairBillCode", getRepairBillCode())
            .append("projectId", getProjectId())
            .append("projectName", getProjectName())
            .append("deviceId", getDeviceId())
            .append("deviceName", getDeviceName())
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("customerContract", getCustomerContract())
            .append("customerPhone", getCustomerPhone())
            .append("repairDate", getRepairDate())
            .append("partCode", getPartCode())
            .append("partName", getPartName())
            .append("partNum", getPartNum())
            .append("partAmount", getPartAmount())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
