package com.ruoyi.business.after.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 配件申请单状态流转日志对象 bs_part_request_bill_status_log
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@ApiModel(value = "配件申请单状态流转日志")
public class BsPartRequestBillStatusLog extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键ID")
    private Long id;

    @Excel(name = "配件申请单ID")
    @ApiModelProperty(value = "配件申请单ID")
    private Long partRequestBillId;

    @Excel(name = "配件申请单号")
    @ApiModelProperty(value = "配件申请单号")
    private String partRequestBillCode;

    @Excel(name = "原审批阶段", readConverterExp = "sales_review=销售审核,service_review=客服审核,finance_review=财务审核,warehouse_out=配件出库")
    @ApiModelProperty(value = "原审批阶段")
    private String fromStage;

    @Excel(name = "目标审批阶段", readConverterExp = "sales_review=销售审核,service_review=客服审核,finance_review=财务审核,warehouse_out=配件出库")
    @ApiModelProperty(value = "目标审批阶段")
    private String toStage;

    @Excel(name = "原审批状态", readConverterExp = "pending=待审批,processing=审批中,approved=审批通过,rejected=审批拒绝,completed=已完成")
    @ApiModelProperty(value = "原审批状态")
    private String fromStatus;

    @Excel(name = "目标审批状态", readConverterExp = "pending=待审批,processing=审批中,approved=审批通过,rejected=审批拒绝,completed=已完成")
    @ApiModelProperty(value = "目标审批状态")
    private String toStatus;

    @Excel(name = "操作人ID")
    @ApiModelProperty(value = "操作人ID")
    private Long operatorId;

    @Excel(name = "操作人姓名")
    @ApiModelProperty(value = "操作人姓名")
    private String operatorName;

    @Excel(name = "操作类型", readConverterExp = "approve=通过,reject=驳回,return=退回,complete=完成")
    @ApiModelProperty(value = "操作类型")
    private String operationType;

    @Excel(name = "操作意见")
    @ApiModelProperty(value = "操作意见")
    private String opinion;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "操作时间")
    private Date operationTime;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setPartRequestBillId(Long partRequestBillId) {
        this.partRequestBillId = partRequestBillId;
    }

    public Long getPartRequestBillId() {
        return partRequestBillId;
    }

    public void setPartRequestBillCode(String partRequestBillCode) {
        this.partRequestBillCode = partRequestBillCode;
    }

    public String getPartRequestBillCode() {
        return partRequestBillCode;
    }

    public void setFromStage(String fromStage) {
        this.fromStage = fromStage;
    }

    public String getFromStage() {
        return fromStage;
    }

    public void setToStage(String toStage) {
        this.toStage = toStage;
    }

    public String getToStage() {
        return toStage;
    }

    public void setFromStatus(String fromStatus) {
        this.fromStatus = fromStatus;
    }

    public String getFromStatus() {
        return fromStatus;
    }

    public void setToStatus(String toStatus) {
        this.toStatus = toStatus;
    }

    public String getToStatus() {
        return toStatus;
    }

    public void setOperatorId(Long operatorId) {
        this.operatorId = operatorId;
    }

    public Long getOperatorId() {
        return operatorId;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOpinion(String opinion) {
        this.opinion = opinion;
    }

    public String getOpinion() {
        return opinion;
    }

    public void setOperationTime(Date operationTime) {
        this.operationTime = operationTime;
    }

    public Date getOperationTime() {
        return operationTime;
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
            .append("partRequestBillId", getPartRequestBillId())
            .append("partRequestBillCode", getPartRequestBillCode())
            .append("fromStage", getFromStage())
            .append("toStage", getToStage())
            .append("fromStatus", getFromStatus())
            .append("toStatus", getToStatus())
            .append("operatorId", getOperatorId())
            .append("operatorName", getOperatorName())
            .append("operationType", getOperationType())
            .append("opinion", getOpinion())
            .append("operationTime", getOperationTime())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
