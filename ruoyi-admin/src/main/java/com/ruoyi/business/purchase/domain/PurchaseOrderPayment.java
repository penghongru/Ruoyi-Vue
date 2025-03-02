package com.ruoyi.business.purchase.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 采购订单付款明细对象 jyh_purchase_order_payment
 *
 * @author hongru
 * @date 2025-03-02
 */
@ApiModel(value = "采购订单付款明细")
public class PurchaseOrderPayment extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "采购订单编号")
    private Long id;

    @Excel(name = "采购订单编号")
    @ApiModelProperty(value = "采购订单编号")
    private Long purchaseOrderId;

    @Excel(name = "采购订单编号")
    @ApiModelProperty(value = "采购订单编号")
    private String purchaseOrderCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "付款日期")
    private Date paymentDate;

    @Excel(name = "供应商编号")
    @ApiModelProperty(value = "供应商编号")
    private Long supplierId;

    @Excel(name = "供应商名称")
    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @Excel(name = "供应商编号")
    @ApiModelProperty(value = "供应商编号")
    private String supplierCode;

    @Excel(name = "收款账户")
    @ApiModelProperty(value = "收款账户")
    private String receiveAccount;

    @Excel(name = "开户银行")
    @ApiModelProperty(value = "开户银行")
    private String openBank;

    @Excel(name = "付款方式")
    @ApiModelProperty(value = "付款方式")
    private String payMethod;

    @Excel(name = "付款类型")
    @ApiModelProperty(value = "付款类型")
    private String payType;

    @Excel(name = "付款数量")
    @ApiModelProperty(value = "付款数量")
    private Double payCount;

    @Excel(name = "付款金额")
    @ApiModelProperty(value = "付款金额")
    private Double totalPayAmount;

    @Excel(name = "实际付款金额")
    @ApiModelProperty(value = "实际付款金额")
    private Double actualPayAmount;

    @Excel(name = "待付款金额")
    @ApiModelProperty(value = "待付款金额")
    private Double prePayAmount;

    @Excel(name = "扣款金额")
    @ApiModelProperty(value = "扣款金额")
    private Double errorDeduce;

    @Excel(name = "扣款描述")
    @ApiModelProperty(value = "扣款描述")
    private String errorDeduceDesc;

    @Excel(name = "操作人编号")
    @ApiModelProperty(value = "操作人编号")
    private Long dealerId;

    @Excel(name = "操作人姓名")
    @ApiModelProperty(value = "操作人姓名")
    private String dealerName;

    @Excel(name = "付款单通知模板")
    @ApiModelProperty(value = "付款单通知模板")
    private String elcOrderTemplate;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public PurchaseOrderPayment() {
        super();
    }

    public PurchaseOrderPayment(Long purchaseOrderId) {
        super();
        this.purchaseOrderId = purchaseOrderId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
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

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Date getPaymentDate() {
        return paymentDate;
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

    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public void setReceiveAccount(String receiveAccount) {
        this.receiveAccount = receiveAccount;
    }

    public String getReceiveAccount() {
        return receiveAccount;
    }

    public void setOpenBank(String openBank) {
        this.openBank = openBank;
    }

    public String getOpenBank() {
        return openBank;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    public String getPayMethod() {
        return payMethod;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayCount(Double payCount) {
        this.payCount = payCount;
    }

    public Double getPayCount() {
        return payCount;
    }

    public void setTotalPayAmount(Double totalPayAmount) {
        this.totalPayAmount = totalPayAmount;
    }

    public Double getTotalPayAmount() {
        return totalPayAmount;
    }

    public void setActualPayAmount(Double actualPayAmount) {
        this.actualPayAmount = actualPayAmount;
    }

    public Double getActualPayAmount() {
        return actualPayAmount;
    }

    public void setPrePayAmount(Double prePayAmount) {
        this.prePayAmount = prePayAmount;
    }

    public Double getPrePayAmount() {
        return prePayAmount;
    }

    public void setErrorDeduce(Double errorDeduce) {
        this.errorDeduce = errorDeduce;
    }

    public Double getErrorDeduce() {
        return errorDeduce;
    }

    public void setErrorDeduceDesc(String errorDeduceDesc) {
        this.errorDeduceDesc = errorDeduceDesc;
    }

    public String getErrorDeduceDesc() {
        return errorDeduceDesc;
    }

    public void setDealerId(Long dealerId) {
        this.dealerId = dealerId;
    }

    public Long getDealerId() {
        return dealerId;
    }

    public void setDealerName(String dealerName) {
        this.dealerName = dealerName;
    }

    public String getDealerName() {
        return dealerName;
    }

    public void setElcOrderTemplate(String elcOrderTemplate) {
        this.elcOrderTemplate = elcOrderTemplate;
    }

    public String getElcOrderTemplate() {
        return elcOrderTemplate;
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
                .append("purchaseOrderId", getPurchaseOrderId())
                .append("purchaseOrderCode", getPurchaseOrderCode())
                .append("paymentDate", getPaymentDate())
                .append("supplierId", getSupplierId())
                .append("supplierName", getSupplierName())
                .append("supplierCode", getSupplierCode())
                .append("receiveAccount", getReceiveAccount())
                .append("openBank", getOpenBank())
                .append("payMethod", getPayMethod())
                .append("payType", getPayType())
                .append("payCount", getPayCount())
                .append("totalPayAmount", getTotalPayAmount())
                .append("actualPayAmount", getActualPayAmount())
                .append("prePayAmount", getPrePayAmount())
                .append("errorDeduce", getErrorDeduce())
                .append("errorDeduceDesc", getErrorDeduceDesc())
                .append("dealerId", getDealerId())
                .append("dealerName", getDealerName())
                .append("elcOrderTemplate", getElcOrderTemplate())
                .append("remark", getRemark())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
