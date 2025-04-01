package com.ruoyi.stock.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;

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

    @Excel(name = "材料参数")
    @ApiModelProperty(value = "材料参数")
    private String productParams;

    @Excel(name = "材料数量")
    @ApiModelProperty(value = "材料数量")
    private Long quantity;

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
    public void setProductParams(String productParams) {
        this.productParams = productParams;
    }

    public String getProductParams() {
        return productParams;
    }
    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public Long getQuantity() {
        return quantity;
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
                .append("productParams", getProductParams())
                .append("quantity", getQuantity())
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
