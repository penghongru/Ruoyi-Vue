package com.ruoyi.business.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购单对象 jiayuhua_purchase_order
 *
 * @author hongru
 * @date 2024-06-07
 */
@ApiModel(value = "采购单")
public class PurchaseOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "采购单ID")
    private Long purchaseOrderId;

    @Excel(name = "采购单号")
    @ApiModelProperty(value = "采购单号")
    private String purchaseOrderNo;

    @Excel(name = "交付类型:0-装箱;1-散粮入库")
    @ApiModelProperty(value = "交付类型:0-装箱;1-散粮入库")
    private String deliveryType;

    @Excel(name = "采购费用信息")
    @ApiModelProperty(value = "采购费用信息")
    private String purchaseFee;

    @Excel(name = "供应商ID")
    @ApiModelProperty(value = "供应商ID")
    private Long supplierId;

    @Excel(name = "供应商名称")
    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @Excel(name = "商品ID")
    @ApiModelProperty(value = "商品ID")
    private Long productId;

    @Excel(name = "商品采购价")
    @ApiModelProperty(value = "商品采购价")
    private Double productPrice;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String productName;

    @Excel(name = "商品产地")
    @ApiModelProperty(value = "商品产地")
    private String productLocation;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "商品生产日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "商品生产日期")
    private Date productDate;

    @Excel(name = "合同采购价")
    @ApiModelProperty(value = "合同采购价")
    private Double contractPurchasePrice;

    @Excel(name = "吹风: 0-否;1-是")
    @ApiModelProperty(value = "吹风: 0-否;1-是")
    private String airDry;

    @Excel(name = "过筛: 0-否;1-是")
    @ApiModelProperty(value = "过筛: 0-否;1-是")
    private String filterPass;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "签约时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "签约时间")
    private Date signDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "交货时间")
    private Date deliveryDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开票时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "开票时间")
    private String billDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "付款时间")
    private String paymentDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结算时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "结算时间")
    private String settleDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "供应商出库时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "供应商出库时间")
    private Date supplierOutboundDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "我司入库时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "我司入库时间")
    private Date storageDate;

    @Excel(name = "不符合质量标准扣费")
    @ApiModelProperty(value = "不符合质量标准扣费")
    private Double deduction;

    @Excel(name = "评分信息")
    @ApiModelProperty(value = "评分信息")
    private String rankInfo;

    @Excel(name = "评价人ID")
    @ApiModelProperty(value = "评价人ID")
    private Long rankPersonId;

    @Excel(name = "评价人名称")
    @ApiModelProperty(value = "评价人名称")
    private String rankPersonName;

    @Excel(name = "费用信息")
    @ApiModelProperty(value = "费用信息")
    private String feeInfo;

    @Excel(name = "库磅类型,出库磅-0/入库磅-1")
    @ApiModelProperty(value = "库磅类型,出库磅-0/入库磅-1")
    private String warehousePoundType;

    @Excel(name = "出库磅数据")
    @ApiModelProperty(value = "出库磅数据")
    private Double deliveryPound;

    @Excel(name = "入库磅数据")
    @ApiModelProperty(value = "入库磅数据")
    private Double warehousePound;

    @Excel(name = "结算磅类型")
    @ApiModelProperty(value = "结算磅类型")
    private String settlementPoundType;

    @Excel(name = "总销售磅")
    @ApiModelProperty(value = "总销售磅")
    private Double salesPoundTotal;

    @Excel(name = "总库磅")
    @ApiModelProperty(value = "总库磅")
    private Double storagePoundTotal;

    @Excel(name = "总港磅")
    @ApiModelProperty(value = "总港磅")
    private Double portPoundTotal;

    public void setPurchaseOrderId(Long purchaseOrderId) {
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId() {
        return purchaseOrderId;
    }
    public void setPurchaseOrderNo(String purchaseOrderNo) {
        this.purchaseOrderNo = purchaseOrderNo;
    }

    public String getPurchaseOrderNo() {
        return purchaseOrderNo;
    }
    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public String getDeliveryType() {
        return deliveryType;
    }
    public void setPurchaseFee(String purchaseFee) {
        this.purchaseFee = purchaseFee;
    }

    public String getPurchaseFee() {
        return purchaseFee;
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
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }

    public Double getProductPrice() {
        return productPrice;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }
    public void setProductLocation(String productLocation) {
        this.productLocation = productLocation;
    }

    public String getProductLocation() {
        return productLocation;
    }
    public void setProductDate(Date productDate) {
        this.productDate = productDate;
    }

    public Date getProductDate() {
        return productDate;
    }
    public void setContractPurchasePrice(Double contractPurchasePrice) {
        this.contractPurchasePrice = contractPurchasePrice;
    }

    public Double getContractPurchasePrice() {
        return contractPurchasePrice;
    }
    public void setAirDry(String airDry) {
        this.airDry = airDry;
    }

    public String getAirDry() {
        return airDry;
    }
    public void setFilterPass(String filterPass) {
        this.filterPass = filterPass;
    }

    public String getFilterPass() {
        return filterPass;
    }
    public void setSignDate(Date signDate) {
        this.signDate = signDate;
    }

    public Date getSignDate() {
        return signDate;
    }
    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }
    public void setBillDate(String billDate) {
        this.billDate = billDate;
    }

    public String getBillDate() {
        return billDate;
    }
    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentDate() {
        return paymentDate;
    }
    public void setSettleDate(String settleDate) {
        this.settleDate = settleDate;
    }

    public String getSettleDate() {
        return settleDate;
    }
    public void setSupplierOutboundDate(Date supplierOutboundDate) {
        this.supplierOutboundDate = supplierOutboundDate;
    }

    public Date getSupplierOutboundDate() {
        return supplierOutboundDate;
    }
    public void setStorageDate(Date storageDate) {
        this.storageDate = storageDate;
    }

    public Date getStorageDate() {
        return storageDate;
    }
    public void setDeduction(Double deduction) {
        this.deduction = deduction;
    }

    public Double getDeduction() {
        return deduction;
    }
    public void setRankInfo(String rankInfo) {
        this.rankInfo = rankInfo;
    }

    public String getRankInfo() {
        return rankInfo;
    }
    public void setRankPersonId(Long rankPersonId) {
        this.rankPersonId = rankPersonId;
    }

    public Long getRankPersonId() {
        return rankPersonId;
    }
    public void setRankPersonName(String rankPersonName) {
        this.rankPersonName = rankPersonName;
    }

    public String getRankPersonName() {
        return rankPersonName;
    }
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
    }
    public void setWarehousePoundType(String warehousePoundType) {
        this.warehousePoundType = warehousePoundType;
    }

    public String getWarehousePoundType() {
        return warehousePoundType;
    }
    public void setDeliveryPound(Double deliveryPound) {
        this.deliveryPound = deliveryPound;
    }

    public Double getDeliveryPound() {
        return deliveryPound;
    }
    public void setWarehousePound(Double warehousePound) {
        this.warehousePound = warehousePound;
    }

    public Double getWarehousePound() {
        return warehousePound;
    }
    public void setSettlementPoundType(String settlementPoundType) {
        this.settlementPoundType = settlementPoundType;
    }

    public String getSettlementPoundType() {
        return settlementPoundType;
    }
    public void setSalesPoundTotal(Double salesPoundTotal) {
        this.salesPoundTotal = salesPoundTotal;
    }

    public Double getSalesPoundTotal() {
        return salesPoundTotal;
    }
    public void setStoragePoundTotal(Double storagePoundTotal) {
        this.storagePoundTotal = storagePoundTotal;
    }

    public Double getStoragePoundTotal() {
        return storagePoundTotal;
    }
    public void setPortPoundTotal(Double portPoundTotal) {
        this.portPoundTotal = portPoundTotal;
    }

    public Double getPortPoundTotal() {
        return portPoundTotal;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("purchaseOrderId", getPurchaseOrderId())
                .append("purchaseOrderNo", getPurchaseOrderNo())
                .append("deliveryType", getDeliveryType())
                .append("purchaseFee", getPurchaseFee())
                .append("supplierId", getSupplierId())
                .append("supplierName", getSupplierName())
                .append("productId", getProductId())
                .append("productPrice", getProductPrice())
                .append("productName", getProductName())
                .append("productLocation", getProductLocation())
                .append("productDate", getProductDate())
                .append("contractPurchasePrice", getContractPurchasePrice())
                .append("airDry", getAirDry())
                .append("filterPass", getFilterPass())
                .append("signDate", getSignDate())
                .append("deliveryDate", getDeliveryDate())
                .append("billDate", getBillDate())
                .append("paymentDate", getPaymentDate())
                .append("settleDate", getSettleDate())
                .append("supplierOutboundDate", getSupplierOutboundDate())
                .append("storageDate", getStorageDate())
                .append("deduction", getDeduction())
                .append("rankInfo", getRankInfo())
                .append("rankPersonId", getRankPersonId())
                .append("rankPersonName", getRankPersonName())
                .append("feeInfo", getFeeInfo())
                .append("warehousePoundType", getWarehousePoundType())
                .append("deliveryPound", getDeliveryPound())
                .append("warehousePound", getWarehousePound())
                .append("settlementPoundType", getSettlementPoundType())
                .append("salesPoundTotal", getSalesPoundTotal())
                .append("storagePoundTotal", getStoragePoundTotal())
                .append("portPoundTotal", getPortPoundTotal())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
