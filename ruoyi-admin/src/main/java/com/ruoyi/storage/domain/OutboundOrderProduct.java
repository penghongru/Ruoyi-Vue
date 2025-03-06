package com.ruoyi.storage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出库商品对象 jyh_outbound_order_product
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "出库商品")
public class OutboundOrderProduct extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "出库单编号")
    @ApiModelProperty(value = "出库单编号")
    private Long outboundOrderId;

    @Excel(name = "出库单号")
    @ApiModelProperty(value = "出库单号")
    private String outboundOrderCode;

    @Excel(name = "仓库编号")
    @ApiModelProperty(value = "仓库编号")
    private Long storehouseId;

    @Excel(name = "仓库名称")
    @ApiModelProperty(value = "仓库名称")
    private String storehouseName;

    @Excel(name = "商品编号")
    @ApiModelProperty(value = "商品编号")
    private Long productId;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String productName;

    @Excel(name = "集装箱号")
    @ApiModelProperty(value = "集装箱号")
    private String containerCode;

    @Excel(name = "采购订单编号")
    @ApiModelProperty(value = "采购订单编号")
    private Long purchaseOrderId;

    @Excel(name = "采购订单号")
    @ApiModelProperty(value = "采购订单号")
    private String purchaseOrderCode;

    @Excel(name = "销售订单编号")
    @ApiModelProperty(value = "销售订单编号")
    private Long salesOrderId;

    @Excel(name = "销售订单号")
    @ApiModelProperty(value = "销售订单号")
    private String salesOrderCode;

    @Excel(name = "供应商编号")
    @ApiModelProperty(value = "供应商编号")
    private Long supplierId;

    @Excel(name = "供应商名称")
    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @Excel(name = "商品库存明细编号")
    @ApiModelProperty(value = "商品库存明细编号")
    private Long productStockId;

    @Excel(name = "出入库数量,入库为正数，出库为负数")
    @ApiModelProperty(value = "出入库数量,入库为正数，出库为负数")
    private Double count;

    @Excel(name = "单位")
    @ApiModelProperty(value = "单位")
    private String unit;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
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
    public void setContainerCode(String containerCode) {
        this.containerCode = containerCode;
    }

    public String getContainerCode() {
        return containerCode;
    }
    public void setPurchaseOrderId(Long purchaseOrderId) {
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId() {
        return purchaseOrderId;
    }
    public void setPurchaseOrderCode(String purchaseOrderCode) {
        this.purchaseOrderCode = purchaseOrderCode;
    }

    public String getPurchaseOrderCode() {
        return purchaseOrderCode;
    }
    public void setSalesOrderId(Long salesOrderId) {
        this.salesOrderId = salesOrderId;
    }

    public Long getSalesOrderId() {
        return salesOrderId;
    }
    public void setSalesOrderCode(String salesOrderCode) {
        this.salesOrderCode = salesOrderCode;
    }

    public String getSalesOrderCode() {
        return salesOrderCode;
    }
    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public Long getSupplierId() {
        return supplierId;
    }
    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierName() {
        return supplierName;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setProductStockId(Long productStockId) {
        this.productStockId = productStockId;
    }

    public Long getProductStockId() {
        return productStockId;
    }
    public void setCount(Double count) {
        this.count = count;
    }

    public Double getCount() {
        return count;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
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
            .append("outboundOrderId", getOutboundOrderId())
            .append("outboundOrderCode", getOutboundOrderCode())
            .append("storehouseId", getStorehouseId())
            .append("storehouseName", getStorehouseName())
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("containerCode", getContainerCode())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("purchaseOrderCode", getPurchaseOrderCode())
            .append("salesOrderId", getSalesOrderId())
            .append("salesOrderCode", getSalesOrderCode())
            .append("supplierId", getSupplierId())
            .append("supplierName", getSupplierName())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("productStockId", getProductStockId())
            .append("count", getCount())
            .append("unit", getUnit())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
