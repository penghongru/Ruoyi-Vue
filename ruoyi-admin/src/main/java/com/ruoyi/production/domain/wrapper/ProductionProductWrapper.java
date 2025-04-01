package com.ruoyi.production.domain.wrapper;

import java.math.BigDecimal;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.production.domain.ProductionProduct;

/**
 * 生产单产品对象包装类 cy_production_product
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "生产单产品")
public class ProductionProductWrapper extends ProductionProduct {
    public ProductionProductWrapper() {
    }

    public ProductionProductWrapper(ProductionProduct productionProduct) {
        if (productionProduct == null) {
            return;
        }
        BeanUtils.copyProperties(productionProduct, this);
    }
}
