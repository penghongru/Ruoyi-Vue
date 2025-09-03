package com.ruoyi.doc.domain;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

public class ProductImport {


    private Long id;

    @Excel(name = "店铺SKU")
    @ApiModelProperty(value = "店铺SKU")
    private String storeSku;

    @Excel(name = "sku")
    @ApiModelProperty(value = "sku")
    private String sku;

    @Excel(name = "商品编号")
    @ApiModelProperty(value = "商品编号")
    private String productNo;

    @Excel(name = "正规JAN")
    @ApiModelProperty(value = "正规JAN")
    private String jan;

    @Excel(name = "单价")
    @ApiModelProperty(value = "单价")
    private Double unitPrice;

    @Excel(name = "年份")
    @ApiModelProperty(value = "年份")
    private String year;

    @Excel(name = "类别名称")
    @ApiModelProperty(value = "类别名称")
    private String typeName;

    @Excel(name = "分类名称")
    @ApiModelProperty(value = "分类名称")
    private String categoryName;

    @Excel(name = "图片")
    @ApiModelProperty(value = "图片")
    private String img;

    @Excel(name = "颜色尺码")
    @ApiModelProperty(value = "颜色尺码")
    private String colorSize;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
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

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getColorSize() {
        return colorSize;
    }

    public void setColorSize(String colorSize) {
        this.colorSize = colorSize;
    }
}
