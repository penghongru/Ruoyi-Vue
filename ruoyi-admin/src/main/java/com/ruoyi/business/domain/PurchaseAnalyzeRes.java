package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.order.domain.Purchase;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

public class PurchaseAnalyzeRes extends Purchase {


    @Excel(name = "sku")
    @ApiModelProperty(value = "sku")
    private String sku;
    @Excel(name = "店铺SKU")
    @ApiModelProperty(value = "店铺SKU")
    private String storeSku;

    @Excel(name = "商品编号")
    @ApiModelProperty(value = "商品编号")
    private String productNo;
    @Excel(name = "发货日期")
    @ApiModelProperty(value = "发货日期")
    private Date deliveryDate;

    @Excel(name = "正规JAN")
    @ApiModelProperty(value = "正规JAN")
    private String jan;

    @Excel(name = "采购单数量")
    private Integer purchaseCount;
    @Excel(name = "待入库数量")
    private Integer preInCount;
    @Excel(name = "未完成采购数量")
    private Integer unFinishCount;
    @Excel(name = "未完成订单数量")
    private Integer unFinishOrderCount;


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

    public Integer getPurchaseCount() {
        return purchaseCount;
    }

    public void setPurchaseCount(Integer purchaseCount) {
        this.purchaseCount = purchaseCount;
    }

    public Integer getUnFinishCount() {
        return unFinishCount;
    }

    public void setUnFinishCount(Integer unFinishCount) {
        this.unFinishCount = unFinishCount;
    }

    public Integer getUnFinishOrderCount() {
        return unFinishOrderCount;
    }

    public void setUnFinishOrderCount(Integer unFinishOrderCount) {
        this.unFinishOrderCount = unFinishOrderCount;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Integer getPreInCount() {
        return preInCount;
    }

    public void setPreInCount(Integer preInCount) {
        this.preInCount = preInCount;
    }
}
