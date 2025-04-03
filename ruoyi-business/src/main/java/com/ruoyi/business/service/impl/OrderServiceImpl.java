package com.ruoyi.business.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.domain.OrderProduct;
import com.ruoyi.business.domain.OrderPayment;
import com.ruoyi.business.mapper.OrderMapper;
import com.ruoyi.business.domain.Order;
import com.ruoyi.business.service.IOrderService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 订单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-04-03
 */
@Service
public class OrderServiceImpl extends BaseService<Order> implements IOrderService {
    @Resource
    private OrderMapper orderMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        Order query = new Order();
        query.setCode(code);
        return Optional.of(query)
                .map(orderMapper::selectOrderList)
                .map(List::size)
                .orElse(0) > 0;
    }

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
            insertOrderProduct(order);
            insertOrderPayment(order);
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
        orderMapper.deleteOrderProductByOrderId(order.getId());
        insertOrderProduct(order);
        orderMapper.deleteOrderPaymentByOrderId(order.getId());
        insertOrderPayment(order);
        order.setVersion(order.getVersion() + 1);
        return checkVersion(orderMapper.updateOrder(order));
    }

    /**
     * 修改订单 不包含子表数据
     *
     * @param order 订单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOrderOrigin(Order order) {
        order.setVersion(order.getVersion() + 1);
        return checkVersion(orderMapper.updateOrder(order));
    }

    @Transactional
    @Override
    public int updateOrderBatch(List<Order> orderList) {
        return StreamUtil.of(orderList)
                .mapToInt(this::updateOrder)
                .sum();
    }

    /**
     * 批量删除订单 - (逻辑删除)
     *
     * @param ids 需要删除的订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderByIds(Long[] ids) {
        return orderMapper.deleteOrderByIds(ids);
    }

    /**
     * 批量删除订单 - (物理删除)
     *
     * @param ids 需要删除的订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderByIdsReal(Long[] ids) {
        Stream.of(ids).forEach(id -> {
                orderMapper.deleteOrderProductByOrderId(id);
                orderMapper.deleteOrderPaymentByOrderId(id);
            });
        return orderMapper.deleteOrderByIdsReal(ids);
    }

    /**
     * 删除订单信息 - (逻辑删除)
     *
     * @param id 订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderById(Long id) {
        return orderMapper.deleteOrderById(id);
    }

    /**
     * 删除订单信息 - (物理删除)
     *
     * @param id 订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderByIdReal(Long id) {
        orderMapper.deleteOrderProductByOrderId(id);
        orderMapper.deleteOrderPaymentByOrderId(id);
        return orderMapper.deleteOrderByIdReal(id);
    }
    /**
     * 新增订单产品信息
     *
     * @param order 订单对象
     */
    public void insertOrderProduct(Order order) {
        List<OrderProduct> orderProductList = order.getOrderProductList();
        Long id = order.getId();
        if (StringUtils.isNotNull(orderProductList)) {
            List<OrderProduct> list = new ArrayList<OrderProduct>();
            for (OrderProduct orderProduct :orderProductList){
                orderProduct.setOrderId(id);
                orderProduct.setCreateBy(order.getCreateBy());
                orderProduct.setCreateTime(order.getCreateTime());
                orderProduct.setUpdateBy(order.getUpdateBy());
                orderProduct.setUpdateTime(order.getUpdateTime());
                list.add(orderProduct);
            }
            if (!list.isEmpty()) {
                orderMapper.batchOrderProduct(list);
            }
        }
    }
    /**
     * 新增订单付款信息
     *
     * @param order 订单对象
     */
    public void insertOrderPayment(Order order) {
        List<OrderPayment> orderPaymentList = order.getOrderPaymentList();
        Long id = order.getId();
        if (StringUtils.isNotNull(orderPaymentList)) {
            List<OrderPayment> list = new ArrayList<OrderPayment>();
            for (OrderPayment orderPayment :orderPaymentList){
                orderPayment.setOrderId(id);
                orderPayment.setCreateBy(order.getCreateBy());
                orderPayment.setCreateTime(order.getCreateTime());
                orderPayment.setUpdateBy(order.getUpdateBy());
                orderPayment.setUpdateTime(order.getUpdateTime());
                list.add(orderPayment);
            }
            if (!list.isEmpty()) {
                orderMapper.batchOrderPayment(list);
            }
        }
    }
}
