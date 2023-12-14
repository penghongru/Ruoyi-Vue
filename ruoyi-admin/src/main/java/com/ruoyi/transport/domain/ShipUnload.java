package com.ruoyi.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 卸船对象 jiayuhua_ship_unload
 * 
 * @author hongru
 * @date 2023-12-13
 */
public class ShipUnload extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 集装箱id */
    @Excel(name = "集装箱id")
    private Long packageId;

    /** 卸船日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "卸船日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date unloadDate;

    /** 免堆期 */
    @Excel(name = "免堆期")
    private String freeDay;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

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
    public void setUnloadDate(Date unloadDate){
        this.unloadDate = unloadDate;
    }

    public Date getUnloadDate(){
        return unloadDate;
    }
    public void setFreeDay(String freeDay){
        this.freeDay = freeDay;
    }

    public String getFreeDay(){
        return freeDay;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("packageId", getPackageId())
            .append("unloadDate", getUnloadDate())
            .append("freeDay", getFreeDay())
            .append("principal", getPrincipal())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
