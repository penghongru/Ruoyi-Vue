package com.ruoyi.business.order.service.impl;

import com.ruoyi.business.order.domain.Order;
import com.ruoyi.business.order.domain.OrderProduct;
import com.ruoyi.business.order.mapper.OrderMapper;
import com.ruoyi.business.order.service.IOrderService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * 订单Service业务层处理
 *
 * @author hongru
 * @date 2024-09-10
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
        this.calculateOrder(order);
        order.setSerialNumber(generateOrderNumber());
        int rows = orderMapper.insertOrder(order);
        insertOrderProduct(order);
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
        this.calculateOrder(order);
        insertOrderProduct(order);
        return orderMapper.updateOrder(order);
    }

    @Transactional
    @Override
    public int updateOrderBatch(List<Order> orderList) {
        return StreamUtil.of(orderList)
                .mapToInt(this::updateOrder)
                .sum();
    }

    public void calculateOrder(Order order) {
        StreamUtil.of(order.getOrderProductList())
                .forEach(product -> {
                    product.setTotalAmount(product.getCount() * product.getPrice());
                });
        order.setWeight(scaleDouble(StreamUtil.of(order.getOrderProductList()).mapToDouble(OrderProduct::getWeight).sum()));
        order.setVolume(scaleDouble(StreamUtil.of(order.getOrderProductList()).mapToDouble(OrderProduct::getVolume).sum()));
        order.setProfit(scaleDouble(
                order.getTotalAmount()
                        - order.getTransFee()
                        - order.getTax()
                        - order.getInstallFee()
                        - order.getExtraFee()
                        - StreamUtil.of(order.getOrderProductList()).mapToDouble(OrderProduct::getTotalAmount).sum()
        ));
    }

    public double scaleDouble(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    public String generateOrderNumber() {
        return DateUtils.parseDateToStr("YYYYMMddHHmmssSS", DateUtils.getNowDate());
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
        orderMapper.deleteOrderProductByOrderIds(ids);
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
        orderMapper.deleteOrderProductByOrderId(id);
        return orderMapper.deleteOrderById(id);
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
            for (OrderProduct orderProduct : orderProductList) {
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
}
