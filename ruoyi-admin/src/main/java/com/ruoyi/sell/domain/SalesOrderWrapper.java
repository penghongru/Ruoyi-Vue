package com.ruoyi.sell.domain;

import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;

public class SalesOrderWrapper extends SalesOrder implements AppendixWrapper {

    private CompanyWrapper customerInfo;
    private Product productInfo;
    private CompanyWrapper deliveryPortInfo;
    private SysUser principalInfo;

    public SysUser getPrincipalInfo() {
        return principalInfo;
    }

    public void setPrincipalInfo(SysUser principalInfo) {
        this.principalInfo = principalInfo;
    }

    public CompanyWrapper getCustomerInfo() {
        return customerInfo;
    }

    public void setCustomerInfo(CompanyWrapper customerInfo) {
        this.customerInfo = customerInfo;
    }

    public Product getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(Product productInfo) {
        this.productInfo = productInfo;
    }

    public CompanyWrapper getDeliveryPortInfo() {
        return deliveryPortInfo;
    }

    public void setDeliveryPortInfo(CompanyWrapper deliveryPortInfo) {
        this.deliveryPortInfo = deliveryPortInfo;
    }
}
