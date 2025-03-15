package com.ruoyi.order.domain.wrapper;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.order.domain.OrderProduct;
import io.swagger.annotations.ApiModel;
import com.ruoyi.order.domain.Order;

/**
 * 订单管理对象包装类 cy_order
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@ApiModel(value = "订单管理")
public class OrderWrapper extends Order {
    public OrderWrapper() {
    }

    public OrderWrapper(Order order) {
        if (order == null) {
            return;
        }
        BeanUtils.copyProperties(order, this);
    }

    private List<OrderProduct> orderProductList;

    public List<OrderProduct> getOrderProductList() {
        return orderProductList;
    }

    public void setOrderProductList(List<OrderProduct> orderProductList) {
        this.orderProductList = orderProductList;
    }
}
