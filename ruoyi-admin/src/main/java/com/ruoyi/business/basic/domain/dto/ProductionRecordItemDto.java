package com.ruoyi.business.basic.domain.dto;

import java.math.BigDecimal;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 产值记录子表数据传输对象
 *
 * @author hongru
 * @date 2025-08-09
 */
@ApiModel(value = "产值记录子表数据传输对象")
public class ProductionRecordItemDto {

    @ApiModelProperty(value = "产成品ID")
    private Long finishedProductId;

    @ApiModelProperty(value = "产成品编号")
    private String finishedProductCode;

    @ApiModelProperty(value = "产成品名称")
    private String finishedProductName;

    @ApiModelProperty(value = "规格")
    private String spec;

    @ApiModelProperty(value = "市场价")
    private BigDecimal marketPrice;

    @ApiModelProperty(value = "数量")
    private BigDecimal quantity;

    @ApiModelProperty(value = "小计金额")
    private BigDecimal totalValue;

    @ApiModelProperty(value = "是否选中")
    private Boolean selected;

    public Long getFinishedProductId() {
        return finishedProductId;
    }

    public void setFinishedProductId(Long finishedProductId) {
        this.finishedProductId = finishedProductId;
    }

    public String getFinishedProductCode() {
        return finishedProductCode;
    }

    public void setFinishedProductCode(String finishedProductCode) {
        this.finishedProductCode = finishedProductCode;
    }

    public String getFinishedProductName() {
        return finishedProductName;
    }

    public void setFinishedProductName(String finishedProductName) {
        this.finishedProductName = finishedProductName;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public BigDecimal getMarketPrice() {
        return marketPrice;
    }

    public void setMarketPrice(BigDecimal marketPrice) {
        this.marketPrice = marketPrice;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }

    public Boolean getSelected() {
        return selected;
    }

    public void setSelected(Boolean selected) {
        this.selected = selected;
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
        return "ProductionRecordItemDto{" +
                "finishedProductId=" + finishedProductId +
                ", finishedProductCode='" + finishedProductCode + '\'' +
                ", finishedProductName='" + finishedProductName + '\'' +
                ", spec='" + spec + '\'' +
                ", marketPrice=" + marketPrice +
                ", quantity=" + quantity +
                ", totalValue=" + totalValue +
                ", selected=" + selected +
                '}';
    }
}
