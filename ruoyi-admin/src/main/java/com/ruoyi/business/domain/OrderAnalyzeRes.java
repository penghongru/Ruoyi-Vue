package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.order.domain.Order;
import io.swagger.annotations.ApiModelProperty;

public class OrderAnalyzeRes {


    @Excel(name = "店铺名称", width = 30)
    @ApiModelProperty(value = "店铺名称")
    private String storeName;

    @Excel(name = "sku", width = 30)
    @ApiModelProperty(value = "sku")
    private String sku;
    @Excel(name = "店铺SKU", width = 30)
    @ApiModelProperty(value = "店铺SKU")
    private String storeSku;

    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "交货日期")
    private String deliveryDate;

    @Excel(name = "订单数量")
    private Long orderCount;
    @Excel(name = "出库数量")
    private Long unFinishCount;
    @Excel(name = "未完成订单数量")
    private Long preOutCount;

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getStoreSku() {
        return storeSku;
    }

    public void setStoreSku(String storeSku) {
        this.storeSku = storeSku;
    }

    public Long getOrderCount() {
        return orderCount;
    }

    public void setOrderCount(Long orderCount) {
        this.orderCount = orderCount;
    }

    public Long getPreOutCount() {
        return preOutCount;
    }

    public void setPreOutCount(Long preOutCount) {
        this.preOutCount = preOutCount;
    }

    public Long getUnFinishCount() {
        return unFinishCount;
    }

    public void setUnFinishCount(Long unFinishCount) {
        this.unFinishCount = unFinishCount;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }
}
