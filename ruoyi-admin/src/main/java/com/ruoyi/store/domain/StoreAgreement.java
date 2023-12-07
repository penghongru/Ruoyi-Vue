package com.ruoyi.store.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 仓储协议对象 jiayuhua_store_agreement
 * 
 * @author hongru
 * @date 2023-12-08
 */
public class StoreAgreement extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 仓库id */
    @Excel(name = "仓库id")
    private Long storeId;

    /** 协议开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date agreementStartDate;

    /** 协议结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date agreementEndDate;

    /** 租金 */
    @Excel(name = "租金")
    private String rent;

    /** 免堆期(天) */
    @Excel(name = "免堆期(天)")
    private String freeDay;

    /** 超期费 */
    @Excel(name = "超期费")
    private String overFee;

    /** 超期费用类型 */
    @Excel(name = "超期费用类型")
    private String overFeeType;

    /** 装箱费 */
    @Excel(name = "装箱费")
    private String packageFee;

    /** 装箱费类型 */
    @Excel(name = "装箱费类型")
    private String packageFeeType;

    /** 拖车费 */
    @Excel(name = "拖车费")
    private String trailerFee;

    /** 过磅费 */
    @Excel(name = "过磅费")
    private String weighingFee;

    /** 过磅费类型 */
    @Excel(name = "过磅费类型")
    private String weighingFeeType;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setStoreId(Long storeId){
        this.storeId = storeId;
    }

    public Long getStoreId(){
        return storeId;
    }
    public void setAgreementStartDate(Date agreementStartDate){
        this.agreementStartDate = agreementStartDate;
    }

    public Date getAgreementStartDate(){
        return agreementStartDate;
    }
    public void setAgreementEndDate(Date agreementEndDate){
        this.agreementEndDate = agreementEndDate;
    }

    public Date getAgreementEndDate(){
        return agreementEndDate;
    }
    public void setRent(String rent){
        this.rent = rent;
    }

    public String getRent(){
        return rent;
    }
    public void setFreeDay(String freeDay){
        this.freeDay = freeDay;
    }

    public String getFreeDay(){
        return freeDay;
    }
    public void setOverFee(String overFee){
        this.overFee = overFee;
    }

    public String getOverFee(){
        return overFee;
    }
    public void setOverFeeType(String overFeeType){
        this.overFeeType = overFeeType;
    }

    public String getOverFeeType(){
        return overFeeType;
    }
    public void setPackageFee(String packageFee){
        this.packageFee = packageFee;
    }

    public String getPackageFee(){
        return packageFee;
    }
    public void setPackageFeeType(String packageFeeType){
        this.packageFeeType = packageFeeType;
    }

    public String getPackageFeeType(){
        return packageFeeType;
    }
    public void setTrailerFee(String trailerFee){
        this.trailerFee = trailerFee;
    }

    public String getTrailerFee(){
        return trailerFee;
    }
    public void setWeighingFee(String weighingFee){
        this.weighingFee = weighingFee;
    }

    public String getWeighingFee(){
        return weighingFee;
    }
    public void setWeighingFeeType(String weighingFeeType){
        this.weighingFeeType = weighingFeeType;
    }

    public String getWeighingFeeType(){
        return weighingFeeType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("storeId", getStoreId())
            .append("agreementStartDate", getAgreementStartDate())
            .append("agreementEndDate", getAgreementEndDate())
            .append("rent", getRent())
            .append("freeDay", getFreeDay())
            .append("overFee", getOverFee())
            .append("overFeeType", getOverFeeType())
            .append("packageFee", getPackageFee())
            .append("packageFeeType", getPackageFeeType())
            .append("trailerFee", getTrailerFee())
            .append("weighingFee", getWeighingFee())
            .append("weighingFeeType", getWeighingFeeType())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
