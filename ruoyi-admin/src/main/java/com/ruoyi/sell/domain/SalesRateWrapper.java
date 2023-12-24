package com.ruoyi.sell.domain;

import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;

public class SalesRateWrapper extends SalesRate implements AppendixWrapper {

    private SalesOrderWrapper salesOrderInfo;
    private CompanyWrapper customerInfo;
    private SysUser evaluateInfo;

    public CompanyWrapper getCustomerInfo() {
        return customerInfo;
    }

    public void setCustomerInfo(CompanyWrapper customerInfo) {
        this.customerInfo = customerInfo;
    }

    public SalesOrderWrapper getSalesOrderInfo() {
        return salesOrderInfo;
    }

    public void setSalesOrderInfo(SalesOrderWrapper salesOrderInfo) {
        this.salesOrderInfo = salesOrderInfo;
    }

    public SysUser getEvaluateInfo() {
        return evaluateInfo;
    }

    public void setEvaluateInfo(SysUser evaluateInfo) {
        this.evaluateInfo = evaluateInfo;
    }
}
