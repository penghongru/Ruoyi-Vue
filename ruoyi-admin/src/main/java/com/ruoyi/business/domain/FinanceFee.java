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
 * 财务费用对象 jiayuhua_finance_fee
 *
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "财务费用")
public class FinanceFee extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "财务费用ID")
    private Long financeFeeId;

    @Excel(name = "费用名称")
    @ApiModelProperty(value = "费用名称")
    private String title;

    @Excel(name = "费用类型: 0-利息;1-手续费;2-其他")
    @ApiModelProperty(value = "费用类型: 0-利息;1-手续费;2-其他")
    private String financeFeeType;

    @Excel(name = "我司账户")
    @ApiModelProperty(value = "我司账户")
    private String account;

    @Excel(name = "我司账户名称")
    @ApiModelProperty(value = "我司账户名称")
    private String accountName;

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

    public Long getFinanceFeeId() {
        return financeFeeId;
    }

    public void setFinanceFeeId(Long financeFeeId) {
        this.financeFeeId = financeFeeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFinanceFeeType() {
        return financeFeeType;
    }

    public void setFinanceFeeType(String financeFeeType) {
        this.financeFeeType = financeFeeType;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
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
                .append("financeFeeId", getFinanceFeeId())
                .append("title", getTitle())
                .append("financeFeeType", getFinanceFeeType())
                .append("account", getAccount())
                .append("accountName", getAccountName())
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
