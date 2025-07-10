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
import com.ruoyi.production.domain.CyDesignOrderItem;

/**
 * 设计单对象 cy_design_order
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-10
 */
@ApiModel(value = "设计单")
public class CyDesignOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "设计单号")
    @ApiModelProperty(value = "设计单号")
    private String code;

    @Excel(name = "定制核价单编号")
    @ApiModelProperty(value = "定制核价单编号")
    private Long quotationId;

    @Excel(name = "定制核价单编码")
    @ApiModelProperty(value = "定制核价单编码")
    private String quotationCode;

    @Excel(name = "订单编号")
    @ApiModelProperty(value = "订单编号")
    private Long orderId;

    @Excel(name = "订单编码")
    @ApiModelProperty(value = "订单编码")
    private String orderCode;

    @Excel(name = "业务员")
    @ApiModelProperty(value = "业务员")
    private String businessUser;

    @Excel(name = "出货方式")
    @ApiModelProperty(value = "出货方式")
    private String deliveryMethod;

    @Excel(name = "接单人")
    @ApiModelProperty(value = "接单人")
    private String receiver;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "设计日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "设计日期")
    private Date designDate;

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

    @ApiModelProperty(value = "设计单明细")
    private List<CyDesignOrderItem> cyDesignOrderItemList;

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

    public void setBusinessUser(String businessUser) {
        this.businessUser = businessUser;
    }

    public String getBusinessUser() {
        return businessUser;
    }

    public void setDeliveryMethod(String deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    public String getDeliveryMethod() {
        return deliveryMethod;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setDesignDate(Date designDate) {
        this.designDate = designDate;
    }

    public Date getDesignDate() {
        return designDate;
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

    public List<CyDesignOrderItem> getCyDesignOrderItemList() {
        return cyDesignOrderItemList;
    }

    public void setCyDesignOrderItemList(List<CyDesignOrderItem> cyDesignOrderItemList) {
        this.cyDesignOrderItemList = cyDesignOrderItemList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("code", getCode())
                .append("quotationId", getQuotationId())
                .append("quotationCode", getQuotationCode())
                .append("orderId", getOrderId())
                .append("orderCode", getOrderCode())
                .append("businessUser", getBusinessUser())
                .append("deliveryMethod", getDeliveryMethod())
                .append("receiver", getReceiver())
                .append("designDate", getDesignDate())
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
                .append("cyDesignOrderItemList", getCyDesignOrderItemList())
                .toString();
    }
}
