package com.ruoyi.store.domain;

import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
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
    private List<RelOutboundStorageWrapper> relStorageList;
    private List<StoreStorageWrapper> storeStorageList;
    private double sieveFeeCost;
    private double weighingFeeCost;
    private double packageFeeCost;
    private double overFeeCost;
    private double rentCost;
    private double trailerCost;
    private double cost;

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

    public List<RelOutboundStorageWrapper> getRelStorageList() {
        return relStorageList;
    }

    public void setRelStorageList(List<RelOutboundStorageWrapper> relStorageList) {
        this.relStorageList = relStorageList;
    }

    public double getSieveFeeCost() {
        return sieveFeeCost;
    }

    public void setSieveFeeCost(double sieveFeeCost) {
        this.sieveFeeCost = sieveFeeCost;
    }

    public double getWeighingFeeCost() {
        return weighingFeeCost;
    }

    public void setWeighingFeeCost(double weighingFeeCost) {
        this.weighingFeeCost = weighingFeeCost;
    }

    public double getPackageFeeCost() {
        return packageFeeCost;
    }

    public void setPackageFeeCost(double packageFeeCost) {
        this.packageFeeCost = packageFeeCost;
    }

    public double getOverFeeCost() {
        return overFeeCost;
    }

    public void setOverFeeCost(double overFeeCost) {
        this.overFeeCost = overFeeCost;
    }

    public double getRentCost() {
        return rentCost;
    }

    public void setRentCost(double rentCost) {
        this.rentCost = rentCost;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getTrailerCost() {
        return trailerCost;
    }

    public void setTrailerCost(double trailerCost) {
        this.trailerCost = trailerCost;
    }

    public List<StoreStorageWrapper> getStoreStorageList() {
        return storeStorageList;
    }

    public void setStoreStorageList(List<StoreStorageWrapper> storeStorageList) {
        this.storeStorageList = storeStorageList;
    }
}
