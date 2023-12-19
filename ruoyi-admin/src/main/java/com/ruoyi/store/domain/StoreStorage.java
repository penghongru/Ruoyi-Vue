package com.ruoyi.store.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 入库对象 jiayuhua_store_storage
 *
 * @author hongru
 * @date 2023-12-19
 */
public class StoreStorage extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 采购单id */
    @Excel(name = "采购单id")
    private Long purchaseOrderId;

    /** 销售单id */
    @Excel(name = "销售单id")
    private Long salesOrderId;

    /** 入库单号 */
    @Excel(name = "入库单号")
    private String num;

    /** 入库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date storageDate;

    /** 仓库id */
    @Excel(name = "仓库id")
    private Long storeUnitId;

    /** 车队id */
    @Excel(name = "车队id")
    private Long fleetId;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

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

    /** 检测日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "检测日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inspectionDate;

    /** 呕吐毒素检测 */
    @Excel(name = "呕吐毒素检测")
    private String vomit;

    /** 赤霉毒素检测 */
    @Excel(name = "赤霉毒素检测")
    private String gibberella;

    /** 赤霉毒素负责人id */
    @Excel(name = "赤霉毒素负责人id")
    private Long gibberellaPrincipal;

    /** 过磅费用类型 */
    @Excel(name = "过磅费用类型")
    private String poundFeeType;

    /** 过磅费用 */
    @Excel(name = "过磅费用")
    private String poundFee;

    /** 过筛费用类型 */
    @Excel(name = "过筛费用类型")
    private String sieveFeeType;

    /** 过筛费用 */
    @Excel(name = "过筛费用")
    private String sieveFee;

    /** 归属 */
    @Excel(name = "归属")
    private String belongs;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setPurchaseOrderId(Long purchaseOrderId){
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId(){
        return purchaseOrderId;
    }
    public void setSalesOrderId(Long salesOrderId){
        this.salesOrderId = salesOrderId;
    }

    public Long getSalesOrderId(){
        return salesOrderId;
    }
    public void setNum(String num){
        this.num = num;
    }

    public String getNum(){
        return num;
    }
    public void setStorageDate(Date storageDate){
        this.storageDate = storageDate;
    }

    public Date getStorageDate(){
        return storageDate;
    }
    public void setStoreUnitId(Long storeUnitId){
        this.storeUnitId = storeUnitId;
    }

    public Long getStoreUnitId(){
        return storeUnitId;
    }
    public void setFleetId(Long fleetId){
        this.fleetId = fleetId;
    }

    public Long getFleetId(){
        return fleetId;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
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
    public void setInspectionDate(Date inspectionDate){
        this.inspectionDate = inspectionDate;
    }

    public Date getInspectionDate(){
        return inspectionDate;
    }
    public void setVomit(String vomit){
        this.vomit = vomit;
    }

    public String getVomit(){
        return vomit;
    }
    public void setGibberella(String gibberella){
        this.gibberella = gibberella;
    }

    public String getGibberella(){
        return gibberella;
    }
    public void setGibberellaPrincipal(Long gibberellaPrincipal){
        this.gibberellaPrincipal = gibberellaPrincipal;
    }

    public Long getGibberellaPrincipal(){
        return gibberellaPrincipal;
    }
    public void setPoundFeeType(String poundFeeType){
        this.poundFeeType = poundFeeType;
    }

    public String getPoundFeeType(){
        return poundFeeType;
    }
    public void setPoundFee(String poundFee){
        this.poundFee = poundFee;
    }

    public String getPoundFee(){
        return poundFee;
    }
    public void setSieveFeeType(String sieveFeeType){
        this.sieveFeeType = sieveFeeType;
    }

    public String getSieveFeeType(){
        return sieveFeeType;
    }
    public void setSieveFee(String sieveFee){
        this.sieveFee = sieveFee;
    }

    public String getSieveFee(){
        return sieveFee;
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
                .append("purchaseOrderId", getPurchaseOrderId())
                .append("salesOrderId", getSalesOrderId())
                .append("num", getNum())
                .append("storageDate", getStorageDate())
                .append("storeUnitId", getStoreUnitId())
                .append("fleetId", getFleetId())
                .append("principal", getPrincipal())
                .append("productId", getProductId())
                .append("productCount", getProductCount())
                .append("purchaseUnitPrice", getPurchaseUnitPrice())
                .append("purchaseInvoicePrice", getPurchaseInvoicePrice())
                .append("invoiceInfo", getInvoiceInfo())
                .append("dropDeduction", getDropDeduction())
                .append("inspectionDate", getInspectionDate())
                .append("vomit", getVomit())
                .append("gibberella", getGibberella())
                .append("gibberellaPrincipal", getGibberellaPrincipal())
                .append("poundFeeType", getPoundFeeType())
                .append("poundFee", getPoundFee())
                .append("sieveFeeType", getSieveFeeType())
                .append("sieveFee", getSieveFee())
                .append("belongs", getBelongs())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
