package com.ruoyi.shipping.domain.wrapper;

import java.util.List;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.shipping.domain.DeliveryOrder;

/**
 * 送货单对象包装类 cy_delivery_order
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "送货单")
public class DeliveryOrderWrapper extends DeliveryOrder {
    public DeliveryOrderWrapper() {
    }

    public DeliveryOrderWrapper(DeliveryOrder deliveryOrder) {
        if (deliveryOrder == null) {
            return;
        }
        BeanUtils.copyProperties(deliveryOrder, this);
    }
}
