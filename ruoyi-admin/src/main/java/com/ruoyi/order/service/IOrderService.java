package com.ruoyi.order.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.dto.OrderStatisticsDTO;
import com.ruoyi.order.domain.wrapper.OrderWrapper;

/**
 * 订单管理Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-18
 */
public interface IOrderService {

    /**
     * 检查编码是否重复
     * @return
     */
    boolean checkCodeUnique(String code);
    /**
     * 获取订单管理包装数据
     * @return
     */
    OrderWrapper wrapper(Order order);

    /**
     * 保存子表数据
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(OrderWrapper wrapper, ServiceFunction<OrderWrapper> function);

    /**
     *  删除子表数据
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询订单管理
     *
     * @param id 订单管理主键
     * @return 订单管理
     */
    OrderWrapper selectOrderById(Long id);

    /**
     * 查询订单管理列表
     *
     * @param order 订单管理
     * @return 订单管理集合
     */
    List<Order> selectOrderList(Order order);

    /**
     * 新增订单管理
     *
     * @param order 订单管理
     * @return 结果
     */
    int insertOrder(OrderWrapper order);

    /**
     * 批量新增订单管理
     *
     * @param orderList 订单管理集合
     * @return 结果
     */
    int insertOrderBatch(List<OrderWrapper> orderList);

    /**
     * 修改订单管理
     *
     * @param order 订单管理
     * @return 结果
     */
    int updateOrder(OrderWrapper order);

    /**
     * 修改订单管理 不包含子表数据
     *
     * @param order 订单管理
     * @return 结果
     */
    int updateOrderOrigin(OrderWrapper order);

    /**
     * 批量修改订单管理
     *
     * @param orderList 订单管理集合
     * @return 结果
     */
    int updateOrderBatch(List<OrderWrapper> orderList);

    /**
     * 批量删除订单管理 - (逻辑删除)
     *
     * @param ids 需要删除的订单管理主键集合
     * @return 结果
     */
    int deleteOrderByIds(Long[] ids);

    /**
     * 批量删除订单管理 - (物理删除)
     *
     * @param ids 需要删除的订单管理主键集合
     * @return 结果
     */
    int deleteOrderByIdsReal(Long[] ids);

    /**
     * 删除订单管理信息 - (逻辑删除)
     *
     * @param id 订单管理主键
     * @return 结果
     */
    int deleteOrderById(Long id);

    /**
     * 删除订单管理信息 - (物理删除)
     *
     * @param id 订单管理主键
     * @return 结果
     */
    int deleteOrderByIdReal(Long id);

    /**
     * 获取订单统计数据
     *
     * @param order 查询条件
     * @return 统计数据
     */
    OrderStatisticsDTO selectOrderStatistics(Order order);
}
