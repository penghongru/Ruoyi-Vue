package com.ruoyi.finance.domain;

import com.ruoyi.basic.service.impl.AppendixWrapper;

/**
 * 我司收款账户对象 jiayuhua_company_receive_account
 *
 * @author hongru
 * @date 2023-12-18
 */
public class ReceiveAccountDetailWrapper extends ReceiveAccountDetail implements AppendixWrapper {

    private CompanyReceiveAccount accountInfo;

    private PaymentBillWrapper paymentBillInfo;

    private ReceiveBillWrapper receiveBillInfo;

    public CompanyReceiveAccount getAccountInfo() {
        return accountInfo;
    }

    public void setAccountInfo(CompanyReceiveAccount accountInfo) {
        this.accountInfo = accountInfo;
    }

    public PaymentBillWrapper getPaymentBillInfo() {
        return paymentBillInfo;
    }

    public void setPaymentBillInfo(PaymentBillWrapper paymentBillInfo) {
        this.paymentBillInfo = paymentBillInfo;
    }

    public ReceiveBillWrapper getReceiveBillInfo() {
        return receiveBillInfo;
    }

    public void setReceiveBillInfo(ReceiveBillWrapper receiveBillInfo) {
        this.receiveBillInfo = receiveBillInfo;
    }
}
