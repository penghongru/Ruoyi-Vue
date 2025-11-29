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
 * 维修单对象 bs_repair_bill
 *
 * @author hongru
 * @date 2025-04-15
 */
@ApiModel(value = "维修单")
public class BsRepairBill extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "故障单编号")
    @ApiModelProperty(value = "故障单编号")
    private Long faultBillId;

    @Excel(name = "故障单号")
    @ApiModelProperty(value = "故障单号")
    private String faultBillCode;

    @Excel(name = "维修单号")
    @ApiModelProperty(value = "维修单号")
    private String code;

    @Excel(name = "维修单类型")
    @ApiModelProperty(value = "维修单类型")
    private String billType;

    @Excel(name = "维修类型")
    @ApiModelProperty(value = "维修类型")
    private String repairType;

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

    @Excel(name = "客户联系人电话")
    @ApiModelProperty(value = "客户联系人电话")
    private String customerContractPhone;

    @Excel(name = "项目编号")
    @ApiModelProperty(value = "项目编号")
    private Long projectId;

    @Excel(name = "项目名称")
    @ApiModelProperty(value = "项目名称")
    private String projectName;

    @Excel(name = "派工审核状态")
    @ApiModelProperty(value = "派工审核状态")
    private String dispatchApprovalStatus;

    @Excel(name = "配件审核状态")
    @ApiModelProperty(value = "配件审核状态")
    private String partApprovalStatus;

    @Excel(name = "维修状态")
    @ApiModelProperty(value = "维修状态")
    private String repairStatus;

    @Excel(name = "维修金额")
    @ApiModelProperty(value = "维修金额")
    private Double repairAmount;

    @Excel(name = "维修工程师编号")
    @ApiModelProperty(value = "维修工程师编号")
    private Long repairEngineerId;

    @Excel(name = "维修工程师名称")
    @ApiModelProperty(value = "维修工程师名称")
    private String repairEngineerName;

    @Excel(name = "维修工程师联系方式")
    @ApiModelProperty(value = "维修工程师联系方式")
    private String repairEngineerContract;

    @Excel(name = "是否保质期内")
    @ApiModelProperty(value = "是否保质期内")
    private String isShelfLife;

    @Excel(name = "是否收费")
    @ApiModelProperty(value = "是否收费")
    private String isCharge;

    @Excel(name = "是否延期付款")
    @ApiModelProperty(value = "是否延期付款")
    private String isPostponePayment;

    @Excel(name = "是否更换配件")
    @ApiModelProperty(value = "是否更换配件")
    private String isChangePart;

    @Excel(name = "故障类型")
    @ApiModelProperty(value = "故障类型")
    private String faultType;

    @Excel(name = "故障描述")
    @ApiModelProperty(value = "故障描述")
    private String faultDescription;

    @Excel(name = "故障图片")
    @ApiModelProperty(value = "故障图片")
    private String faultImg;

    @Excel(name = "解决方案")
    @ApiModelProperty(value = "解决方案")
    private String solveMethod;

    @Excel(name = "解决图片")
    @ApiModelProperty(value = "解决图片")
    private String solveImg;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "报修时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "报修时间")
    private Date reportTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "维修时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "维修时间")
    private Date repairTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "要求到达时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "要求到达时间")
    private Date requireArriveTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "派工时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "派工时间")
    private Date dispatchTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "接单时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "接单时间")
    private Date receiveTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "完成时间")
    private Date finishTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "验收时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "验收时间")
    private Date checkTime;

    @Excel(name = "验收评分")
    @ApiModelProperty(value = "验收评分")
    private Double checkRate;

    @Excel(name = "验收描述")
    @ApiModelProperty(value = "验收描述")
    private String checkDescription;

    @Excel(name = "验收书")
    @ApiModelProperty(value = "验收书")
    private String checkImg;

    @Excel(name = "验收签名")
    @ApiModelProperty(value = "验收签名")
    private String checkSignImg;

    @Excel(name = "付款信息")
    @ApiModelProperty(value = "付款信息")
    private String paymentLog;

    @Excel(name = "操作日志")
    @ApiModelProperty(value = "操作日志")
    private String operationLog;

    @Excel(name = "审批单ID")
    @ApiModelProperty(value = "审批单ID")
    private Long approvalId;

    @Excel(name = "审批流程类型")
    @ApiModelProperty(value = "审批流程类型：custom-客户自定义，fixed-固定流程")
    private String approvalType;

    @Excel(name = "固定审核阶段")
    @ApiModelProperty(value = "固定审核阶段：audit1/audit2/audit3/audit4")
    private String auditStage;

    @Excel(name = "来源维修单ID")
    @ApiModelProperty(value = "来源维修单ID（再维修单使用）")
    private Long sourceRepairId;

    @Excel(name = "验收失败原因")
    @ApiModelProperty(value = "验收失败原因")
    private String rejectionReason;

    @ApiModelProperty(value = "当前用户是否可审批（不持久化到数据库）")
    private Boolean canApprove;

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
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setBillType(String billType) {
        this.billType = billType;
    }

    public String getBillType() {
        return billType;
    }
    public void setRepairType(String repairType) {
        this.repairType = repairType;
    }

    public String getRepairType() {
        return repairType;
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
    public void setCustomerContractPhone(String customerContractPhone) {
        this.customerContractPhone = customerContractPhone;
    }

    public String getCustomerContractPhone() {
        return customerContractPhone;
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
    public void setDispatchApprovalStatus(String dispatchApprovalStatus) {
        this.dispatchApprovalStatus = dispatchApprovalStatus;
    }

    public String getDispatchApprovalStatus() {
        return dispatchApprovalStatus;
    }
    public void setPartApprovalStatus(String partApprovalStatus) {
        this.partApprovalStatus = partApprovalStatus;
    }

    public String getPartApprovalStatus() {
        return partApprovalStatus;
    }
    public void setRepairStatus(String repairStatus) {
        this.repairStatus = repairStatus;
    }

    public String getRepairStatus() {
        return repairStatus;
    }
    public void setRepairAmount(Double repairAmount) {
        this.repairAmount = repairAmount;
    }

    public Double getRepairAmount() {
        return repairAmount;
    }
    public void setRepairEngineerId(Long repairEngineerId) {
        this.repairEngineerId = repairEngineerId;
    }

    public Long getRepairEngineerId() {
        return repairEngineerId;
    }
    public void setRepairEngineerName(String repairEngineerName) {
        this.repairEngineerName = repairEngineerName;
    }

    public String getRepairEngineerName() {
        return repairEngineerName;
    }
    public void setRepairEngineerContract(String repairEngineerContract) {
        this.repairEngineerContract = repairEngineerContract;
    }

    public String getRepairEngineerContract() {
        return repairEngineerContract;
    }
    public void setIsShelfLife(String isShelfLife) {
        this.isShelfLife = isShelfLife;
    }

    public String getIsShelfLife() {
        return isShelfLife;
    }
    public void setIsCharge(String isCharge) {
        this.isCharge = isCharge;
    }

    public String getIsCharge() {
        return isCharge;
    }
    public void setIsPostponePayment(String isPostponePayment) {
        this.isPostponePayment = isPostponePayment;
    }

    public String getIsPostponePayment() {
        return isPostponePayment;
    }
    public void setIsChangePart(String isChangePart) {
        this.isChangePart = isChangePart;
    }

    public String getIsChangePart() {
        return isChangePart;
    }
    public void setFaultType(String faultType) {
        this.faultType = faultType;
    }

    public String getFaultType() {
        return faultType;
    }
    public void setFaultDescription(String faultDescription) {
        this.faultDescription = faultDescription;
    }

    public String getFaultDescription() {
        return faultDescription;
    }
    public void setFaultImg(String faultImg) {
        this.faultImg = faultImg;
    }

    public String getFaultImg() {
        return faultImg;
    }
    public void setSolveMethod(String solveMethod) {
        this.solveMethod = solveMethod;
    }

    public String getSolveMethod() {
        return solveMethod;
    }
    public void setSolveImg(String solveImg) {
        this.solveImg = solveImg;
    }

    public String getSolveImg() {
        return solveImg;
    }
    public void setReportTime(Date reportTime) {
        this.reportTime = reportTime;
    }

    public Date getReportTime() {
        return reportTime;
    }
    public void setRepairTime(Date repairTime) {
        this.repairTime = repairTime;
    }

    public Date getRepairTime() {
        return repairTime;
    }
    public void setRequireArriveTime(Date requireArriveTime) {
        this.requireArriveTime = requireArriveTime;
    }

    public Date getRequireArriveTime() {
        return requireArriveTime;
    }
    public void setDispatchTime(Date dispatchTime) {
        this.dispatchTime = dispatchTime;
    }

    public Date getDispatchTime() {
        return dispatchTime;
    }
    public void setReceiveTime(Date receiveTime) {
        this.receiveTime = receiveTime;
    }

    public Date getReceiveTime() {
        return receiveTime;
    }
    public void setFinishTime(Date finishTime) {
        this.finishTime = finishTime;
    }

    public Date getFinishTime() {
        return finishTime;
    }
    public void setCheckTime(Date checkTime) {
        this.checkTime = checkTime;
    }

    public Date getCheckTime() {
        return checkTime;
    }
    public void setCheckRate(Double checkRate) {
        this.checkRate = checkRate;
    }

    public Double getCheckRate() {
        return checkRate;
    }
    public void setCheckDescription(String checkDescription) {
        this.checkDescription = checkDescription;
    }

    public String getCheckDescription() {
        return checkDescription;
    }
    public void setCheckImg(String checkImg) {
        this.checkImg = checkImg;
    }

    public String getCheckImg() {
        return checkImg;
    }
    public void setCheckSignImg(String checkSignImg) {
        this.checkSignImg = checkSignImg;
    }

    public String getCheckSignImg() {
        return checkSignImg;
    }
    public void setPaymentLog(String paymentLog) {
        this.paymentLog = paymentLog;
    }

    public String getPaymentLog() {
        return paymentLog;
    }
    public void setOperationLog(String operationLog) {
        this.operationLog = operationLog;
    }

    public String getOperationLog() {
        return operationLog;
    }
    public void setApprovalId(Long approvalId) {
        this.approvalId = approvalId;
    }

    public Long getApprovalId() {
        return approvalId;
    }

    public void setApprovalType(String approvalType) {
        this.approvalType = approvalType;
    }

    public String getApprovalType() {
        return approvalType;
    }

    public void setAuditStage(String auditStage) {
        this.auditStage = auditStage;
    }

    public String getAuditStage() {
        return auditStage;
    }

    public void setSourceRepairId(Long sourceRepairId) {
        this.sourceRepairId = sourceRepairId;
    }

    public Long getSourceRepairId() {
        return sourceRepairId;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setCanApprove(Boolean canApprove) {
        this.canApprove = canApprove;
    }

    public Boolean getCanApprove() {
        return canApprove;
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
                .append("faultBillId", getFaultBillId())
                .append("faultBillCode", getFaultBillCode())
                .append("code", getCode())
                .append("billType", getBillType())
                .append("repairType", getRepairType())
                .append("deviceId", getDeviceId())
                .append("deviceName", getDeviceName())
                .append("agentId", getAgentId())
                .append("agentName", getAgentName())
                .append("customerId", getCustomerId())
                .append("customerName", getCustomerName())
                .append("customerContract", getCustomerContract())
                .append("customerContractPhone", getCustomerContractPhone())
                .append("projectId", getProjectId())
                .append("projectName", getProjectName())
                .append("dispatchApprovalStatus", getDispatchApprovalStatus())
                .append("partApprovalStatus", getPartApprovalStatus())
                .append("repairStatus", getRepairStatus())
                .append("repairAmount", getRepairAmount())
                .append("repairEngineerId", getRepairEngineerId())
                .append("repairEngineerName", getRepairEngineerName())
                .append("repairEngineerContract", getRepairEngineerContract())
                .append("isShelfLife", getIsShelfLife())
                .append("isCharge", getIsCharge())
                .append("isPostponePayment", getIsPostponePayment())
                .append("isChangePart", getIsChangePart())
                .append("faultType", getFaultType())
                .append("faultDescription", getFaultDescription())
                .append("faultImg", getFaultImg())
                .append("solveMethod", getSolveMethod())
                .append("solveImg", getSolveImg())
                .append("reportTime", getReportTime())
                .append("repairTime", getRepairTime())
                .append("requireArriveTime", getRequireArriveTime())
                .append("dispatchTime", getDispatchTime())
                .append("receiveTime", getReceiveTime())
                .append("finishTime", getFinishTime())
                .append("checkTime", getCheckTime())
                .append("checkRate", getCheckRate())
                .append("checkDescription", getCheckDescription())
                .append("checkImg", getCheckImg())
                .append("checkSignImg", getCheckSignImg())
                .append("paymentLog", getPaymentLog())
                .append("operationLog", getOperationLog())
                .append("approvalId", getApprovalId())
                .append("approvalType", getApprovalType())
                .append("auditStage", getAuditStage())
                .append("sourceRepairId", getSourceRepairId())
                .append("rejectionReason", getRejectionReason())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
