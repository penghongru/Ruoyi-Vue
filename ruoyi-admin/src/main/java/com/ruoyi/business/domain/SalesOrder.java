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
 * 销售订单对象 jiayuhua_sales_order
 *
 * @author hongru
 * @date 2024-07-12
 */
@ApiModel(value = "销售订单")
public class SalesOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "销售订单id")
    private Long salesOrderId;

    @Excel(name = "销售订单编号")
    @ApiModelProperty(value = "销售订单编号")
    private String salesOrderNo;

    @Excel(name = "销售客户id")
    @ApiModelProperty(value = "销售客户id")
    private Long companyId;

    @Excel(name = "销售客户名称")
    @ApiModelProperty(value = "销售客户名称")
    private String companyName;

    @Excel(name = "销售订单状态")
    @ApiModelProperty(value = "销售订单状态")
    private String orderStatus;

    @Excel(name = "合同销售价")
    @ApiModelProperty(value = "合同销售价")
    private Double contractSalesPrice;

    @Excel(name = "费用信息")
    @ApiModelProperty(value = "费用信息")
    private String feeInfo;

    @Excel(name = "销售费用信息")
    @ApiModelProperty(value = "销售费用信息")
    private String salesFeeInfo;

    @Excel(name = "销售评分信息")
    @ApiModelProperty(value = "销售评分信息")
    private String rankInfo;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "卸货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "卸货日期")
    private Date dischargeDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "交货货日期")
    private Date deliveryDate;

    @Excel(name = "送货箱号")
    @ApiModelProperty(value = "送货箱号")
    private String boxNumber;

    @Excel(name = "销售合同号")
    @ApiModelProperty(value = "销售合同号")
    private String salesContract;

    @Excel(name = "销售客户磅")
    @ApiModelProperty(value = "销售客户磅")
    private Long salesCustomerPound;

    @Excel(name = "目的港磅")
    @ApiModelProperty(value = "目的港磅")
    private Long destinationPound;

    @Excel(name = "送货方式")
    @ApiModelProperty(value = "送货方式")
    private String deliveryMethod;

    @Excel(name = "销售质量")
    @ApiModelProperty(value = "销售质量")
    private Long salesQualityId;

    @Excel(name = "扣款")
    @ApiModelProperty(value = "扣款")
    private Double deduct;

    @Excel(name = "箱数")
    @ApiModelProperty(value = "箱数")
    private Double cartonNumber;

    @Excel(name = "开票情况")
    @ApiModelProperty(value = "开票情况")
    private String billStatus;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开票日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "开票日期")
    private Date billDate;

    @Excel(name = "保险情况")
    @ApiModelProperty(value = "保险情况")
    private String insuranceStatus;

    @Excel(name = "合同商品数量")
    @ApiModelProperty(value = "合同商品数量")
    private Double contractProductCount;

    @Excel(name = "目的港口id")
    @ApiModelProperty(value = "目的港口id")
    private Long targetPortId;

    @Excel(name = "目的港口名称")
    @ApiModelProperty(value = "目的港口名称")
    private String targetPortName;

    @Excel(name = "运费(标记用)")
    @ApiModelProperty(value = "运费(标记用)")
    private String transportFee;

    @Excel(name = "码头价(标记用)")
    @ApiModelProperty(value = "码头价(标记用)")
    private String portPrice;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "对账日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "对账日期")
    private Date recordDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "回款日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "回款日期")
    private Date refundDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订单日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "订单日期")
    private Date orderDate;

    @Excel(name = "结算磅类型")
    @ApiModelProperty(value = "结算磅类型")
    private String settlementPoundType;

    public void setSalesOrderId(Long salesOrderId) {
        this.salesOrderId = salesOrderId;
    }

    public Long getSalesOrderId() {
        return salesOrderId;
    }
    public void setSalesOrderNo(String salesOrderNo) {
        this.salesOrderNo = salesOrderNo;
    }

    public String getSalesOrderNo() {
        return salesOrderNo;
    }
    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public Long getCompanyId() {
        return companyId;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyName() {
        return companyName;
    }
    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getOrderStatus() {
        return orderStatus;
    }
    public void setContractSalesPrice(Double contractSalesPrice) {
        this.contractSalesPrice = contractSalesPrice;
    }

    public Double getContractSalesPrice() {
        return contractSalesPrice;
    }
    public void setFeeInfo(String feeInfo) {
        this.feeInfo = feeInfo;
    }

    public String getFeeInfo() {
        return feeInfo;
    }
    public void setSalesFeeInfo(String salesFeeInfo) {
        this.salesFeeInfo = salesFeeInfo;
    }

    public String getSalesFeeInfo() {
        return salesFeeInfo;
    }
    public void setRankInfo(String rankInfo) {
        this.rankInfo = rankInfo;
    }

    public String getRankInfo() {
        return rankInfo;
    }
    public void setDischargeDate(Date dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public Date getDischargeDate() {
        return dischargeDate;
    }
    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }
    public void setBoxNumber(String boxNumber) {
        this.boxNumber = boxNumber;
    }

    public String getBoxNumber() {
        return boxNumber;
    }
    public void setSalesContract(String salesContract) {
        this.salesContract = salesContract;
    }

    public String getSalesContract() {
        return salesContract;
    }
    public void setSalesCustomerPound(Long salesCustomerPound) {
        this.salesCustomerPound = salesCustomerPound;
    }

    public Long getSalesCustomerPound() {
        return salesCustomerPound;
    }
    public void setDestinationPound(Long destinationPound) {
        this.destinationPound = destinationPound;
    }

    public Long getDestinationPound() {
        return destinationPound;
    }
    public void setDeliveryMethod(String deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    public String getDeliveryMethod() {
        return deliveryMethod;
    }
    public void setSalesQualityId(Long salesQualityId) {
        this.salesQualityId = salesQualityId;
    }

    public Long getSalesQualityId() {
        return salesQualityId;
    }
    public void setDeduct(Double deduct) {
        this.deduct = deduct;
    }

    public Double getDeduct() {
        return deduct;
    }
    public void setCartonNumber(Double cartonNumber) {
        this.cartonNumber = cartonNumber;
    }

    public Double getCartonNumber() {
        return cartonNumber;
    }
    public void setBillStatus(String billStatus) {
        this.billStatus = billStatus;
    }

    public String getBillStatus() {
        return billStatus;
    }
    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getBillDate() {
        return billDate;
    }
    public void setInsuranceStatus(String insuranceStatus) {
        this.insuranceStatus = insuranceStatus;
    }

    public String getInsuranceStatus() {
        return insuranceStatus;
    }
    public void setContractProductCount(Double contractProductCount) {
        this.contractProductCount = contractProductCount;
    }

    public Double getContractProductCount() {
        return contractProductCount;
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
    public void setTransportFee(String transportFee) {
        this.transportFee = transportFee;
    }

    public String getTransportFee() {
        return transportFee;
    }
    public void setPortPrice(String portPrice) {
        this.portPrice = portPrice;
    }

    public String getPortPrice() {
        return portPrice;
    }
    public void setRecordDate(Date recordDate) {
        this.recordDate = recordDate;
    }

    public Date getRecordDate() {
        return recordDate;
    }
    public void setRefundDate(Date refundDate) {
        this.refundDate = refundDate;
    }

    public Date getRefundDate() {
        return refundDate;
    }
    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public Date getOrderDate() {
        return orderDate;
    }
    public void setSettlementPoundType(String settlementPoundType) {
        this.settlementPoundType = settlementPoundType;
    }

    public String getSettlementPoundType() {
        return settlementPoundType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("salesOrderId", getSalesOrderId())
                .append("salesOrderNo", getSalesOrderNo())
                .append("companyId", getCompanyId())
                .append("companyName", getCompanyName())
                .append("orderStatus", getOrderStatus())
                .append("contractSalesPrice", getContractSalesPrice())
                .append("feeInfo", getFeeInfo())
                .append("salesFeeInfo", getSalesFeeInfo())
                .append("rankInfo", getRankInfo())
                .append("dischargeDate", getDischargeDate())
                .append("deliveryDate", getDeliveryDate())
                .append("boxNumber", getBoxNumber())
                .append("salesContract", getSalesContract())
                .append("salesCustomerPound", getSalesCustomerPound())
                .append("destinationPound", getDestinationPound())
                .append("deliveryMethod", getDeliveryMethod())
                .append("salesQualityId", getSalesQualityId())
                .append("deduct", getDeduct())
                .append("cartonNumber", getCartonNumber())
                .append("billStatus", getBillStatus())
                .append("billDate", getBillDate())
                .append("insuranceStatus", getInsuranceStatus())
                .append("contractProductCount", getContractProductCount())
                .append("targetPortId", getTargetPortId())
                .append("targetPortName", getTargetPortName())
                .append("transportFee", getTransportFee())
                .append("portPrice", getPortPrice())
                .append("recordDate", getRecordDate())
                .append("refundDate", getRefundDate())
                .append("orderDate", getOrderDate())
                .append("settlementPoundType", getSettlementPoundType())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
