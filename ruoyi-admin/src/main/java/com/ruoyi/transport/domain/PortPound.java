package com.ruoyi.transport.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 港口过磅对象 jiayuhua_port_pound
 * 
 * @author hongru
 * @date 2023-12-14
 */
public class PortPound extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 运输面板id */
    @Excel(name = "运输面板id")
    private Long transportPanelId;

    /** 港磅编号 */
    @Excel(name = "港磅编号")
    private String poundNum;

    /** 称重日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "称重日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date poundDate;

    /** 重量 */
    @Excel(name = "重量")
    private String weight;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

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
    public void setPoundNum(String poundNum){
        this.poundNum = poundNum;
    }

    public String getPoundNum(){
        return poundNum;
    }
    public void setPoundDate(Date poundDate){
        this.poundDate = poundDate;
    }

    public Date getPoundDate(){
        return poundDate;
    }
    public void setWeight(String weight){
        this.weight = weight;
    }

    public String getWeight(){
        return weight;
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
            .append("transportPanelId", getTransportPanelId())
            .append("poundNum", getPoundNum())
            .append("poundDate", getPoundDate())
            .append("weight", getWeight())
            .append("principal", getPrincipal())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
