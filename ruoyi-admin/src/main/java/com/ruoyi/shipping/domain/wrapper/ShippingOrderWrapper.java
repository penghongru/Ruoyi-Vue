package com.ruoyi.shipping.domain.wrapper;

import java.util.List;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.shipping.domain.ShippingOrder;

/**
 * 出货单对象包装类 cy_shipping_order
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "出货单")
public class ShippingOrderWrapper extends ShippingOrder {
    public ShippingOrderWrapper() {
    }

    public ShippingOrderWrapper(ShippingOrder shippingOrder) {
        if (shippingOrder == null) {
            return;
        }
        BeanUtils.copyProperties(shippingOrder, this);
    }
}
