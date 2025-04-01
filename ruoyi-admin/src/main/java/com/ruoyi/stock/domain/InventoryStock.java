package com.ruoyi.stock.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 现货库存对象 cy_inventory_stock
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-18
 */
@ApiModel(value = "现货库存")
public class InventoryStock extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "库存编号")
    @ApiModelProperty(value = "库存编号")
    private String code;

    @Excel(name = "产品名称")
    @ApiModelProperty(value = "产品名称")
    private String productName;

    @Excel(name = "规格名称")
    @ApiModelProperty(value = "规格名称")
    private String specName;

    @Excel(name = "产品参数")
    @ApiModelProperty(value = "产品参数")
    private String productParams;

    @Excel(name = "库存数量")
    @ApiModelProperty(value = "库存数量")
    private Long stockQuantity;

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

    @ApiModelProperty(value = "最小库存数量（查询用）")
    private Long minStockQuantity;

    @ApiModelProperty(value = "最大库存数量（查询用）")
    private Long maxStockQuantity;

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

    public void setSpecName(String specName) {
        this.specName = specName;
    }

    public String getSpecName() {
        return specName;
    }
    public void setProductParams(String productParams) {
        this.productParams = productParams;
    }

    public String getProductParams() {
        return productParams;
    }
    public void setStockQuantity(Long stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Long getStockQuantity() {
        return stockQuantity;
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

    public Long getMinStockQuantity() {
        return minStockQuantity;
    }

    public void setMinStockQuantity(Long minStockQuantity) {
        this.minStockQuantity = minStockQuantity;
    }

    public Long getMaxStockQuantity() {
        return maxStockQuantity;
    }

    public void setMaxStockQuantity(Long maxStockQuantity) {
        this.maxStockQuantity = maxStockQuantity;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("code", getCode())
                .append("productName", getProductName())
                .append("specName", getSpecName())
                .append("productParams", getProductParams())
                .append("stockQuantity", getStockQuantity())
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
