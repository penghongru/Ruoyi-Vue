package com.ruoyi.purchase.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.Date;

/**
 * 采购单对象 jiayuhua_purchase_order
 *
 * @author hongru
 * @date 2023-12-19
 */
public class PurchaseOrder extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 合同号 */
    @Excel(name = "合同号")
    private String orderNum;

    /** 供应商id */
    @Excel(name = "供应商id")
    private Long supplierId;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

    /** 类型 */
    @Excel(name = "类型")
    private String type;

    /** 商品id */
    @Excel(name = "商品id")
    private Long productId;

    /** 单价 */
    @Excel(name = "单价")
    private String unitPrice;

    /** 数量 */
    @Excel(name = "数量")
    private String count;

    /** 结算磅 */
    @Excel(name = "结算磅")
    private String settlePound;

    /** 箱数 */
    @Excel(name = "箱数")
    private String boxCount;

    /** 包到港 */
    @Excel(name = "包到港")
    private String delivery;

    /** 开票 */
    @Excel(name = "开票")
    private String invoicing;

    /** 开始交货时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始交货时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryStartDate;

    /** 截止交货时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "截止交货时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryEndDate;

    /** 付款时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paymentDate;

    /** 归属 */
    @Excel(name = "归属")
    private String belongs;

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
    public void setSupplierId(Long supplierId){
        this.supplierId = supplierId;
    }

    public Long getSupplierId(){
        return supplierId;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
    }
    public void setType(String type){
        this.type = type;
    }

    public String getType(){
        return type;
    }
    public void setProductId(Long productId){
        this.productId = productId;
    }

    public Long getProductId(){
        return productId;
    }
    public void setUnitPrice(String unitPrice){
        this.unitPrice = unitPrice;
    }

    public String getUnitPrice(){
        return unitPrice;
    }
    public void setCount(String count){
        this.count = count;
    }

    public String getCount(){
        return count;
    }
    public void setSettlePound(String settlePound){
        this.settlePound = settlePound;
    }

    public String getSettlePound(){
        return settlePound;
    }
    public void setBoxCount(String boxCount){
        this.boxCount = boxCount;
    }

    public String getBoxCount(){
        return boxCount;
    }
    public void setDelivery(String delivery){
        this.delivery = delivery;
    }

    public String getDelivery(){
        return delivery;
    }
    public void setInvoicing(String invoicing){
        this.invoicing = invoicing;
    }

    public String getInvoicing(){
        return invoicing;
    }
    public void setDeliveryStartDate(Date deliveryStartDate){
        this.deliveryStartDate = deliveryStartDate;
    }

    public Date getDeliveryStartDate(){
        return deliveryStartDate;
    }
    public void setDeliveryEndDate(Date deliveryEndDate){
        this.deliveryEndDate = deliveryEndDate;
    }

    public Date getDeliveryEndDate(){
        return deliveryEndDate;
    }
    public void setPaymentDate(Date paymentDate){
        this.paymentDate = paymentDate;
    }

    public Date getPaymentDate(){
        return paymentDate;
    }
    public void setBelongs(String belongs){
        this.belongs = belongs;
    }

    public String getBelongs(){
        return belongs;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("orderNum", getOrderNum())
                .append("supplierId", getSupplierId())
                .append("principal", getPrincipal())
                .append("type", getType())
                .append("productId", getProductId())
                .append("unitPrice", getUnitPrice())
                .append("count", getCount())
                .append("settlePound", getSettlePound())
                .append("boxCount", getBoxCount())
                .append("delivery", getDelivery())
                .append("invoicing", getInvoicing())
                .append("deliveryStartDate", getDeliveryStartDate())
                .append("deliveryEndDate", getDeliveryEndDate())
                .append("paymentDate", getPaymentDate())
                .append("belongs", getBelongs())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
