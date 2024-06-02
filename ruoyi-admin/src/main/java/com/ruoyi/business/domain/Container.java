package com.ruoyi.business.domain;

import java.util.Date;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集装箱对象 jiayuhua_container
 *
 * @author hongru
 * @date 2024-05-14
 */
@ApiModel(value = "集装箱")
public class Container extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "磅重异常: 0-磅差过大")
    private String poundException;

    @ApiModelProperty(value = "目的港口id")
    private Long targetId;

    @ApiModelProperty(value = "目的港口名称")
    private String targetName;

    @ApiModelProperty(value = "集装箱ID")
    private Long containerId;

    @Excel(name = "集装箱编号")
    @ApiModelProperty(value = "集装箱编号")
    private String containerNo;

    @Excel(name = "集装箱状态: 0-待装箱;1-运输;2-异常;3-废弃;4-结束")
    @ApiModelProperty(value = "集装箱状态: 0-待装箱;1-运输;2-异常;3-废弃;4-结束")
    private String containerType;

    @Excel(name = "封号")
    @ApiModelProperty(value = "封号")
    private String sealNumber;

    @Excel(name = "监装人")
    @ApiModelProperty(value = "监装人")
    private String packingSupervisor;

    @Excel(name = "监装人ID")
    @ApiModelProperty(value = "监装人ID")
    private Long packingSupervisorId;

    @Excel(name = "装箱地点")
    @ApiModelProperty(value = "装箱地点")
    private String loadingSpot;

    @Excel(name = "装箱地点ID")
    @ApiModelProperty(value = "装箱地点ID")
    private Long loadingSpotId;

    @Excel(name = "商品id")
    @ApiModelProperty(value = "商品id")
    private Long productId;

    @Excel(name = "商品名称")
    @ApiModelProperty(value = "商品名称")
    private String productName;

    @Excel(name = "商品数量")
    @ApiModelProperty(value = "商品数量")
    private Double productCount;

    @Excel(name = "商品采购价")
    @ApiModelProperty(value = "商品采购价")
    private Double productPurchasePrice;

    @Excel(name = "商品销售价")
    @ApiModelProperty(value = "商品销售价")
    private Double productSalesPrice;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "装箱日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "装箱日期")
    private Date packageDate;

    @Excel(name = "到港日期")
    @ApiModelProperty(value = "到港日期")
    private String arrivalDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "提货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "提货日期")
    private Date pickDate;

    @Excel(name = "是否采购扣款")
    @ApiModelProperty(value = "是否采购扣款")
    private String purchaseDeduction;

    @Excel(name = "采购扣款原因")
    @ApiModelProperty(value = "采购扣款原因")
    private String purchaseDeductionReason;

    @Excel(name = "是否销售扣款")
    @ApiModelProperty(value = "是否销售扣款")
    private String salesDeduction;

    @Excel(name = "销售扣款原因")
    @ApiModelProperty(value = "销售扣款原因")
    private String salesDeductionReason;

    @Excel(name = "费用信息")
    @ApiModelProperty(value = "费用信息")
    private String feeInfo;

    public Long getTargetId() {
        return targetId;
    }

    public void setTargetId(Long targetId) {
        this.targetId = targetId;
    }

    public String getTargetName() {
        return targetName;
    }

    public void setTargetName(String targetName) {
        this.targetName = targetName;
    }

    @Excel(name = "应收货款")
    @ApiModelProperty(value = "应收货款")
    private String receiveFeeinfo;

    public void setContainerId(Long containerId) {
        this.containerId = containerId;
    }

    public Long getContainerId() {
        return containerId;
    }
    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
    }

    public String getContainerNo() {
        return containerNo;
    }
    public void setContainerType(String containerType) {
        this.containerType = containerType;
    }

    public String getContainerType() {
        return containerType;
    }
    public void setSealNumber(String sealNumber) {
        this.sealNumber = sealNumber;
    }

    public String getSealNumber() {
        return sealNumber;
    }
    public void setPackingSupervisor(String packingSupervisor) {
        this.packingSupervisor = packingSupervisor;
    }

    public String getPackingSupervisor() {
        return packingSupervisor;
    }
    public void setPackingSupervisorId(Long packingSupervisorId) {
        this.packingSupervisorId = packingSupervisorId;
    }

    public Long getPackingSupervisorId() {
        return packingSupervisorId;
    }
    public void setLoadingSpot(String loadingSpot) {
        this.loadingSpot = loadingSpot;
    }

    public String getLoadingSpot() {
        return loadingSpot;
    }
    public void setLoadingSpotId(Long loadingSpotId) {
        this.loadingSpotId = loadingSpotId;
    }

    public Long getLoadingSpotId() {
        return loadingSpotId;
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
    public void setProductCount(Double productCount) {
        this.productCount = productCount;
    }

    public Double getProductCount() {
        return Optional.ofNullable(productCount).orElse(0.0);
    }
    public void setProductPurchasePrice(Double productPurchasePrice) {
        this.productPurchasePrice = productPurchasePrice;
    }

    public Double getProductPurchasePrice() {
        return productPurchasePrice;
    }
    public void setProductSalesPrice(Double productSalesPrice) {
        this.productSalesPrice = productSalesPrice;
    }

    public Double getProductSalesPrice() {
        return productSalesPrice;
    }
    public void setPackageDate(Date packageDate) {
        this.packageDate = packageDate;
    }

    public Date getPackageDate() {
        return packageDate;
    }
    public void setArrivalDate(String arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public String getArrivalDate() {
        return arrivalDate;
    }
    public void setPickDate(Date pickDate) {
        this.pickDate = pickDate;
    }

    public Date getPickDate() {
        return pickDate;
    }
    public void setPurchaseDeduction(String purchaseDeduction) {
        this.purchaseDeduction = purchaseDeduction;
    }

    public String getPurchaseDeduction() {
        return purchaseDeduction;
    }
    public void setPurchaseDeductionReason(String purchaseDeductionReason) {
        this.purchaseDeductionReason = purchaseDeductionReason;
    }

    public String getPurchaseDeductionReason() {
        return purchaseDeductionReason;
    }
    public void setSalesDeduction(String salesDeduction) {
        this.salesDeduction = salesDeduction;
    }

    public String getSalesDeduction() {
        return salesDeduction;
    }
    public void setSalesDeductionReason(String salesDeductionReason) {
        this.salesDeductionReason = salesDeductionReason;
    }

    public String getSalesDeductionReason() {
        return salesDeductionReason;
    }
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
    }
    public void setReceiveFeeInfo(String receiveFeeinfo) {
        this.receiveFeeinfo = receiveFeeinfo;
    }

    public String getReceiveFeeInfo() {
        return receiveFeeinfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("containerId", getContainerId())
                .append("containerNo", getContainerNo())
                .append("containerType", getContainerType())
                .append("sealNumber", getSealNumber())
                .append("packingSupervisor", getPackingSupervisor())
                .append("packingSupervisorId", getPackingSupervisorId())
                .append("loadingSpot", getLoadingSpot())
                .append("loadingSpotId", getLoadingSpotId())
                .append("productId", getProductId())
                .append("productName", getProductName())
                .append("productCount", getProductCount())
                .append("productPurchasePrice", getProductPurchasePrice())
                .append("productSalesPrice", getProductSalesPrice())
                .append("packageDate", getPackageDate())
                .append("arrivalDate", getArrivalDate())
                .append("pickDate", getPickDate())
                .append("purchaseDeduction", getPurchaseDeduction())
                .append("purchaseDeductionReason", getPurchaseDeductionReason())
                .append("salesDeduction", getSalesDeduction())
                .append("salesDeductionReason", getSalesDeductionReason())
                .append("feeInfo", getFeeInfo())
                .append("receiveFeeInfo", getReceiveFeeInfo())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }

    public String getPoundException() {
        return poundException;
    }

    public void setPoundException(String poundException) {
        this.poundException = poundException;
    }
}
