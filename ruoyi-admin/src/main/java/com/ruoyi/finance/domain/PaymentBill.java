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
 * @date 2023-12-18
 */
public class PaymentBill extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paymentDate;

    /** 采购单id */
    @Excel(name = "采购单id")
    private Long purchaseOrderId;

    /** 商船订单id */
    @Excel(name = "商船订单id")
    private Long shipOrderId;

    /** 我司账户id */
    @Excel(name = "我司账户id")
    private Long accountId;

    /** 结算年 */
    @Excel(name = "结算年")
    private String settleYear;

    /** 结算月 */
    @Excel(name = "结算月")
    private String settleMonth;

    /** 付款金额 */
    @Excel(name = "付款金额")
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
    public void setPurchaseOrderId(Long purchaseOrderId){
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId(){
        return purchaseOrderId;
    }
    public void setShipOrderId(Long shipOrderId){
        this.shipOrderId = shipOrderId;
    }

    public Long getShipOrderId(){
        return shipOrderId;
    }
    public void setAccountId(Long accountId){
        this.accountId = accountId;
    }

    public Long getAccountId(){
        return accountId;
    }
    public void setSettleYear(String settleYear){
        this.settleYear = settleYear;
    }

    public String getSettleYear(){
        return settleYear;
    }
    public void setSettleMonth(String settleMonth){
        this.settleMonth = settleMonth;
    }

    public String getSettleMonth(){
        return settleMonth;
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
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("shipOrderId", getShipOrderId())
            .append("accountId", getAccountId())
            .append("settleYear", getSettleYear())
            .append("settleMonth", getSettleMonth())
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
