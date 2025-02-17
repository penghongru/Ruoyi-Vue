package com.ruoyi.business.approval.domain;

import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 审批配置对象 bs_approval
 * 
 * @author hongru
 * @date 2025-02-18
 */
@ApiModel(value = "审批配置")
public class BsApproval extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "审批编号")
    @ApiModelProperty(value = "审批编号")
    private String code;

    @Excel(name = "审批名称")
    @ApiModelProperty(value = "审批名称")
    private String name;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    @ApiModelProperty(value = "审批配置步骤")
    private List<BsApprovalStep> bsApprovalStepList;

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
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public List<BsApprovalStep> getBsApprovalStepList() {
        return bsApprovalStepList;
    }

    public void setBsApprovalStepList(List<BsApprovalStep> bsApprovalStepList) {
        this.bsApprovalStepList = bsApprovalStepList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("name", getName())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("bsApprovalStepList", getBsApprovalStepList())
            .toString();
    }
}
