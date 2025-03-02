package com.ruoyi.business.purchase.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购订单对象 jyh_purchase_order
 * 
 * @author hongru
 * @date 2025-03-02
 */
@ApiModel(value = "采购订单")
public class PurchaseOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "采购订单编号")
    private Long id;

    @Excel(name = "采购订单编码")
    @ApiModelProperty(value = "采购订单编码")
    private String code;

    @Excel(name = "供应商编号")
    @ApiModelProperty(value = "供应商编号")
    private Long supplierId;

    @Excel(name = "供应商名称")
    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "合同签订时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "合同签订时间")
    private Date signDate;

    @Excel(name = "计量单位")
    @ApiModelProperty(value = "计量单位")
    private String unit;

    @Excel(name = "箱数")
    @ApiModelProperty(value = "箱数")
    private Long containerCount;

    @Excel(name = "合同数量")
    @ApiModelProperty(value = "合同数量")
    private Double contractCount;

    @Excel(name = "结算数量")
    @ApiModelProperty(value = "结算数量")
    private Double settleCount;

    @Excel(name = "合同单价")
    @ApiModelProperty(value = "合同单价")
    private Double contractPrice;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "交货日期")
    private Date deliveryDate;

    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private Long productId;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    @Excel(name = "产品年份")
    @ApiModelProperty(value = "产品年份")
    private String year;

    @Excel(name = "是否过筛")
    @ApiModelProperty(value = "是否过筛")
    private String isFilter;

    @Excel(name = "是否吹风")
    @ApiModelProperty(value = "是否吹风")
    private String isWind;

    @Excel(name = "结算磅类型")
    @ApiModelProperty(value = "结算磅类型")
    private String settlePoundType;

    @Excel(name = "产地")
    @ApiModelProperty(value = "产地")
    private String productionAddress;

    @Excel(name = "税率")
    @ApiModelProperty(value = "税率")
    private Double taxRate;

    @Excel(name = "税费")
    @ApiModelProperty(value = "税费")
    private Double taxFee;

    @Excel(name = "总金额(不含税)")
    @ApiModelProperty(value = "总金额(不含税)")
    private Double totalAmount;

    @Excel(name = "价税合计")
    @ApiModelProperty(value = "价税合计")
    private Double totalTax;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开票时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "开票时间")
    private Date billDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结算尾款时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "结算尾款时间")
    private Date settleAmountDate;

    @Excel(name = "拖车费类型")
    @ApiModelProperty(value = "拖车费类型")
    private Double dragFeeType;

    @Excel(name = "其他费用信息")
    @ApiModelProperty(value = "其他费用信息")
    private String otherFeeInfo;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "付款时间")
    private Date payDate;

    @Excel(name = "拖车费")
    @ApiModelProperty(value = "拖车费")
    private Double dragFee;

    @Excel(name = "异常状态")
    @ApiModelProperty(value = "异常状态")
    private String errorStatus;

    @Excel(name = "异常描述")
    @ApiModelProperty(value = "异常描述")
    private String errorDesc;

    @Excel(name = "是否包到港")
    @ApiModelProperty(value = "是否包到港")
    private String isCoverToPort;

    @Excel(name = "合同状态")
    @ApiModelProperty(value = "合同状态")
    private String status;

    @Excel(name = "负责人编号")
    @ApiModelProperty(value = "负责人编号")
    private Long chargeId;

    @Excel(name = "负责人姓名")
    @ApiModelProperty(value = "负责人姓名")
    private String chargeName;

    @Excel(name = "质量标准")
    @ApiModelProperty(value = "质量标准")
    private String qualityStand;

    @Excel(name = "扣款信息")
    @ApiModelProperty(value = "扣款信息")
    private String deduceInfo;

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
    public void setSignDate(Date signDate) {
        this.signDate = signDate;
    }

    public Date getSignDate() {
        return signDate;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
    public void setContainerCount(Long containerCount) {
        this.containerCount = containerCount;
    }

    public Long getContainerCount() {
        return containerCount;
    }
    public void setContractCount(Double contractCount) {
        this.contractCount = contractCount;
    }

    public Double getContractCount() {
        return contractCount;
    }
    public void setSettleCount(Double settleCount) {
        this.settleCount = settleCount;
    }

    public Double getSettleCount() {
        return settleCount;
    }
    public void setContractPrice(Double contractPrice) {
        this.contractPrice = contractPrice;
    }

    public Double getContractPrice() {
        return contractPrice;
    }
    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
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
    public void setYear(String year) {
        this.year = year;
    }

    public String getYear() {
        return year;
    }
    public void setIsFilter(String isFilter) {
        this.isFilter = isFilter;
    }

    public String getIsFilter() {
        return isFilter;
    }
    public void setIsWind(String isWind) {
        this.isWind = isWind;
    }

    public String getIsWind() {
        return isWind;
    }
    public void setSettlePoundType(String settlePoundType) {
        this.settlePoundType = settlePoundType;
    }

    public String getSettlePoundType() {
        return settlePoundType;
    }
    public void setProductionAddress(String productionAddress) {
        this.productionAddress = productionAddress;
    }

    public String getProductionAddress() {
        return productionAddress;
    }
    public void setTaxRate(Double taxRate) {
        this.taxRate = taxRate;
    }

    public Double getTaxRate() {
        return taxRate;
    }
    public void setTaxFee(Double taxFee) {
        this.taxFee = taxFee;
    }

    public Double getTaxFee() {
        return taxFee;
    }
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalTax(Double totalTax) {
        this.totalTax = totalTax;
    }

    public Double getTotalTax() {
        return totalTax;
    }
    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getBillDate() {
        return billDate;
    }
    public void setSettleAmountDate(Date settleAmountDate) {
        this.settleAmountDate = settleAmountDate;
    }

    public Date getSettleAmountDate() {
        return settleAmountDate;
    }
    public void setDragFeeType(Double dragFeeType) {
        this.dragFeeType = dragFeeType;
    }

    public Double getDragFeeType() {
        return dragFeeType;
    }
    public void setOtherFeeInfo(String otherFeeInfo) {
        this.otherFeeInfo = otherFeeInfo;
    }

    public String getOtherFeeInfo() {
        return otherFeeInfo;
    }
    public void setPayDate(Date payDate) {
        this.payDate = payDate;
    }

    public Date getPayDate() {
        return payDate;
    }
    public void setDragFee(Double dragFee) {
        this.dragFee = dragFee;
    }

    public Double getDragFee() {
        return dragFee;
    }
    public void setErrorStatus(String errorStatus) {
        this.errorStatus = errorStatus;
    }

    public String getErrorStatus() {
        return errorStatus;
    }
    public void setErrorDesc(String errorDesc) {
        this.errorDesc = errorDesc;
    }

    public String getErrorDesc() {
        return errorDesc;
    }
    public void setIsCoverToPort(String isCoverToPort) {
        this.isCoverToPort = isCoverToPort;
    }

    public String getIsCoverToPort() {
        return isCoverToPort;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setChargeId(Long chargeId) {
        this.chargeId = chargeId;
    }

    public Long getChargeId() {
        return chargeId;
    }
    public void setChargeName(String chargeName) {
        this.chargeName = chargeName;
    }

    public String getChargeName() {
        return chargeName;
    }
    public void setQualityStand(String qualityStand) {
        this.qualityStand = qualityStand;
    }

    public String getQualityStand() {
        return qualityStand;
    }
    public void setDeduceInfo(String deduceInfo) {
        this.deduceInfo = deduceInfo;
    }

    public String getDeduceInfo() {
        return deduceInfo;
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
            .append("supplierId", getSupplierId())
            .append("supplierName", getSupplierName())
            .append("signDate", getSignDate())
            .append("unit", getUnit())
            .append("containerCount", getContainerCount())
            .append("contractCount", getContractCount())
            .append("settleCount", getSettleCount())
            .append("contractPrice", getContractPrice())
            .append("deliveryDate", getDeliveryDate())
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("year", getYear())
            .append("isFilter", getIsFilter())
            .append("isWind", getIsWind())
            .append("settlePoundType", getSettlePoundType())
            .append("productionAddress", getProductionAddress())
            .append("taxRate", getTaxRate())
            .append("taxFee", getTaxFee())
            .append("totalAmount", getTotalAmount())
            .append("totalTax", getTotalTax())
            .append("billDate", getBillDate())
            .append("settleAmountDate", getSettleAmountDate())
            .append("dragFeeType", getDragFeeType())
            .append("otherFeeInfo", getOtherFeeInfo())
            .append("payDate", getPayDate())
            .append("dragFee", getDragFee())
            .append("errorStatus", getErrorStatus())
            .append("errorDesc", getErrorDesc())
            .append("isCoverToPort", getIsCoverToPort())
            .append("status", getStatus())
            .append("chargeId", getChargeId())
            .append("chargeName", getChargeName())
            .append("qualityStand", getQualityStand())
            .append("deduceInfo", getDeduceInfo())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
