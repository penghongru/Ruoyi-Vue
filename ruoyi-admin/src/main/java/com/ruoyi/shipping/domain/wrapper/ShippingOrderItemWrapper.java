package com.ruoyi.shipping.domain.wrapper;

import java.math.BigDecimal;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.shipping.domain.ShippingOrderItem;

/**
 * 出货单明细对象包装类 cy_shipping_order_item
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "出货单明细")
public class ShippingOrderItemWrapper extends ShippingOrderItem {
    public ShippingOrderItemWrapper() {
    }

    public ShippingOrderItemWrapper(ShippingOrderItem shippingOrderItem) {
        if (shippingOrderItem == null) {
            return;
        }
        BeanUtils.copyProperties(shippingOrderItem, this);
    }
}
