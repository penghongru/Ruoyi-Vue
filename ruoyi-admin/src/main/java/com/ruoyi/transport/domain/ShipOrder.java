package com.ruoyi.transport.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 商船预定对象 jiayuhua_ship_order
 * 
 * @author hongru
 * @date 2023-12-13
 */
public class ShipOrder extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 商船公司id */
    @Excel(name = "商船公司id")
    private Long companyId;

    /** 商船id */
    @Excel(name = "商船id")
    private Long shipId;

    /** 航次 */
    @Excel(name = "航次")
    private String shipNum;

    /** 启运港 */
    @Excel(name = "启运港")
    private Long startPortId;

    /** 目的港 */
    @Excel(name = "目的港")
    private Long targetPartId;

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
    public void setCompanyId(Long companyId){
        this.companyId = companyId;
    }

    public Long getCompanyId(){
        return companyId;
    }
    public void setShipId(Long shipId){
        this.shipId = shipId;
    }

    public Long getShipId(){
        return shipId;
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
    public void setTargetPartId(Long targetPartId){
        this.targetPartId = targetPartId;
    }

    public Long getTargetPartId(){
        return targetPartId;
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
            .append("companyId", getCompanyId())
            .append("shipId", getShipId())
            .append("shipNum", getShipNum())
            .append("startPortId", getStartPortId())
            .append("targetPartId", getTargetPartId())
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
