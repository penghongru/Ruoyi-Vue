package com.ruoyi.business.domain;

import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.order.domain.OrderDetail;

public class BusinessStatisticsRes extends OrderDetail {
    private double orderCount;
    private double purchaseCount;
    private double stockCount;

    public BusinessStatisticsRes() {
    }

    public BusinessStatisticsRes(OrderDetail orderDetail) {
        BeanUtils.copyProperties(orderDetail, this);
    }

    public double getOrderCount() {
        return orderCount;
    }

    public void setOrderCount(double orderCount) {
        this.orderCount = orderCount;
    }

    public double getPurchaseCount() {
        return purchaseCount;
    }

    public void setPurchaseCount(double purchaseCount) {
        this.purchaseCount = purchaseCount;
    }

    public double getStockCount() {
        return stockCount;
    }

    public void setStockCount(double stockCount) {
        this.stockCount = stockCount;
    }
}
