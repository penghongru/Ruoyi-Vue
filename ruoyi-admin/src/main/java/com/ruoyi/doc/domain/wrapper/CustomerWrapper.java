package com.ruoyi.doc.domain.wrapper;

import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.doc.domain.Customer;

/**
 * 客户管理对象包装类 cy_customer
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@ApiModel(value = "客户管理")
public class CustomerWrapper extends Customer {
    public CustomerWrapper() {
    }

    public CustomerWrapper(Customer customer) {
        if (customer == null) {
            return;
        }
        BeanUtils.copyProperties(customer, this);
    }
}
