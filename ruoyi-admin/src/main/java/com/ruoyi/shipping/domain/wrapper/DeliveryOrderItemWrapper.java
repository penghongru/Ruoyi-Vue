package com.ruoyi.shipping.domain.wrapper;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.shipping.domain.DeliveryOrderItem;

/**
 * 送货单子对象包装类 cy_delivery_order_item
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "送货单子")
public class DeliveryOrderItemWrapper extends DeliveryOrderItem {
    public DeliveryOrderItemWrapper() {
    }

    public DeliveryOrderItemWrapper(DeliveryOrderItem deliveryOrderItem) {
        if (deliveryOrderItem == null) {
            return;
        }
        BeanUtils.copyProperties(deliveryOrderItem, this);
    }
}
