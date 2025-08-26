package com.ruoyi.business.basic.domain.dto;

import java.math.BigDecimal;
import com.ruoyi.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 产值记录导入数据传输对象
 *
 * @author hongru
 * @date 2025-08-26
 */
@ApiModel(value = "产值记录导入数据传输对象")
public class ProductionRecordImportDto {

    @Excel(name = "产成品编号")
    @ApiModelProperty(value = "产成品编号")
    private String finishedProductCode;

    @Excel(name = "数量")
    @ApiModelProperty(value = "数量")
    private BigDecimal quantity;

    public String getFinishedProductCode() {
        return finishedProductCode;
    }

    public void setFinishedProductCode(String finishedProductCode) {
        this.finishedProductCode = finishedProductCode;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ProductionRecordImportDto{" +
                "finishedProductCode='" + finishedProductCode + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
