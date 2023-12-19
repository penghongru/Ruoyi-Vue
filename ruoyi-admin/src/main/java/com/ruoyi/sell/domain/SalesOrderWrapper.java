package com.ruoyi.sell.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.transport.domain.ShipCompanyWrapper;
import com.ruoyi.transport.domain.ShipOrder;

import java.util.List;

public class SalesOrderWrapper extends SalesOrder implements AppendixWrapper {

    private CompanyWrapper customerInfo;
    private Product productInfo;
    private PortWrapper deliveryPortInfo;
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

    public PortWrapper getDeliveryPortInfo() {
        return deliveryPortInfo;
    }

    public void setDeliveryPortInfo(PortWrapper deliveryPortInfo) {
        this.deliveryPortInfo = deliveryPortInfo;
    }
}
