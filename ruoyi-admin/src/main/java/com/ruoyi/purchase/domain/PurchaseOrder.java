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
 * 采购单对象 jyh_purchase_order
 * 
 * @author hongru
 * @date 2025-03-07
 */
@ApiModel(value = "采购单")
public class PurchaseOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "合同号")
    @ApiModelProperty(value = "合同号")
    private String contractCode;

    @Excel(name = "供应商编号")
    @ApiModelProperty(value = "供应商编号")
    private Long supplierId;

    @Excel(name = "供应商名称")
    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "合同签订日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "合同签订日期")
    private Date signDate;

    @Excel(name = "计量单位")
    @ApiModelProperty(value = "计量单位")
    private String countUnit;

    @Excel(name = "箱数")
    @ApiModelProperty(value = "箱数")
    private Long containerCount;

    @Excel(name = "合同数量")
    @ApiModelProperty(value = "合同数量")
    private Double contractCount;

    @Excel(name = "结算吨数")
    @ApiModelProperty(value = "结算吨数")
    private Double closeCount;

    @Excel(name = "合同单价")
    @ApiModelProperty(value = "合同单价")
    private Double contractUnitPrice;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "合同交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "合同交货日期")
    private Date contractDeliveryDate;

    @Excel(name = "本单位负责人编号")
    @ApiModelProperty(value = "本单位负责人编号")
    private Long chargerId;

    @Excel(name = "本单位负责人名称")
    @ApiModelProperty(value = "本单位负责人名称")
    private String chargerName;

    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private Long productId;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    @Excel(name = "年份")
    @ApiModelProperty(value = "年份")
    private String productYear;

    @Excel(name = "产地")
    @ApiModelProperty(value = "产地")
    private String productionAddress;

    @Excel(name = "税率")
    @ApiModelProperty(value = "税率")
    private Double taxRate;

    @Excel(name = "税额")
    @ApiModelProperty(value = "税额")
    private Double taxAmount;

    @Excel(name = "不含税额金额")
    @ApiModelProperty(value = "不含税额金额")
    private Double taxOutAmount;

    @Excel(name = "总金额")
    @ApiModelProperty(value = "总金额")
    private Double totalAmount;

    @Excel(name = "容量")
    @ApiModelProperty(value = "容量")
    private Double capacity;

    @Excel(name = "融资公司编号")
    @ApiModelProperty(value = "融资公司编号")
    private Long financeId;

    @Excel(name = "融资公司名称")
    @ApiModelProperty(value = "融资公司名称")
    private String financeName;

    @Excel(name = "融资合同编号")
    @ApiModelProperty(value = "融资合同编号")
    private Long financeContractId;

    @Excel(name = "融资合同编码")
    @ApiModelProperty(value = "融资合同编码")
    private String financeContractCode;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @Excel(name = "已付款金额")
    @ApiModelProperty(value = "已付款金额")
    private Double payedAmount;

    @Excel(name = "水分标准")
    @ApiModelProperty(value = "水分标准")
    private String moistureStand;

    @Excel(name = "呕吐毒素标准")
    @ApiModelProperty(value = "呕吐毒素标准")
    private String vomitStand;

    @Excel(name = "霉变标准")
    @ApiModelProperty(value = "霉变标准")
    private String mildewStand;

    @Excel(name = "赤霉素毒素标准")
    @ApiModelProperty(value = "赤霉素毒素标准")
    private String gibberellinsStand;

    @Excel(name = "其他质量标准信息")
    @ApiModelProperty(value = "其他质量标准信息")
    private String extStandInfo;

    @Excel(name = "是否过筛")
    @ApiModelProperty(value = "是否过筛")
    private String isFilter;

    @Excel(name = "是否吹风")
    @ApiModelProperty(value = "是否吹风")
    private String isDray;

    @Excel(name = "是否包到港")
    @ApiModelProperty(value = "是否包到港")
    private String isArrivePort;

    @Excel(name = "拖车费")
    @ApiModelProperty(value = "拖车费")
    private Double dragFee;

    @Excel(name = "其他费用信息")
    @ApiModelProperty(value = "其他费用信息")
    private String otherFee;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "付款日期")
    private Date payDate;

    @Excel(name = "结算磅类型")
    @ApiModelProperty(value = "结算磅类型")
    private String closePoundType;

    @Excel(name = "扣款情况")
    @ApiModelProperty(value = "扣款情况")
    private String deduceInfo;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }

    public String getContractCode() {
        return contractCode;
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
    public void setCountUnit(String countUnit) {
        this.countUnit = countUnit;
    }

    public String getCountUnit() {
        return countUnit;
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
    public void setCloseCount(Double closeCount) {
        this.closeCount = closeCount;
    }

    public Double getCloseCount() {
        return closeCount;
    }
    public void setContractUnitPrice(Double contractUnitPrice) {
        this.contractUnitPrice = contractUnitPrice;
    }

    public Double getContractUnitPrice() {
        return contractUnitPrice;
    }
    public void setContractDeliveryDate(Date contractDeliveryDate) {
        this.contractDeliveryDate = contractDeliveryDate;
    }

    public Date getContractDeliveryDate() {
        return contractDeliveryDate;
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
    public void setProductYear(String productYear) {
        this.productYear = productYear;
    }

    public String getProductYear() {
        return productYear;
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
    public void setTaxAmount(Double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public Double getTaxAmount() {
        return taxAmount;
    }
    public void setTaxOutAmount(Double taxOutAmount) {
        this.taxOutAmount = taxOutAmount;
    }

    public Double getTaxOutAmount() {
        return taxOutAmount;
    }
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }
    public void setCapacity(Double capacity) {
        this.capacity = capacity;
    }

    public Double getCapacity() {
        return capacity;
    }
    public void setFinanceId(Long financeId) {
        this.financeId = financeId;
    }

    public Long getFinanceId() {
        return financeId;
    }
    public void setFinanceName(String financeName) {
        this.financeName = financeName;
    }

    public String getFinanceName() {
        return financeName;
    }
    public void setFinanceContractId(Long financeContractId) {
        this.financeContractId = financeContractId;
    }

    public Long getFinanceContractId() {
        return financeContractId;
    }
    public void setFinanceContractCode(String financeContractCode) {
        this.financeContractCode = financeContractCode;
    }

    public String getFinanceContractCode() {
        return financeContractCode;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setPayedAmount(Double payedAmount) {
        this.payedAmount = payedAmount;
    }

    public Double getPayedAmount() {
        return payedAmount;
    }
    public void setMoistureStand(String moistureStand) {
        this.moistureStand = moistureStand;
    }

    public String getMoistureStand() {
        return moistureStand;
    }
    public void setVomitStand(String vomitStand) {
        this.vomitStand = vomitStand;
    }

    public String getVomitStand() {
        return vomitStand;
    }
    public void setMildewStand(String mildewStand) {
        this.mildewStand = mildewStand;
    }

    public String getMildewStand() {
        return mildewStand;
    }
    public void setGibberellinsStand(String gibberellinsStand) {
        this.gibberellinsStand = gibberellinsStand;
    }

    public String getGibberellinsStand() {
        return gibberellinsStand;
    }
    public void setExtStandInfo(String extStandInfo) {
        this.extStandInfo = extStandInfo;
    }

    public String getExtStandInfo() {
        return extStandInfo;
    }
    public void setIsFilter(String isFilter) {
        this.isFilter = isFilter;
    }

    public String getIsFilter() {
        return isFilter;
    }
    public void setIsDray(String isDray) {
        this.isDray = isDray;
    }

    public String getIsDray() {
        return isDray;
    }
    public void setIsArrivePort(String isArrivePort) {
        this.isArrivePort = isArrivePort;
    }

    public String getIsArrivePort() {
        return isArrivePort;
    }
    public void setDragFee(Double dragFee) {
        this.dragFee = dragFee;
    }

    public Double getDragFee() {
        return dragFee;
    }
    public void setOtherFee(String otherFee) {
        this.otherFee = otherFee;
    }

    public String getOtherFee() {
        return otherFee;
    }
    public void setPayDate(Date payDate) {
        this.payDate = payDate;
    }

    public Date getPayDate() {
        return payDate;
    }
    public void setClosePoundType(String closePoundType) {
        this.closePoundType = closePoundType;
    }

    public String getClosePoundType() {
        return closePoundType;
    }
    public void setDeduceInfo(String deduceInfo) {
        this.deduceInfo = deduceInfo;
    }

    public String getDeduceInfo() {
        return deduceInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("contractCode", getContractCode())
            .append("supplierId", getSupplierId())
            .append("supplierName", getSupplierName())
            .append("signDate", getSignDate())
            .append("countUnit", getCountUnit())
            .append("containerCount", getContainerCount())
            .append("contractCount", getContractCount())
            .append("closeCount", getCloseCount())
            .append("contractUnitPrice", getContractUnitPrice())
            .append("contractDeliveryDate", getContractDeliveryDate())
            .append("chargerId", getChargerId())
            .append("chargerName", getChargerName())
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("productYear", getProductYear())
            .append("productionAddress", getProductionAddress())
            .append("taxRate", getTaxRate())
            .append("taxAmount", getTaxAmount())
            .append("taxOutAmount", getTaxOutAmount())
            .append("totalAmount", getTotalAmount())
            .append("capacity", getCapacity())
            .append("financeId", getFinanceId())
            .append("financeName", getFinanceName())
            .append("financeContractId", getFinanceContractId())
            .append("financeContractCode", getFinanceContractCode())
            .append("status", getStatus())
            .append("payedAmount", getPayedAmount())
            .append("moistureStand", getMoistureStand())
            .append("vomitStand", getVomitStand())
            .append("mildewStand", getMildewStand())
            .append("gibberellinsStand", getGibberellinsStand())
            .append("extStandInfo", getExtStandInfo())
            .append("isFilter", getIsFilter())
            .append("isDray", getIsDray())
            .append("isArrivePort", getIsArrivePort())
            .append("dragFee", getDragFee())
            .append("otherFee", getOtherFee())
            .append("payDate", getPayDate())
            .append("closePoundType", getClosePoundType())
            .append("deduceInfo", getDeduceInfo())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
