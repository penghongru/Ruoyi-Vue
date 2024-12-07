package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.order.domain.Order;
import io.swagger.annotations.ApiModelProperty;

public class OrderAnalyzeRes extends Order {


    @Excel(name = "sku")
    @ApiModelProperty(value = "sku")
    private String sku;
    @Excel(name = "店铺SKU")
    @ApiModelProperty(value = "店铺SKU")
    private String storeSku;

    @Excel(name = "商品编号")
    @ApiModelProperty(value = "商品编号")
    private String productNo;

    @Excel(name = "正规JAN")
    @ApiModelProperty(value = "正规JAN")
    private String jan;

    @Excel(name = "交货日期")
    @ApiModelProperty(value = "交货日期")
    private String deliveryDate;

    @Excel(name = "订单数量")
    private Long orderCount;
    @Excel(name = "出库数量")
    private Long preOutCount;
    @Excel(name = "未完成数量")
    private Long unFinishCount;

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

    public String getProductNo() {
        return productNo;
    }

    public void setProductNo(String productNo) {
        this.productNo = productNo;
    }

    public String getJan() {
        return jan;
    }

    public void setJan(String jan) {
        this.jan = jan;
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
}
