package com.ruoyi.sell.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售评分对象 jiayuhua_sales_rate
 * 
 * @author hongru
 * @date 2023-12-17
 */
public class SalesRate extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 销售订单id */
    @Excel(name = "销售订单id")
    private Long salesId;

    /** 销售客户id */
    @Excel(name = "销售客户id")
    private Long customerId;

    /** 评分日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "评分日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date rateDate;

    /** 评价 */
    @Excel(name = "评价")
    private String evaluate;

    /** 评价人id */
    @Excel(name = "评价人id")
    private Long evaluateUserId;

    /** 质量评分 */
    @Excel(name = "质量评分")
    private Long qualityRate;

    /** 接货速度评分 */
    @Excel(name = "接货速度评分")
    private Long pickSpeedRate;

    /** 资金速度评分 */
    @Excel(name = "资金速度评分")
    private Long fundSpeedRate;

    /** 沟通情况评分 */
    @Excel(name = "沟通情况评分")
    private Long contractRate;

    /** 合同执行率评分 */
    @Excel(name = "合同执行率评分")
    private Long executeRate;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setSalesId(Long salesId){
        this.salesId = salesId;
    }

    public Long getSalesId(){
        return salesId;
    }
    public void setCustomerId(Long customerId){
        this.customerId = customerId;
    }

    public Long getCustomerId(){
        return customerId;
    }
    public void setRateDate(Date rateDate){
        this.rateDate = rateDate;
    }

    public Date getRateDate(){
        return rateDate;
    }
    public void setEvaluate(String evaluate){
        this.evaluate = evaluate;
    }

    public String getEvaluate(){
        return evaluate;
    }
    public void setEvaluateUserId(Long evaluateUserId){
        this.evaluateUserId = evaluateUserId;
    }

    public Long getEvaluateUserId(){
        return evaluateUserId;
    }
    public void setQualityRate(Long qualityRate){
        this.qualityRate = qualityRate;
    }

    public Long getQualityRate(){
        return qualityRate;
    }
    public void setPickSpeedRate(Long pickSpeedRate){
        this.pickSpeedRate = pickSpeedRate;
    }

    public Long getPickSpeedRate(){
        return pickSpeedRate;
    }
    public void setFundSpeedRate(Long fundSpeedRate){
        this.fundSpeedRate = fundSpeedRate;
    }

    public Long getFundSpeedRate(){
        return fundSpeedRate;
    }
    public void setContractRate(Long contractRate){
        this.contractRate = contractRate;
    }

    public Long getContractRate(){
        return contractRate;
    }
    public void setExecuteRate(Long executeRate){
        this.executeRate = executeRate;
    }

    public Long getExecuteRate(){
        return executeRate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("salesId", getSalesId())
            .append("customerId", getCustomerId())
            .append("rateDate", getRateDate())
            .append("evaluate", getEvaluate())
            .append("evaluateUserId", getEvaluateUserId())
            .append("qualityRate", getQualityRate())
            .append("pickSpeedRate", getPickSpeedRate())
            .append("fundSpeedRate", getFundSpeedRate())
            .append("contractRate", getContractRate())
            .append("executeRate", getExecuteRate())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
