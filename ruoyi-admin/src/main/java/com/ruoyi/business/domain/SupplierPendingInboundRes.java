package com.ruoyi.business.domain;

import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 供应商待入库商品响应结果
 *
 * @author hongru
 */
@ApiModel("供应商待入库商品响应结果")
public class SupplierPendingInboundRes {

    @ApiModelProperty("商品ID")
    private Long productId;

    @Excel(name = "SKU")
    @ApiModelProperty("SKU")
    private String sku;

    @Excel(name = "商品编号")
    @ApiModelProperty("商品编号")
    private String productNo;

    @Excel(name = "正规JAN")
    @ApiModelProperty("正规JAN")
    private String jan;

    @Excel(name = "单价")
    @ApiModelProperty("单价")
    private Double unitPrice;

    @Excel(name = "待入库数量")
    @ApiModelProperty("待入库数量")
    private Double preInCount;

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

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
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

    public Double getPreInCount() {
        return preInCount;
    }

    public void setPreInCount(Double preInCount) {
        this.preInCount = preInCount;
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
} 