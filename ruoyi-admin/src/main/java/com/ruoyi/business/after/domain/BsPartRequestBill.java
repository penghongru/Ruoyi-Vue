package com.ruoyi.business.after.domain;

import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.IDataBelong;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 配件申请对象 bs_part_request_bill
 * 
 * @author hongru
 * @date 2025-04-15
 */
@ApiModel(value = "配件申请")
public class BsPartRequestBill extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "配件申请单号")
    @ApiModelProperty(value = "配件申请单号")
    private String code;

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

    @Excel(name = "配件状态")
    @ApiModelProperty(value = "配件状态")
    private String partStatus;

    @Excel(name = "审批阶段", readConverterExp = "sales_review=销售审核,service_review=客服审核,finance_review=财务审核,warehouse_out=配件出库")
    @ApiModelProperty(value = "审批阶段")
    private String approvalStage;

    @Excel(name = "审批状态", readConverterExp = "pending=待审批,processing=审批中,approved=审批通过,rejected=审批拒绝,completed=已完成")
    @ApiModelProperty(value = "审批状态")
    private String approvalStatus;

    @Excel(name = "配件总费用")
    @ApiModelProperty(value = "配件总费用金额")
    private java.math.BigDecimal totalAmount;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "申请时间")
    private Date requestDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "发货时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "发货时间")
    private Date dispatchDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "到货时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "到货时间")
    private Date arriveDate;

    // 销售审核相关字段
    @ApiModelProperty(value = "销售审核人ID")
    private Long salesReviewerId;

    @Excel(name = "销售审核人")
    @ApiModelProperty(value = "销售审核人姓名")
    private String salesReviewerName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "销售审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "销售审核时间")
    private Date salesReviewTime;

    @Excel(name = "销售审核意见")
    @ApiModelProperty(value = "销售审核意见")
    private String salesReviewOpinion;

    // 客服审核相关字段
    @ApiModelProperty(value = "客服审核人ID")
    private Long serviceReviewerId;

    @Excel(name = "客服审核人")
    @ApiModelProperty(value = "客服审核人姓名")
    private String serviceReviewerName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "客服审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "客服审核时间")
    private Date serviceReviewTime;

    @Excel(name = "客服审核意见")
    @ApiModelProperty(value = "客服审核意见")
    private String serviceReviewOpinion;

    // 财务审核相关字段
    @ApiModelProperty(value = "财务审核人ID")
    private Long financeReviewerId;

    @Excel(name = "财务审核人")
    @ApiModelProperty(value = "财务审核人姓名")
    private String financeReviewerName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "财务审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "财务审核时间")
    private Date financeReviewTime;

    @Excel(name = "财务审核意见")
    @ApiModelProperty(value = "财务审核意见")
    private String financeReviewOpinion;

    // 出库操作相关字段
    @ApiModelProperty(value = "出库操作人ID")
    private Long warehouseOperatorId;

    @Excel(name = "出库操作人")
    @ApiModelProperty(value = "出库操作人姓名")
    private String warehouseOperatorName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "出库时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "出库时间")
    private Date warehouseOutTime;

    @Excel(name = "出库备注")
    @ApiModelProperty(value = "出库备注")
    private String warehouseOutOpinion;

    // 故障信息相关字段
    @ApiModelProperty(value = "故障描述")
    private String faultDescription;

    @ApiModelProperty(value = "故障图片（JSON格式存储）")
    private String faultImages;

    @ApiModelProperty(value = "当前用户是否可审批（不持久化到数据库）")
    private Boolean canApprove;

    @ApiModelProperty(value = "配件明细列表（不持久化到数据库）")
    private List<BsPartRequestBillDetail> detailList;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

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

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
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
    public void setPartStatus(String partStatus) {
        this.partStatus = partStatus;
    }

    public String getPartStatus() {
        return partStatus;
    }
    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }

    public Date getRequestDate() {
        return requestDate;
    }
    public void setDispatchDate(Date dispatchDate) {
        this.dispatchDate = dispatchDate;
    }

    public Date getDispatchDate() {
        return dispatchDate;
    }
    public void setArriveDate(Date arriveDate) {
        this.arriveDate = arriveDate;
    }

    public Date getArriveDate() {
        return arriveDate;
    }
    public void setCanApprove(Boolean canApprove) {
        this.canApprove = canApprove;
    }

    public Boolean getCanApprove() {
        return canApprove;
    }

    public void setDetailList(List<BsPartRequestBillDetail> detailList) {
        this.detailList = detailList;
    }

    public List<BsPartRequestBillDetail> getDetailList() {
        return detailList;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    // 审批流程相关字段的getter和setter方法
    public String getApprovalStage() {
        return approvalStage;
    }

    public void setApprovalStage(String approvalStage) {
        this.approvalStage = approvalStage;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public java.math.BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(java.math.BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    // 销售审核相关字段
    public Long getSalesReviewerId() {
        return salesReviewerId;
    }

    public void setSalesReviewerId(Long salesReviewerId) {
        this.salesReviewerId = salesReviewerId;
    }

    public String getSalesReviewerName() {
        return salesReviewerName;
    }

    public void setSalesReviewerName(String salesReviewerName) {
        this.salesReviewerName = salesReviewerName;
    }

    public Date getSalesReviewTime() {
        return salesReviewTime;
    }

    public void setSalesReviewTime(Date salesReviewTime) {
        this.salesReviewTime = salesReviewTime;
    }

    public String getSalesReviewOpinion() {
        return salesReviewOpinion;
    }

    public void setSalesReviewOpinion(String salesReviewOpinion) {
        this.salesReviewOpinion = salesReviewOpinion;
    }

    // 客服审核相关字段
    public Long getServiceReviewerId() {
        return serviceReviewerId;
    }

    public void setServiceReviewerId(Long serviceReviewerId) {
        this.serviceReviewerId = serviceReviewerId;
    }

    public String getServiceReviewerName() {
        return serviceReviewerName;
    }

    public void setServiceReviewerName(String serviceReviewerName) {
        this.serviceReviewerName = serviceReviewerName;
    }

    public Date getServiceReviewTime() {
        return serviceReviewTime;
    }

    public void setServiceReviewTime(Date serviceReviewTime) {
        this.serviceReviewTime = serviceReviewTime;
    }

    public String getServiceReviewOpinion() {
        return serviceReviewOpinion;
    }

    public void setServiceReviewOpinion(String serviceReviewOpinion) {
        this.serviceReviewOpinion = serviceReviewOpinion;
    }

    // 财务审核相关字段
    public Long getFinanceReviewerId() {
        return financeReviewerId;
    }

    public void setFinanceReviewerId(Long financeReviewerId) {
        this.financeReviewerId = financeReviewerId;
    }

    public String getFinanceReviewerName() {
        return financeReviewerName;
    }

    public void setFinanceReviewerName(String financeReviewerName) {
        this.financeReviewerName = financeReviewerName;
    }

    public Date getFinanceReviewTime() {
        return financeReviewTime;
    }

    public void setFinanceReviewTime(Date financeReviewTime) {
        this.financeReviewTime = financeReviewTime;
    }

    public String getFinanceReviewOpinion() {
        return financeReviewOpinion;
    }

    public void setFinanceReviewOpinion(String financeReviewOpinion) {
        this.financeReviewOpinion = financeReviewOpinion;
    }

    // 出库操作相关字段
    public Long getWarehouseOperatorId() {
        return warehouseOperatorId;
    }

    public void setWarehouseOperatorId(Long warehouseOperatorId) {
        this.warehouseOperatorId = warehouseOperatorId;
    }

    public String getWarehouseOperatorName() {
        return warehouseOperatorName;
    }

    public void setWarehouseOperatorName(String warehouseOperatorName) {
        this.warehouseOperatorName = warehouseOperatorName;
    }

    public Date getWarehouseOutTime() {
        return warehouseOutTime;
    }

    public void setWarehouseOutTime(Date warehouseOutTime) {
        this.warehouseOutTime = warehouseOutTime;
    }

    public String getWarehouseOutOpinion() {
        return warehouseOutOpinion;
    }

    public void setWarehouseOutOpinion(String warehouseOutOpinion) {
        this.warehouseOutOpinion = warehouseOutOpinion;
    }

    // 故障信息相关字段
    public String getFaultDescription() {
        return faultDescription;
    }

    public void setFaultDescription(String faultDescription) {
        this.faultDescription = faultDescription;
    }

    public String getFaultImages() {
        return faultImages;
    }

    public void setFaultImages(String faultImages) {
        this.faultImages = faultImages;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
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
            .append("partStatus", getPartStatus())
            .append("approvalStage", getApprovalStage())
            .append("approvalStatus", getApprovalStatus())
            .append("totalAmount", getTotalAmount())
            .append("salesReviewerId", getSalesReviewerId())
            .append("salesReviewerName", getSalesReviewerName())
            .append("salesReviewTime", getSalesReviewTime())
            .append("salesReviewOpinion", getSalesReviewOpinion())
            .append("serviceReviewerId", getServiceReviewerId())
            .append("serviceReviewerName", getServiceReviewerName())
            .append("serviceReviewTime", getServiceReviewTime())
            .append("serviceReviewOpinion", getServiceReviewOpinion())
            .append("financeReviewerId", getFinanceReviewerId())
            .append("financeReviewerName", getFinanceReviewerName())
            .append("financeReviewTime", getFinanceReviewTime())
            .append("financeReviewOpinion", getFinanceReviewOpinion())
            .append("warehouseOperatorId", getWarehouseOperatorId())
            .append("warehouseOperatorName", getWarehouseOperatorName())
            .append("warehouseOutTime", getWarehouseOutTime())
            .append("warehouseOutOpinion", getWarehouseOutOpinion())
            .append("faultDescription", getFaultDescription())
            .append("faultImages", getFaultImages())
            .append("requestDate", getRequestDate())
            .append("dispatchDate", getDispatchDate())
            .append("arriveDate", getArriveDate())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
