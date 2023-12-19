package com.ruoyi.store.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出库对象 jiayuhua_store_outbound
 *
 * @author hongru
 * @date 2023-12-20
 */
public class StoreOutbound extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 采购单id */
    @Excel(name = "采购单id")
    private Long purchaseOrderId;

    /** 销售单id */
    @Excel(name = "销售单id")
    private Long salesOrderId;

    /** 仓库id */
    @Excel(name = "仓库id")
    private Long storeUnitId;

    /** 出库单号 */
    @Excel(name = "出库单号")
    private String num;

    /** 出库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outboundDate;

    /** 出库形式 */
    @Excel(name = "出库形式")
    private String outboundType;

    /** 商品id */
    @Excel(name = "商品id")
    private Long productId;

    /** 商品数量 */
    @Excel(name = "商品数量")
    private String productCount;

    /** 出库集装箱数量 */
    @Excel(name = "出库集装箱数量")
    private String packageCount;

    /** 计提掉量 */
    @Excel(name = "计提掉量")
    private String dropCount;

    /** 仓库包到港陆运费 */
    @Excel(name = "仓库包到港陆运费")
    private String landTransportFee;

    /** 过筛费用类型 */
    @Excel(name = "过筛费用类型")
    private String sieveFeeType;

    /** 过筛费用 */
    @Excel(name = "过筛费用")
    private String sieveFee;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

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
    public void setStoreUnitId(Long storeUnitId){
        this.storeUnitId = storeUnitId;
    }

    public Long getStoreUnitId(){
        return storeUnitId;
    }
    public void setNum(String num){
        this.num = num;
    }

    public String getNum(){
        return num;
    }
    public void setOutboundDate(Date outboundDate){
        this.outboundDate = outboundDate;
    }

    public Date getOutboundDate(){
        return outboundDate;
    }
    public void setOutboundType(String outboundType){
        this.outboundType = outboundType;
    }

    public String getOutboundType(){
        return outboundType;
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
    public void setPackageCount(String packageCount){
        this.packageCount = packageCount;
    }

    public String getPackageCount(){
        return packageCount;
    }
    public void setDropCount(String dropCount){
        this.dropCount = dropCount;
    }

    public String getDropCount(){
        return dropCount;
    }
    public void setLandTransportFee(String landTransportFee){
        this.landTransportFee = landTransportFee;
    }

    public String getLandTransportFee(){
        return landTransportFee;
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
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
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
                .append("storeUnitId", getStoreUnitId())
                .append("num", getNum())
                .append("outboundDate", getOutboundDate())
                .append("outboundType", getOutboundType())
                .append("productId", getProductId())
                .append("productCount", getProductCount())
                .append("packageCount", getPackageCount())
                .append("dropCount", getDropCount())
                .append("landTransportFee", getLandTransportFee())
                .append("sieveFeeType", getSieveFeeType())
                .append("sieveFee", getSieveFee())
                .append("principal", getPrincipal())
                .append("inspectionDate", getInspectionDate())
                .append("vomit", getVomit())
                .append("gibberella", getGibberella())
                .append("gibberellaPrincipal", getGibberellaPrincipal())
                .append("belongs", getBelongs())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
