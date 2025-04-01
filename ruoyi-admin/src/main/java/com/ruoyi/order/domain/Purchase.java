package com.ruoyi.order.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.List;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购单对象 cy_purchase
 *
 * @author hongru.super@gmail.com
 * @date 2025-04-01
 */
@ApiModel(value = "采购单")
public class Purchase extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "类型")
    @ApiModelProperty(value = "类型")
    private String type;

    @Excel(name = "采购单号")
    @ApiModelProperty(value = "采购单号")
    private String code;

    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private Long productId;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    @Excel(name = "采购单据", readConverterExp = "逗=号分隔路径")
    @ApiModelProperty(value = "采购单据（逗号分隔路径）")
    private String purchaseDocuments;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "采购日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "采购日期")
    private Date purchaseDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "预计来料日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "预计来料日期")
    private Date expectedArrival;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "来料日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "来料日期")
    private Date actualArrival;

    @Excel(name = "送货单据", readConverterExp = "逗=号分隔路径")
    @ApiModelProperty(value = "送货单据（逗号分隔路径）")
    private String deliveryDocuments;

    @Excel(name = "是否有库存", readConverterExp = "0=-否,1=-是")
    @ApiModelProperty(value = "是否有库存（0-否 1-是）")
    private Integer hasStock;

    @Excel(name = "数量")
    @ApiModelProperty(value = "数量")
    private BigDecimal quantity;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @ApiModelProperty(value = "拓展元数据")
    private String metadata;

    @ApiModelProperty(value = "租户ID")
    private String tenantId;

    @ApiModelProperty(value = "版本号")
    private Long version;

    @ApiModelProperty(value = "删除标记")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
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
    public void setPurchaseDocuments(String purchaseDocuments) {
        this.purchaseDocuments = purchaseDocuments;
    }

    public String getPurchaseDocuments() {
        return purchaseDocuments;
    }
    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }
    public void setExpectedArrival(Date expectedArrival) {
        this.expectedArrival = expectedArrival;
    }

    public Date getExpectedArrival() {
        return expectedArrival;
    }
    public void setActualArrival(Date actualArrival) {
        this.actualArrival = actualArrival;
    }

    public Date getActualArrival() {
        return actualArrival;
    }
    public void setDeliveryDocuments(String deliveryDocuments) {
        this.deliveryDocuments = deliveryDocuments;
    }

    public String getDeliveryDocuments() {
        return deliveryDocuments;
    }
    public void setHasStock(Integer hasStock) {
        this.hasStock = hasStock;
    }

    public Integer getHasStock() {
        return hasStock;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getQuantity() {
        return quantity;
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
                .append("type", getType())
                .append("code", getCode())
                .append("productId", getProductId())
                .append("productName", getProductName())
                .append("purchaseDocuments", getPurchaseDocuments())
                .append("purchaseDate", getPurchaseDate())
                .append("expectedArrival", getExpectedArrival())
                .append("actualArrival", getActualArrival())
                .append("deliveryDocuments", getDeliveryDocuments())
                .append("hasStock", getHasStock())
                .append("quantity", getQuantity())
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
