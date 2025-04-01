package com.ruoyi.order.mapper;

import java.util.List;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.OrderProduct;
import com.ruoyi.order.domain.dto.OrderStatisticsDTO;

/**
 * 订单管理Mapper接口
 * 
 * @author hongru.super@gmail.com
 * @date 2025-03-18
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

    /**
     * 批量删除订单产品
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderProductByOrderIds(Long[] ids);

    /**
     * 批量新增订单产品
     *
     * @param orderProductList 订单产品列表
     * @return 结果
     */
    int batchOrderProduct(List<OrderProduct> orderProductList);


    /**
     * 通过订单管理主键删除订单产品信息
     *
     * @param id 订单管理ID
     * @return 结果
     */
    int deleteOrderProductByOrderId(Long id);

    /**
     * 获取订单统计数据
     * 
     * @param order 订单查询条件
     * @return 统计数据
     */
    OrderStatisticsDTO selectOrderStatistics(Order order);
}
