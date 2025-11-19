package com.ruoyi.order.service.impl;

import com.ruoyi.business.domain.OrderAnalyzeQuery;
import com.ruoyi.business.domain.OrderStatisticsQuery;
import com.ruoyi.business.service.ImportService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.Store;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.OrderDetail;
import com.ruoyi.order.domain.OrderImport;
import com.ruoyi.order.domain.OrderProductImport;
import com.ruoyi.order.mapper.OrderMapper;
import com.ruoyi.order.service.CommonService;
import com.ruoyi.order.service.IOrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    @Resource
    private ImportService importService;
    @Resource
    private CommonService commonService;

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
        commonService.setOrderNo(order);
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

    @Override
    public List<Order> reactImportData(List<OrderImport> importList) {
        Map<String, Order> orderMap = new HashMap<>();
        for (OrderImport orderImport : importList) {
            Order order;
            if (orderMap.containsKey(orderImport.getOrderNo())) {
                order = orderMap.get(orderImport.getOrderNo());
            } else {
                order = new Order();
                order.setOrderDate(orderImport.getOrderDate());
                order.setOrderNo(orderImport.getOrderNo());
                SysUser user = importService.getResponseUserByNickName(orderImport.getResponseName());
                order.setResponseId(user.getUserId());
                order.setResponseName(user.getNickName());
                Store storehouse = importService.getStoreByName(orderImport.getStoreName());
                order.setStoreId(storehouse.getId());
                order.setStoreName(storehouse.getName());
                order.setStatus(importService.getOrderStatusKey(orderImport.getStatus()));
                order.setType(importService.getOrderTypeKey(orderImport.getType()));
                order.setOrderDetailList(new ArrayList<>());
                orderMap.put(order.getOrderNo(), order);
            }
            order.getOrderDetailList().add(reactOrderDetail(orderImport));
        }
        return new ArrayList<>(orderMap.values());
    }

    @Override
    public List<OrderDetail> reactProductImportData(List<OrderProductImport> importList) {
        return StreamUtil.of(importList)
                .map(this::reactOrderDetail)
                .collect(Collectors.toList());
    }

    @Override
    public int clearPreOut(Long orderId) {
        return orderMapper.clearPreOut(orderId);
    }

    @Override
    public int completeOrder(Long id) {
        return orderMapper.completeOrder(id);
    }

    @Override
    public int uncompleteOrder(Long id) {
        return orderMapper.uncompleteOrder(id);
    }

    private OrderDetail reactOrderDetail(OrderProductImport productImport) {
        OrderDetail orderDetail = new OrderDetail();
        Product product = importService.getProductBySku(productImport.getSku());
        BeanUtils.copyBeanProp(orderDetail, product);
        orderDetail.setProductId(product.getId());
        orderDetail.setId(null);
        orderDetail.setCount(productImport.getCount());
        orderDetail.setPreOutCount(productImport.getCount());
        orderDetail.setDeliveryDate(productImport.getDeliveryDate());
        return orderDetail;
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
                if (orderDetail.getPreOutCount() == null || orderDetail.getPreOutCount() == 0.0) {
                    orderDetail.setPreOutCount(orderDetail.getCount());
                }
                list.add(orderDetail);
            }
            if (!list.isEmpty()) {
                orderMapper.batchOrderDetail(list);
            }
        }
    }

    /**
     * 根据订单统计条件查询订单列表
     *
     * @param query 查询条件
     * @return 订单列表
     */
    @Override
    public List<Order> selectOrderListByStatisticsCondition(OrderStatisticsQuery query) {
        return orderMapper.selectOrderListByStatisticsCondition(query);
    }

    /**
     * 根据订单分析条件查询订单列表
     *
     * @param query 查询条件
     * @return 订单列表
     */
    @Override
    public List<Order> selectOrderListByAnalyzeCondition(OrderAnalyzeQuery query) {
        return orderMapper.selectOrderListByAnalyzeCondition(query);
    }
}
