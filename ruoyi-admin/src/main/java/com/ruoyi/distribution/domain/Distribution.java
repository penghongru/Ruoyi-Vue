package com.ruoyi.distribution.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 配货对象 ym_distribution
 *
 * @author hongru
 * @date 2024-07-10
 */
@ApiModel(value = "配货")
public class Distribution extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键id")
    private Long id;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "配货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "配货日期")
    private Date distributionDate;

    @Excel(name = "仓库id")
    @ApiModelProperty(value = "仓库id")
    private Long storehouseId;

    @Excel(name = "仓库名称")
    @ApiModelProperty(value = "仓库名称")
    private String storehouseName;

    @Excel(name = "订单id")
    @ApiModelProperty(value = "订单id")
    private Long orderId;

    @Excel(name = "订单编号")
    @ApiModelProperty(value = "订单编号")
    private String orderNo;

    @Excel(name = "配货方式")
    @ApiModelProperty(value = "配货方式")
    private String distributionType;

    @Excel(name = "负责人id")
    @ApiModelProperty(value = "负责人id")
    private Long responseId;

    @Excel(name = "负责人名称")
    @ApiModelProperty(value = "负责人名称")
    private String responseName;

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
    private Long unitPrice;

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

    @Excel(name = "数量")
    @ApiModelProperty(value = "数量")
    private Long count;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setDistributionDate(Date distributionDate) {
        this.distributionDate = distributionDate;
    }

    public Date getDistributionDate() {
        return distributionDate;
    }
    public void setStorehouseId(Long storehouseId) {
        this.storehouseId = storehouseId;
    }

    public Long getStorehouseId() {
        return storehouseId;
    }
    public void setStorehouseName(String storehouseName) {
        this.storehouseName = storehouseName;
    }

    public String getStorehouseName() {
        return storehouseName;
    }
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getOrderId() {
        return orderId;
    }
    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getOrderNo() {
        return orderNo;
    }
    public void setDistributionType(String distributionType) {
        this.distributionType = distributionType;
    }

    public String getDistributionType() {
        return distributionType;
    }
    public void setResponseId(Long responseId) {
        this.responseId = responseId;
    }

    public Long getResponseId() {
        return responseId;
    }
    public void setResponseName(String responseName) {
        this.responseName = responseName;
    }

    public String getResponseName() {
        return responseName;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
    public void setStoreSku(String storeSku) {
        this.storeSku = storeSku;
    }

    public String getStoreSku() {
        return storeSku;
    }
    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getSku() {
        return sku;
    }
    public void setProductNo(String productNo) {
        this.productNo = productNo;
    }

    public String getProductNo() {
        return productNo;
    }
    public void setJan(String jan) {
        this.jan = jan;
    }

    public String getJan() {
        return jan;
    }

    public void setUnitPrice(Long unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Long getUnitPrice() {
        return unitPrice;
    }
    public void setYear(String year) {
        this.year = year;
    }

    public String getYear() {
        return year;
    }
    public void setTypeId(Long typeId) {
        this.typeId = typeId;
    }

    public Long getTypeId() {
        return typeId;
    }
    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getTypeName() {
        return typeName;
    }
    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getCategoryId() {
        return categoryId;
    }
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryName() {
        return categoryName;
    }
    public void setImg(String img) {
        this.img = img;
    }

    public String getImg() {
        return img;
    }

    public void setCount(Long count) {
        this.count = count;
    }

    public Long getCount() {
        return count;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("distributionDate", getDistributionDate())
                .append("storehouseId", getStorehouseId())
                .append("storehouseName", getStorehouseName())
                .append("orderId", getOrderId())
                .append("orderNo", getOrderNo())
                .append("distributionType", getDistributionType())
                .append("responseId", getResponseId())
                .append("responseName", getResponseName())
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
