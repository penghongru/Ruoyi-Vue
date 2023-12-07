package com.ruoyi.transport.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 港口相关单位费用对象 jiayuhua_port_related_unit_fee
 * 
 * @author hongru
 * @date 2023-12-07
 */
public class PortRelatedUnitFee extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 港口相关单位id */
    @Excel(name = "港口相关单位id")
    private Long unitId;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 费用类型 */
    @Excel(name = "费用类型")
    private String type;

    /** 费用 */
    @Excel(name = "费用")
    private String fee;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setUnitId(Long unitId){
        this.unitId = unitId;
    }

    public Long getUnitId(){
        return unitId;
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
    public void setFee(String fee){
        this.fee = fee;
    }

    public String getFee(){
        return fee;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("unitId", getUnitId())
            .append("name", getName())
            .append("type", getType())
            .append("fee", getFee())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
