package com.ruoyi.sell.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售客户拜访记录对象 jiayuhua_customer_visit_record
 * 
 * @author hongru
 * @date 2023-12-10
 */
public class CustomerVisitRecord extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 销售客户id */
    @Excel(name = "销售客户id")
    private Long customerId;

    /** 拜访内容 */
    @Excel(name = "拜访内容")
    private String content;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

    /** 拜访时间时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "拜访时间时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date visitExpiry;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setCustomerId(Long customerId){
        this.customerId = customerId;
    }

    public Long getCustomerId(){
        return customerId;
    }
    public void setContent(String content){
        this.content = content;
    }

    public String getContent(){
        return content;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
    }
    public void setVisitExpiry(Date visitExpiry){
        this.visitExpiry = visitExpiry;
    }

    public Date getVisitExpiry(){
        return visitExpiry;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("customerId", getCustomerId())
            .append("content", getContent())
            .append("status", getStatus())
            .append("principal", getPrincipal())
            .append("visitExpiry", getVisitExpiry())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
