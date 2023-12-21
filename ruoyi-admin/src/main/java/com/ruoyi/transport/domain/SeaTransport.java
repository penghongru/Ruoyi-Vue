package com.ruoyi.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 海运对象 jiayuhua_sea_transport
 * 
 * @author hongru
 * @date 2023-12-21
 */
public class SeaTransport extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 采购单id */
    @Excel(name = "采购单id")
    private Long purchaseOrderId;

    /** 船名航次 */
    @Excel(name = "船名航次")
    private String voyage;

    /** 商船公司 */
    @Excel(name = "商船公司id")
    private Long shipCompanyId;

    /** 订船日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订船日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderDate;

    /** 开航日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开航日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date sailDate;

    /** 启运港id */
    @Excel(name = "启运港id")
    private Long startPortId;

    /** 目的港id */
    @Excel(name = "目的港id")
    private Long targetPortId;

    /** 负责人id */
    @Excel(name = "负责人id")
    private Long principal;

    /** 代订 */
    @Excel(name = "代订")
    private String proxy;

    /** 运费 */
    @Excel(name = "运费")
    private String freightFee;

    /** 保险费 */
    @Excel(name = "保险费")
    private String insuranceFee;

    /** 代订操作费 */
    @Excel(name = "代订操作费")
    private String proxyFee;

    /** 滞箱天数 */
    @Excel(name = "滞箱天数")
    private String freeDays;

    /** 其他费用 */
    @Excel(name = "其他费用")
    private String extFee;

    /** 运输状态 */
    @Excel(name = "运输状态")
    private String status;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setPurchaseOrderId(Long purchaseOrderId){
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId(){
        return purchaseOrderId;
    }
    public void setVoyage(String voyage){
        this.voyage = voyage;
    }

    public String getVoyage(){
        return voyage;
    }
    public void setShipCompanyId(Long shipCompanyId){
        this.shipCompanyId = shipCompanyId;
    }

    public Long getShipCompanyId(){
        return shipCompanyId;
    }
    public void setOrderDate(Date orderDate){
        this.orderDate = orderDate;
    }

    public Date getOrderDate(){
        return orderDate;
    }
    public void setSailDate(Date sailDate){
        this.sailDate = sailDate;
    }

    public Date getSailDate(){
        return sailDate;
    }
    public void setStartPortId(Long startPortId){
        this.startPortId = startPortId;
    }

    public Long getStartPortId(){
        return startPortId;
    }
    public void setTargetPortId(Long targetPortId){
        this.targetPortId = targetPortId;
    }

    public Long getTargetPortId(){
        return targetPortId;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
    }
    public void setProxy(String proxy){
        this.proxy = proxy;
    }

    public String getProxy(){
        return proxy;
    }
    public void setFreightFee(String freightFee){
        this.freightFee = freightFee;
    }

    public String getFreightFee(){
        return freightFee;
    }
    public void setInsuranceFee(String insuranceFee){
        this.insuranceFee = insuranceFee;
    }

    public String getInsuranceFee(){
        return insuranceFee;
    }
    public void setProxyFee(String proxyFee){
        this.proxyFee = proxyFee;
    }

    public String getProxyFee(){
        return proxyFee;
    }
    public void setFreeDays(String freeDays){
        this.freeDays = freeDays;
    }

    public String getFreeDays(){
        return freeDays;
    }
    public void setExtFee(String extFee){
        this.extFee = extFee;
    }

    public String getExtFee(){
        return extFee;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("voyage", getVoyage())
            .append("shipCompanyId", getShipCompanyId())
            .append("orderDate", getOrderDate())
            .append("sailDate", getSailDate())
            .append("startPortId", getStartPortId())
            .append("targetPortId", getTargetPortId())
            .append("principal", getPrincipal())
            .append("proxy", getProxy())
            .append("freightFee", getFreightFee())
            .append("insuranceFee", getInsuranceFee())
            .append("proxyFee", getProxyFee())
            .append("freeDays", getFreeDays())
            .append("extFee", getExtFee())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
