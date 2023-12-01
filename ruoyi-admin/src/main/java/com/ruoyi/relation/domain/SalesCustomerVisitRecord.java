package com.ruoyi.relation.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售客户拜访记录对象 jiayuhua_sales_customer_visit_record
 * 
 * @author hongru
 * @date 2023-12-01
 */
public class SalesCustomerVisitRecord extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 销售客户ID */
    private Long salesCustomerId;

    /** 销售客户名称 */
    @Excel(name = "销售客户名称")
    private String salesCustomerName;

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
    public void setSalesCustomerId(Long salesCustomerId){
        this.salesCustomerId = salesCustomerId;
    }

    public Long getSalesCustomerId(){
        return salesCustomerId;
    }
    public void setSalesCustomerName(String salesCustomerName){
        this.salesCustomerName = salesCustomerName;
    }

    public String getSalesCustomerName(){
        return salesCustomerName;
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
            .append("salesCustomerId", getSalesCustomerId())
            .append("salesCustomerName", getSalesCustomerName())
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
