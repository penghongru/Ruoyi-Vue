package com.ruoyi.store.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 入库详情对象 jiayuhua_store_storage_detail
 * 
 * @author hongru
 * @date 2023-12-08
 */
public class StoreStorageDetail extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 入库单id */
    @Excel(name = "入库单id")
    private Long storeStorageId;

    /** 入库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date storageDate;

    /** 商品id */
    @Excel(name = "商品id")
    private Long productId;

    /** 商品数量 */
    @Excel(name = "商品数量")
    private String productCount;

    /** 商品采购单价 */
    @Excel(name = "商品采购单价")
    private String purchaseUnitPrice;

    /** 商品开票单价 */
    @Excel(name = "商品开票单价")
    private String purchaseInvoicePrice;

    /** 开票信息 */
    @Excel(name = "开票信息")
    private String invoiceInfo;

    /** 超掉量扣款 */
    @Excel(name = "超掉量扣款")
    private String dropDeduction;

    /** 车队id */
    @Excel(name = "车队id")
    private Long fleetId;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setStoreStorageId(Long storeStorageId){
        this.storeStorageId = storeStorageId;
    }

    public Long getStoreStorageId(){
        return storeStorageId;
    }
    public void setStorageDate(Date storageDate){
        this.storageDate = storageDate;
    }

    public Date getStorageDate(){
        return storageDate;
    }
    public void setProductId(Long productId){
        this.productId = productId;
    }

    public Long getProductId(){
        return productId;
    }
    public void setProductCount(String productCount){
        this.productCount = productCount;
    }

    public String getProductCount(){
        return productCount;
    }
    public void setPurchaseUnitPrice(String purchaseUnitPrice){
        this.purchaseUnitPrice = purchaseUnitPrice;
    }

    public String getPurchaseUnitPrice(){
        return purchaseUnitPrice;
    }
    public void setPurchaseInvoicePrice(String purchaseInvoicePrice){
        this.purchaseInvoicePrice = purchaseInvoicePrice;
    }

    public String getPurchaseInvoicePrice(){
        return purchaseInvoicePrice;
    }
    public void setInvoiceInfo(String invoiceInfo){
        this.invoiceInfo = invoiceInfo;
    }

    public String getInvoiceInfo(){
        return invoiceInfo;
    }
    public void setDropDeduction(String dropDeduction){
        this.dropDeduction = dropDeduction;
    }

    public String getDropDeduction(){
        return dropDeduction;
    }
    public void setFleetId(Long fleetId){
        this.fleetId = fleetId;
    }

    public Long getFleetId(){
        return fleetId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("storeStorageId", getStoreStorageId())
            .append("storageDate", getStorageDate())
            .append("productId", getProductId())
            .append("productCount", getProductCount())
            .append("purchaseUnitPrice", getPurchaseUnitPrice())
            .append("purchaseInvoicePrice", getPurchaseInvoicePrice())
            .append("invoiceInfo", getInvoiceInfo())
            .append("dropDeduction", getDropDeduction())
            .append("fleetId", getFleetId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
