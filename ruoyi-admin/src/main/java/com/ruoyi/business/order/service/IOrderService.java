package com.ruoyi.business.order.service;

import java.util.List;

import com.ruoyi.business.order.domain.Order;

/**
 * 订单Service接口
 *
 * @author hongru
 * @date 2024-09-10
 */
public interface IOrderService {
    /**
     * 查询订单
     *
     * @param id 订单主键
     * @return 订单
     */
    Order selectOrderById(Long id);

    /**
     * 查询订单列表
     *
     * @param order 订单
     * @return 订单集合
     */
    List<Order> selectOrderList(Order order);

    /**
     * 新增订单
     *
     * @param order 订单
     * @return 结果
     */
    int insertOrder(Order order);

    /**
     * 批量新增订单
     *
     * @param orderList 订单集合
     * @return 结果
     */
    int insertOrderBatch(List<Order> orderList);

    /**
     * 修改订单
     *
     * @param order 订单
     * @return 结果
     */
    int updateOrder(Order order);

    /**
     * 批量修改订单
     *
     * @param orderList 订单集合
     * @return 结果
     */
    int updateOrderBatch(List<Order> orderList);

    /**
     * 批量删除订单
     *
     * @param ids 需要删除的订单主键集合
     * @return 结果
     */
    int deleteOrderByIds(Long[] ids);

    /**
     * 删除订单信息
     *
     * @param id 订单主键
     * @return 结果
     */
    int deleteOrderById(Long id);
}
