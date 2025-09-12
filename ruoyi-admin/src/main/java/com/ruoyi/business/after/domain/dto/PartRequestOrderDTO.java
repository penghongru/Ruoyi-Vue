package com.ruoyi.business.after.domain.dto;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 配件申请单数据传输对象
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@ApiModel(value = "配件申请单数据")
public class PartRequestOrderDTO {

    // 基本信息
    @ApiModelProperty(value = "配件申请单号")
    private String partRequestOrderCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "录入日期")
    private Date entryDate;

    @ApiModelProperty(value = "维修工单号")
    private String repairBillCode;

    @ApiModelProperty(value = "销售类型（调试/维修/保养）")
    private String salesType;

    // 代理商信息
    @ApiModelProperty(value = "代理商(公司)名称")
    private String agentName;

    @ApiModelProperty(value = "代理商单位电话")
    private String agentPhone;

    @ApiModelProperty(value = "代理商单位地址")
    private String agentAddress;

    @ApiModelProperty(value = "代理商服务")
    private String agentService;

    @ApiModelProperty(value = "申请人")
    private String applicantName;

    @ApiModelProperty(value = "申请人手机号码")
    private String applicantMobile;

    // 客户信息
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @ApiModelProperty(value = "客户单位电话")
    private String customerPhone;

    @ApiModelProperty(value = "客户联系人")
    private String customerContact;

    @ApiModelProperty(value = "使用地点")
    private String customerAddress;

    @ApiModelProperty(value = "客户服务")
    private String customerService;

    @ApiModelProperty(value = "客户手机号码")
    private String customerMobile;

    // 收货信息
    @ApiModelProperty(value = "指定收货地址")
    private String deliveryAddress;

    @ApiModelProperty(value = "收货人")
    private String deliveryContact;

    @ApiModelProperty(value = "收货单位电话")
    private String deliveryPhone;

    // 设备信息
    @ApiModelProperty(value = "机型")
    private String deviceModel;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "出厂日期")
    private Date manufactureDate;

    @ApiModelProperty(value = "开机时间")
    private String startupTime;

    @ApiModelProperty(value = "运行压力")
    private String operatingPressure;

    @ApiModelProperty(value = "设备编号")
    private String deviceCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "失效日期")
    private Date expiryDate;

    // 故障描述
    @ApiModelProperty(value = "故障描述")
    private String faultDescription;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @ApiModelProperty(value = "最近一次更换日期")
    private Date lastReplaceDate;

    @ApiModelProperty(value = "损坏更换单位")
    private String damageReplaceUnit;

    @ApiModelProperty(value = "故障件类别")
    private String faultPartType;

    @ApiModelProperty(value = "包装整洁情况描述")
    private String packageCondition;

    @ApiModelProperty(value = "故障原因")
    private String faultReason;

    @ApiModelProperty(value = "采取措施")
    private String measures;

    // 配件明细
    @ApiModelProperty(value = "配件明细列表")
    private List<PartRequestItemDTO> partItems;

    // 其他信息
    @ApiModelProperty(value = "故障件返厂")
    private Boolean returnToFactory;

    @ApiModelProperty(value = "运输单号")
    private String transportNumber;

    @ApiModelProperty(value = "审核人")
    private String auditorName;

    @ApiModelProperty(value = "批准人")
    private String approverName;

    @ApiModelProperty(value = "配件总费用")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "审批状态")
    private String approvalStatus;

    @ApiModelProperty(value = "审批阶段")
    private String approvalStage;

    @ApiModelProperty(value = "故障单号")
    private String faultBillCode;

    @ApiModelProperty(value = "项目名称")
    private String projectName;

    @ApiModelProperty(value = "设备名称")
    private String deviceName;

    // Getter and Setter methods

    public String getPartRequestOrderCode() {
        return partRequestOrderCode;
    }

    public void setPartRequestOrderCode(String partRequestOrderCode) {
        this.partRequestOrderCode = partRequestOrderCode;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public String getRepairBillCode() {
        return repairBillCode;
    }

    public void setRepairBillCode(String repairBillCode) {
        this.repairBillCode = repairBillCode;
    }

    public String getSalesType() {
        return salesType;
    }

    public void setSalesType(String salesType) {
        this.salesType = salesType;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentPhone() {
        return agentPhone;
    }

    public void setAgentPhone(String agentPhone) {
        this.agentPhone = agentPhone;
    }

    public String getAgentAddress() {
        return agentAddress;
    }

    public void setAgentAddress(String agentAddress) {
        this.agentAddress = agentAddress;
    }

    public String getAgentService() {
        return agentService;
    }

    public void setAgentService(String agentService) {
        this.agentService = agentService;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getApplicantMobile() {
        return applicantMobile;
    }

    public void setApplicantMobile(String applicantMobile) {
        this.applicantMobile = applicantMobile;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerContact() {
        return customerContact;
    }

    public void setCustomerContact(String customerContact) {
        this.customerContact = customerContact;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public String getCustomerService() {
        return customerService;
    }

    public void setCustomerService(String customerService) {
        this.customerService = customerService;
    }

    public String getCustomerMobile() {
        return customerMobile;
    }

    public void setCustomerMobile(String customerMobile) {
        this.customerMobile = customerMobile;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryContact() {
        return deliveryContact;
    }

    public void setDeliveryContact(String deliveryContact) {
        this.deliveryContact = deliveryContact;
    }

    public String getDeliveryPhone() {
        return deliveryPhone;
    }

    public void setDeliveryPhone(String deliveryPhone) {
        this.deliveryPhone = deliveryPhone;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    public Date getManufactureDate() {
        return manufactureDate;
    }

    public void setManufactureDate(Date manufactureDate) {
        this.manufactureDate = manufactureDate;
    }

    public String getStartupTime() {
        return startupTime;
    }

    public void setStartupTime(String startupTime) {
        this.startupTime = startupTime;
    }

    public String getOperatingPressure() {
        return operatingPressure;
    }

    public void setOperatingPressure(String operatingPressure) {
        this.operatingPressure = operatingPressure;
    }

    public String getDeviceCode() {
        return deviceCode;
    }

    public void setDeviceCode(String deviceCode) {
        this.deviceCode = deviceCode;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getFaultDescription() {
        return faultDescription;
    }

    public void setFaultDescription(String faultDescription) {
        this.faultDescription = faultDescription;
    }

    public Date getLastReplaceDate() {
        return lastReplaceDate;
    }

    public void setLastReplaceDate(Date lastReplaceDate) {
        this.lastReplaceDate = lastReplaceDate;
    }

    public String getDamageReplaceUnit() {
        return damageReplaceUnit;
    }

    public void setDamageReplaceUnit(String damageReplaceUnit) {
        this.damageReplaceUnit = damageReplaceUnit;
    }

    public String getFaultPartType() {
        return faultPartType;
    }

    public void setFaultPartType(String faultPartType) {
        this.faultPartType = faultPartType;
    }

    public String getPackageCondition() {
        return packageCondition;
    }

    public void setPackageCondition(String packageCondition) {
        this.packageCondition = packageCondition;
    }

    public String getFaultReason() {
        return faultReason;
    }

    public void setFaultReason(String faultReason) {
        this.faultReason = faultReason;
    }

    public String getMeasures() {
        return measures;
    }

    public void setMeasures(String measures) {
        this.measures = measures;
    }

    public List<PartRequestItemDTO> getPartItems() {
        return partItems;
    }

    public void setPartItems(List<PartRequestItemDTO> partItems) {
        this.partItems = partItems;
    }

    public Boolean getReturnToFactory() {
        return returnToFactory;
    }

    public void setReturnToFactory(Boolean returnToFactory) {
        this.returnToFactory = returnToFactory;
    }

    public String getTransportNumber() {
        return transportNumber;
    }

    public void setTransportNumber(String transportNumber) {
        this.transportNumber = transportNumber;
    }

    public String getAuditorName() {
        return auditorName;
    }

    public void setAuditorName(String auditorName) {
        this.auditorName = auditorName;
    }

    public String getApproverName() {
        return approverName;
    }

    public void setApproverName(String approverName) {
        this.approverName = approverName;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getApprovalStage() {
        return approvalStage;
    }

    public void setApprovalStage(String approvalStage) {
        this.approvalStage = approvalStage;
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
}
