package com.ruoyi.business.basic.domain;

import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.IDataBelong;

/**
 * 租户审批配置对象 bs_tenant_approval
 * 
 * @author hongru
 * @date 2025-01-14
 */
@ApiModel(value = "租户审批配置")
public class BsTenantApproval extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "审批编号")
    @ApiModelProperty(value = "审批编号")
    private String code;

    @Excel(name = "审批名称")
    @ApiModelProperty(value = "审批名称")
    private String name;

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

    @Excel(name = "状态", readConverterExp = "0=禁用,1=启用")
    @ApiModelProperty(value = "状态（0禁用 1启用）")
    private String status;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    @ApiModelProperty(value = "租户审批配置步骤")
    private List<BsTenantApprovalStep> bsTenantApprovalStepList;

    @ApiModelProperty(value = "步骤数量")
    private Integer stepCount;

    @ApiModelProperty(value = "关联的模块类型列表")
    private List<String> linkedModuleTypes;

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

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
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

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public List<BsTenantApprovalStep> getBsTenantApprovalStepList() {
        return bsTenantApprovalStepList;
    }

    public void setBsTenantApprovalStepList(List<BsTenantApprovalStep> bsTenantApprovalStepList) {
        this.bsTenantApprovalStepList = bsTenantApprovalStepList;
    }

    public Integer getStepCount() {
        return stepCount;
    }

    public void setStepCount(Integer stepCount) {
        this.stepCount = stepCount;
    }

    public List<String> getLinkedModuleTypes() {
        return linkedModuleTypes;
    }

    public void setLinkedModuleTypes(List<String> linkedModuleTypes) {
        this.linkedModuleTypes = linkedModuleTypes;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("name", getName())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("status", getStatus())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("bsTenantApprovalStepList", getBsTenantApprovalStepList())
            .toString();
    }

    @Override
    public void setSalesUserId(Long salesUserId) {
        // 租户审批配置不需要销售人员过滤，空实现
    }

    @Override
    public Long getSalesUserId() {
        return null;
    }
}
