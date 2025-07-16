package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

/**
 * 店铺待出库商品响应对象
 *
 * @author system
 */
@ApiModel("店铺待出库商品响应对象")
public class StorePendingOutboundRes {

    @Excel(name = "商品ID")
    @ApiModelProperty("商品ID")
    private Long productId;

    @Excel(name = "店铺SKU")
    @ApiModelProperty("店铺SKU")
    private String storeSku;

    @Excel(name = "SKU")
    @ApiModelProperty("SKU")
    private String sku;

    @Excel(name = "订单编号")
    @ApiModelProperty("订单编号")
    private String orderNo;

    @Excel(name = "商品编号")
    @ApiModelProperty("商品编号")
    private String productNo;

    @Excel(name = "JAN码")
    @ApiModelProperty("JAN码")
    private String jan;

    @Excel(name = "单价")
    @ApiModelProperty("单价")
    private Double unitPrice;

    @Excel(name = "待出库数量")
    @ApiModelProperty("待出库数量")
    private Double preOutCount;

    @Excel(name = "商品图片")
    @ApiModelProperty("商品图片")
    private String img;

    @Excel(name = "商品类别")
    @ApiModelProperty("商品类别")
    private String typeName;

    @Excel(name = "商品分类")
    @ApiModelProperty("商品分类")
    private String categoryName;

    @Excel(name = "年份")
    @ApiModelProperty("年份")
    private String year;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty("交货日期")
    private Date deliveryDate;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getStoreSku() {
        return storeSku;
    }

    public void setStoreSku(String storeSku) {
        this.storeSku = storeSku;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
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

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Double getPreOutCount() {
        return preOutCount;
    }

    public void setPreOutCount(Double preOutCount) {
        this.preOutCount = preOutCount;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }
}