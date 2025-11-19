package com.ruoyi.order.mapper;

import com.ruoyi.business.domain.*;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.OrderDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface OrderMapper {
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
     * 修改订单
     *
     * @param order 订单
     * @return 结果
     */
    int updateOrder(Order order);

    /**
     * 删除订单
     *
     * @param id 订单主键
     * @return 结果
     */
    int deleteOrderById(Long id);

    /**
     * 批量删除订单
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderByIds(Long[] ids);

    /**
     * 批量删除订单详情
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderDetailByOrderIds(Long[] ids);

    /**
     * 批量新增订单详情
     *
     * @param orderDetailList 订单详情列表
     * @return 结果
     */
    int batchOrderDetail(List<OrderDetail> orderDetailList);


    /**
     * 通过订单主键删除订单详情信息
     *
     * @param id 订单ID
     * @return 结果
     */
    int deleteOrderDetailByOrderId(Long id);

    List<OrderDetail> selectOrderDetailByProductId(@Param("productId") Long productId, @Param("storeId") Long storeId);

    int updateOrderDetail(OrderDetail orderDetail);

    List<OrderStatisticsRes> orderStatistics(OrderStatisticsQuery query);

    List<OrderAnalyzeRes> orderAnalyze(OrderAnalyzeQuery query);

    int clearPreOut(@Param("orderId") Long orderId);

    List<DistributionStatisticsRes> distributionStatistics(OrderStatisticsQuery query);

    /**
     * 查询店铺待出库商品明细
     *
     * @param query 查询条件
     * @return 店铺待出库商品列表
     */
    List<StorePendingOutboundRes> selectStorePendingOutbound(StorePendingOutboundQuery query);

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
