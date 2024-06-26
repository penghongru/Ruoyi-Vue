package com.ruoyi.business.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 我司收款账户对象 jiayuhua_receive_account
 *
 * @author hongru
 * @date 2024-06-26
 */
@ApiModel(value = "我司收款账户")
public class ReceiveAccount extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "收款账户ID")
    private Long receiveAccountId;

    @Excel(name = "收款账户")
    @ApiModelProperty(value = "收款账户")
    private String account;

    @Excel(name = "账户名称")
    @ApiModelProperty(value = "账户名称")
    private String accountName;

    @Excel(name = "账户全称")
    @ApiModelProperty(value = "账户全称")
    private String fullName;

    @Excel(name = "开户行")
    @ApiModelProperty(value = "开户行")
    private String openBank;

    @Excel(name = "当前金额")
    @ApiModelProperty(value = "当前金额")
    private Double amount;

    public void setReceiveAccountId(Long receiveAccountId) {
        this.receiveAccountId = receiveAccountId;
    }

    public Long getReceiveAccountId() {
        return receiveAccountId;
    }
    public void setAccount(String account) {
        this.account = account;
    }

    public String getAccount() {
        return account;
    }
    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountName() {
        return accountName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getFullName() {
        return fullName;
    }
    public void setOpenBank(String openBank) {
        this.openBank = openBank;
    }

    public String getOpenBank() {
        return openBank;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("receiveAccountId", getReceiveAccountId())
                .append("account", getAccount())
                .append("accountName", getAccountName())
                .append("fullName", getFullName())
                .append("openBank", getOpenBank())
                .append("amount", getAmount())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
