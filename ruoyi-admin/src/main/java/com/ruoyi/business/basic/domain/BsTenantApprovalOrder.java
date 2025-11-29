package com.ruoyi.business.basic.domain;

import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.IDataBelong;

/**
 * 租户审批单对象 bs_tenant_approval_order
 * 
 * @author hongru
 * @date 2025-01-14
 */
@ApiModel(value = "租户审批单")
public class BsTenantApprovalOrder extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @ApiModelProperty(value = "审批配置编号")
    private Long approvalId;

    @Excel(name = "审批配置名称")
    @ApiModelProperty(value = "审批配置名称")
    private String approvalName;

    @Excel(name = "审核单编号")
    @ApiModelProperty(value = "审核单编号")
    private String code;

    @Excel(name = "审批内容")
    @ApiModelProperty(value = "审批内容")
    private String content;

    @ApiModelProperty(value = "审批数据")
    private String data;

    @Excel(name = "审批类型")
    @ApiModelProperty(value = "审批类型（产值记录,物料损耗,设备停机记录,电耗,水耗）")
    private String approvalType;

    @ApiModelProperty(value = "待审批的数据ID")
    private Long beApprovalId;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @Excel(name = "代理商编号")
    @ApiModelProperty(value = "代理商编号")
    private Long agentId;

    @Excel(name = "代理商名称")
    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    @Excel(name = "审批状态")
    @ApiModelProperty(value = "审批状态")
    private String status;

    @ApiModelProperty(value = "申请人编号")
    private Long applierId;

    @Excel(name = "申请人名称")
    @ApiModelProperty(value = "申请人名称")
    private String applierName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "申请时间")
    private Date applyTime;

    @ApiModelProperty(value = "当前流程编号")
    private Long currentProcessId;

    @Excel(name = "当前流程名称")
    @ApiModelProperty(value = "当前流程名称")
    private String currentProcessName;

    @ApiModelProperty(value = "当前审批人编号")
    private Long currentApprovalPeopleId;

    @Excel(name = "当前审批人名称")
    @ApiModelProperty(value = "当前审批人名称")
    private String currentApprovalPeopleName;

    @Excel(name = "已审批数量")
    @ApiModelProperty(value = "已审批数量")
    private Integer preApprovalCount;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    @ApiModelProperty(value = "租户审批单流程")
    private List<BsTenantApprovalOrderProcess> bsTenantApprovalOrderProcessList;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setApprovalId(Long approvalId) {
        this.approvalId = approvalId;
    }

    public Long getApprovalId() {
        return approvalId;
    }

    public void setApprovalName(String approvalName) {
        this.approvalName = approvalName;
    }

    public String getApprovalName() {
        return approvalName;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public void setApprovalType(String approvalType) {
        this.approvalType = approvalType;
    }

    public String getApprovalType() {
        return approvalType;
    }

    public void setBeApprovalId(Long beApprovalId) {
        this.beApprovalId = beApprovalId;
    }

    public Long getBeApprovalId() {
        return beApprovalId;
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

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setApplierId(Long applierId) {
        this.applierId = applierId;
    }

    public Long getApplierId() {
        return applierId;
    }

    public void setApplierName(String applierName) {
        this.applierName = applierName;
    }

    public String getApplierName() {
        return applierName;
    }

    public void setApplyTime(Date applyTime) {
        this.applyTime = applyTime;
    }

    public Date getApplyTime() {
        return applyTime;
    }

    public void setCurrentProcessId(Long currentProcessId) {
        this.currentProcessId = currentProcessId;
    }

    public Long getCurrentProcessId() {
        return currentProcessId;
    }

    public void setCurrentProcessName(String currentProcessName) {
        this.currentProcessName = currentProcessName;
    }

    public String getCurrentProcessName() {
        return currentProcessName;
    }

    public void setCurrentApprovalPeopleId(Long currentApprovalPeopleId) {
        this.currentApprovalPeopleId = currentApprovalPeopleId;
    }

    public Long getCurrentApprovalPeopleId() {
        return currentApprovalPeopleId;
    }

    public void setCurrentApprovalPeopleName(String currentApprovalPeopleName) {
        this.currentApprovalPeopleName = currentApprovalPeopleName;
    }

    public String getCurrentApprovalPeopleName() {
        return currentApprovalPeopleName;
    }

    public void setPreApprovalCount(Integer preApprovalCount) {
        this.preApprovalCount = preApprovalCount;
    }

    public Integer getPreApprovalCount() {
        return preApprovalCount;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public List<BsTenantApprovalOrderProcess> getBsTenantApprovalOrderProcessList() {
        return bsTenantApprovalOrderProcessList;
    }

    public void setBsTenantApprovalOrderProcessList(List<BsTenantApprovalOrderProcess> bsTenantApprovalOrderProcessList) {
        this.bsTenantApprovalOrderProcessList = bsTenantApprovalOrderProcessList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("approvalId", getApprovalId())
            .append("approvalName", getApprovalName())
            .append("code", getCode())
            .append("content", getContent())
            .append("data", getData())
            .append("approvalType", getApprovalType())
            .append("beApprovalId", getBeApprovalId())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("status", getStatus())
            .append("applierId", getApplierId())
            .append("applierName", getApplierName())
            .append("applyTime", getApplyTime())
            .append("currentProcessId", getCurrentProcessId())
            .append("currentProcessName", getCurrentProcessName())
            .append("currentApprovalPeopleId", getCurrentApprovalPeopleId())
            .append("currentApprovalPeopleName", getCurrentApprovalPeopleName())
            .append("preApprovalCount", getPreApprovalCount())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("bsTenantApprovalOrderProcessList", getBsTenantApprovalOrderProcessList())
            .toString();
    }

    @Override
    public void setSalesUserId(Long salesUserId) {
        // 租户审批单不需要销售人员过滤，空实现
    }

    @Override
    public Long getSalesUserId() {
        return null;
    }
}
