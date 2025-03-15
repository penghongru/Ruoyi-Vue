package com.ruoyi.shipping.domain;

import java.util.List;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出货单对象 cy_shipping_order
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "出货单")
public class ShippingOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "出货单号")
    @ApiModelProperty(value = "出货单号")
    private String code;

    @Excel(name = "联系人")
    @ApiModelProperty(value = "联系人")
    private String contactPerson;

    @Excel(name = "产品类型")
    @ApiModelProperty(value = "产品类型")
    private String productType;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "制单日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "制单日期")
    private Date orderDate;

    @Excel(name = "主管")
    @ApiModelProperty(value = "主管")
    private String manager;

    @Excel(name = "制单")
    @ApiModelProperty(value = "制单")
    private String orderCreator;

    @Excel(name = "问题联系人")
    @ApiModelProperty(value = "问题联系人")
    private String problemContact;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @ApiModelProperty(value = "拓展元数据")
    private String metadata;

    @ApiModelProperty(value = "租户id")
    private String tenantId;

    @ApiModelProperty(value = "乐观锁版本号")
    private Long version;

    @ApiModelProperty(value = "删除标记")
    private String delFlag;

    @ApiModelProperty(value = "出货单明细")
    private List<ShippingOrderItem> shippingOrderItemList;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getProductType() {
        return productType;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }

    public String getManager() {
        return manager;
    }

    public void setOrderCreator(String orderCreator) {
        this.orderCreator = orderCreator;
    }

    public String getOrderCreator() {
        return orderCreator;
    }

    public void setProblemContact(String problemContact) {
        this.problemContact = problemContact;
    }

    public String getProblemContact() {
        return problemContact;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public Long getVersion() {
        return version;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public List<ShippingOrderItem> getShippingOrderItemList() {
        return shippingOrderItemList;
    }

    public void setShippingOrderItemList(List<ShippingOrderItem> shippingOrderItemList) {
        this.shippingOrderItemList = shippingOrderItemList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("code", getCode())
                .append("contactPerson", getContactPerson())
                .append("productType", getProductType())
                .append("orderDate", getOrderDate())
                .append("manager", getManager())
                .append("orderCreator", getOrderCreator())
                .append("problemContact", getProblemContact())
                .append("status", getStatus())
                .append("remark", getRemark())
                .append("metadata", getMetadata())
                .append("tenantId", getTenantId())
                .append("version", getVersion())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("shippingOrderItemList", getShippingOrderItemList())
                .toString();
    }
}
