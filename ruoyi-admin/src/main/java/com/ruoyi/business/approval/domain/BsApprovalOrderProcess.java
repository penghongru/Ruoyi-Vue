package com.ruoyi.business.approval.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 审批单流程对象 bs_approval_order_process
 * 
 * @author hongru
 * @date 2025-02-18
 */
@ApiModel(value = "审批单流程")
public class BsApprovalOrderProcess extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "审批单编号")
    @ApiModelProperty(value = "审批单编号")
    private Long approvalOrderId;

    @Excel(name = "审批步骤编号")
    @ApiModelProperty(value = "审批步骤编号")
    private Long stepId;

    @Excel(name = "步骤名称")
    @ApiModelProperty(value = "步骤名称")
    private String name;

    @Excel(name = "审批金额")
    @ApiModelProperty(value = "审批金额")
    private String amount;

    @Excel(name = "审批人员编号")
    @ApiModelProperty(value = "审批人员编号")
    private Long approvalPeopleId;

    @Excel(name = "审批人员名称")
    @ApiModelProperty(value = "审批人员名称")
    private String approvalPeopleName;

    @Excel(name = "审批状态")
    @ApiModelProperty(value = "审批状态")
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审批时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "审批时间")
    private Date approvalDate;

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
    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getAmount() {
        return amount;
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
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
    }

    public Date getApprovalDate() {
        return approvalDate;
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
            .append("approvalOrderId", getApprovalOrderId())
            .append("stepId", getStepId())
            .append("name", getName())
            .append("amount", getAmount())
            .append("approvalPeopleId", getApprovalPeopleId())
            .append("approvalPeopleName", getApprovalPeopleName())
            .append("status", getStatus())
            .append("approvalDate", getApprovalDate())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
