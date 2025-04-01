package com.ruoyi.shipping.domain.wrapper;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.shipping.domain.ShippingManagementDetail;

/**
 * 出货管理明细对象包装类 cy_shipping_management_detail
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "出货管理明细")
public class ShippingManagementDetailWrapper extends ShippingManagementDetail {
    public ShippingManagementDetailWrapper() {
    }

    public ShippingManagementDetailWrapper(ShippingManagementDetail shippingManagementDetail) {
        if (shippingManagementDetail == null) {
            return;
        }
        BeanUtils.copyProperties(shippingManagementDetail, this);
    }
}
