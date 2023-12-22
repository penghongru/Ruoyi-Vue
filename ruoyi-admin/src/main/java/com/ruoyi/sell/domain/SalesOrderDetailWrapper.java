package com.ruoyi.sell.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.transport.domain.ContainerWrapper;
import com.ruoyi.transport.domain.ShipPackageWrapper;

import java.util.List;

public class SalesOrderDetailWrapper extends SalesOrderDetail implements AppendixWrapper {


    private SalesOrderWrapper salesOrderInfo;
    private ContainerWrapper shipPackageInfo;

    public SalesOrderWrapper getSalesOrderInfo() {
        return salesOrderInfo;
    }

    public void setSalesOrderInfo(SalesOrderWrapper salesOrderInfo) {
        this.salesOrderInfo = salesOrderInfo;
    }

    public ContainerWrapper getShipPackageInfo() {
        return shipPackageInfo;
    }

    public void setShipPackageInfo(ContainerWrapper shipPackageInfo) {
        this.shipPackageInfo = shipPackageInfo;
    }
}
