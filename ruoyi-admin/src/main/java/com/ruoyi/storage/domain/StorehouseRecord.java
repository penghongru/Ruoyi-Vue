package com.ruoyi.storage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出入库明细对象 jyh_storehouse_record
 *
 * @author hongru
 * @date 2025-03-04
 */
@ApiModel(value = "出入库明细")
public class StorehouseRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "仓库编号")
    @ApiModelProperty(value = "仓库编号")
    private Long storehouseId;

    @Excel(name = "商品编号")
    @ApiModelProperty(value = "商品编号")
    private Long productId;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String productName;

    @Excel(name = "商品单位")
    @ApiModelProperty(value = "商品单位")
    private String productUnit;

    @Excel(name = "类型")
    @ApiModelProperty(value = "类型")
    private String type;

    @Excel(name = "入库单编号")
    @ApiModelProperty(value = "入库单编号")
    private Long storageOrderId;

    @Excel(name = "入库单编码")
    @ApiModelProperty(value = "入库单编码")
    private String storageOrderCode;

    @Excel(name = "出库单编号")
    @ApiModelProperty(value = "出库单编号")
    private Long outboundOrderId;

    @Excel(name = "出库单编码")
    @ApiModelProperty(value = "出库单编码")
    private String outboundOrderCode;

    @Excel(name = "商品数量")
    @ApiModelProperty(value = "商品数量")
    private Double productCount;

    @Excel(name = "采购价格")
    @ApiModelProperty(value = "采购价格")
    private Double purchasePrice;

    @Excel(name = "销售价格")
    @ApiModelProperty(value = "销售价格")
    private Double salePrice;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setStorehouseId(Long storehouseId) {
        this.storehouseId = storehouseId;
    }

    public Long getStorehouseId() {
        return storehouseId;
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
    public void setProductUnit(String productUnit) {
        this.productUnit = productUnit;
    }

    public String getProductUnit() {
        return productUnit;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setStorageOrderId(Long storageOrderId) {
        this.storageOrderId = storageOrderId;
    }

    public Long getStorageOrderId() {
        return storageOrderId;
    }
    public void setStorageOrderCode(String storageOrderCode) {
        this.storageOrderCode = storageOrderCode;
    }

    public String getStorageOrderCode() {
        return storageOrderCode;
    }
    public void setOutboundOrderId(Long outboundOrderId) {
        this.outboundOrderId = outboundOrderId;
    }

    public Long getOutboundOrderId() {
        return outboundOrderId;
    }
    public void setOutboundOrderCode(String outboundOrderCode) {
        this.outboundOrderCode = outboundOrderCode;
    }

    public String getOutboundOrderCode() {
        return outboundOrderCode;
    }
    public void setProductCount(Double productCount) {
        this.productCount = productCount;
    }

    public Double getProductCount() {
        return productCount;
    }
    public void setPurchasePrice(Double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public Double getPurchasePrice() {
        return purchasePrice;
    }
    public void setSalePrice(Double salePrice) {
        this.salePrice = salePrice;
    }

    public Double getSalePrice() {
        return salePrice;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("storehouseId", getStorehouseId())
                .append("productId", getProductId())
                .append("productName", getProductName())
                .append("productUnit", getProductUnit())
                .append("type", getType())
                .append("storageOrderId", getStorageOrderId())
                .append("storageOrderCode", getStorageOrderCode())
                .append("outboundOrderId", getOutboundOrderId())
                .append("outboundOrderCode", getOutboundOrderCode())
                .append("productCount", getProductCount())
                .append("purchasePrice", getPurchasePrice())
                .append("salePrice", getSalePrice())
                .append("remark", getRemark())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
