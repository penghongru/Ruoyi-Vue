package com.ruoyi.business.after.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;

/**
 * 维修单状态流转日志对象 bs_repair_bill_status_log
 * 
 * @author system
 * @date 2025-09-10
 */
@ApiModel(value = "维修单状态流转日志")
public class BsRepairBillStatusLog {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "维修单ID")
    @ApiModelProperty(value = "维修单ID")
    private Long repairBillId;

    @Excel(name = "维修单号")
    @ApiModelProperty(value = "维修单号")
    private String repairBillCode;

    @Excel(name = "原状态")
    @ApiModelProperty(value = "原状态")
    private String fromStatus;

    @Excel(name = "目标状态")
    @ApiModelProperty(value = "目标状态")
    private String toStatus;

    @Excel(name = "操作类型")
    @ApiModelProperty(value = "操作类型：cancel/dispatch/approve/complete/accept/reject")
    private String operationType;

    @Excel(name = "操作原因")
    @ApiModelProperty(value = "操作原因")
    private String operationReason;

    @Excel(name = "操作人ID")
    @ApiModelProperty(value = "操作人ID")
    private Long operatorId;

    @Excel(name = "操作人姓名")
    @ApiModelProperty(value = "操作人姓名")
    private String operatorName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "操作时间")
    private Date operationTime;

    @Excel(name = "备注")
    @ApiModelProperty(value = "备注")
    private String remark;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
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

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOperationReason(String operationReason) {
        this.operationReason = operationReason;
    }

    public String getOperationReason() {
        return operationReason;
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

    public void setOperationTime(Date operationTime) {
        this.operationTime = operationTime;
    }

    public Date getOperationTime() {
        return operationTime;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getRemark() {
        return remark;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("repairBillId", getRepairBillId())
            .append("repairBillCode", getRepairBillCode())
            .append("fromStatus", getFromStatus())
            .append("toStatus", getToStatus())
            .append("operationType", getOperationType())
            .append("operationReason", getOperationReason())
            .append("operatorId", getOperatorId())
            .append("operatorName", getOperatorName())
            .append("operationTime", getOperationTime())
            .append("remark", getRemark())
            .toString();
    }
}
