package com.ruoyi.basic.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 拜访记录对象 jiayuhua_company_visit_record
 * 
 * @author hongru
 * @date 2023-12-19
 */
public class CompanyVisitRecord extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 客户类型 */
    @Excel(name = "客户类型")
    private String type;

    /** 客户id */
    @Excel(name = "客户id")
    private Long companyId;

    /** 拜访内容 */
    @Excel(name = "拜访内容")
    private String content;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

    /** 拜访时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "拜访时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date visitExpiry;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setType(String type){
        this.type = type;
    }

    public String getType(){
        return type;
    }
    public void setCompanyId(Long companyId){
        this.companyId = companyId;
    }

    public Long getCompanyId(){
        return companyId;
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
            .append("type", getType())
            .append("companyId", getCompanyId())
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
