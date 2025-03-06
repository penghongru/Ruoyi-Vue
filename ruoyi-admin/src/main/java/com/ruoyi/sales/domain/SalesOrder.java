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
 * 销售单对象 jyh_sales_order
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "销售单")
public class SalesOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "销售单号")
    @ApiModelProperty(value = "销售单号")
    private String code;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "销售日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "销售日期")
    private Date salesDate;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @Excel(name = "商品编号")
    @ApiModelProperty(value = "商品编号")
    private Long productId;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String productName;

    @Excel(name = "计量单位")
    @ApiModelProperty(value = "计量单位")
    private String valuateUnit;

    @Excel(name = "箱数")
    @ApiModelProperty(value = "箱数")
    private Long containerCount;

    @Excel(name = "合同数量")
    @ApiModelProperty(value = "合同数量")
    private Long contractCount;

    @Excel(name = "合同单价")
    @ApiModelProperty(value = "合同单价")
    private BigDecimal contractUnitPrice;

    @Excel(name = "总金额")
    @ApiModelProperty(value = "总金额")
    private BigDecimal totalAmount;

    @Excel(name = "不含税金额")
    @ApiModelProperty(value = "不含税金额")
    private BigDecimal outTaxAmount;

    @Excel(name = "税额")
    @ApiModelProperty(value = "税额")
    private BigDecimal taxAmount;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "合同交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "合同交货日期")
    private Date contractDeliveryDate;

    @Excel(name = "附件")
    @ApiModelProperty(value = "附件")
    private String appendix;

    @Excel(name = "结算方式")
    @ApiModelProperty(value = "结算方式")
    private String settleMethod;

    @Excel(name = "预付款利息")
    @ApiModelProperty(value = "预付款利息")
    private BigDecimal prePayInterest;

    @Excel(name = "预付款质量扣除")
    @ApiModelProperty(value = "预付款质量扣除")
    private BigDecimal preQualityDeduce;

    @Excel(name = "付款天数")
    @ApiModelProperty(value = "付款天数")
    private Long payDays;

    @Excel(name = "商品执行数量")
    @ApiModelProperty(value = "商品执行数量")
    private Long executeCount;

    @Excel(name = "销售结算重量合计")
    @ApiModelProperty(value = "销售结算重量合计")
    private BigDecimal salesPoundSum;

    @Excel(name = "运费")
    @ApiModelProperty(value = "运费")
    private BigDecimal transportFee;

    @Excel(name = "折算运费")
    @ApiModelProperty(value = "折算运费")
    private BigDecimal discountTransportFee;

    @Excel(name = "码头价")
    @ApiModelProperty(value = "码头价")
    private BigDecimal portFee;

    @Excel(name = "实际码头价")
    @ApiModelProperty(value = "实际码头价")
    private BigDecimal actualPortFee;

    @Excel(name = "预水分差")
    @ApiModelProperty(value = "预水分差")
    private String preMoisture;

    @Excel(name = "预毒素差")
    @ApiModelProperty(value = "预毒素差")
    private String preVomit;

    @Excel(name = "预损耗")
    @ApiModelProperty(value = "预损耗")
    private String preLoss;

    @Excel(name = "负责人编号")
    @ApiModelProperty(value = "负责人编号")
    private Long chargerId;

    @Excel(name = "负责人名称")
    @ApiModelProperty(value = "负责人名称")
    private String chargerName;

    @Excel(name = "执行状态")
    @ApiModelProperty(value = "执行状态")
    private String executeStatus;

    @Excel(name = "销售货款金额")
    @ApiModelProperty(value = "销售货款金额")
    private BigDecimal salesProductAmount;

    @Excel(name = "总扣款金额")
    @ApiModelProperty(value = "总扣款金额")
    private BigDecimal totalDeduceAmount;

    @Excel(name = "应收款金额")
    @ApiModelProperty(value = "应收款金额")
    private BigDecimal receiveAmount;

    @Excel(name = "对账状态")
    @ApiModelProperty(value = "对账状态")
    private String reconciliationStatus;

    @Excel(name = "开票状态")
    @ApiModelProperty(value = "开票状态")
    private String billStatus;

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
    public void setSalesDate(Date salesDate) {
        this.salesDate = salesDate;
    }

    public Date getSalesDate() {
        return salesDate;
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
    public void setValuateUnit(String valuateUnit) {
        this.valuateUnit = valuateUnit;
    }

    public String getValuateUnit() {
        return valuateUnit;
    }
    public void setContainerCount(Long containerCount) {
        this.containerCount = containerCount;
    }

    public Long getContainerCount() {
        return containerCount;
    }
    public void setContractCount(Long contractCount) {
        this.contractCount = contractCount;
    }

    public Long getContractCount() {
        return contractCount;
    }
    public void setContractUnitPrice(BigDecimal contractUnitPrice) {
        this.contractUnitPrice = contractUnitPrice;
    }

    public BigDecimal getContractUnitPrice() {
        return contractUnitPrice;
    }
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    public void setOutTaxAmount(BigDecimal outTaxAmount) {
        this.outTaxAmount = outTaxAmount;
    }

    public BigDecimal getOutTaxAmount() {
        return outTaxAmount;
    }
    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }
    public void setContractDeliveryDate(Date contractDeliveryDate) {
        this.contractDeliveryDate = contractDeliveryDate;
    }

    public Date getContractDeliveryDate() {
        return contractDeliveryDate;
    }
    public void setAppendix(String appendix) {
        this.appendix = appendix;
    }

    public String getAppendix() {
        return appendix;
    }
    public void setSettleMethod(String settleMethod) {
        this.settleMethod = settleMethod;
    }

    public String getSettleMethod() {
        return settleMethod;
    }
    public void setPrePayInterest(BigDecimal prePayInterest) {
        this.prePayInterest = prePayInterest;
    }

    public BigDecimal getPrePayInterest() {
        return prePayInterest;
    }
    public void setPreQualityDeduce(BigDecimal preQualityDeduce) {
        this.preQualityDeduce = preQualityDeduce;
    }

    public BigDecimal getPreQualityDeduce() {
        return preQualityDeduce;
    }
    public void setPayDays(Long payDays) {
        this.payDays = payDays;
    }

    public Long getPayDays() {
        return payDays;
    }
    public void setExecuteCount(Long executeCount) {
        this.executeCount = executeCount;
    }

    public Long getExecuteCount() {
        return executeCount;
    }
    public void setSalesPoundSum(BigDecimal salesPoundSum) {
        this.salesPoundSum = salesPoundSum;
    }

    public BigDecimal getSalesPoundSum() {
        return salesPoundSum;
    }
    public void setTransportFee(BigDecimal transportFee) {
        this.transportFee = transportFee;
    }

    public BigDecimal getTransportFee() {
        return transportFee;
    }
    public void setDiscountTransportFee(BigDecimal discountTransportFee) {
        this.discountTransportFee = discountTransportFee;
    }

    public BigDecimal getDiscountTransportFee() {
        return discountTransportFee;
    }
    public void setPortFee(BigDecimal portFee) {
        this.portFee = portFee;
    }

    public BigDecimal getPortFee() {
        return portFee;
    }
    public void setActualPortFee(BigDecimal actualPortFee) {
        this.actualPortFee = actualPortFee;
    }

    public BigDecimal getActualPortFee() {
        return actualPortFee;
    }
    public void setPreMoisture(String preMoisture) {
        this.preMoisture = preMoisture;
    }

    public String getPreMoisture() {
        return preMoisture;
    }
    public void setPreVomit(String preVomit) {
        this.preVomit = preVomit;
    }

    public String getPreVomit() {
        return preVomit;
    }
    public void setPreLoss(String preLoss) {
        this.preLoss = preLoss;
    }

    public String getPreLoss() {
        return preLoss;
    }
    public void setChargerId(Long chargerId) {
        this.chargerId = chargerId;
    }

    public Long getChargerId() {
        return chargerId;
    }
    public void setChargerName(String chargerName) {
        this.chargerName = chargerName;
    }

    public String getChargerName() {
        return chargerName;
    }
    public void setExecuteStatus(String executeStatus) {
        this.executeStatus = executeStatus;
    }

    public String getExecuteStatus() {
        return executeStatus;
    }
    public void setSalesProductAmount(BigDecimal salesProductAmount) {
        this.salesProductAmount = salesProductAmount;
    }

    public BigDecimal getSalesProductAmount() {
        return salesProductAmount;
    }
    public void setTotalDeduceAmount(BigDecimal totalDeduceAmount) {
        this.totalDeduceAmount = totalDeduceAmount;
    }

    public BigDecimal getTotalDeduceAmount() {
        return totalDeduceAmount;
    }
    public void setReceiveAmount(BigDecimal receiveAmount) {
        this.receiveAmount = receiveAmount;
    }

    public BigDecimal getReceiveAmount() {
        return receiveAmount;
    }
    public void setReconciliationStatus(String reconciliationStatus) {
        this.reconciliationStatus = reconciliationStatus;
    }

    public String getReconciliationStatus() {
        return reconciliationStatus;
    }
    public void setBillStatus(String billStatus) {
        this.billStatus = billStatus;
    }

    public String getBillStatus() {
        return billStatus;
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
            .append("salesDate", getSalesDate())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("valuateUnit", getValuateUnit())
            .append("containerCount", getContainerCount())
            .append("contractCount", getContractCount())
            .append("contractUnitPrice", getContractUnitPrice())
            .append("totalAmount", getTotalAmount())
            .append("outTaxAmount", getOutTaxAmount())
            .append("taxAmount", getTaxAmount())
            .append("contractDeliveryDate", getContractDeliveryDate())
            .append("appendix", getAppendix())
            .append("settleMethod", getSettleMethod())
            .append("prePayInterest", getPrePayInterest())
            .append("preQualityDeduce", getPreQualityDeduce())
            .append("payDays", getPayDays())
            .append("executeCount", getExecuteCount())
            .append("salesPoundSum", getSalesPoundSum())
            .append("transportFee", getTransportFee())
            .append("discountTransportFee", getDiscountTransportFee())
            .append("portFee", getPortFee())
            .append("actualPortFee", getActualPortFee())
            .append("preMoisture", getPreMoisture())
            .append("preVomit", getPreVomit())
            .append("preLoss", getPreLoss())
            .append("chargerId", getChargerId())
            .append("chargerName", getChargerName())
            .append("executeStatus", getExecuteStatus())
            .append("salesProductAmount", getSalesProductAmount())
            .append("totalDeduceAmount", getTotalDeduceAmount())
            .append("receiveAmount", getReceiveAmount())
            .append("reconciliationStatus", getReconciliationStatus())
            .append("billStatus", getBillStatus())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
