package com.ruoyi.doc.domain.wrapper;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.doc.domain.CustomerAfter;

/**
 * 客户售后对象包装类 cy_customer_after
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@ApiModel(value = "客户售后")
public class CustomerAfterWrapper extends CustomerAfter {
    public CustomerAfterWrapper() {
    }

    public CustomerAfterWrapper(CustomerAfter customerAfter) {
        if (customerAfter == null) {
            return;
        }
        BeanUtils.copyProperties(customerAfter, this);
    }
}
