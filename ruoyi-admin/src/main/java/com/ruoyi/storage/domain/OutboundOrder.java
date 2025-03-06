package com.ruoyi.storage.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出库单对象 jyh_outbound_order
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "出库单")
public class OutboundOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "出库单号")
    @ApiModelProperty(value = "出库单号")
    private String code;

    @Excel(name = "仓库编号")
    @ApiModelProperty(value = "仓库编号")
    private Long storehouseId;

    @Excel(name = "仓库名称")
    @ApiModelProperty(value = "仓库名称")
    private String storehouseName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出库日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "出库日期")
    private Date outboundDate;

    @Excel(name = "采购订单编号,逗号分隔")
    @ApiModelProperty(value = "采购订单编号,逗号分隔")
    private String purchaseOrderCodes;

    @Excel(name = "销售订单编号,逗号分隔")
    @ApiModelProperty(value = "销售订单编号,逗号分隔")
    private String salesOrderCodes;

    @Excel(name = "陆运单号,逗号分隔")
    @ApiModelProperty(value = "陆运单号,逗号分隔")
    private String landTransportCodes;

    @Excel(name = "海运单号,逗号分隔")
    @ApiModelProperty(value = "海运单号,逗号分隔")
    private String seaTransportCodes;

    @Excel(name = "船公司名称,逗号分隔")
    @ApiModelProperty(value = "船公司名称,逗号分隔")
    private String shipCompanyNames;

    @Excel(name = "物流公司名称,逗号分隔")
    @ApiModelProperty(value = "物流公司名称,逗号分隔")
    private String logisticsNames;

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

    @Excel(name = "出库方式")
    @ApiModelProperty(value = "出库方式")
    private String outboundType;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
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
    public void setOutboundDate(Date outboundDate) {
        this.outboundDate = outboundDate;
    }

    public Date getOutboundDate() {
        return outboundDate;
    }
    public void setPurchaseOrderCodes(String purchaseOrderCodes) {
        this.purchaseOrderCodes = purchaseOrderCodes;
    }

    public String getPurchaseOrderCodes() {
        return purchaseOrderCodes;
    }
    public void setSalesOrderCodes(String salesOrderCodes) {
        this.salesOrderCodes = salesOrderCodes;
    }

    public String getSalesOrderCodes() {
        return salesOrderCodes;
    }
    public void setLandTransportCodes(String landTransportCodes) {
        this.landTransportCodes = landTransportCodes;
    }

    public String getLandTransportCodes() {
        return landTransportCodes;
    }
    public void setSeaTransportCodes(String seaTransportCodes) {
        this.seaTransportCodes = seaTransportCodes;
    }

    public String getSeaTransportCodes() {
        return seaTransportCodes;
    }
    public void setShipCompanyNames(String shipCompanyNames) {
        this.shipCompanyNames = shipCompanyNames;
    }

    public String getShipCompanyNames() {
        return shipCompanyNames;
    }
    public void setLogisticsNames(String logisticsNames) {
        this.logisticsNames = logisticsNames;
    }

    public String getLogisticsNames() {
        return logisticsNames;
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
    public void setOutboundType(String outboundType) {
        this.outboundType = outboundType;
    }

    public String getOutboundType() {
        return outboundType;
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
            .append("code", getCode())
            .append("storehouseId", getStorehouseId())
            .append("storehouseName", getStorehouseName())
            .append("outboundDate", getOutboundDate())
            .append("purchaseOrderCodes", getPurchaseOrderCodes())
            .append("salesOrderCodes", getSalesOrderCodes())
            .append("landTransportCodes", getLandTransportCodes())
            .append("seaTransportCodes", getSeaTransportCodes())
            .append("shipCompanyNames", getShipCompanyNames())
            .append("logisticsNames", getLogisticsNames())
            .append("supplierId", getSupplierId())
            .append("supplierName", getSupplierName())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("outboundType", getOutboundType())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
