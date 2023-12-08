package com.ruoyi.purchase.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购单详情对象 jiayuhua_purchase_order_detail
 *
 * @author hongru
 * @date 2023-12-08
 */
public class PurchaseOrderDetail extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 采购单id */
    @Excel(name = "采购单id")
    private Long orderId;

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

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setOrderId(Long orderId){
        this.orderId = orderId;
    }

    public Long getOrderId(){
        return orderId;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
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
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
