package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.sell.domain.SalesOrderWrapper;
import com.ruoyi.store.domain.StoreUnitWrapper;

import java.util.List;

public class LandTransportWrapper extends LandTransport implements AppendixWrapper {

    private PurchaseOrderWrapper purchaseOrderInfo;
    private SalesOrderWrapper salesOrderInfo;
    private CompanyWrapper fleetInfo;
    private Container containerInfo;
    private SysUser principalInfo;
    private CompanyWrapper startPortInfo;
    private CompanyWrapper startStoreInfo;
    private CompanyWrapper targetPortInfo;
    private CompanyWrapper targetStoreInfo;

    public PurchaseOrderWrapper getPurchaseOrderInfo() {
        return purchaseOrderInfo;
    }

    public void setPurchaseOrderInfo(PurchaseOrderWrapper purchaseOrderInfo) {
        this.purchaseOrderInfo = purchaseOrderInfo;
    }

    public SalesOrderWrapper getSalesOrderInfo() {
        return salesOrderInfo;
    }

    public void setSalesOrderInfo(SalesOrderWrapper salesOrderInfo) {
        this.salesOrderInfo = salesOrderInfo;
    }

    public CompanyWrapper getFleetInfo() {
        return fleetInfo;
    }

    public void setFleetInfo(CompanyWrapper fleetInfo) {
        this.fleetInfo = fleetInfo;
    }

    public Container getContainerInfo() {
        return containerInfo;
    }

    public void setContainerInfo(Container containerInfo) {
        this.containerInfo = containerInfo;
    }

    public SysUser getPrincipalInfo() {
        return principalInfo;
    }

    public void setPrincipalInfo(SysUser principalInfo) {
        this.principalInfo = principalInfo;
    }

    public CompanyWrapper getStartPortInfo() {
        return startPortInfo;
    }

    public void setStartPortInfo(CompanyWrapper startPortInfo) {
        this.startPortInfo = startPortInfo;
    }

    public CompanyWrapper getStartStoreInfo() {
        return startStoreInfo;
    }

    public void setStartStoreInfo(CompanyWrapper startStoreInfo) {
        this.startStoreInfo = startStoreInfo;
    }

    public CompanyWrapper getTargetPortInfo() {
        return targetPortInfo;
    }

    public void setTargetPortInfo(CompanyWrapper targetPortInfo) {
        this.targetPortInfo = targetPortInfo;
    }

    public CompanyWrapper getTargetStoreInfo() {
        return targetStoreInfo;
    }

    public void setTargetStoreInfo(CompanyWrapper targetStoreInfo) {
        this.targetStoreInfo = targetStoreInfo;
    }
}
