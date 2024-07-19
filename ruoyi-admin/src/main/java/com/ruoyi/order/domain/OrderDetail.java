package com.ruoyi.order.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 订单详情对象 ym_order_detail
 *
 * @author hongru
 * @date 2024-07-10
 */
public class OrderDetail extends

        BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    private Long id;

    /**
     * 订单id
     */
    @Excel(name = "订单id")
    private Long orderId;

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

    /**
     * 数量
     */
    @Excel(name = "数量")
    private Double count;

    /**
     * 待出库数量
     */
    @Excel(name = "待出库数量")
    private Double preOutCount;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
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

    public Double getCount() {
        return count;
    }

    public void setCount(Double count) {
        this.count = count;
    }

    public Double getPreOutCount() {
        return preOutCount;
    }

    public void setPreOutCount(Double preOutCount) {
        this.preOutCount = preOutCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("orderId", getOrderId())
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
                .append("count", getCount())
                .append("preOutCount", getPreOutCount())
                .append("status", getStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
