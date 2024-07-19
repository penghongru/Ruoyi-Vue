package com.ruoyi.order.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 采购单详情对象 ym_purchase_detail
 *
 * @author hongru
 * @date 2024-07-10
 */
public class PurchaseDetail extends

        BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    private Long id;

    /**
     * 采购单id
     */
    @Excel(name = "采购单id")
    private Long purchaseId;

    /**
     * 采购单号
     */
    @Excel(name = "采购单号")
    private String purchaseNo;

    /**
     * 数量
     */
    @Excel(name = "数量")
    private Double count;

    /**
     * 待入库数量
     */
    @Excel(name = "待入库数量")
    private Double preInCount;

    /**
     * 总价
     */
    @Excel(name = "总价")
    private Double totalPrice;

    /**
     * 交货日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 商品id
     */
    @Excel(name = "商品id")
    private Long productId;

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
     * 类别id
     */
    @Excel(name = "类别id")
    private Long typeId;

    /**
     * 类别名称
     */
    @Excel(name = "类别名称")
    private String typeName;

    /**
     * 分类id
     */
    @Excel(name = "分类id")
    private Long categoryId;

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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(Long purchaseId) {
        this.purchaseId = purchaseId;
    }

    public String getPurchaseNo() {
        return purchaseNo;
    }

    public void setPurchaseNo(String purchaseNo) {
        this.purchaseNo = purchaseNo;
    }

    public Double getCount() {
        return count;
    }

    public void setCount(Double count) {
        this.count = count;
    }

    public Double getPreInCount() {
        return preInCount;
    }

    public void setPreInCount(Double preInCount) {
        this.preInCount = preInCount;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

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

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public Long getTypeId() {
        return typeId;
    }

    public void setTypeId(Long typeId) {
        this.typeId = typeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("purchaseId", getPurchaseId())
                .append("purchaseNo", getPurchaseNo())
                .append("count", getCount())
                .append("preInCount", getPreInCount())
                .append("totalPrice", getTotalPrice())
                .append("deliveryDate", getDeliveryDate())
                .append("status", getStatus())
                .append("productId", getProductId())
                .append("storeSku", getStoreSku())
                .append("sku", getSku())
                .append("productNo", getProductNo())
                .append("jan", getJan())
                .append("unitPrice", getUnitPrice())
                .append("year", getYear())
                .append("typeId", getTypeId())
                .append("typeName", getTypeName())
                .append("categoryId", getCategoryId())
                .append("categoryName", getCategoryName())
                .append("img", getImg())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
