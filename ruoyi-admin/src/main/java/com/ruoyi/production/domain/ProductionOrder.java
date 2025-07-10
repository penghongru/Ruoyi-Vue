package com.ruoyi.production.domain;

import java.math.BigDecimal;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.List;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.production.domain.ProductionProduct;

/**
 * 生产单对象 cy_production_order
 * 
 * @author hongru.super@gmail.com
 * @date 2025-07-11
 */
@ApiModel(value = "生产单")
public class ProductionOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "单号")
    @ApiModelProperty(value = "单号")
    private String code;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @Excel(name = "联系人")
    @ApiModelProperty(value = "联系人")
    private String contactPerson;

    @Excel(name = "产品类型")
    @ApiModelProperty(value = "产品类型")
    private String productType;

    @Excel(name = "订单编号")
    @ApiModelProperty(value = "订单编号")
    private Long orderId;

    @Excel(name = "订单编码")
    @ApiModelProperty(value = "订单编码")
    private String orderCode;

    @Excel(name = "定制核价单编号")
    @ApiModelProperty(value = "定制核价单编号")
    private Long quotationId;

    @Excel(name = "定制核价单编码")
    @ApiModelProperty(value = "定制核价单编码")
    private String quotationCode;

    @Excel(name = "设计单编号")
    @ApiModelProperty(value = "设计单编号")
    private Long designOrderId;

    @Excel(name = "设计单编码")
    @ApiModelProperty(value = "设计单编码")
    private String designOrderCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "制单日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "制单日期")
    private Date orderDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "出货日期")
    private Date deliveryDate;

    @Excel(name = "主管")
    @ApiModelProperty(value = "主管")
    private String manager;

    @Excel(name = "审核")
    @ApiModelProperty(value = "审核")
    private String auditor;

    @Excel(name = "制单")
    @ApiModelProperty(value = "制单")
    private String orderCreator;

    @Excel(name = "问题联系人")
    @ApiModelProperty(value = "问题联系人")
    private String problemContact;

    @ApiModelProperty(value = "拓展元数据")
    private String metadata;

    @ApiModelProperty(value = "租户id")
    private String tenantId;

    @ApiModelProperty(value = "乐观锁版本号")
    private Long version;

    @ApiModelProperty(value = "删除标记")
    private String delFlag;

    @ApiModelProperty(value = "生产单产品")
    private List<ProductionProduct> productionProductList;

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
    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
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

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setQuotationId(Long quotationId) {
        this.quotationId = quotationId;
    }

    public Long getQuotationId() {
        return quotationId;
    }

    public void setQuotationCode(String quotationCode) {
        this.quotationCode = quotationCode;
    }

    public String getQuotationCode() {
        return quotationCode;
    }

    public void setDesignOrderId(Long designOrderId) {
        this.designOrderId = designOrderId;
    }

    public Long getDesignOrderId() {
        return designOrderId;
    }

    public void setDesignOrderCode(String designOrderCode) {
        this.designOrderCode = designOrderCode;
    }

    public String getDesignOrderCode() {
        return designOrderCode;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public Date getOrderDate() {
        return orderDate;
    }
    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }
    public void setManager(String manager) {
        this.manager = manager;
    }

    public String getManager() {
        return manager;
    }
    public void setAuditor(String auditor) {
        this.auditor = auditor;
    }

    public String getAuditor() {
        return auditor;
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

    public List<ProductionProduct> getProductionProductList() {
        return productionProductList;
    }

    public void setProductionProductList(List<ProductionProduct> productionProductList) {
        this.productionProductList = productionProductList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("code", getCode())
                .append("status", getStatus())
                .append("contactPerson", getContactPerson())
                .append("productType", getProductType())
                .append("orderId", getOrderId())
                .append("orderCode", getOrderCode())
                .append("quotationId", getQuotationId())
                .append("quotationCode", getQuotationCode())
                .append("designOrderId", getDesignOrderId())
                .append("designOrderCode", getDesignOrderCode())
                .append("orderDate", getOrderDate())
                .append("deliveryDate", getDeliveryDate())
                .append("remark", getRemark())
                .append("manager", getManager())
                .append("auditor", getAuditor())
                .append("orderCreator", getOrderCreator())
                .append("problemContact", getProblemContact())
                .append("metadata", getMetadata())
                .append("tenantId", getTenantId())
                .append("version", getVersion())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("productionProductList", getProductionProductList())
                .toString();
    }
}
