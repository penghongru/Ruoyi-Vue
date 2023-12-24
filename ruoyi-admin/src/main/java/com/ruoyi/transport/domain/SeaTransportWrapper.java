package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;

import java.util.List;

public class SeaTransportWrapper extends SeaTransport implements AppendixWrapper {

    private PurchaseOrderWrapper purchaseOrderInfo;
    private CompanyWrapper shipCompanyInfo;
    private CompanyWrapper startPortInfo;
    private CompanyWrapper targetPortInfo;
    private SysUser principalInfo;
    private List<Container> packageList;
    private double cost = 0.0;
    private double transportCost = 0.0;
    private double packageCost = 0.0;
    private double sales = 0.0;
    private double profit = 0.0;


    public double getSales() {
        return sales;
    }

    public void setSales(double sales) {
        this.sales = sales;
    }

    public double getProfit() {
        return profit;
    }

    public void setProfit(double profit) {
        this.profit = profit;
    }

    public PurchaseOrderWrapper getPurchaseOrderInfo() {
        return purchaseOrderInfo;
    }

    public void setPurchaseOrderInfo(PurchaseOrderWrapper purchaseOrderInfo) {
        this.purchaseOrderInfo = purchaseOrderInfo;
    }

    public CompanyWrapper getShipCompanyInfo() {
        return shipCompanyInfo;
    }

    public void setShipCompanyInfo(CompanyWrapper shipCompanyInfo) {
        this.shipCompanyInfo = shipCompanyInfo;
    }

    public CompanyWrapper getStartPortInfo() {
        return startPortInfo;
    }

    public void setStartPortInfo(CompanyWrapper startPortInfo) {
        this.startPortInfo = startPortInfo;
    }

    public CompanyWrapper getTargetPortInfo() {
        return targetPortInfo;
    }

    public void setTargetPortInfo(CompanyWrapper targetPortInfo) {
        this.targetPortInfo = targetPortInfo;
    }

    public SysUser getPrincipalInfo() {
        return principalInfo;
    }

    public void setPrincipalInfo(SysUser principalInfo) {
        this.principalInfo = principalInfo;
    }

    public List<Container> getPackageList() {
        return packageList;
    }

    public void setPackageList(List<Container> packageList) {
        this.packageList = packageList;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getPackageCost() {
        return packageCost;
    }

    public void setPackageCost(double packageCost) {
        this.packageCost = packageCost;
    }

    public double getTransportCost() {
        return transportCost;
    }

    public void setTransportCost(double transportCost) {
        this.transportCost = transportCost;
    }
}
