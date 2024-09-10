package com.ruoyi.business.order.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 订单产品对象 cy_order_product
 *
 * @author hongru
 * @date 2024-09-13
 */
public class OrderProduct extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    private Long id;

    /** 订单编号 */
    @Excel(name = "订单编号")
    private Long orderId;

    /** 产品编号 */
    @Excel(name = "产品编号")
    private Long productId;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /**
     * 产品规格模版
     */
    @Excel(name = "产品规格模版")
    private String specModal;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 配置 */
    @Excel(name = "配置")
    private String settle;

    /** 价格 */
    @Excel(name = "价格")
    private Double price;

    /** 单重 */
    @Excel(name = "单重")
    private Double unitWeight;

    /** 数量 */
    @Excel(name = "数量")
    private Double count;

    /** 重量 */
    @Excel(name = "重量")
    private Double weight;

    /** 体积 */
    @Excel(name = "体积")
    private Double volume;

    /** 总价 */
    @Excel(name = "总价")
    private Double totalAmount;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getOrderId() {
        return orderId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setSpecModal(String specModal) {
        this.specModal = specModal;
    }

    public String getSpecModal() {
        return specModal;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setSettle(String settle) {
        this.settle = settle;
    }

    public String getSettle() {
        return settle;
    }
    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getPrice() {
        return price;
    }
    public void setUnitWeight(Double unitWeight) {
        this.unitWeight = unitWeight;
    }

    public Double getUnitWeight() {
        return unitWeight;
    }
    public void setCount(Double count) {
        this.count = count;
    }

    public Double getCount() {
        return count;
    }
    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getWeight() {
        return weight;
    }
    public void setVolume(Double volume) {
        this.volume = volume;
    }

    public Double getVolume() {
        return volume;
    }
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("orderId", getOrderId())
                .append("productId", getProductId())
                .append("productName", getProductName())
                .append("specModal", getSpecModal())
                .append("name", getName())
                .append("settle", getSettle())
                .append("price", getPrice())
                .append("unitWeight", getUnitWeight())
                .append("count", getCount())
                .append("weight", getWeight())
                .append("volume", getVolume())
                .append("totalAmount", getTotalAmount())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
