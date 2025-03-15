package com.ruoyi.order.domain.wrapper;

import java.util.List;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.order.domain.CustomQuotation;

/**
 * 定制核价单明细对象包装类 cy_custom_quotation
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@ApiModel(value = "定制核价单明细")
public class CustomQuotationWrapper extends CustomQuotation {
    public CustomQuotationWrapper() {
    }

    public CustomQuotationWrapper(CustomQuotation customQuotation) {
        if (customQuotation == null) {
            return;
        }
        BeanUtils.copyProperties(customQuotation, this);
    }
}
