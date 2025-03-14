package com.ruoyi.doc.domain.wrapper;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.doc.domain.CustomerRefund;

/**
 * 客户回访对象包装类 cy_customer_refund
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@ApiModel(value = "客户回访")
public class CustomerRefundWrapper extends CustomerRefund {
    public CustomerRefundWrapper() {
    }

    public CustomerRefundWrapper(CustomerRefund customerRefund) {
        if (customerRefund == null) {
            return;
        }
        BeanUtils.copyProperties(customerRefund, this);
    }
}
