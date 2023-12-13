package com.ruoyi.transport.domain;

import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 商船对象 jiayuhua_ship
 * 
 * @author hongru
 * @date 2023-12-13
 */
public class Ship extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 船名 */
    @Excel(name = "船名")
    private String name;

    /** 商船编号 */
    @Excel(name = "商船编号")
    private String no;

    /** 所属商船公司id */
    @Excel(name = "所属商船公司id")
    private Long belongs;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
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
    public void setBelongs(Long belongs){
        this.belongs = belongs;
    }

    public Long getBelongs(){
        return belongs;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("no", getNo())
            .append("belongs", getBelongs())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
