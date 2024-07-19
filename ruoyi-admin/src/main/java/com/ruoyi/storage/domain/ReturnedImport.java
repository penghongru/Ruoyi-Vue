package com.ruoyi.storage.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 退货对象 ym_returned
 *
 * @author hongru
 * @date 2024-07-10
 */
@ApiModel(value = "退货")
public class ReturnedImport extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Excel(name = "退货单号")
    @ApiModelProperty(value = "退货单号")
    private String returnedNo;


    @Excel(name = "仓库名称")
    @ApiModelProperty(value = "仓库名称")
    private String storehouseName;


    @Excel(name = "负责人名称")
    @ApiModelProperty(value = "负责人名称")
    private String responseName;


    @Excel(name = "供应商名称")
    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "退货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "退货日期")
    private Date returnedDate;
    /**
     * 店铺SKU
     */
    @Excel(name = "店铺SKU")
    private String storeSku;

    /**
     * sku
     */
    @Excel(name = "sku")
    private String sku;

    /**
     * 商品编号
     */
    @Excel(name = "商品编号")
    private String productNo;

    /**
     * 正规JAN
     */
    @Excel(name = "正规JAN")
    private String jan;

    /**
     * 单价
     */
    @Excel(name = "单价")
    private Double unitPrice;

    /**
     * 年份
     */
    @Excel(name = "年份")
    private String year;

    /**
     * 类别名称
     */
    @Excel(name = "类别名称")
    private String typeName;

    /**
     * 分类名称
     */
    @Excel(name = "分类名称")
    private String categoryName;

    /**
     * 图片
     */
    @Excel(name = "图片")
    private String img;

    /**
     * 数量
     */
    @Excel(name = "数量")
    private Double count;

    public String getReturnedNo() {
        return returnedNo;
    }

    public void setReturnedNo(String returnedNo) {
        this.returnedNo = returnedNo;
    }

    public String getStorehouseName() {
        return storehouseName;
    }

    public void setStorehouseName(String storehouseName) {
        this.storehouseName = storehouseName;
    }

    public String getResponseName() {
        return responseName;
    }

    public void setResponseName(String responseName) {
        this.responseName = responseName;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public Date getReturnedDate() {
        return returnedDate;
    }

    public void setReturnedDate(Date returnedDate) {
        this.returnedDate = returnedDate;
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

    public Double getCount() {
        return count;
    }

    public void setCount(Double count) {
        this.count = count;
    }
}
