package com.ruoyi.finance.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.sell.domain.SalesOrderWrapper;
import com.ruoyi.transport.domain.ShipOrderWrapper;

import java.util.List;

/**
 * 我司收款账户对象 jiayuhua_company_receive_account
 *
 * @author hongru
 * @date 2023-12-18
 */
public class ReceiveBillWrapper extends ReceiveBill implements AppendixWrapper {

    private SalesOrderWrapper salesOrderInfo;
    private CompanyReceiveAccount companyReceiveAccountInfo;
    private double salesTotal;
    private String sourceNum;
    private String sourceCompanyName;


    public String getSourceNum() {
        return sourceNum;
    }

    public void setSourceNum(String sourceNum) {
        this.sourceNum = sourceNum;
    }

    public String getSourceCompanyName() {
        return sourceCompanyName;
    }

    public void setSourceCompanyName(String sourceCompanyName) {
        this.sourceCompanyName = sourceCompanyName;
    }

    public SalesOrderWrapper getSalesOrderInfo() {
        return salesOrderInfo;
    }

    public void setSalesOrderInfo(SalesOrderWrapper salesOrderInfo) {
        this.salesOrderInfo = salesOrderInfo;
    }

    public CompanyReceiveAccount getCompanyReceiveAccountInfo() {
        return companyReceiveAccountInfo;
    }

    public void setCompanyReceiveAccountInfo(CompanyReceiveAccount companyReceiveAccountInfo) {
        this.companyReceiveAccountInfo = companyReceiveAccountInfo;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    public void setSalesTotal(double salesTotal) {
        this.salesTotal = salesTotal;
    }
}
