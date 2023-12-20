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
import com.ruoyi.transport.domain.FleetWrapper;

import java.util.List;

public class StoreStorageWrapper extends StoreStorage implements AppendixWrapper {

    public StoreStorageWrapper() {
    }

    private SysUser gibberellaPrincipalInfo;
    private Product productInfo;
    private CompanyWrapper fleetInfo;
    private SalesOrderWrapper salesOrderInfo;
    private PurchaseOrderWrapper purchaseOrderInfo;
    private SysUser principalInfo;
    private CompanyWrapper storeUnitInfo;
    private List<StoreOutbound> relStoreOutboundList;
    private long outboundId;
    private long count;
    private Long stock;
    private double poundFeeCost;
    private double sieveFeeCost;
    private double cost;

    public CompanyWrapper getStoreUnitInfo() {
        return storeUnitInfo;
    }

    public void setStoreUnitInfo(CompanyWrapper storeUnitInfo) {
        this.storeUnitInfo = storeUnitInfo;
    }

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

    public SysUser getGibberellaPrincipalInfo() {
        return gibberellaPrincipalInfo;
    }

    public void setGibberellaPrincipalInfo(SysUser gibberellaPrincipalInfo) {
        this.gibberellaPrincipalInfo = gibberellaPrincipalInfo;
    }

    public Product getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(Product productInfo) {
        this.productInfo = productInfo;
    }

    public CompanyWrapper getFleetInfo() {
        return fleetInfo;
    }

    public void setFleetInfo(CompanyWrapper fleetInfo) {
        this.fleetInfo = fleetInfo;
    }

    public SalesOrderWrapper getSalesOrderInfo() {
        return salesOrderInfo;
    }

    public void setSalesOrderInfo(SalesOrderWrapper salesOrderInfo) {
        this.salesOrderInfo = salesOrderInfo;
    }

    public List<StoreOutbound> getRelStoreOutboundList() {
        return relStoreOutboundList;
    }

    public void setRelStoreOutboundList(List<StoreOutbound> relStoreOutboundList) {
        this.relStoreOutboundList = relStoreOutboundList;
    }

    public Long getStock() {
        return stock;
    }

    public void setStock(Long stock) {
        this.stock = stock;
    }

    public double getPoundFeeCost() {
        return poundFeeCost;
    }

    public void setPoundFeeCost(double poundFeeCost) {
        this.poundFeeCost = poundFeeCost;
    }

    public double getSieveFeeCost() {
        return sieveFeeCost;
    }

    public void setSieveFeeCost(double sieveFeeCost) {
        this.sieveFeeCost = sieveFeeCost;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public long getOutboundId() {
        return outboundId;
    }

    public void setOutboundId(long outboundId) {
        this.outboundId = outboundId;
    }
}
