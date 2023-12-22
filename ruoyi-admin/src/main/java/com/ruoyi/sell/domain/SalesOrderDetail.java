package com.ruoyi.sell.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售订单详情对象 jiayuhua_sales_order_detail
 * 
 * @author hongru
 * @date 2023-12-22
 */
public class SalesOrderDetail extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 销售订单id */
    @Excel(name = "销售订单id")
    private Long salesOrderId;

    /** 集装箱id */
    @Excel(name = "集装箱id")
    private Long shipPackageId;

    /** 提货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "提货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date pickDate;

    /** 销售数量 */
    @Excel(name = "销售数量")
    private String salesCount;

    /** 销售单价 */
    @Excel(name = "销售单价")
    private String salesUnitPrice;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setSalesOrderId(Long salesOrderId){
        this.salesOrderId = salesOrderId;
    }

    public Long getSalesOrderId(){
        return salesOrderId;
    }
    public void setShipPackageId(Long shipPackageId){
        this.shipPackageId = shipPackageId;
    }

    public Long getShipPackageId(){
        return shipPackageId;
    }
    public void setPickDate(Date pickDate){
        this.pickDate = pickDate;
    }

    public Date getPickDate(){
        return pickDate;
    }
    public void setSalesCount(String salesCount){
        this.salesCount = salesCount;
    }

    public String getSalesCount(){
        return salesCount;
    }
    public void setSalesUnitPrice(String salesUnitPrice){
        this.salesUnitPrice = salesUnitPrice;
    }

    public String getSalesUnitPrice(){
        return salesUnitPrice;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("salesOrderId", getSalesOrderId())
            .append("shipPackageId", getShipPackageId())
            .append("pickDate", getPickDate())
            .append("salesCount", getSalesCount())
            .append("salesUnitPrice", getSalesUnitPrice())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
