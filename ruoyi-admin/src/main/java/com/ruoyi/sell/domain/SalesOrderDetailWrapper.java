package com.ruoyi.sell.domain;

import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.transport.domain.ContainerWrapper;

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
