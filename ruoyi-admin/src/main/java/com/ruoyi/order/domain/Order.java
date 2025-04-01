package com.ruoyi.order.domain;

import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 订单管理对象 cy_order
 * 
 * @author hongru.super@gmail.com
 * @date 2025-03-18
 */
@ApiModel(value = "订单管理")
public class Order extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "编码")
    @ApiModelProperty(value = "编码")
    private String code;

    @Excel(name = "订单类型")
    @ApiModelProperty(value = "订单类型")
    private String type;

    @ApiModelProperty(value = "单号")
    private String serialNumber;

    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户")
    @ApiModelProperty(value = "客户")
    private String customerName;

    @Excel(name = "电话")
    @ApiModelProperty(value = "电话")
    private String phone;

    @Excel(name = "地址")
    @ApiModelProperty(value = "地址")
    private String address;

    @ApiModelProperty(value = "业务员编号")
    private Long businessId;

    @Excel(name = "业务员")
    @ApiModelProperty(value = "业务员")
    private String businessName;

    @Excel(name = "下单人")
    @ApiModelProperty(value = "下单人")
    private String orderPeople;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "下单日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "下单日期")
    private Date orderDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "出货日期")
    private Date deliveryDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "安装日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "安装日期")
    private Date installDate;

    @Excel(name = "付款凭证")
    @ApiModelProperty(value = "付款凭证")
    private String paymentCertificate;

    @Excel(name = "运费")
    @ApiModelProperty(value = "运费")
    private Double transFee;

    @Excel(name = "安装费")
    @ApiModelProperty(value = "安装费")
    private Double installFee;

    @Excel(name = "税金")
    @ApiModelProperty(value = "税金")
    private Double tax;

    @Excel(name = "其他费用")
    @ApiModelProperty(value = "其他费用")
    private Double extraFee;

    @Excel(name = "利润")
    @ApiModelProperty(value = "利润")
    private Double profit;

    @Excel(name = "合同总价")
    @ApiModelProperty(value = "合同总价")
    private Double totalAmount;

    @Excel(name = "回单")
    @ApiModelProperty(value = "回单")
    private String refund;

    @Excel(name = "出货方式")
    @ApiModelProperty(value = "出货方式")
    private String deliveryMethod;

    @Excel(name = "重量")
    @ApiModelProperty(value = "重量")
    private Double weight;

    @Excel(name = "体积")
    @ApiModelProperty(value = "体积")
    private Double volume;

    @Excel(name = "货架类型")
    @ApiModelProperty(value = "货架类型")
    private String shelvesType;

    @Excel(name = "订单状态")
    @ApiModelProperty(value = "订单状态")
    private String status;

    @ApiModelProperty(value = "拓展元数据")
    private String metadata;

    @ApiModelProperty(value = "租户id")
    private String tenantId;

    @ApiModelProperty(value = "乐观锁版本号")
    private Long version;

    @ApiModelProperty(value = "删除标记: 0-正常;2-删除")
    private String delFlag;

    @ApiModelProperty(value = "订单产品")
    private List<OrderProduct> orderProductList;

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
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getSerialNumber() {
        return serialNumber;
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
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
    public void setBusinessId(Long businessId) {
        this.businessId = businessId;
    }

    public Long getBusinessId() {
        return businessId;
    }
    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getBusinessName() {
        return businessName;
    }
    public void setOrderPeople(String orderPeople) {
        this.orderPeople = orderPeople;
    }

    public String getOrderPeople() {
        return orderPeople;
    }
    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public Date getOrderDate() {
        return orderDate;
    }
    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }
    public void setInstallDate(Date installDate) {
        this.installDate = installDate;
    }

    public Date getInstallDate() {
        return installDate;
    }
    public void setPaymentCertificate(String paymentCertificate) {
        this.paymentCertificate = paymentCertificate;
    }

    public String getPaymentCertificate() {
        return paymentCertificate;
    }
    public void setTransFee(Double transFee) {
        this.transFee = transFee;
    }

    public Double getTransFee() {
        return transFee;
    }
    public void setInstallFee(Double installFee) {
        this.installFee = installFee;
    }

    public Double getInstallFee() {
        return installFee;
    }
    public void setTax(Double tax) {
        this.tax = tax;
    }

    public Double getTax() {
        return tax;
    }
    public void setExtraFee(Double extraFee) {
        this.extraFee = extraFee;
    }

    public Double getExtraFee() {
        return extraFee;
    }
    public void setProfit(Double profit) {
        this.profit = profit;
    }

    public Double getProfit() {
        return profit;
    }
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }
    public void setRefund(String refund) {
        this.refund = refund;
    }

    public String getRefund() {
        return refund;
    }
    public void setDeliveryMethod(String deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    public String getDeliveryMethod() {
        return deliveryMethod;
    }
    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getWeight() {
        return weight;
    }
    public void setVolume(Double volume) {
        this.volume = volume;
    }

    public Double getVolume() {
        return volume;
    }
    public void setShelvesType(String shelvesType) {
        this.shelvesType = shelvesType;
    }

    public String getShelvesType() {
        return shelvesType;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public String getMetadata() {
        return metadata;
    }
    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getTenantId() {
        return tenantId;
    }
    public void setVersion(Long version) {
        this.version = version;
    }

    public Long getVersion() {
        return version;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public List<OrderProduct> getOrderProductList() {
        return orderProductList;
    }

    public void setOrderProductList(List<OrderProduct> orderProductList) {
        this.orderProductList = orderProductList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("code", getCode())
                .append("type", getType())
                .append("serialNumber", getSerialNumber())
                .append("customerId", getCustomerId())
                .append("customerName", getCustomerName())
                .append("phone", getPhone())
                .append("address", getAddress())
                .append("businessId", getBusinessId())
                .append("businessName", getBusinessName())
                .append("orderPeople", getOrderPeople())
                .append("orderDate", getOrderDate())
                .append("deliveryDate", getDeliveryDate())
                .append("installDate", getInstallDate())
                .append("paymentCertificate", getPaymentCertificate())
                .append("transFee", getTransFee())
                .append("installFee", getInstallFee())
                .append("tax", getTax())
                .append("extraFee", getExtraFee())
                .append("profit", getProfit())
                .append("totalAmount", getTotalAmount())
                .append("refund", getRefund())
                .append("deliveryMethod", getDeliveryMethod())
                .append("weight", getWeight())
                .append("volume", getVolume())
                .append("shelvesType", getShelvesType())
                .append("status", getStatus())
                .append("remark", getRemark())
                .append("metadata", getMetadata())
                .append("tenantId", getTenantId())
                .append("version", getVersion())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("orderProductList", getOrderProductList())
                .toString();
    }
}
