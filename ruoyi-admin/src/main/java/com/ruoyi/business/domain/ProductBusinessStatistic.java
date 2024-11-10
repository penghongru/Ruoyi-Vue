package com.ruoyi.business.domain;

import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.order.domain.OrderDetail;

public class ProductBusinessStatistic extends Product {
    private Integer orderCount;
    private Integer preOutCount;
    private Integer purchaseCount;
    private Integer preInCount;
    private Integer stockCount;

    public ProductBusinessStatistic() {
    }

    public Integer getPreOutCount() {
        return preOutCount;
    }

    public void setPreOutCount(Integer preOutCount) {
        this.preOutCount = preOutCount;
    }

    public Integer getPreInCount() {
        return preInCount;
    }

    public void setPreInCount(Integer preInCount) {
        this.preInCount = preInCount;
    }

    public ProductBusinessStatistic(OrderDetail orderDetail) {
        BeanUtils.copyProperties(orderDetail, this);
    }

    public Integer getOrderCount() {
        return orderCount;
    }

    public void setOrderCount(Integer orderCount) {
        this.orderCount = orderCount;
    }

    public Integer getPurchaseCount() {
        return purchaseCount;
    }

    public void setPurchaseCount(Integer purchaseCount) {
        this.purchaseCount = purchaseCount;
    }

    public Integer getStockCount() {
        return stockCount;
    }

    public void setStockCount(Integer stockCount) {
        this.stockCount = stockCount;
    }
}
