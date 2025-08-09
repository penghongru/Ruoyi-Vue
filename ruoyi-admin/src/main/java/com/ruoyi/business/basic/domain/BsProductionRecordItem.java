package com.ruoyi.business.basic.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 产值记录子表对象 bs_production_record_item
 *
 * @author hongru
 * @date 2025-08-09
 */
@ApiModel(value = "产值记录子表")
public class BsProductionRecordItem extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @ApiModelProperty(value = "产值记录主表ID")
    private Long productionRecordId;

    @ApiModelProperty(value = "产成品ID")
    private Long finishedProductId;

    @Excel(name = "产成品编号")
    @ApiModelProperty(value = "产成品编号")
    private String finishedProductCode;

    @Excel(name = "产成品名称")
    @ApiModelProperty(value = "产成品名称")
    private String finishedProductName;

    @Excel(name = "规格")
    @ApiModelProperty(value = "规格")
    private String spec;

    @Excel(name = "市场价")
    @ApiModelProperty(value = "市场价")
    private BigDecimal marketPrice;

    @Excel(name = "数量")
    @ApiModelProperty(value = "数量")
    private BigDecimal quantity;

    @Excel(name = "小计金额")
    @ApiModelProperty(value = "小计金额")
    private BigDecimal totalValue;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setProductionRecordId(Long productionRecordId) {
        this.productionRecordId = productionRecordId;
    }

    public Long getProductionRecordId() {
        return productionRecordId;
    }

    public void setFinishedProductId(Long finishedProductId) {
        this.finishedProductId = finishedProductId;
    }

    public Long getFinishedProductId() {
        return finishedProductId;
    }

    public void setFinishedProductCode(String finishedProductCode) {
        this.finishedProductCode = finishedProductCode;
    }

    public String getFinishedProductCode() {
        return finishedProductCode;
    }

    public void setFinishedProductName(String finishedProductName) {
        this.finishedProductName = finishedProductName;
    }

    public String getFinishedProductName() {
        return finishedProductName;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getSpec() {
        return spec;
    }

    public void setMarketPrice(BigDecimal marketPrice) {
        this.marketPrice = marketPrice;
    }

    public BigDecimal getMarketPrice() {
        return marketPrice;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }

    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    /**
     * 计算小计金额
     */
    public void calculateTotalValue() {
        if (this.marketPrice != null && this.quantity != null) {
            this.totalValue = this.marketPrice.multiply(this.quantity);
        }
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productionRecordId", getProductionRecordId())
            .append("finishedProductId", getFinishedProductId())
            .append("finishedProductCode", getFinishedProductCode())
            .append("finishedProductName", getFinishedProductName())
            .append("spec", getSpec())
            .append("marketPrice", getMarketPrice())
            .append("quantity", getQuantity())
            .append("totalValue", getTotalValue())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
