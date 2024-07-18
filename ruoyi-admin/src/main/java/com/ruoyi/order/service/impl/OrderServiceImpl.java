package com.ruoyi.order.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.order.domain.OrderDetail;
import com.ruoyi.order.mapper.OrderMapper;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.service.IOrderService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 订单Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class OrderServiceImpl implements IOrderService {
    @Resource
    private OrderMapper orderMapper;

    /**
     * 查询订单
     *
     * @param id 订单主键
     * @return 订单
     */
    @Override
    public Order selectOrderById(Long id) {
        return orderMapper.selectOrderById(id);
    }

    /**
     * 查询订单列表
     *
     * @param order 订单
     * @return 订单
     */
    @Override
    public List<Order> selectOrderList(Order order) {
        return orderMapper.selectOrderList(order);
    }

    /**
     * 新增订单
     *
     * @param order 订单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertOrder(Order order) {
        int rows = orderMapper.insertOrder(order);
        insertOrderDetail(order);
        return rows;
    }

    @Transactional
    @Override
    public int insertOrderBatch(List<Order> orderList) {
        return StreamUtil.of(orderList)
                .mapToInt(this::insertOrder)
                .sum();
    }

    /**
     * 修改订单
     *
     * @param order 订单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOrder(Order order) {
        orderMapper.deleteOrderDetailByOrderId(order.getId());
        insertOrderDetail(order);
        return orderMapper.updateOrder(order);
    }

    @Transactional
    @Override
    public int updateOrderBatch(List<Order> orderList) {
        return StreamUtil.of(orderList)
                .mapToInt(this::updateOrder)
                .sum();
    }

    /**
     * 批量删除订单
     *
     * @param ids 需要删除的订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderByIds(Long[] ids) {
        orderMapper.deleteOrderDetailByOrderIds(ids);
        return orderMapper.deleteOrderByIds(ids);
    }

    /**
     * 删除订单信息
     *
     * @param id 订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderById(Long id) {
        orderMapper.deleteOrderDetailByOrderId(id);
        return orderMapper.deleteOrderById(id);
    }

    /**
     * 新增订单详情信息
     *
     * @param order 订单对象
     */
    public void insertOrderDetail(Order order) {
        List<OrderDetail> orderDetailList = order.getOrderDetailList();
        Long id = order.getId();
        if (StringUtils.isNotNull(orderDetailList)) {
            List<OrderDetail> list = new ArrayList<OrderDetail>();
            for (OrderDetail orderDetail : orderDetailList) {
                orderDetail.setCreateTime(order.getOrderDate());
                orderDetail.setOrderId(id);
                list.add(orderDetail);
            }
            if (!list.isEmpty()) {
                orderMapper.batchOrderDetail(list);
            }
        }
    }
}
