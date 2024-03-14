package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 账户明细对象 jiayuhua_account_detail
 *
 * @author hongru
 * @date 2024-03-14
 */
@ApiModel(value = "账户明细")
public class AccountDetail extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "账户明细ID")
    private Long accountDetailId;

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

    public Long getAccountDetailId() {
        return accountDetailId;
    }

    public void setAccountDetailId(Long accountDetailId) {
        this.accountDetailId = accountDetailId;
    }

    public String getPaymentAccount() {
        return paymentAccount;
    }

    public void setPaymentAccount(String paymentAccount) {
        this.paymentAccount = paymentAccount;
    }

    public String getPaymentName() {
        return paymentName;
    }

    public void setPaymentName(String paymentName) {
        this.paymentName = paymentName;
    }

    public String getReceiveAccount() {
        return receiveAccount;
    }

    public void setReceiveAccount(String receiveAccount) {
        this.receiveAccount = receiveAccount;
    }

    public String getReceiveName() {
        return receiveName;
    }

    public void setReceiveName(String receiveName) {
        this.receiveName = receiveName;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("accountDetailId", getAccountDetailId())
                .append("paymentAccount", getPaymentAccount())
                .append("paymentName", getPaymentName())
                .append("receiveAccount", getReceiveAccount())
                .append("receiveName", getReceiveName())
                .append("amount", getAmount())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
