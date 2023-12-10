package com.ruoyi.purchase.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购评分对象 jiayuhua_purchase_rate
 * 
 * @author hongru
 * @date 2023-12-10
 */
public class PurchaseRate extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 采购单id */
    @Excel(name = "采购单id")
    private Long orderId;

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

    /** 货物质量评分 */
    @Excel(name = "货物质量评分")
    private Double productQualityRate;

    /** 装箱设备评分 */
    @Excel(name = "装箱设备评分")
    private Double packageDeviceRate;

    /** 装箱速度评分 */
    @Excel(name = "装箱速度评分")
    private Double packageSpeedRate;

    /** 装货人员配合程度评分 */
    @Excel(name = "装货人员配合程度评分")
    private Double loaderCoordinateRate;

    /** 装货诚信度评分 */
    @Excel(name = "装货诚信度评分")
    private Double loadCreditRate;

    /** 监装业务人员食宿 */
    @Excel(name = "监装业务人员食宿")
    private Double monitorRemunerationRate;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setOrderId(Long orderId){
        this.orderId = orderId;
    }

    public Long getOrderId(){
        return orderId;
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
    public void setProductQualityRate(Double productQualityRate){
        this.productQualityRate = productQualityRate;
    }

    public Double getProductQualityRate(){
        return productQualityRate;
    }
    public void setPackageDeviceRate(Double packageDeviceRate){
        this.packageDeviceRate = packageDeviceRate;
    }

    public Double getPackageDeviceRate(){
        return packageDeviceRate;
    }
    public void setPackageSpeedRate(Double packageSpeedRate){
        this.packageSpeedRate = packageSpeedRate;
    }

    public Double getPackageSpeedRate(){
        return packageSpeedRate;
    }
    public void setLoaderCoordinateRate(Double loaderCoordinateRate){
        this.loaderCoordinateRate = loaderCoordinateRate;
    }

    public Double getLoaderCoordinateRate(){
        return loaderCoordinateRate;
    }
    public void setLoadCreditRate(Double loadCreditRate){
        this.loadCreditRate = loadCreditRate;
    }

    public Double getLoadCreditRate(){
        return loadCreditRate;
    }
    public void setMonitorRemunerationRate(Double monitorRemunerationRate){
        this.monitorRemunerationRate = monitorRemunerationRate;
    }

    public Double getMonitorRemunerationRate(){
        return monitorRemunerationRate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("rateDate", getRateDate())
            .append("evaluate", getEvaluate())
            .append("evaluateUserId", getEvaluateUserId())
            .append("productQualityRate", getProductQualityRate())
            .append("packageDeviceRate", getPackageDeviceRate())
            .append("packageSpeedRate", getPackageSpeedRate())
            .append("loaderCoordinateRate", getLoaderCoordinateRate())
            .append("loadCreditRate", getLoadCreditRate())
            .append("monitorRemunerationRate", getMonitorRemunerationRate())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
