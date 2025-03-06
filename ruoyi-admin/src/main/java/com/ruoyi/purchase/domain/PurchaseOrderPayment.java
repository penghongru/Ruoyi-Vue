package com.ruoyi.purchase.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购单付款明细对象 jyh_purchase_order_payment
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "采购单付款明细")
public class PurchaseOrderPayment extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "采购单编号")
    @ApiModelProperty(value = "采购单编号")
    private Long purchaseOrderId;

    @Excel(name = "采购单编码")
    @ApiModelProperty(value = "采购单编码")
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

    @Excel(name = "开户行")
    @ApiModelProperty(value = "开户行")
    private String openBank;

    @Excel(name = "付款方式")
    @ApiModelProperty(value = "付款方式")
    private String payMethod;

    @Excel(name = "付款类型")
    @ApiModelProperty(value = "付款类型")
    private String payType;

    @Excel(name = "付款商品数量")
    @ApiModelProperty(value = "付款商品数量")
    private Double payCount;

    @Excel(name = "应付金额合计")
    @ApiModelProperty(value = "应付金额合计")
    private Double totalAmount;

    @Excel(name = "实际付款金额")
    @ApiModelProperty(value = "实际付款金额")
    private Double actualAmount;

    @Excel(name = "未收金额")
    @ApiModelProperty(value = "未收金额")
    private Double prePayAmount;

    @Excel(name = "扣款金额")
    @ApiModelProperty(value = "扣款金额")
    private Double errorDeductAmount;

    @Excel(name = "扣款原因")
    @ApiModelProperty(value = "扣款原因")
    private String errorDeductReason;

    @Excel(name = "付款通知单模板")
    @ApiModelProperty(value = "付款通知单模板")
    private String notifyTemplate;

    @Excel(name = "录入人编号")
    @ApiModelProperty(value = "录入人编号")
    private Long recorderId;

    @Excel(name = "录入人名称")
    @ApiModelProperty(value = "录入人名称")
    private String recorderName;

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
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }
    public void setActualAmount(Double actualAmount) {
        this.actualAmount = actualAmount;
    }

    public Double getActualAmount() {
        return actualAmount;
    }
    public void setPrePayAmount(Double prePayAmount) {
        this.prePayAmount = prePayAmount;
    }

    public Double getPrePayAmount() {
        return prePayAmount;
    }
    public void setErrorDeductAmount(Double errorDeductAmount) {
        this.errorDeductAmount = errorDeductAmount;
    }

    public Double getErrorDeductAmount() {
        return errorDeductAmount;
    }
    public void setErrorDeductReason(String errorDeductReason) {
        this.errorDeductReason = errorDeductReason;
    }

    public String getErrorDeductReason() {
        return errorDeductReason;
    }
    public void setNotifyTemplate(String notifyTemplate) {
        this.notifyTemplate = notifyTemplate;
    }

    public String getNotifyTemplate() {
        return notifyTemplate;
    }
    public void setRecorderId(Long recorderId) {
        this.recorderId = recorderId;
    }

    public Long getRecorderId() {
        return recorderId;
    }
    public void setRecorderName(String recorderName) {
        this.recorderName = recorderName;
    }

    public String getRecorderName() {
        return recorderName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("purchaseOrderCode", getPurchaseOrderCode())
            .append("paymentDate", getPaymentDate())
            .append("supplierId", getSupplierId())
            .append("supplierName", getSupplierName())
            .append("openBank", getOpenBank())
            .append("payMethod", getPayMethod())
            .append("payType", getPayType())
            .append("payCount", getPayCount())
            .append("totalAmount", getTotalAmount())
            .append("actualAmount", getActualAmount())
            .append("prePayAmount", getPrePayAmount())
            .append("errorDeductAmount", getErrorDeductAmount())
            .append("errorDeductReason", getErrorDeductReason())
            .append("notifyTemplate", getNotifyTemplate())
            .append("recorderId", getRecorderId())
            .append("recorderName", getRecorderName())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
