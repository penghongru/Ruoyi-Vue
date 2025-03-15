package com.ruoyi.shipping.domain.wrapper;

import java.math.BigDecimal;
import java.util.List;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.shipping.domain.ShippingManagement;

/**
 * 出货管理对象包装类 cy_shipping_management
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "出货管理")
public class ShippingManagementWrapper extends ShippingManagement {
    public ShippingManagementWrapper() {
    }

    public ShippingManagementWrapper(ShippingManagement shippingManagement) {
        if (shippingManagement == null) {
            return;
        }
        BeanUtils.copyProperties(shippingManagement, this);
    }
}
