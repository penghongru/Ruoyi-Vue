package com.ruoyi.project.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 款项对象 bm_payment
 *
 * @author hongru
 * @date 2024-01-19
 */
public class Payment extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 款项ID */
    private Long paymentId;

    /** 项目ID */
    @Excel(name = "项目ID")
    private Long projectId;

    /** 款项类型 */
    @Excel(name = "款项类型")
    private String paymentType;

    /** 款项金额 */
    @Excel(name = "款项金额")
    private Double amount;

    /** 款项状态 */
    @Excel(name = "款项状态")
    private String paymentStatus;

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Long getPaymentId() {
        return paymentId;
    }
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getProjectId() {
        return projectId;
    }
    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getPaymentType() {
        return paymentType;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getAmount() {
        return amount;
    }
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("paymentId", getPaymentId())
                .append("projectId", getProjectId())
                .append("paymentType", getPaymentType())
                .append("amount", getAmount())
                .append("paymentStatus", getPaymentStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
