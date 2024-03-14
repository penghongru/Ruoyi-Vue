package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 管理费用对象 jiayuhua_manage_fee
 *
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "管理费用")
public class ManageFee extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "管理费用ID")
    private Long manageFeeId;

    @Excel(name = "费用名称")
    @ApiModelProperty(value = "费用名称")
    private String title;

    @Excel(name = "费用类型: 0-工资;1-报销")
    @ApiModelProperty(value = "费用类型: 0-工资;1-报销")
    private String manageFeeType;

    @Excel(name = "总金额")
    @ApiModelProperty(value = "总金额")
    private Long totalAmount;

    @Excel(name = "实付金额")
    @ApiModelProperty(value = "实付金额")
    private Long paymentAmount;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "费用日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "费用日期")
    private Date feeDate;

    public Long getManageFeeId() {
        return manageFeeId;
    }

    public void setManageFeeId(Long manageFeeId) {
        this.manageFeeId = manageFeeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getManageFeeType() {
        return manageFeeType;
    }

    public void setManageFeeType(String manageFeeType) {
        this.manageFeeType = manageFeeType;
    }

    public Long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(Long paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public Date getFeeDate() {
        return feeDate;
    }

    public void setFeeDate(Date feeDate) {
        this.feeDate = feeDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("manageFeeId", getManageFeeId())
                .append("title", getTitle())
                .append("manageFeeType", getManageFeeType())
                .append("totalAmount", getTotalAmount())
                .append("paymentAmount", getPaymentAmount())
                .append("feeDate", getFeeDate())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
