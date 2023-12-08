package com.ruoyi.purchase.domain;

import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 融资协议对象 jiayuhua_finance_agreement
 *
 * @author hongru
 * @date 2023-12-08
 */
public class FinanceAgreement extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 协议号 */
    @Excel(name = "协议号")
    private String protocolNum;

    /** 合同号 */
    @Excel(name = "合同号")
    private String agreementNum;

    /** 融资公司id */
    @Excel(name = "融资公司id")
    private Long financeCompanyId;

    /** 付款委托到期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "付款委托到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paymentOrderExpires;

    /** 协议开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date agreementStartDate;

    /** 协议结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "协议结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date agreementEndDate;

    /** 利息 */
    @Excel(name = "利息")
    private String interest;

    /** 利息类型 */
    @Excel(name = "利息类型")
    private String interestType;

    /** 租金 */
    @Excel(name = "租金")
    private String rent;

    /** 租金类型 */
    @Excel(name = "租金类型")
    private String rentType;

    /** 利润 */
    @Excel(name = "利润")
    private String profit;

    /** 利润类型 */
    @Excel(name = "利润类型")
    private String profitType;

    /** 仓储费 */
    @Excel(name = "仓储费")
    private String store;

    /** 仓储费用 */
    @Excel(name = "仓储费用")
    private String storeType;

    /** 融资协议拓展费用信息 */
    private List<FinanceAgreementExt> financeAgreementExtList;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setProtocolNum(String protocolNum){
        this.protocolNum = protocolNum;
    }

    public String getProtocolNum(){
        return protocolNum;
    }
    public void setAgreementNum(String agreementNum){
        this.agreementNum = agreementNum;
    }

    public String getAgreementNum(){
        return agreementNum;
    }
    public void setFinanceCompanyId(Long financeCompanyId){
        this.financeCompanyId = financeCompanyId;
    }

    public Long getFinanceCompanyId(){
        return financeCompanyId;
    }
    public void setPaymentOrderExpires(Date paymentOrderExpires){
        this.paymentOrderExpires = paymentOrderExpires;
    }

    public Date getPaymentOrderExpires(){
        return paymentOrderExpires;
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
    public void setInterest(String interest){
        this.interest = interest;
    }

    public String getInterest(){
        return interest;
    }
    public void setInterestType(String interestType){
        this.interestType = interestType;
    }

    public String getInterestType(){
        return interestType;
    }
    public void setRent(String rent){
        this.rent = rent;
    }

    public String getRent(){
        return rent;
    }
    public void setRentType(String rentType){
        this.rentType = rentType;
    }

    public String getRentType(){
        return rentType;
    }
    public void setProfit(String profit){
        this.profit = profit;
    }

    public String getProfit(){
        return profit;
    }
    public void setProfitType(String profitType){
        this.profitType = profitType;
    }

    public String getProfitType(){
        return profitType;
    }
    public void setStore(String store){
        this.store = store;
    }

    public String getStore(){
        return store;
    }
    public void setStoreType(String storeType){
        this.storeType = storeType;
    }

    public String getStoreType(){
        return storeType;
    }

    public List<FinanceAgreementExt> getFinanceAgreementExtList(){
        return financeAgreementExtList;
    }

    public void setFinanceAgreementExtList(List<FinanceAgreementExt> financeAgreementExtList){
        this.financeAgreementExtList = financeAgreementExtList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("protocolNum", getProtocolNum())
                .append("agreementNum", getAgreementNum())
                .append("financeCompanyId", getFinanceCompanyId())
                .append("paymentOrderExpires", getPaymentOrderExpires())
                .append("agreementStartDate", getAgreementStartDate())
                .append("agreementEndDate", getAgreementEndDate())
                .append("interest", getInterest())
                .append("interestType", getInterestType())
                .append("rent", getRent())
                .append("rentType", getRentType())
                .append("profit", getProfit())
                .append("profitType", getProfitType())
                .append("store", getStore())
                .append("storeType", getStoreType())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("financeAgreementExtList", getFinanceAgreementExtList())
                .toString();
    }
}
