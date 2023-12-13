package com.ruoyi.transport.domain;

import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 商船预定对象 jiayuhua_ship_order
 * 
 * @author hongru
 * @date 2023-12-14
 */
public class ShipOrder extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 运输面板id */
    @Excel(name = "运输面板id")
    private Long transportPanelId;

    /** 商船公司id */
    @Excel(name = "商船公司id")
    private Long companyId;

    /** 船名 */
    @Excel(name = "船名")
    private String name;

    /** 商船编号 */
    @Excel(name = "商船编号")
    private String no;

    /** 航次 */
    @Excel(name = "航次")
    private String shipNum;

    /** 启运港 */
    @Excel(name = "启运港")
    private Long startPortId;

    /** 目的港 */
    @Excel(name = "目的港")
    private Long targetPortId;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

    /** 是否代订 */
    @Excel(name = "是否代订")
    private String isProxy;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setTransportPanelId(Long transportPanelId){
        this.transportPanelId = transportPanelId;
    }

    public Long getTransportPanelId(){
        return transportPanelId;
    }
    public void setCompanyId(Long companyId){
        this.companyId = companyId;
    }

    public Long getCompanyId(){
        return companyId;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
    public void setNo(String no){
        this.no = no;
    }

    public String getNo(){
        return no;
    }
    public void setShipNum(String shipNum){
        this.shipNum = shipNum;
    }

    public String getShipNum(){
        return shipNum;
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
    public void setIsProxy(String isProxy){
        this.isProxy = isProxy;
    }

    public String getIsProxy(){
        return isProxy;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("transportPanelId", getTransportPanelId())
            .append("companyId", getCompanyId())
            .append("name", getName())
            .append("no", getNo())
            .append("shipNum", getShipNum())
            .append("startPortId", getStartPortId())
            .append("targetPortId", getTargetPortId())
            .append("principal", getPrincipal())
            .append("isProxy", getIsProxy())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
