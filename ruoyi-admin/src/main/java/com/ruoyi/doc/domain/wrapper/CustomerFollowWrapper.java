package com.ruoyi.doc.domain.wrapper;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import com.ruoyi.doc.domain.CustomerFollow;

/**
 * 客户跟进对象包装类 cy_customer_follow
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@ApiModel(value = "客户跟进")
public class CustomerFollowWrapper extends CustomerFollow {
    public CustomerFollowWrapper() {
    }

    public CustomerFollowWrapper(CustomerFollow customerFollow) {
        if (customerFollow == null) {
            return;
        }
        BeanUtils.copyProperties(customerFollow, this);
    }
}
