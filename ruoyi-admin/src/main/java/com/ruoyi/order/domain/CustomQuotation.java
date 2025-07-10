package com.ruoyi.order.domain;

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
import com.ruoyi.order.domain.CustomQuotationItem;

/**
 * 定制核价单明细对象 cy_custom_quotation
 * 
 * @author hongru.super@gmail.com
 * @date 2025-07-09
 */
@ApiModel(value = "定制核价单明细")
public class CustomQuotation extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "核价单号")
    @ApiModelProperty(value = "核价单号")
    private String code;

    @Excel(name = "订单编号")
    @ApiModelProperty(value = "订单编号")
    private Long orderId;

    @Excel(name = "订单编码")
    @ApiModelProperty(value = "订单编码")
    private String orderCode;

    @Excel(name = "团队")
    @ApiModelProperty(value = "团队")
    private String team;

    @Excel(name = "下单人")
    @ApiModelProperty(value = "下单人")
    private String orderUser;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "下单日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "下单日期")
    private Date orderDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "出货日期")
    private Date deliveryDate;

    @Excel(name = "生产单号")
    @ApiModelProperty(value = "生产单号")
    private String productionOrderNo;

    @Excel(name = "货架类型")
    @ApiModelProperty(value = "货架类型")
    private String shelfType;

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

    @ApiModelProperty(value = "定制核价单明细")
    private List<CustomQuotationItem> customQuotationItemList;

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
    public void setTeam(String team) {
        this.team = team;
    }

    public String getTeam() {
        return team;
    }
    public void setOrderUser(String orderUser) {
        this.orderUser = orderUser;
    }

    public String getOrderUser() {
        return orderUser;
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
    public void setProductionOrderNo(String productionOrderNo) {
        this.productionOrderNo = productionOrderNo;
    }

    public String getProductionOrderNo() {
        return productionOrderNo;
    }
    public void setShelfType(String shelfType) {
        this.shelfType = shelfType;
    }

    public String getShelfType() {
        return shelfType;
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

    public List<CustomQuotationItem> getCustomQuotationItemList() {
        return customQuotationItemList;
    }

    public void setCustomQuotationItemList(List<CustomQuotationItem> customQuotationItemList) {
        this.customQuotationItemList = customQuotationItemList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("code", getCode())
                .append("orderId", getOrderId())
                .append("orderCode", getOrderCode())
                .append("team", getTeam())
                .append("orderUser", getOrderUser())
                .append("orderDate", getOrderDate())
                .append("deliveryDate", getDeliveryDate())
                .append("productionOrderNo", getProductionOrderNo())
                .append("shelfType", getShelfType())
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
                .append("customQuotationItemList", getCustomQuotationItemList())
                .toString();
    }
}
