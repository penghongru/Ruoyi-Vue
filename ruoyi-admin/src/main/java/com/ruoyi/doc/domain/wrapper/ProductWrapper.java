package com.ruoyi.doc.domain.wrapper;

import java.util.List;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.doc.domain.Product;

/**
 * 产品管理对象包装类 cy_product
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@ApiModel(value = "产品管理")
public class ProductWrapper extends Product {
    public ProductWrapper() {
    }

    public ProductWrapper(Product product) {
        if (product == null) {
            return;
        }
        BeanUtils.copyProperties(product, this);
    }
}
