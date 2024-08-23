package com.ruoyi.storage.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

/**
 * 退货对象 ym_returned
 *
 * @author hongru
 * @date 2024-07-10
 */
@ApiModel(value = "退货")
public class ReturnedProductImport extends BaseEntity {
    /**
     * sku
     */
    @Excel(name = "sku")
    private String sku;

    /**
     * 数量
     */
    @Excel(name = "数量")
    private Double count;

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Double getCount() {
        return count;
    }

    public void setCount(Double count) {
        this.count = count;
    }
}
