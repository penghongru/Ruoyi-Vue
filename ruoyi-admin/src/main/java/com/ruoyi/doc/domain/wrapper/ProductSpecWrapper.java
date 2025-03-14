package com.ruoyi.doc.domain.wrapper;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.doc.domain.ProductSpec;

/**
 * 产品规格管理对象包装类 cy_product_spec
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@ApiModel(value = "产品规格管理")
public class ProductSpecWrapper extends ProductSpec {
    public ProductSpecWrapper() {
    }

    public ProductSpecWrapper(ProductSpec productSpec) {
        if (productSpec == null) {
            return;
        }
        BeanUtils.copyProperties(productSpec, this);
    }
}
