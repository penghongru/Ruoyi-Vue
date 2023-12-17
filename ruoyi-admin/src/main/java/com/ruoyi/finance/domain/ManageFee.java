package com.ruoyi.finance.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 管理费用对象 jiayuhua_manage_fee
 * 
 * @author hongru
 * @date 2023-12-18
 */
public class ManageFee extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 费用日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "费用日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date feeDate;

    /** 姓名 */
    @Excel(name = "姓名")
    private String name;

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
    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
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
            .append("name", getName())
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
