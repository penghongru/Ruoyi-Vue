package com.ruoyi.relation.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 供应商拜访记录对象 jiayuhua_supplier_visit_record
 * 
 * @author hongru
 * @date 2023-12-01
 */
public class SupplierVisitRecord extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 供应商ID */
    private Long supplierId;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 拜访日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "拜访日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date visitDate;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    /** 内容 */
    @Excel(name = "内容")
    private String content;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setSupplierId(Long supplierId){
        this.supplierId = supplierId;
    }

    public Long getSupplierId(){
        return supplierId;
    }
    public void setSupplierName(String supplierName){
        this.supplierName = supplierName;
    }

    public String getSupplierName(){
        return supplierName;
    }
    public void setVisitDate(Date visitDate){
        this.visitDate = visitDate;
    }

    public Date getVisitDate(){
        return visitDate;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }
    public void setContent(String content){
        this.content = content;
    }

    public String getContent(){
        return content;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("supplierId", getSupplierId())
            .append("supplierName", getSupplierName())
            .append("visitDate", getVisitDate())
            .append("status", getStatus())
            .append("content", getContent())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
