package com.ruoyi.order.domain.wrapper;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.order.domain.Purchase;

/**
 * 采购单对象包装类 cy_purchase
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "采购单")
public class PurchaseWrapper extends Purchase {
    public PurchaseWrapper() {
    }

    public PurchaseWrapper(Purchase purchase) {
        if (purchase == null) {
            return;
        }
        BeanUtils.copyProperties(purchase, this);
    }
}
