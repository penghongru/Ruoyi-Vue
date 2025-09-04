package com.ruoyi.business.basic.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 租户审批配置步骤对象 bs_tenant_approval_step
 *
 * @author hongru
 * @date 2025-01-14
 */
@ApiModel(value = "租户审批配置步骤")
public class BsTenantApprovalStep extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "审批配置编号")
    @ApiModelProperty(value = "审批配置编号")
    private Long approvalId;

    @Excel(name = "步骤名称")
    @ApiModelProperty(value = "步骤名称")
    private String name;

    @Excel(name = "审批人员编号")
    @ApiModelProperty(value = "审批人员编号")
    private Long approvalPeopleId;

    @Excel(name = "审批人员名称")
    @ApiModelProperty(value = "审批人员名称")
    private String approvalPeopleName;

    @Excel(name = "排序权重")
    @ApiModelProperty(value = "排序权重")
    private Long sortWeight;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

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
            .append("approvalId", getApprovalId())
            .append("name", getName())
            .append("approvalPeopleId", getApprovalPeopleId())
            .append("approvalPeopleName", getApprovalPeopleName())
            .append("sortWeight", getSortWeight())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
