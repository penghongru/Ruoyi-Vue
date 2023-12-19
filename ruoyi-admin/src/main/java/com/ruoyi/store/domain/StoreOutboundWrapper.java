package com.ruoyi.store.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.sell.domain.SalesOrderWrapper;

import java.util.List;

public class StoreOutboundWrapper extends StoreOutbound implements AppendixWrapper {

    public StoreOutboundWrapper() {
    }

    private SalesOrderWrapper salesOrderInfo;
    private PurchaseOrderWrapper purchaseOrderInfo;
    private SysUser principalInfo;
    private CompanyWrapper storeUnitInfo;
    private Product productInfo;
    private SysUser gibberellaPrincipalInfo;
    private List<Long> relStorageIds;
    private List<StoreStorageWrapper> relStorageList;

    public PurchaseOrderWrapper getPurchaseOrderInfo() {
        return purchaseOrderInfo;
    }

    public void setPurchaseOrderInfo(PurchaseOrderWrapper purchaseOrderInfo) {
        this.purchaseOrderInfo = purchaseOrderInfo;
    }

    public SysUser getPrincipalInfo() {
        return principalInfo;
    }

    public void setPrincipalInfo(SysUser principalInfo) {
        this.principalInfo = principalInfo;
    }

    public CompanyWrapper getStoreUnitInfo() {
        return storeUnitInfo;
    }

    public void setStoreUnitInfo(CompanyWrapper storeUnitInfo) {
        this.storeUnitInfo = storeUnitInfo;
    }

    public SalesOrderWrapper getSalesOrderInfo() {
        return salesOrderInfo;
    }

    public void setSalesOrderInfo(SalesOrderWrapper salesOrderInfo) {
        this.salesOrderInfo = salesOrderInfo;
    }

    public Product getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(Product productInfo) {
        this.productInfo = productInfo;
    }

    public SysUser getGibberellaPrincipalInfo() {
        return gibberellaPrincipalInfo;
    }

    public void setGibberellaPrincipalInfo(SysUser gibberellaPrincipalInfo) {
        this.gibberellaPrincipalInfo = gibberellaPrincipalInfo;
    }

    public List<Long> getRelStorageIds() {
        return relStorageIds;
    }

    public void setRelStorageIds(List<Long> relStorageIds) {
        this.relStorageIds = relStorageIds;
    }

    public List<StoreStorageWrapper> getRelStorageList() {
        return relStorageList;
    }

    public void setRelStorageList(List<StoreStorageWrapper> relStorageList) {
        this.relStorageList = relStorageList;
    }
}
