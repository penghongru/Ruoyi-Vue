package com.ruoyi.sell.domain;

/**
 *  销售单详情账本
 */
public class SalesOrderDetailLedger {
    /**
     *  总成本
     */
    private double cost;

    /**
     * 采购成本(出库入库)
     */
    private double purchaseCost;

    /**
     * 出库成本
     */
    private double outboundCost;

    /**
     * 入库成本
     */
    private double storageCost;

    /**
     * 运输成本(海运/陆运)
     */
    private double transportCost;

    /**
     * 销售成本
     */
    private double salesCost;

    /**
     * 销售货款
     */
    private double sales;

    /**
     * 利润
     */
    private double profit;

    public double getOutboundCost() {
        return outboundCost;
    }

    public void setOutboundCost(double outboundCost) {
        this.outboundCost = outboundCost;
    }

    public double getStorageCost() {
        return storageCost;
    }

    public void setStorageCost(double storageCost) {
        this.storageCost = storageCost;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getPurchaseCost() {
        return purchaseCost;
    }

    public void setPurchaseCost(double purchaseCost) {
        this.purchaseCost = purchaseCost;
    }

    public double getTransportCost() {
        return transportCost;
    }

    public void setTransportCost(double transportCost) {
        this.transportCost = transportCost;
    }

    public double getSalesCost() {
        return salesCost;
    }

    public void setSalesCost(double salesCost) {
        this.salesCost = salesCost;
    }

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
}
