package com.ruoyi.sales.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售单执行对象 jyh_sales_order_execute
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "销售单执行")
public class SalesOrderExecute extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "销售单编号")
    @ApiModelProperty(value = "销售单编号")
    private Long salesOrderId;

    @Excel(name = "销售单号")
    @ApiModelProperty(value = "销售单号")
    private String salesOrderCode;

    @Excel(name = "箱号")
    @ApiModelProperty(value = "箱号")
    private String containerCode;

    @Excel(name = "南方出库单号")
    @ApiModelProperty(value = "南方出库单号")
    private String southOutboundCode;

    @Excel(name = "船名航次")
    @ApiModelProperty(value = "船名航次")
    private String voyageCode;

    @Excel(name = "目的港编号")
    @ApiModelProperty(value = "目的港编号")
    private Long targetPortId;

    @Excel(name = "目的港名称")
    @ApiModelProperty(value = "目的港名称")
    private String targetPortName;

    @Excel(name = "运单号")
    @ApiModelProperty(value = "运单号")
    private String seaTransportCode;

    @Excel(name = "供货人")
    @ApiModelProperty(value = "供货人")
    private String supplierName;

    @Excel(name = "采购单号")
    @ApiModelProperty(value = "采购单号")
    private String purchaseOrderCode;

    @Excel(name = "监装人")
    @ApiModelProperty(value = "监装人")
    private String installSupervisor;

    @Excel(name = "北方港磅")
    @ApiModelProperty(value = "北方港磅")
    private BigDecimal northPortPound;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "到达目的港日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "到达目的港日期")
    private Date arriveTargetDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "交货日期")
    private Date deliveryDate;

    @Excel(name = "箱数")
    @ApiModelProperty(value = "箱数")
    private Long containerCount;

    @Excel(name = "车数")
    @ApiModelProperty(value = "车数")
    private Long carCount;

    @Excel(name = "客户磅")
    @ApiModelProperty(value = "客户磅")
    private BigDecimal customerPound;

    @Excel(name = "南方港/库磅")
    @ApiModelProperty(value = "南方港/库磅")
    private BigDecimal southPound;

    @Excel(name = "销售结算磅")
    @ApiModelProperty(value = "销售结算磅")
    private BigDecimal salesSettlePound;

    @Excel(name = "销售单价")
    @ApiModelProperty(value = "销售单价")
    private BigDecimal salesUnitPrice;

    @Excel(name = "销售金额")
    @ApiModelProperty(value = "销售金额")
    private BigDecimal totalSalesAmount;

    @Excel(name = "扣款金额")
    @ApiModelProperty(value = "扣款金额")
    private BigDecimal deductAmount;

    @Excel(name = "损耗")
    @ApiModelProperty(value = "损耗")
    private BigDecimal lossCount;

    @Excel(name = "损耗百分比")
    @ApiModelProperty(value = "损耗百分比")
    private BigDecimal lossPercent;

    @Excel(name = "损耗描述")
    @ApiModelProperty(value = "损耗描述")
    private String lossDesc;

    @Excel(name = "异常状态")
    @ApiModelProperty(value = "异常状态")
    private String errorStatus;

    @Excel(name = "异常类型")
    @ApiModelProperty(value = "异常类型")
    private String errorType;

    @Excel(name = "异常描述")
    @ApiModelProperty(value = "异常描述")
    private String errorDesc;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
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
    public void setContainerCode(String containerCode) {
        this.containerCode = containerCode;
    }

    public String getContainerCode() {
        return containerCode;
    }
    public void setSouthOutboundCode(String southOutboundCode) {
        this.southOutboundCode = southOutboundCode;
    }

    public String getSouthOutboundCode() {
        return southOutboundCode;
    }
    public void setVoyageCode(String voyageCode) {
        this.voyageCode = voyageCode;
    }

    public String getVoyageCode() {
        return voyageCode;
    }
    public void setTargetPortId(Long targetPortId) {
        this.targetPortId = targetPortId;
    }

    public Long getTargetPortId() {
        return targetPortId;
    }
    public void setTargetPortName(String targetPortName) {
        this.targetPortName = targetPortName;
    }

    public String getTargetPortName() {
        return targetPortName;
    }
    public void setSeaTransportCode(String seaTransportCode) {
        this.seaTransportCode = seaTransportCode;
    }

    public String getSeaTransportCode() {
        return seaTransportCode;
    }
    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierName() {
        return supplierName;
    }
    public void setPurchaseOrderCode(String purchaseOrderCode) {
        this.purchaseOrderCode = purchaseOrderCode;
    }

    public String getPurchaseOrderCode() {
        return purchaseOrderCode;
    }
    public void setInstallSupervisor(String installSupervisor) {
        this.installSupervisor = installSupervisor;
    }

    public String getInstallSupervisor() {
        return installSupervisor;
    }
    public void setNorthPortPound(BigDecimal northPortPound) {
        this.northPortPound = northPortPound;
    }

    public BigDecimal getNorthPortPound() {
        return northPortPound;
    }
    public void setArriveTargetDate(Date arriveTargetDate) {
        this.arriveTargetDate = arriveTargetDate;
    }

    public Date getArriveTargetDate() {
        return arriveTargetDate;
    }
    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }
    public void setContainerCount(Long containerCount) {
        this.containerCount = containerCount;
    }

    public Long getContainerCount() {
        return containerCount;
    }
    public void setCarCount(Long carCount) {
        this.carCount = carCount;
    }

    public Long getCarCount() {
        return carCount;
    }
    public void setCustomerPound(BigDecimal customerPound) {
        this.customerPound = customerPound;
    }

    public BigDecimal getCustomerPound() {
        return customerPound;
    }
    public void setSouthPound(BigDecimal southPound) {
        this.southPound = southPound;
    }

    public BigDecimal getSouthPound() {
        return southPound;
    }
    public void setSalesSettlePound(BigDecimal salesSettlePound) {
        this.salesSettlePound = salesSettlePound;
    }

    public BigDecimal getSalesSettlePound() {
        return salesSettlePound;
    }
    public void setSalesUnitPrice(BigDecimal salesUnitPrice) {
        this.salesUnitPrice = salesUnitPrice;
    }

    public BigDecimal getSalesUnitPrice() {
        return salesUnitPrice;
    }
    public void setTotalSalesAmount(BigDecimal totalSalesAmount) {
        this.totalSalesAmount = totalSalesAmount;
    }

    public BigDecimal getTotalSalesAmount() {
        return totalSalesAmount;
    }
    public void setDeductAmount(BigDecimal deductAmount) {
        this.deductAmount = deductAmount;
    }

    public BigDecimal getDeductAmount() {
        return deductAmount;
    }
    public void setLossCount(BigDecimal lossCount) {
        this.lossCount = lossCount;
    }

    public BigDecimal getLossCount() {
        return lossCount;
    }
    public void setLossPercent(BigDecimal lossPercent) {
        this.lossPercent = lossPercent;
    }

    public BigDecimal getLossPercent() {
        return lossPercent;
    }
    public void setLossDesc(String lossDesc) {
        this.lossDesc = lossDesc;
    }

    public String getLossDesc() {
        return lossDesc;
    }
    public void setErrorStatus(String errorStatus) {
        this.errorStatus = errorStatus;
    }

    public String getErrorStatus() {
        return errorStatus;
    }
    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public String getErrorType() {
        return errorType;
    }
    public void setErrorDesc(String errorDesc) {
        this.errorDesc = errorDesc;
    }

    public String getErrorDesc() {
        return errorDesc;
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
            .append("salesOrderId", getSalesOrderId())
            .append("salesOrderCode", getSalesOrderCode())
            .append("containerCode", getContainerCode())
            .append("southOutboundCode", getSouthOutboundCode())
            .append("voyageCode", getVoyageCode())
            .append("targetPortId", getTargetPortId())
            .append("targetPortName", getTargetPortName())
            .append("seaTransportCode", getSeaTransportCode())
            .append("supplierName", getSupplierName())
            .append("purchaseOrderCode", getPurchaseOrderCode())
            .append("installSupervisor", getInstallSupervisor())
            .append("northPortPound", getNorthPortPound())
            .append("arriveTargetDate", getArriveTargetDate())
            .append("deliveryDate", getDeliveryDate())
            .append("containerCount", getContainerCount())
            .append("carCount", getCarCount())
            .append("customerPound", getCustomerPound())
            .append("southPound", getSouthPound())
            .append("salesSettlePound", getSalesSettlePound())
            .append("salesUnitPrice", getSalesUnitPrice())
            .append("totalSalesAmount", getTotalSalesAmount())
            .append("deductAmount", getDeductAmount())
            .append("lossCount", getLossCount())
            .append("lossPercent", getLossPercent())
            .append("lossDesc", getLossDesc())
            .append("errorStatus", getErrorStatus())
            .append("errorType", getErrorType())
            .append("errorDesc", getErrorDesc())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
