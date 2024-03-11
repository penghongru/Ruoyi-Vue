package com.ruoyi.business.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 采购单对象 jiayuhua_purchase_order
 *
 * @author hongru
 * @date 2024-03-12
 */
public class PurchaseOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 采购单ID
     */
    private Long purchaseOrderId;

    /**
     * 采购单号
     */
    @Excel(name = "采购单号")
    private String purchaseOrderNo;

    /**
     * 交付类型:0-装箱;1-散粮入库
     */
    @Excel(name = "交付类型:0-装箱;1-散粮入库")
    private String deliveryType;

    /**
     * 采购费用信息
     */
    @Excel(name = "采购费用信息")
    private String purchaseFee;

    /**
     * 供应商ID
     */
    @Excel(name = "供应商ID")
    private Long supplierId;

    /**
     * 供应商名称
     */
    @Excel(name = "供应商名称")
    private String supplierName;

    /**
     * 商品ID
     */
    @Excel(name = "商品ID")
    private Long productId;

    /**
     * 商品采购价
     */
    @Excel(name = "商品采购价")
    private Long productPrice;

    /**
     * 商品名称
     */
    @Excel(name = "商品名称")
    private String productName;

    /**
     * 商品产地
     */
    @Excel(name = "商品产地")
    private String productLocation;

    /**
     * 商品生产日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "商品生产日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date productDate;

    /**
     * 吹风: 0-否;1-是
     */
    @Excel(name = "吹风: 0-否;1-是")
    private String airDry;

    /**
     * 过筛: 0-否;1-是
     */
    @Excel(name = "过筛: 0-否;1-是")
    private String filterPass;

    /**
     * 签约时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "签约时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date signDate;

    /**
     * 交货时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /**
     * 开票时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开票时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date billDate;

    /**
     * 付款时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paymentDate;

    /**
     * 结算时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结算时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date settleDate;

    /**
     * 供应商出库时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "供应商出库时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date supplierOutboundDate;

    /**
     * 我司入库时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "我司入库时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date storageDate;

    /**
     * 不符合质量标准扣费
     */
    @Excel(name = "不符合质量标准扣费")
    private Long deduction;

    /**
     * 评分信息
     */
    @Excel(name = "评分信息")
    private Long rankInfo;

    /**
     * 评价人ID
     */
    @Excel(name = "评价人ID")
    private Long rankPersonId;

    /**
     * 评价人名称
     */
    @Excel(name = "评价人名称")
    private String rankPersonName;

    /**
     * 费用信息
     */
    @Excel(name = "费用信息")
    private String feeInfo;

    public Long getPurchaseOrderId() {
        return purchaseOrderId;
    }

    public void setPurchaseOrderId(Long purchaseOrderId) {
        this.purchaseOrderId = purchaseOrderId;
    }

    public String getPurchaseOrderNo() {
        return purchaseOrderNo;
    }

    public void setPurchaseOrderNo(String purchaseOrderNo) {
        this.purchaseOrderNo = purchaseOrderNo;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public String getPurchaseFee() {
        return purchaseFee;
    }

    public void setPurchaseFee(String purchaseFee) {
        this.purchaseFee = purchaseFee;
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Long productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductLocation() {
        return productLocation;
    }

    public void setProductLocation(String productLocation) {
        this.productLocation = productLocation;
    }

    public Date getProductDate() {
        return productDate;
    }

    public void setProductDate(Date productDate) {
        this.productDate = productDate;
    }

    public String getAirDry() {
        return airDry;
    }

    public void setAirDry(String airDry) {
        this.airDry = airDry;
    }

    public String getFilterPass() {
        return filterPass;
    }

    public void setFilterPass(String filterPass) {
        this.filterPass = filterPass;
    }

    public Date getSignDate() {
        return signDate;
    }

    public void setSignDate(Date signDate) {
        this.signDate = signDate;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Date getSettleDate() {
        return settleDate;
    }

    public void setSettleDate(Date settleDate) {
        this.settleDate = settleDate;
    }

    public Date getSupplierOutboundDate() {
        return supplierOutboundDate;
    }

    public void setSupplierOutboundDate(Date supplierOutboundDate) {
        this.supplierOutboundDate = supplierOutboundDate;
    }

    public Date getStorageDate() {
        return storageDate;
    }

    public void setStorageDate(Date storageDate) {
        this.storageDate = storageDate;
    }

    public Long getDeduction() {
        return deduction;
    }

    public void setDeduction(Long deduction) {
        this.deduction = deduction;
    }

    public Long getRankInfo() {
        return rankInfo;
    }

    public void setRankInfo(Long rankInfo) {
        this.rankInfo = rankInfo;
    }

    public Long getRankPersonId() {
        return rankPersonId;
    }

    public void setRankPersonId(Long rankPersonId) {
        this.rankPersonId = rankPersonId;
    }

    public String getRankPersonName() {
        return rankPersonName;
    }

    public void setRankPersonName(String rankPersonName) {
        this.rankPersonName = rankPersonName;
    }

    public String getFeeInfo() {
        return feeInfo;
    }

    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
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
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
