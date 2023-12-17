package com.ruoyi.finance.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 财务费用对象 jiayuhua_finance_fee
 * 
 * @author hongru
 * @date 2023-12-18
 */
public class FinanceFee extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 费用日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "费用日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date feeDate;

    /** 我司账户id */
    @Excel(name = "我司账户id")
    private Long accountId;

    /** 类型 */
    @Excel(name = "类型")
    private String type;

    /** 应付金额 */
    @Excel(name = "应付金额")
    private String paymentValue;

    /** 实付金额 */
    @Excel(name = "实付金额")
    private String realPayment;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setFeeDate(Date feeDate){
        this.feeDate = feeDate;
    }

    public Date getFeeDate(){
        return feeDate;
    }
    public void setAccountId(Long accountId){
        this.accountId = accountId;
    }

    public Long getAccountId(){
        return accountId;
    }
    public void setType(String type){
        this.type = type;
    }

    public String getType(){
        return type;
    }
    public void setPaymentValue(String paymentValue){
        this.paymentValue = paymentValue;
    }

    public String getPaymentValue(){
        return paymentValue;
    }
    public void setRealPayment(String realPayment){
        this.realPayment = realPayment;
    }

    public String getRealPayment(){
        return realPayment;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("feeDate", getFeeDate())
            .append("accountId", getAccountId())
            .append("type", getType())
            .append("paymentValue", getPaymentValue())
            .append("realPayment", getRealPayment())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
