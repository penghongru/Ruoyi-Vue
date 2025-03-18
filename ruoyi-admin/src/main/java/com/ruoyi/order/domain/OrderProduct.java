package com.ruoyi.order.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 订单产品对象 cy_order_product
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@ApiModel(value = "订单产品")
public class OrderProduct extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "编码")
    @ApiModelProperty(value = "编码")
    private String code;

    @Excel(name = "订单编号")
    @ApiModelProperty(value = "订单编号")
    private Long orderId;

    @Excel(name = "产品编号")
    @ApiModelProperty(value = "产品编号")
    private Long productId;

    @Excel(name = "规格模版")
    @ApiModelProperty(value = "规格模版")
    private String specModal;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    @Excel(name = "名称")
    @ApiModelProperty(value = "名称")
    private String name;

    @Excel(name = "配置")
    @ApiModelProperty(value = "配置")
    private String settle;

    @Excel(name = "数量")
    @ApiModelProperty(value = "数量")
    private Double count;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private String status;

    @ApiModelProperty(value = "拓展元数据")
    private String metadata;

    @ApiModelProperty(value = "租户id")
    private String tenantId;

    @ApiModelProperty(value = "乐观锁版本号")
    private Long version;

    @ApiModelProperty(value = "删除标记: 0-正常;2-删除")
    private String delFlag;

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

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setSpecModal(String specModal) {
        this.specModal = specModal;
    }

    public String getSpecModal() {
        return specModal;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setSettle(String settle) {
        this.settle = settle;
    }

    public String getSettle() {
        return settle;
    }

    public void setCount(Double count) {
        this.count = count;
    }

    public Double getCount() {
        return count;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("code", getCode())
                .append("orderId", getOrderId())
                .append("productId", getProductId())
                .append("specModal", getSpecModal())
                .append("productName", getProductName())
                .append("name", getName())
                .append("settle", getSettle())
                .append("count", getCount())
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
                .toString();
    }
}
