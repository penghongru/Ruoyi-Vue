package com.ruoyi.order.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 定制核价单明细对象 cy_custom_quotation_item
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-09
 */
@ApiModel(value = "定制核价单明细")
public class CustomQuotationItem extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @ApiModelProperty(value = "编号")
    private Long id;

    /** 主表ID */
    @Excel(name = "主表ID")
    @ApiModelProperty(value = "主表ID")
    private Long quotationId;

    /**
     * 产品编号
     */
    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private Long productId;

    /**
     * 规格模版
     */
    @Excel(name = "规格模版")
    @ApiModelProperty(value = "规格模版")
    private String specModal;

    /** 产品名称 */
    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    /**
     * 名称
     */
    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
    private String name;

    /**
     * 配置
     */
    @Excel(name = "配置")
    @ApiModelProperty(value = "配置")
    private String settle;

    /** 数量 */
    @Excel(name = "数量")
    @ApiModelProperty(value = "数量")
    private Double count;

    /**
     * 数量(数据库字段)
     */
    @Excel(name = "数量")
    @ApiModelProperty(value = "数量")
    private Integer quantity;

    /**
     * 总价(数据库字段)
     */
    @Excel(name = "总价")
    @ApiModelProperty(value = "总价")
    private BigDecimal totalPrice;

    /**
     * 产品参数(数据库字段)
     */
    @Excel(name = "产品参数")
    @ApiModelProperty(value = "产品参数")
    private String productParams;

    /**
     * 产品类型(数据库字段)
     */
    @Excel(name = "产品类型")
    @ApiModelProperty(value = "产品类型")
    private String productType;

    /**
     * 状态
     */
    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    /** 拓展元数据 */
    @ApiModelProperty(value = "拓展元数据")
    private String metadata;

    /** 租户id */
    @ApiModelProperty(value = "租户id")
    private String tenantId;

    /** 乐观锁版本号 */
    @ApiModelProperty(value = "乐观锁版本号")
    private Long version;

    /** 删除标记: 0-正常;2-删除 */
    @ApiModelProperty(value = "删除标记: 0-正常;2-删除")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setQuotationId(Long quotationId) {
        this.quotationId = quotationId;
    }

    public Long getQuotationId() {
        return quotationId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setSpecModal(String specModal) {
        this.specModal = specModal;
    }

    public String getSpecModal() {
        return specModal;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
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

    public void setCount(Double count) {
        this.count = count;
    }

    public Double getCount() {
        return count;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setProductParams(String productParams) {
        this.productParams = productParams;
    }

    public String getProductParams() {
        return productParams;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getProductType() {
        return productType;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public String getMetadata() {
        return metadata;
    }
    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getTenantId() {
        return tenantId;
    }
    public void setVersion(Long version) {
        this.version = version;
    }

    public Long getVersion() {
        return version;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("quotationId", getQuotationId())
                .append("productId", getProductId())
                .append("specModal", getSpecModal())
                .append("productName", getProductName())
                .append("name", getName())
                .append("settle", getSettle())
                .append("count", getCount())
                .append("status", getStatus())
                .append("remark", getRemark())
                .append("metadata", getMetadata())
                .append("tenantId", getTenantId())
                .append("version", getVersion())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
            .toString();
    }
}
