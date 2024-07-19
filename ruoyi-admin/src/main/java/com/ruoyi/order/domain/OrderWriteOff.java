package com.ruoyi.order.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 订单冲销对象 ym_order_write_off
 *
 * @author hongru
 * @date 2024-07-10
 */
@ApiModel(value = "订单冲销")
public class OrderWriteOff extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键id")
    private Long id;

    @Excel(name = "订单id")
    @ApiModelProperty(value = "订单id")
    private Long orderId;

    @Excel(name = "订单编号")
    @ApiModelProperty(value = "订单编号")
    private String orderNo;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "冲销日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "冲销日期")
    private Date writeOffDate;

    @Excel(name = "商品id")
    @ApiModelProperty(value = "商品id")
    private Long productId;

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

    @Excel(name = "类别id")
    @ApiModelProperty(value = "类别id")
    private Long typeId;

    @Excel(name = "类别名称")
    @ApiModelProperty(value = "类别名称")
    private String typeName;

    @Excel(name = "分类id")
    @ApiModelProperty(value = "分类id")
    private Long categoryId;

    @Excel(name = "分类名称")
    @ApiModelProperty(value = "分类名称")
    private String categoryName;

    @Excel(name = "图片")
    @ApiModelProperty(value = "图片")
    private String img;

    @Excel(name = "冲销数量")
    @ApiModelProperty(value = "冲销数量")
    private Long count;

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

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public Date getWriteOffDate() {
        return writeOffDate;
    }

    public void setWriteOffDate(Date writeOffDate) {
        this.writeOffDate = writeOffDate;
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

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("orderId", getOrderId())
                .append("orderNo", getOrderNo())
                .append("writeOffDate", getWriteOffDate())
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
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
