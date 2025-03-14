package com.ruoyi.order.domain.wrapper;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.order.domain.OrderProduct;

/**
 * 订单产品对象包装类 cy_order_product
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@ApiModel(value = "订单产品")
public class OrderProductWrapper extends OrderProduct {
    public OrderProductWrapper() {
    }

    public OrderProductWrapper(OrderProduct orderProduct) {
        if (orderProduct == null) {
            return;
        }
        BeanUtils.copyProperties(orderProduct, this);
    }
}
