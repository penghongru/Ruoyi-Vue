package com.ruoyi.order.service;

import com.ruoyi.business.domain.OrderAnalyzeQuery;
import com.ruoyi.business.domain.OrderStatisticsQuery;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.OrderDetail;
import com.ruoyi.order.domain.OrderImport;
import com.ruoyi.order.domain.OrderProductImport;

import java.util.List;

/**
 * 订单Service接口
 *
 * @author hongru
 * @date 2024-07-10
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

    List<Order> reactImportData(List<OrderImport> importList);

    List<OrderDetail> reactProductImportData(List<OrderProductImport> importList);

    int clearPreOut(Long orderId);

    /**
     * 完成订单
     *
     * @param id 订单ID
     * @return 结果
     */
    int completeOrder(Long id);

    /**
     * 取消完成订单
     *
     * @param id 订单ID
     * @return 结果
     */
    int uncompleteOrder(Long id);

    /**
     * 根据订单统计条件查询订单列表
     *
     * @param query 查询条件
     * @return 订单列表
     */
    List<Order> selectOrderListByStatisticsCondition(OrderStatisticsQuery query);

    /**
     * 根据订单分析条件查询订单列表
     *
     * @param query 查询条件
     * @return 订单列表
     */
    List<Order> selectOrderListByAnalyzeCondition(OrderAnalyzeQuery query);
}
