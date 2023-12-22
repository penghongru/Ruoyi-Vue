package com.ruoyi.sell.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售订单对象 jiayuhua_sales_order
 * 
 * @author hongru
 * @date 2023-12-22
 */
public class SalesOrder extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 合同编号 */
    @Excel(name = "合同编号")
    private String orderNum;

    /** 订货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderDate;

    /** 销售客户 */
    @Excel(name = "销售客户")
    private Long customerId;

    /** 商品id */
    @Excel(name = "商品id")
    private Long productId;

    /** 箱数 */
    @Excel(name = "箱数")
    private String packageCount;

    /** 合同数量 */
    @Excel(name = "合同数量")
    private String orderCount;

    /** 合同单价 */
    @Excel(name = "合同单价")
    private String orderUnitPrice;

    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 交货港口 */
    @Excel(name = "交货港口")
    private Long deliveryPortId;

    /** 交货地址 */
    @Excel(name = "交货地址")
    private String deliveryAddress;

    /** 提货方式 */
    @Excel(name = "提货方式")
    private String pickType;

    /** 结算方式 */
    @Excel(name = "结算方式")
    private String settleType;

    /** 预提资金利息 */
    @Excel(name = "预提资金利息")
    private String preFundInterest;

    /** 预提资粮风险金 */
    @Excel(name = "预提资粮风险金")
    private String preQualityRis;

    /** 折算码头价 */
    @Excel(name = "折算码头价")
    private String coverPortPrice;

    /** 开票 */
    @Excel(name = "开票")
    private String invoice;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setOrderNum(String orderNum){
        this.orderNum = orderNum;
    }

    public String getOrderNum(){
        return orderNum;
    }
    public void setOrderDate(Date orderDate){
        this.orderDate = orderDate;
    }

    public Date getOrderDate(){
        return orderDate;
    }
    public void setCustomerId(Long customerId){
        this.customerId = customerId;
    }

    public Long getCustomerId(){
        return customerId;
    }
    public void setProductId(Long productId){
        this.productId = productId;
    }

    public Long getProductId(){
        return productId;
    }
    public void setPackageCount(String packageCount){
        this.packageCount = packageCount;
    }

    public String getPackageCount(){
        return packageCount;
    }
    public void setOrderCount(String orderCount){
        this.orderCount = orderCount;
    }

    public String getOrderCount(){
        return orderCount;
    }
    public void setOrderUnitPrice(String orderUnitPrice){
        this.orderUnitPrice = orderUnitPrice;
    }

    public String getOrderUnitPrice(){
        return orderUnitPrice;
    }
    public void setDeliveryDate(Date deliveryDate){
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate(){
        return deliveryDate;
    }
    public void setDeliveryPortId(Long deliveryPortId){
        this.deliveryPortId = deliveryPortId;
    }

    public Long getDeliveryPortId(){
        return deliveryPortId;
    }
    public void setDeliveryAddress(String deliveryAddress){
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryAddress(){
        return deliveryAddress;
    }
    public void setPickType(String pickType){
        this.pickType = pickType;
    }

    public String getPickType(){
        return pickType;
    }
    public void setSettleType(String settleType){
        this.settleType = settleType;
    }

    public String getSettleType(){
        return settleType;
    }
    public void setPreFundInterest(String preFundInterest){
        this.preFundInterest = preFundInterest;
    }

    public String getPreFundInterest(){
        return preFundInterest;
    }
    public void setPreQualityRis(String preQualityRis){
        this.preQualityRis = preQualityRis;
    }

    public String getPreQualityRis(){
        return preQualityRis;
    }
    public void setCoverPortPrice(String coverPortPrice){
        this.coverPortPrice = coverPortPrice;
    }

    public String getCoverPortPrice(){
        return coverPortPrice;
    }
    public void setInvoice(String invoice){
        this.invoice = invoice;
    }

    public String getInvoice(){
        return invoice;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderNum", getOrderNum())
            .append("orderDate", getOrderDate())
            .append("customerId", getCustomerId())
            .append("productId", getProductId())
            .append("packageCount", getPackageCount())
            .append("orderCount", getOrderCount())
            .append("orderUnitPrice", getOrderUnitPrice())
            .append("deliveryDate", getDeliveryDate())
            .append("deliveryPortId", getDeliveryPortId())
            .append("deliveryAddress", getDeliveryAddress())
            .append("pickType", getPickType())
            .append("settleType", getSettleType())
            .append("preFundInterest", getPreFundInterest())
            .append("preQualityRis", getPreQualityRis())
            .append("coverPortPrice", getCoverPortPrice())
            .append("invoice", getInvoice())
            .append("principal", getPrincipal())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
