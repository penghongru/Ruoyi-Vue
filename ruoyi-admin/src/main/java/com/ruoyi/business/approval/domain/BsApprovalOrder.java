package com.ruoyi.business.approval.domain;

import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 审批单对象 bs_approval_order
 * 
 * @author hongru
 * @date 2025-04-04
 */
@ApiModel(value = "审批单")
public class BsApprovalOrder extends BaseEntity {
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

    @Excel(name = "审批数据")
    @ApiModelProperty(value = "审批数据")
    private String data;

    @Excel(name = "审批状态")
    @ApiModelProperty(value = "审批状态")
    private String status;

    @ApiModelProperty(value = "申请人编号")
    private Long applierId;

    @Excel(name = "申请人名称")
    @ApiModelProperty(value = "申请人名称")
    private String applierName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "申请时间")
    private Date applyTime;

    @ApiModelProperty(value = "当前审批流程编号")
    private Long currentProcessId;

    @Excel(name = "当前审批流程名称")
    @ApiModelProperty(value = "当前审批流程名称")
    private String currentProcessName;

    @ApiModelProperty(value = "当前审批人员编号")
    private Long currentApprovalPeopleId;

    @Excel(name = "当前审批人员名称")
    @ApiModelProperty(value = "当前审批人员名称")
    private String currentApprovalPeopleName;

    @Excel(name = "待审批人数")
    @ApiModelProperty(value = "待审批人数")
    private Long preApprovalCount;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    @ApiModelProperty(value = "审批单流程")
    private List<BsApprovalOrderProcess> bsApprovalOrderProcessList;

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
    public void setPreApprovalCount(Long preApprovalCount) {
        this.preApprovalCount = preApprovalCount;
    }

    public Long getPreApprovalCount() {
        return preApprovalCount;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public List<BsApprovalOrderProcess> getBsApprovalOrderProcessList() {
        return bsApprovalOrderProcessList;
    }

    public void setBsApprovalOrderProcessList(List<BsApprovalOrderProcess> bsApprovalOrderProcessList) {
        this.bsApprovalOrderProcessList = bsApprovalOrderProcessList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("approvalId", getApprovalId())
            .append("approvalName", getApprovalName())
            .append("code", getCode())
            .append("content", getContent())
            .append("data", getData())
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
            .append("bsApprovalOrderProcessList", getBsApprovalOrderProcessList())
            .toString();
    }
}
