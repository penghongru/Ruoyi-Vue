package com.ruoyi.order.domain.wrapper;

import java.math.BigDecimal;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.order.domain.CustomQuotationItem;

/**
 * 定制核价单明细对象包装类 cy_custom_quotation_item
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "定制核价单明细")
public class CustomQuotationItemWrapper extends CustomQuotationItem {
    public CustomQuotationItemWrapper() {
    }

    public CustomQuotationItemWrapper(CustomQuotationItem customQuotationItem) {
        if (customQuotationItem == null) {
            return;
        }
        BeanUtils.copyProperties(customQuotationItem, this);
    }
}
