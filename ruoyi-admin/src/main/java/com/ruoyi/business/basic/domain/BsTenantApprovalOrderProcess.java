package com.ruoyi.business.basic.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 租户审批单流程对象 bs_tenant_approval_order_process
 *
 * @author hongru
 * @date 2025-01-14
 */
@ApiModel(value = "租户审批单流程")
public class BsTenantApprovalOrderProcess extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @ApiModelProperty(value = "审批单编号")
    private Long approvalOrderId;

    @ApiModelProperty(value = "审批步骤编号")
    private Long stepId;

    @Excel(name = "步骤名称")
    @ApiModelProperty(value = "步骤名称")
    private String name;

    @ApiModelProperty(value = "审批人员编号")
    private Long approvalPeopleId;

    @Excel(name = "审批人员名称")
    @ApiModelProperty(value = "审批人员名称")
    private String approvalPeopleName;

    @Excel(name = "排序权重")
    @ApiModelProperty(value = "排序权重")
    private Long sortWeight;

    @Excel(name = "审批状态")
    @ApiModelProperty(value = "审批状态")
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审批时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "审批时间")
    private Date approvalTime;

    @Excel(name = "审批意见")
    @ApiModelProperty(value = "审批意见")
    private String approvalOpinion;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setApprovalOrderId(Long approvalOrderId) {
        this.approvalOrderId = approvalOrderId;
    }

    public Long getApprovalOrderId() {
        return approvalOrderId;
    }

    public void setStepId(Long stepId) {
        this.stepId = stepId;
    }

    public Long getStepId() {
        return stepId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setApprovalPeopleId(Long approvalPeopleId) {
        this.approvalPeopleId = approvalPeopleId;
    }

    public Long getApprovalPeopleId() {
        return approvalPeopleId;
    }

    public void setApprovalPeopleName(String approvalPeopleName) {
        this.approvalPeopleName = approvalPeopleName;
    }

    public String getApprovalPeopleName() {
        return approvalPeopleName;
    }

    public void setSortWeight(Long sortWeight) {
        this.sortWeight = sortWeight;
    }

    public Long getSortWeight() {
        return sortWeight;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setApprovalTime(Date approvalTime) {
        this.approvalTime = approvalTime;
    }

    public Date getApprovalTime() {
        return approvalTime;
    }

    public void setApprovalOpinion(String approvalOpinion) {
        this.approvalOpinion = approvalOpinion;
    }

    public String getApprovalOpinion() {
        return approvalOpinion;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("approvalOrderId", getApprovalOrderId())
            .append("stepId", getStepId())
            .append("name", getName())
            .append("approvalPeopleId", getApprovalPeopleId())
            .append("approvalPeopleName", getApprovalPeopleName())
            .append("sortWeight", getSortWeight())
            .append("status", getStatus())
            .append("approvalTime", getApprovalTime())
            .append("approvalOpinion", getApprovalOpinion())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
