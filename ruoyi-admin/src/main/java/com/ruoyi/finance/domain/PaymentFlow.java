package com.ruoyi.finance.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 收付流水对象 jyh_payment_flow
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "收付流水")
public class PaymentFlow extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "业务日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "业务日期")
    private Date businessDate;

    @Excel(name = "收款单号")
    @ApiModelProperty(value = "收款单号")
    private String receiveOrderCode;

    @Excel(name = "收款金额")
    @ApiModelProperty(value = "收款金额")
    private BigDecimal receiveAmount;

    @Excel(name = "付款人")
    @ApiModelProperty(value = "付款人")
    private String payer;

    @Excel(name = "付款账户")
    @ApiModelProperty(value = "付款账户")
    private String payAccount;

    @Excel(name = "收款类型")
    @ApiModelProperty(value = "收款类型")
    private String receiveType;

    @Excel(name = "收款项目")
    @ApiModelProperty(value = "收款项目")
    private String receiveProject;

    @Excel(name = "付款金额")
    @ApiModelProperty(value = "付款金额")
    private BigDecimal payAmount;

    @Excel(name = "对方收款人名称")
    @ApiModelProperty(value = "对方收款人名称")
    private String targetReceiverName;

    @Excel(name = "对方收款账户")
    @ApiModelProperty(value = "对方收款账户")
    private String targetReceiveAccount;

    @Excel(name = "对方收款银行")
    @ApiModelProperty(value = "对方收款银行")
    private String targetReceiveBank;

    @Excel(name = "付款类型")
    @ApiModelProperty(value = "付款类型")
    private String payType;

    @Excel(name = "账户编号")
    @ApiModelProperty(value = "账户编号")
    private Long bankAccountId;

    @Excel(name = "账户名称")
    @ApiModelProperty(value = "账户名称")
    private String bankAccountName;

    @Excel(name = "账户卡号")
    @ApiModelProperty(value = "账户卡号")
    private String bankAccount;

    @Excel(name = "账户余额")
    @ApiModelProperty(value = "账户余额")
    private BigDecimal bankBalance;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setBusinessDate(Date businessDate) {
        this.businessDate = businessDate;
    }

    public Date getBusinessDate() {
        return businessDate;
    }
    public void setReceiveOrderCode(String receiveOrderCode) {
        this.receiveOrderCode = receiveOrderCode;
    }

    public String getReceiveOrderCode() {
        return receiveOrderCode;
    }
    public void setReceiveAmount(BigDecimal receiveAmount) {
        this.receiveAmount = receiveAmount;
    }

    public BigDecimal getReceiveAmount() {
        return receiveAmount;
    }
    public void setPayer(String payer) {
        this.payer = payer;
    }

    public String getPayer() {
        return payer;
    }
    public void setPayAccount(String payAccount) {
        this.payAccount = payAccount;
    }

    public String getPayAccount() {
        return payAccount;
    }
    public void setReceiveType(String receiveType) {
        this.receiveType = receiveType;
    }

    public String getReceiveType() {
        return receiveType;
    }
    public void setReceiveProject(String receiveProject) {
        this.receiveProject = receiveProject;
    }

    public String getReceiveProject() {
        return receiveProject;
    }
    public void setPayAmount(BigDecimal payAmount) {
        this.payAmount = payAmount;
    }

    public BigDecimal getPayAmount() {
        return payAmount;
    }
    public void setTargetReceiverName(String targetReceiverName) {
        this.targetReceiverName = targetReceiverName;
    }

    public String getTargetReceiverName() {
        return targetReceiverName;
    }
    public void setTargetReceiveAccount(String targetReceiveAccount) {
        this.targetReceiveAccount = targetReceiveAccount;
    }

    public String getTargetReceiveAccount() {
        return targetReceiveAccount;
    }
    public void setTargetReceiveBank(String targetReceiveBank) {
        this.targetReceiveBank = targetReceiveBank;
    }

    public String getTargetReceiveBank() {
        return targetReceiveBank;
    }
    public void setPayType(String payType) {
        this.payType = payType;
    }

    public String getPayType() {
        return payType;
    }
    public void setBankAccountId(Long bankAccountId) {
        this.bankAccountId = bankAccountId;
    }

    public Long getBankAccountId() {
        return bankAccountId;
    }
    public void setBankAccountName(String bankAccountName) {
        this.bankAccountName = bankAccountName;
    }

    public String getBankAccountName() {
        return bankAccountName;
    }
    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }

    public String getBankAccount() {
        return bankAccount;
    }
    public void setBankBalance(BigDecimal bankBalance) {
        this.bankBalance = bankBalance;
    }

    public BigDecimal getBankBalance() {
        return bankBalance;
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
            .append("businessDate", getBusinessDate())
            .append("receiveOrderCode", getReceiveOrderCode())
            .append("receiveAmount", getReceiveAmount())
            .append("payer", getPayer())
            .append("payAccount", getPayAccount())
            .append("receiveType", getReceiveType())
            .append("receiveProject", getReceiveProject())
            .append("payAmount", getPayAmount())
            .append("targetReceiverName", getTargetReceiverName())
            .append("targetReceiveAccount", getTargetReceiveAccount())
            .append("targetReceiveBank", getTargetReceiveBank())
            .append("payType", getPayType())
            .append("bankAccountId", getBankAccountId())
            .append("bankAccountName", getBankAccountName())
            .append("bankAccount", getBankAccount())
            .append("bankBalance", getBankBalance())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
