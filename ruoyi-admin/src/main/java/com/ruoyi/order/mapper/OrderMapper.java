package com.ruoyi.order.mapper;

import java.util.List;

import com.ruoyi.order.domain.Order;

/**
 * 订单管理Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface OrderMapper {
    /**
     * 查询订单管理
     *
     * @param id 订单管理主键
     * @return 订单管理
     */
    Order selectOrderById(Long id);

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
    int insertOrder(Order order);

    /**
     * 修改订单管理
     *
     * @param order 订单管理
     * @return 结果
     */
    int updateOrder(Order order);

    /**
     * 删除订单管理 - (逻辑删除)
     *
     * @param id 订单管理主键
     * @return 结果
     */
    int deleteOrderById(Long id);

    /**
     * 删除订单管理 - (物理删除)
     *
     * @param id 订单管理主键
     * @return 结果
     */
    int deleteOrderByIdReal(Long id);

    /**
     * 批量删除订单管理 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderByIds(Long[] ids);

    /**
     * 批量删除订单管理 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderByIdsReal(Long[] ids);
}
