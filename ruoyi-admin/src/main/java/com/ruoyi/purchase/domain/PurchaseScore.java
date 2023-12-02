package com.ruoyi.purchase.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购评分对象 jiayuhua_purchase_score
 * 
 * @author hongru
 * @date 2023-12-02
 */
public class PurchaseScore extends BaseEntity{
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

    /** 货物质量评分 */
    @Excel(name = "货物质量评分")
    private String goodsQuality;

    /** 装箱设备评分 */
    @Excel(name = "装箱设备评分")
    private String packingEquipment;

    /** 装箱速度评分 */
    @Excel(name = "装箱速度评分")
    private String packingSpeed;

    /** 装箱人员配合程度评分 */
    @Excel(name = "装箱人员配合程度评分")
    private String cooperationLoadingPersonnel;

    /** 装货诚信度评分 */
    @Excel(name = "装货诚信度评分")
    private String loadingIntegrity;

    /** 监装业务人员食宿评分 */
    @Excel(name = "监装业务人员食宿评分")
    private String foodAndAccommodation;

    /** 综合评分 */
    @Excel(name = "综合评分")
    private String overallRating;

    /** 评价 */
    @Excel(name = "评价")
    private String evaluate;

    /** 评价人ID */
    private Long appraiserId;

    /** 评价人 */
    @Excel(name = "评价人")
    private String appraiserName;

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
    public void setGoodsQuality(String goodsQuality){
        this.goodsQuality = goodsQuality;
    }

    public String getGoodsQuality(){
        return goodsQuality;
    }
    public void setPackingEquipment(String packingEquipment){
        this.packingEquipment = packingEquipment;
    }

    public String getPackingEquipment(){
        return packingEquipment;
    }
    public void setPackingSpeed(String packingSpeed){
        this.packingSpeed = packingSpeed;
    }

    public String getPackingSpeed(){
        return packingSpeed;
    }
    public void setCooperationLoadingPersonnel(String cooperationLoadingPersonnel){
        this.cooperationLoadingPersonnel = cooperationLoadingPersonnel;
    }

    public String getCooperationLoadingPersonnel(){
        return cooperationLoadingPersonnel;
    }
    public void setLoadingIntegrity(String loadingIntegrity){
        this.loadingIntegrity = loadingIntegrity;
    }

    public String getLoadingIntegrity(){
        return loadingIntegrity;
    }
    public void setFoodAndAccommodation(String foodAndAccommodation){
        this.foodAndAccommodation = foodAndAccommodation;
    }

    public String getFoodAndAccommodation(){
        return foodAndAccommodation;
    }
    public void setOverallRating(String overallRating){
        this.overallRating = overallRating;
    }

    public String getOverallRating(){
        return overallRating;
    }
    public void setEvaluate(String evaluate){
        this.evaluate = evaluate;
    }

    public String getEvaluate(){
        return evaluate;
    }
    public void setAppraiserId(Long appraiserId){
        this.appraiserId = appraiserId;
    }

    public Long getAppraiserId(){
        return appraiserId;
    }
    public void setAppraiserName(String appraiserName){
        this.appraiserName = appraiserName;
    }

    public String getAppraiserName(){
        return appraiserName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("contractNo", getContractNo())
            .append("supplierId", getSupplierId())
            .append("supplierName", getSupplierName())
            .append("goodsQuality", getGoodsQuality())
            .append("packingEquipment", getPackingEquipment())
            .append("packingSpeed", getPackingSpeed())
            .append("cooperationLoadingPersonnel", getCooperationLoadingPersonnel())
            .append("loadingIntegrity", getLoadingIntegrity())
            .append("foodAndAccommodation", getFoodAndAccommodation())
            .append("overallRating", getOverallRating())
            .append("evaluate", getEvaluate())
            .append("appraiserId", getAppraiserId())
            .append("appraiserName", getAppraiserName())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
