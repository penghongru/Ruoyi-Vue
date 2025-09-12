package com.ruoyi.business.after.domain.dto;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 派工单数据传输对象
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@ApiModel(value = "派工单数据")
public class DispatchOrderDTO {

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "申请派工时间")
    private Date dispatchTime;

    @ApiModelProperty(value = "派工单号")
    private String dispatchOrderCode;

    @ApiModelProperty(value = "维修工单号")
    private String repairBillCode;

    @ApiModelProperty(value = "维修申请人")
    private String applicantName;

    @ApiModelProperty(value = "代理商")
    private String agentName;

    @ApiModelProperty(value = "代理商联系人")
    private String agentContact;

    @ApiModelProperty(value = "代理商联系电话")
    private String agentPhone;

    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @ApiModelProperty(value = "客户联系人")
    private String customerContact;

    @ApiModelProperty(value = "客户联系电话")
    private String customerPhone;

    @ApiModelProperty(value = "地址")
    private String customerAddress;

    @ApiModelProperty(value = "机型")
    private String deviceModel;

    @ApiModelProperty(value = "设备编号")
    private String deviceCode;

    @ApiModelProperty(value = "派工主题")
    private String dispatchSubject;

    @ApiModelProperty(value = "是否收费")
    private Boolean isCharged;

    @ApiModelProperty(value = "维修内容类型（1-更换模芯，2-检修及技术支持，3-其他）")
    private String repairContentType;

    @ApiModelProperty(value = "维修内容描述")
    private String repairContentDescription;

    @ApiModelProperty(value = "费用")
    private BigDecimal repairAmount;

    @ApiModelProperty(value = "费用收取途径（1-业主，2-代理商，3-贝腾）")
    private String paymentMethod;

    @ApiModelProperty(value = "派工内容描述")
    private String dispatchDescription;

    @ApiModelProperty(value = "派工单位")
    private String dispatchUnit;

    @ApiModelProperty(value = "维修人员")
    private String repairEngineerName;

    @ApiModelProperty(value = "审批人")
    private String approverName;

    @ApiModelProperty(value = "财务审核人")
    private String financeApproverName;

    @ApiModelProperty(value = "故障单号")
    private String faultBillCode;

    @ApiModelProperty(value = "项目名称")
    private String projectName;

    @ApiModelProperty(value = "设备名称")
    private String deviceName;

    @ApiModelProperty(value = "故障描述")
    private String faultDescription;

    @ApiModelProperty(value = "维修类型")
    private String repairType;

    @ApiModelProperty(value = "紧急程度")
    private String urgencyLevel;

    // Getter and Setter methods

    public Date getDispatchTime() {
        return dispatchTime;
    }

    public void setDispatchTime(Date dispatchTime) {
        this.dispatchTime = dispatchTime;
    }

    public String getDispatchOrderCode() {
        return dispatchOrderCode;
    }

    public void setDispatchOrderCode(String dispatchOrderCode) {
        this.dispatchOrderCode = dispatchOrderCode;
    }

    public String getRepairBillCode() {
        return repairBillCode;
    }

    public void setRepairBillCode(String repairBillCode) {
        this.repairBillCode = repairBillCode;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentContact() {
        return agentContact;
    }

    public void setAgentContact(String agentContact) {
        this.agentContact = agentContact;
    }

    public String getAgentPhone() {
        return agentPhone;
    }

    public void setAgentPhone(String agentPhone) {
        this.agentPhone = agentPhone;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerContact() {
        return customerContact;
    }

    public void setCustomerContact(String customerContact) {
        this.customerContact = customerContact;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    public String getDeviceCode() {
        return deviceCode;
    }

    public void setDeviceCode(String deviceCode) {
        this.deviceCode = deviceCode;
    }

    public String getDispatchSubject() {
        return dispatchSubject;
    }

    public void setDispatchSubject(String dispatchSubject) {
        this.dispatchSubject = dispatchSubject;
    }

    public Boolean getIsCharged() {
        return isCharged;
    }

    public void setIsCharged(Boolean isCharged) {
        this.isCharged = isCharged;
    }

    public String getRepairContentType() {
        return repairContentType;
    }

    public void setRepairContentType(String repairContentType) {
        this.repairContentType = repairContentType;
    }

    public String getRepairContentDescription() {
        return repairContentDescription;
    }

    public void setRepairContentDescription(String repairContentDescription) {
        this.repairContentDescription = repairContentDescription;
    }

    public BigDecimal getRepairAmount() {
        return repairAmount;
    }

    public void setRepairAmount(BigDecimal repairAmount) {
        this.repairAmount = repairAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getDispatchDescription() {
        return dispatchDescription;
    }

    public void setDispatchDescription(String dispatchDescription) {
        this.dispatchDescription = dispatchDescription;
    }

    public String getDispatchUnit() {
        return dispatchUnit;
    }

    public void setDispatchUnit(String dispatchUnit) {
        this.dispatchUnit = dispatchUnit;
    }

    public String getRepairEngineerName() {
        return repairEngineerName;
    }

    public void setRepairEngineerName(String repairEngineerName) {
        this.repairEngineerName = repairEngineerName;
    }

    public String getApproverName() {
        return approverName;
    }

    public void setApproverName(String approverName) {
        this.approverName = approverName;
    }

    public String getFinanceApproverName() {
        return financeApproverName;
    }

    public void setFinanceApproverName(String financeApproverName) {
        this.financeApproverName = financeApproverName;
    }

    public String getFaultBillCode() {
        return faultBillCode;
    }

    public void setFaultBillCode(String faultBillCode) {
        this.faultBillCode = faultBillCode;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getFaultDescription() {
        return faultDescription;
    }

    public void setFaultDescription(String faultDescription) {
        this.faultDescription = faultDescription;
    }

    public String getRepairType() {
        return repairType;
    }

    public void setRepairType(String repairType) {
        this.repairType = repairType;
    }

    public String getUrgencyLevel() {
        return urgencyLevel;
    }

    public void setUrgencyLevel(String urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }
}
