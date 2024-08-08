package com.ruoyi.order.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;

/**
 * 订单对象 ym_order
 *
 * @author hongru
 * @date 2024-07-10
 */
@ApiModel(value = "订单")
public class OrderProductImport extends BaseEntity {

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
    private Long unitPrice;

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

    /**
     * 待出库数量
     */
    @Excel(name = "待出库数量")
    private Double preOutCount;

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

    public Long getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Long unitPrice) {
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

    public Double getPreOutCount() {
        return preOutCount;
    }

    public void setPreOutCount(Double preOutCount) {
        this.preOutCount = preOutCount;
    }
}
