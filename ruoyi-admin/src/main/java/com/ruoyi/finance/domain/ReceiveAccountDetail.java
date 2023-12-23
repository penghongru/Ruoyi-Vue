package com.ruoyi.finance.domain;

import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 账户明细对象 jiayuhua_receive_account_detail
 *
 * @author hongru
 * @date 2023-12-23
 */
public class ReceiveAccountDetail extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 账户id */
    @Excel(name = "账户id")
    private Long accountId;

    /** 付款单id */
    @Excel(name = "付款单id")
    private Long paymentId;

    /** 付款单id */
    @Excel(name = "付款单id")
    private Long receiveId;

    /** 明细说明 */
    @Excel(name = "明细说明")
    private String receiveTitle;

    /** 收款金额 */
    @Excel(name = "收款金额")
    private String receive;

    /** 付款金额 */
    @Excel(name = "付款金额")
    private String payment;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setAccountId(Long accountId){
        this.accountId = accountId;
    }

    public Long getAccountId(){
        return accountId;
    }
    public void setPaymentId(Long paymentId){
        this.paymentId = paymentId;
    }

    public Long getPaymentId(){
        return paymentId;
    }
    public void setReceiveId(Long receiveId){
        this.receiveId = receiveId;
    }

    public Long getReceiveId(){
        return receiveId;
    }
    public void setReceiveTitle(String receiveTitle){
        this.receiveTitle = receiveTitle;
    }

    public String getReceiveTitle(){
        return receiveTitle;
    }
    public void setReceive(String receive){
        this.receive = receive;
    }

    public String getReceive(){
        return receive;
    }
    public void setPayment(String payment){
        this.payment = payment;
    }

    public String getPayment(){
        return payment;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("accountId", getAccountId())
                .append("paymentId", getPaymentId())
                .append("receiveId", getReceiveId())
                .append("receiveTitle", getReceiveTitle())
                .append("receive", getReceive())
                .append("payment", getPayment())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
