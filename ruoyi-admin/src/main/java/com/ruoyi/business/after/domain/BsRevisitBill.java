package com.ruoyi.business.after.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 回访巡检保养对象 bs_revisit_bill
 * 
 * @author hongru
 * @date 2025-02-18
 */
@ApiModel(value = "回访巡检保养")
public class BsRevisitBill extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @Excel(name = "回访人编号")
    @ApiModelProperty(value = "回访人编号")
    private Long visitorId;

    @Excel(name = "回访人名称")
    @ApiModelProperty(value = "回访人名称")
    private String visitorName;

    @Excel(name = "联系方式")
    @ApiModelProperty(value = "联系方式")
    private String contact;

    @Excel(name = "回访巡检")
    @ApiModelProperty(value = "回访巡检")
    private String type;

    @Excel(name = "回访方式")
    @ApiModelProperty(value = "回访方式")
    private String visitMethod;

    @Excel(name = "回访描述")
    @ApiModelProperty(value = "回访描述")
    private String description;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setVisitorId(Long visitorId) {
        this.visitorId = visitorId;
    }

    public Long getVisitorId() {
        return visitorId;
    }
    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getVisitorName() {
        return visitorName;
    }
    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getContact() {
        return contact;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    public void setVisitMethod(String visitMethod) {
        this.visitMethod = visitMethod;
    }

    public String getVisitMethod() {
        return visitMethod;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("visitorId", getVisitorId())
            .append("visitorName", getVisitorName())
            .append("contact", getContact())
            .append("type", getType())
            .append("visitMethod", getVisitMethod())
            .append("description", getDescription())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
