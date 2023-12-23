package com.ruoyi.finance.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 付款单对象 jiayuhua_payment_bill
 * 
 * @author hongru
 * @date 2023-12-23
 */
public class PaymentBill extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paymentDate;

    /** 付款单类型 */
    @Excel(name = "付款单类型")
    private String paymentType;

    /** 付款来源id */
    @Excel(name = "付款来源id")
    private Long sourceId;

    /** 已付金额 */
    @Excel(name = "已付金额")
    private String paymentValue;

    /** 发票状态 */
    @Excel(name = "发票状态")
    private String billStatus;

    /** 发票日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "发票日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date billDate;

    /** 费用日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "费用日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date feeDate;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setPaymentDate(Date paymentDate){
        this.paymentDate = paymentDate;
    }

    public Date getPaymentDate(){
        return paymentDate;
    }
    public void setPaymentType(String paymentType){
        this.paymentType = paymentType;
    }

    public String getPaymentType(){
        return paymentType;
    }
    public void setSourceId(Long sourceId){
        this.sourceId = sourceId;
    }

    public Long getSourceId(){
        return sourceId;
    }
    public void setPaymentValue(String paymentValue){
        this.paymentValue = paymentValue;
    }

    public String getPaymentValue(){
        return paymentValue;
    }
    public void setBillStatus(String billStatus){
        this.billStatus = billStatus;
    }

    public String getBillStatus(){
        return billStatus;
    }
    public void setBillDate(Date billDate){
        this.billDate = billDate;
    }

    public Date getBillDate(){
        return billDate;
    }
    public void setFeeDate(Date feeDate){
        this.feeDate = feeDate;
    }

    public Date getFeeDate(){
        return feeDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("paymentDate", getPaymentDate())
            .append("paymentType", getPaymentType())
            .append("sourceId", getSourceId())
            .append("paymentValue", getPaymentValue())
            .append("billStatus", getBillStatus())
            .append("billDate", getBillDate())
            .append("feeDate", getFeeDate())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
