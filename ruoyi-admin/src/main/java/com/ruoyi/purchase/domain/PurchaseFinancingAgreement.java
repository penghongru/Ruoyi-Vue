package com.ruoyi.purchase.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购融资协议对象 jiayuhua_purchase_financing_agreement
 * 
 * @author hongru
 * @date 2023-12-02
 */
public class PurchaseFinancingAgreement extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 协议号 */
    @Excel(name = "协议号")
    private String fromNo;

    /** 关联融资方ID */
    private Long relatedFinanciers;

    /** 关联融资方 */
    @Excel(name = "关联融资方")
    private String relatedFinanciersName;

    /** 融资方付款委托书到期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "融资方付款委托书到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderExpirationTime;

    /** 协议开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date agreementStartDate;

    /** 协议截止日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date agreementEndDate;

    /** 融资金额 */
    @Excel(name = "融资金额")
    private String amount;

    /** 利息 */
    @Excel(name = "利息")
    private String interest;

    /** 利润 */
    @Excel(name = "利润")
    private String profit;

    /** 租金 */
    @Excel(name = "租金")
    private String rent;

    /** 仓储费 */
    @Excel(name = "仓储费")
    private String storageFee;

    /** 费用1 */
    @Excel(name = "费用1")
    private String fee1;

    /** 费用2 */
    @Excel(name = "费用2")
    private String fee2;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setFromNo(String fromNo){
        this.fromNo = fromNo;
    }

    public String getFromNo(){
        return fromNo;
    }
    public void setRelatedFinanciers(Long relatedFinanciers){
        this.relatedFinanciers = relatedFinanciers;
    }

    public Long getRelatedFinanciers(){
        return relatedFinanciers;
    }
    public void setRelatedFinanciersName(String relatedFinanciersName){
        this.relatedFinanciersName = relatedFinanciersName;
    }

    public String getRelatedFinanciersName(){
        return relatedFinanciersName;
    }
    public void setOrderExpirationTime(Date orderExpirationTime){
        this.orderExpirationTime = orderExpirationTime;
    }

    public Date getOrderExpirationTime(){
        return orderExpirationTime;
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
    public void setAmount(String amount){
        this.amount = amount;
    }

    public String getAmount(){
        return amount;
    }
    public void setInterest(String interest){
        this.interest = interest;
    }

    public String getInterest(){
        return interest;
    }
    public void setProfit(String profit){
        this.profit = profit;
    }

    public String getProfit(){
        return profit;
    }
    public void setRent(String rent){
        this.rent = rent;
    }

    public String getRent(){
        return rent;
    }
    public void setStorageFee(String storageFee){
        this.storageFee = storageFee;
    }

    public String getStorageFee(){
        return storageFee;
    }
    public void setFee1(String fee1){
        this.fee1 = fee1;
    }

    public String getFee1(){
        return fee1;
    }
    public void setFee2(String fee2){
        this.fee2 = fee2;
    }

    public String getFee2(){
        return fee2;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("fromNo", getFromNo())
            .append("relatedFinanciers", getRelatedFinanciers())
            .append("relatedFinanciersName", getRelatedFinanciersName())
            .append("orderExpirationTime", getOrderExpirationTime())
            .append("agreementStartDate", getAgreementStartDate())
            .append("agreementEndDate", getAgreementEndDate())
            .append("amount", getAmount())
            .append("interest", getInterest())
            .append("profit", getProfit())
            .append("rent", getRent())
            .append("storageFee", getStorageFee())
            .append("fee1", getFee1())
            .append("fee2", getFee2())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
