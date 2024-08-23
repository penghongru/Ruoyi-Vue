package com.ruoyi.order.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;

import java.util.Date;

/**
 * 订单对象 ym_order
 *
 * @author hongru
 * @date 2024-07-10
 */
@ApiModel(value = "订单")
public class OrderProductImport extends BaseEntity {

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

    /**
     * 交货日期
     */
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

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

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }
}
