package com.ruoyi.production.domain.wrapper;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.production.domain.ProductionOrder;

/**
 * 生产单对象包装类 cy_production_order
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "生产单")
public class ProductionOrderWrapper extends ProductionOrder {
    public ProductionOrderWrapper() {
    }

    public ProductionOrderWrapper(ProductionOrder productionOrder) {
        if (productionOrder == null) {
            return;
        }
        BeanUtils.copyProperties(productionOrder, this);
    }
}
