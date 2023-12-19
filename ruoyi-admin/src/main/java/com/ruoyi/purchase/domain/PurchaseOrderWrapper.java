package com.ruoyi.purchase.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class PurchaseOrderWrapper extends PurchaseOrder implements AppendixWrapper {

    public PurchaseOrderWrapper() {
    }

    private CompanyWrapper supplierInfo;
    private SysUser principalInfo;
    private Product productInfo;
    private List<FinanceAgreementWrapper> financeAgreementList;
    private double productCost;
    private double interestCost;
    private double rentCost;
    private double profitCost;
    private double storeCost;
    private double cost;

    public SysUser getPrincipalInfo() {
        return principalInfo;
    }

    public void setPrincipalInfo(SysUser principalInfo) {
        this.principalInfo = principalInfo;
    }

    public CompanyWrapper getSupplierInfo() {
        return supplierInfo;
    }

    public void setSupplierInfo(CompanyWrapper supplierInfo) {
        this.supplierInfo = supplierInfo;
    }

    public Product getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(Product productInfo) {
        this.productInfo = productInfo;
    }

    public List<FinanceAgreementWrapper> getFinanceAgreementList() {
        return financeAgreementList;
    }

    public void setFinanceAgreementList(List<FinanceAgreementWrapper> financeAgreementList) {
        this.financeAgreementList = financeAgreementList;
    }

    public double getProductCost() {
        return productCost;
    }

    public void setProductCost(double productCost) {
        this.productCost = productCost;
    }

    public double getInterestCost() {
        return interestCost;
    }

    public void setInterestCost(double interestCost) {
        this.interestCost = interestCost;
    }

    public double getRentCost() {
        return rentCost;
    }

    public void setRentCost(double rentCost) {
        this.rentCost = rentCost;
    }

    public double getProfitCost() {
        return profitCost;
    }

    public void setProfitCost(double profitCost) {
        this.profitCost = profitCost;
    }

    public double getStoreCost() {
        return storeCost;
    }

    public void setStoreCost(double storeCost) {
        this.storeCost = storeCost;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }
}
