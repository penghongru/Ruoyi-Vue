package com.ruoyi.stock.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.List;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 材料清单对象 cy_material_list
 *
 * @author hongru.super@gmail.com
 * @date 2025-04-01
 */
@ApiModel(value = "材料清单")
public class MaterialList extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键编号")
    private Long id;

    @Excel(name = "材料编号")
    @ApiModelProperty(value = "材料编号")
    private String code;

    @Excel(name = "材料名称")
    @ApiModelProperty(value = "材料名称")
    private String productName;

    @Excel(name = "长度")
    @ApiModelProperty(value = "长度")
    private BigDecimal length;

    @Excel(name = "宽度")
    @ApiModelProperty(value = "宽度")
    private BigDecimal width;

    @Excel(name = "高度")
    @ApiModelProperty(value = "高度")
    private BigDecimal height;

    @Excel(name = "展开正面")
    @ApiModelProperty(value = "展开正面")
    private BigDecimal expandSurfaceFront;

    @Excel(name = "展开反面")
    @ApiModelProperty(value = "展开反面")
    private BigDecimal expandSurfaceReverse;

    @Excel(name = "厚度")
    @ApiModelProperty(value = "厚度")
    private BigDecimal thickness;

    @Excel(name = "重量")
    @ApiModelProperty(value = "重量")
    private BigDecimal weight;

    @Excel(name = "喷涂面")
    @ApiModelProperty(value = "喷涂面")
    private BigDecimal spraySurface;

    @Excel(name = "材料数量")
    @ApiModelProperty(value = "材料数量")
    private Long quantity;

    @Excel(name = "合计")
    @ApiModelProperty(value = "合计")
    private BigDecimal summary;

    @Excel(name = "单据状态")
    @ApiModelProperty(value = "单据状态")
    private String status;

    @ApiModelProperty(value = "扩展元数据")
    private String metadata;

    @ApiModelProperty(value = "租户标识")
    private String tenantId;

    @ApiModelProperty(value = "版本控制")
    private Long version;

    @ApiModelProperty(value = "删除标记")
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
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setLength(BigDecimal length) {
        this.length = length;
    }

    public BigDecimal getLength() {
        return length;
    }

    public void setWidth(BigDecimal width) {
        this.width = width;
    }

    public BigDecimal getWidth() {
        return width;
    }

    public void setHeight(BigDecimal height) {
        this.height = height;
    }

    public BigDecimal getHeight() {
        return height;
    }

    public void setExpandSurfaceFront(BigDecimal expandSurfaceFront) {
        this.expandSurfaceFront = expandSurfaceFront;
    }

    public BigDecimal getExpandSurfaceFront() {
        return expandSurfaceFront;
    }

    public void setExpandSurfaceReverse(BigDecimal expandSurfaceReverse) {
        this.expandSurfaceReverse = expandSurfaceReverse;
    }

    public BigDecimal getExpandSurfaceReverse() {
        return expandSurfaceReverse;
    }

    public void setThickness(BigDecimal thickness) {
        this.thickness = thickness;
    }

    public BigDecimal getThickness() {
        return thickness;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setSpraySurface(BigDecimal spraySurface) {
        this.spraySurface = spraySurface;
    }

    public BigDecimal getSpraySurface() {
        return spraySurface;
    }
    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setSummary(BigDecimal summary) {
        this.summary = summary;
    }

    public BigDecimal getSummary() {
        return summary;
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
                .append("productName", getProductName())
                .append("length", getLength())
                .append("width", getWidth())
                .append("height", getHeight())
                .append("expandSurfaceFront", getExpandSurfaceFront())
                .append("expandSurfaceReverse", getExpandSurfaceReverse())
                .append("thickness", getThickness())
                .append("weight", getWeight())
                .append("spraySurface", getSpraySurface())
                .append("quantity", getQuantity())
                .append("summary", getSummary())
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
