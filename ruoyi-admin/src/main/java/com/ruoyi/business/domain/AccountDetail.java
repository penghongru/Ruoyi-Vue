package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 账户明细对象 jiayuhua_account_detail
 *
 * @author hongru
 * @date 2024-05-15
 */
@ApiModel(value = "账户明细")
public class AccountDetail extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "账户明细ID")
    private Long accountDetailId;

    @Excel(name = "流水类型: 0-收款;1-付款")
    @ApiModelProperty(value = "流水类型: 0-收款;1-付款")
    private String detailType;

    @Excel(name = "收款/付款单id")
    @ApiModelProperty(value = "收款/付款单id")
    private Long billId;

    @Excel(name = "付款账户")
    @ApiModelProperty(value = "付款账户")
    private String paymentAccount;

    @Excel(name = "付款账户名称")
    @ApiModelProperty(value = "付款账户名称")
    private String paymentName;

    @Excel(name = "收款账户")
    @ApiModelProperty(value = "收款账户")
    private String receiveAccount;

    @Excel(name = "收款账户名称")
    @ApiModelProperty(value = "收款账户名称")
    private String receiveName;

    @Excel(name = "金额")
    @ApiModelProperty(value = "金额")
    private Long amount;

    @Excel(name = "当前账户余额")
    @ApiModelProperty(value = "当前账户余额")
    private Double currentBalance;

    public void setAccountDetailId(Long accountDetailId) {
        this.accountDetailId = accountDetailId;
    }

    public Long getAccountDetailId() {
        return accountDetailId;
    }
    public void setDetailType(String detailType) {
        this.detailType = detailType;
    }

    public String getDetailType() {
        return detailType;
    }
    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public Long getBillId() {
        return billId;
    }
    public void setPaymentAccount(String paymentAccount) {
        this.paymentAccount = paymentAccount;
    }

    public String getPaymentAccount() {
        return paymentAccount;
    }
    public void setPaymentName(String paymentName) {
        this.paymentName = paymentName;
    }

    public String getPaymentName() {
        return paymentName;
    }
    public void setReceiveAccount(String receiveAccount) {
        this.receiveAccount = receiveAccount;
    }

    public String getReceiveAccount() {
        return receiveAccount;
    }
    public void setReceiveName(String receiveName) {
        this.receiveName = receiveName;
    }

    public String getReceiveName() {
        return receiveName;
    }
    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public Long getAmount() {
        return amount;
    }
    public void setCurrentBalance(Double currentBalance) {
        this.currentBalance = currentBalance;
    }

    public Double getCurrentBalance() {
        return currentBalance;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("accountDetailId", getAccountDetailId())
                .append("detailType", getDetailType())
                .append("billId", getBillId())
                .append("paymentAccount", getPaymentAccount())
                .append("paymentName", getPaymentName())
                .append("receiveAccount", getReceiveAccount())
                .append("receiveName", getReceiveName())
                .append("amount", getAmount())
                .append("currentBalance", getCurrentBalance())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
