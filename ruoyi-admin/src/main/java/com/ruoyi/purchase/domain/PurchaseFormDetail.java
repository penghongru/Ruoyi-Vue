package com.ruoyi.purchase.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购单详情对象 jiayuhua_purchase_form_detail
 * 
 * @author hongru
 * @date 2023-12-02
 */
public class PurchaseFormDetail extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 采购单号 */
    @Excel(name = "采购单号")
    private String contractNo;

    /** 供应商ID */
    private Long supplierId;

    /** 供应商 */
    @Excel(name = "供应商")
    private String supplierName;

    /** 产品ID */
    private Long productId;

    /** 产品 */
    @Excel(name = "产品")
    private String productName;

    /** 单价 */
    @Excel(name = "单价")
    private String unitPrice;

    /** 重量 */
    @Excel(name = "重量")
    private String weight;

    /** 结算磅 */
    @Excel(name = "结算磅")
    private String settlementPound;

    /** 箱数 */
    @Excel(name = "箱数")
    private String boxesNum;

    /** 是否包到港 */
    @Excel(name = "是否包到港")
    private String delivery;

    /** 是否开票 */
    @Excel(name = "是否开票")
    private String invoicing;

    /** 交货开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryStartTime;

    /** 交货截止时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货截止时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryEndTime;

    /** 付款时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paymentTime;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setContractNo(String contractNo){
        this.contractNo = contractNo;
    }

    public String getContractNo(){
        return contractNo;
    }
    public void setSupplierId(Long supplierId){
        this.supplierId = supplierId;
    }

    public Long getSupplierId(){
        return supplierId;
    }
    public void setSupplierName(String supplierName){
        this.supplierName = supplierName;
    }

    public String getSupplierName(){
        return supplierName;
    }
    public void setProductId(Long productId){
        this.productId = productId;
    }

    public Long getProductId(){
        return productId;
    }
    public void setProductName(String productName){
        this.productName = productName;
    }

    public String getProductName(){
        return productName;
    }
    public void setUnitPrice(String unitPrice){
        this.unitPrice = unitPrice;
    }

    public String getUnitPrice(){
        return unitPrice;
    }
    public void setWeight(String weight){
        this.weight = weight;
    }

    public String getWeight(){
        return weight;
    }
    public void setSettlementPound(String settlementPound){
        this.settlementPound = settlementPound;
    }

    public String getSettlementPound(){
        return settlementPound;
    }
    public void setBoxesNum(String boxesNum){
        this.boxesNum = boxesNum;
    }

    public String getBoxesNum(){
        return boxesNum;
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
    public void setDeliveryStartTime(Date deliveryStartTime){
        this.deliveryStartTime = deliveryStartTime;
    }

    public Date getDeliveryStartTime(){
        return deliveryStartTime;
    }
    public void setDeliveryEndTime(Date deliveryEndTime){
        this.deliveryEndTime = deliveryEndTime;
    }

    public Date getDeliveryEndTime(){
        return deliveryEndTime;
    }
    public void setPaymentTime(Date paymentTime){
        this.paymentTime = paymentTime;
    }

    public Date getPaymentTime(){
        return paymentTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("contractNo", getContractNo())
            .append("supplierId", getSupplierId())
            .append("supplierName", getSupplierName())
            .append("productId", getProductId())
            .append("productName", getProductName())
            .append("unitPrice", getUnitPrice())
            .append("weight", getWeight())
            .append("settlementPound", getSettlementPound())
            .append("boxesNum", getBoxesNum())
            .append("delivery", getDelivery())
            .append("invoicing", getInvoicing())
            .append("deliveryStartTime", getDeliveryStartTime())
            .append("deliveryEndTime", getDeliveryEndTime())
            .append("paymentTime", getPaymentTime())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
