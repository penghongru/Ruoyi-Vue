package com.ruoyi.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 陆路运输对象 jiayuhua_land_transport
 * 
 * @author hongru
 * @date 2023-12-14
 */
public class LandTransport extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 集装箱id */
    @Excel(name = "集装箱id")
    private Long packageId;

    /** 订车日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订车日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderDate;

    /** 所在区域 */
    @Excel(name = "所在区域")
    private String localArea;

    /** 车队id */
    @Excel(name = "车队id")
    private Long fleetId;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    /** 商船预定单id */
    @Excel(name = "商船预定单id")
    private Long shipOrderId;

    /** 启运地类型 */
    @Excel(name = "启运地类型")
    private String startType;

    /** 启运仓库id */
    @Excel(name = "启运仓库id")
    private Long startStorageId;

    /** 启运港口id */
    @Excel(name = "启运港口id")
    private Long startPortId;

    /** 目的地类型 */
    @Excel(name = "目的地类型")
    private String targetType;

    /** 目的港口id */
    @Excel(name = "目的港口id")
    private Long targetPortId;

    /** 目的仓库id */
    @Excel(name = "目的仓库id")
    private Long targetStorageId;

    /** 拖车费用 */
    @Excel(name = "拖车费用")
    private String trailerFee;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setPackageId(Long packageId){
        this.packageId = packageId;
    }

    public Long getPackageId(){
        return packageId;
    }
    public void setOrderDate(Date orderDate){
        this.orderDate = orderDate;
    }

    public Date getOrderDate(){
        return orderDate;
    }
    public void setLocalArea(String localArea){
        this.localArea = localArea;
    }

    public String getLocalArea(){
        return localArea;
    }
    public void setFleetId(Long fleetId){
        this.fleetId = fleetId;
    }

    public Long getFleetId(){
        return fleetId;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }
    public void setShipOrderId(Long shipOrderId){
        this.shipOrderId = shipOrderId;
    }

    public Long getShipOrderId(){
        return shipOrderId;
    }
    public void setStartType(String startType){
        this.startType = startType;
    }

    public String getStartType(){
        return startType;
    }
    public void setStartStorageId(Long startStorageId){
        this.startStorageId = startStorageId;
    }

    public Long getStartStorageId(){
        return startStorageId;
    }
    public void setStartPortId(Long startPortId){
        this.startPortId = startPortId;
    }

    public Long getStartPortId(){
        return startPortId;
    }
    public void setTargetType(String targetType){
        this.targetType = targetType;
    }

    public String getTargetType(){
        return targetType;
    }
    public void setTargetPortId(Long targetPortId){
        this.targetPortId = targetPortId;
    }

    public Long getTargetPortId(){
        return targetPortId;
    }
    public void setTargetStorageId(Long targetStorageId){
        this.targetStorageId = targetStorageId;
    }

    public Long getTargetStorageId(){
        return targetStorageId;
    }
    public void setTrailerFee(String trailerFee){
        this.trailerFee = trailerFee;
    }

    public String getTrailerFee(){
        return trailerFee;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("packageId", getPackageId())
            .append("orderDate", getOrderDate())
            .append("localArea", getLocalArea())
            .append("fleetId", getFleetId())
            .append("principal", getPrincipal())
            .append("status", getStatus())
            .append("shipOrderId", getShipOrderId())
            .append("startType", getStartType())
            .append("startStorageId", getStartStorageId())
            .append("startPortId", getStartPortId())
            .append("targetType", getTargetType())
            .append("targetPortId", getTargetPortId())
            .append("targetStorageId", getTargetStorageId())
            .append("trailerFee", getTrailerFee())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
