package com.ruoyi.basic.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售区域对象 jiayuhua_sales_area
 * 
 * @author hongru
 * @date 2023-11-30
 */
public class SalesArea extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 港口名称 */
    @Excel(name = "港口名称")
    private String portName;

    /** 地址 */
    @Excel(name = "地址")
    private String address;

    /** 负责人ID */
    private Long principal;

    /** 负责人名称 */
    @Excel(name = "负责人名称")
    private String principalName;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setPortName(String portName){
        this.portName = portName;
    }

    public String getPortName(){
        return portName;
    }
    public void setAddress(String address){
        this.address = address;
    }

    public String getAddress(){
        return address;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
    }
    public void setPrincipalName(String principalName){
        this.principalName = principalName;
    }

    public String getPrincipalName(){
        return principalName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("portName", getPortName())
            .append("address", getAddress())
            .append("principal", getPrincipal())
            .append("principalName", getPrincipalName())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
