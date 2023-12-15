package com.ruoyi.purchase.domain;

public class PurchaseOrderCost {

    /**
     *总成本
     */
    public double total = 0.0;

    /**
     * 采购货款
     */
    public double purchaseProduct = 0.0;

    /**
     *采购商品单位总数
     */
    public double purchaseProductCount = 0.0;

    /**
     * 融资利息
     */
    public double financeInterest = 0.0;

    /**
     * 融资利润
     */
    public double financeProfit = 0.0;

    /**
     * 融资租金
     */
    public double financeRent = 0.0;

    /**
     * 融资仓储
     */
    public double financeStorage = 0.0;

    /**
     * 融资费用(ext)
     */
    public double financeExt = 0.0;

    /**
     * 仓储超期费用
     */
    public double storeOver = 0.0;

    /**
     * 仓储租金
     */
    public double storeRent = 0.0;

    /**
     * 仓储装箱费用
     */
    public double storePackage = 0.0;

    /**
     * 仓储过磅费用
     */
    public double storeWeight = 0.0;

    /**
     * 仓储拖车费用
     */
    public double storeTrail = 0.0;

    /**
     * 海运费用
     */
    public double transportSea = 0.0;

    /**
     * 汽运费用
     */
    public double transportTruck = 0.0;

    /**
     * 港杂费用
     */
    public double transportPortCharge = 0.0;

    /**
     * 打单费用
     */
    public double transportBill = 0.0;

    /**
     * 开票费用
     */
    public double transportOrder = 0.0;

    /**
     * 保险费用
     */
    public double transportInsurance = 0.0;

    /**
     * 租金费用
     */
    public double transportRent = 0.0;

    /**
     * 过磅费用
     */
    public double transportOutPoundFee = 0.0;

    /**
     * 仓储费用
     */
    public double transportStore = 0.0;

    /**
     * 铁路运输费用
     */
    public double transportRail = 0.0;

    /**
     * 利息费用
     */
    public double transportInterest = 0.0;

    /**
     * 异常处理费用
     */
    public double exceptionDeal = 0.0;

    /**
     * 陆运拖车费用
     */
    public double transportLandTrailer = 0.0;


    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getPurchaseProduct() {
        return purchaseProduct;
    }

    public void setPurchaseProduct(double purchaseProduct) {
        this.purchaseProduct = purchaseProduct;
    }

    public double getPurchaseProductCount() {
        return purchaseProductCount;
    }

    public void setPurchaseProductCount(double purchaseProductCount) {
        this.purchaseProductCount = purchaseProductCount;
    }

    public double getFinanceInterest() {
        return financeInterest;
    }

    public void setFinanceInterest(double financeInterest) {
        this.financeInterest = financeInterest;
    }

    public double getFinanceProfit() {
        return financeProfit;
    }

    public void setFinanceProfit(double financeProfit) {
        this.financeProfit = financeProfit;
    }

    public double getFinanceRent() {
        return financeRent;
    }

    public void setFinanceRent(double financeRent) {
        this.financeRent = financeRent;
    }

    public double getFinanceExt() {
        return financeExt;
    }

    public void setFinanceExt(double financeExt) {
        this.financeExt = financeExt;
    }

    public double getFinanceStorage() {
        return financeStorage;
    }

    public void setFinanceStorage(double financeStorage) {
        this.financeStorage = financeStorage;
    }

    public double getStoreOver() {
        return storeOver;
    }

    public void setStoreOver(double storeOver) {
        this.storeOver = storeOver;
    }

    public double getStoreRent() {
        return storeRent;
    }

    public void setStoreRent(double storeRent) {
        this.storeRent = storeRent;
    }

    public double getStorePackage() {
        return storePackage;
    }

    public void setStorePackage(double storePackage) {
        this.storePackage = storePackage;
    }

    public double getStoreWeight() {
        return storeWeight;
    }

    public void setStoreWeight(double storeWeight) {
        this.storeWeight = storeWeight;
    }

    public double getStoreTrail() {
        return storeTrail;
    }

    public void setStoreTrail(double storeTrail) {
        this.storeTrail = storeTrail;
    }
}
