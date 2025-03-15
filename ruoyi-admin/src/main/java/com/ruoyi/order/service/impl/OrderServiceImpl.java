package com.ruoyi.order.service.impl;

import com.ruoyi.common.core.service.BaseService;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.OrderProduct;
import com.ruoyi.order.domain.wrapper.OrderWrapper;
import com.ruoyi.order.mapper.OrderMapper;
import com.ruoyi.order.mapper.OrderProductMapper;
import com.ruoyi.order.service.IOrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * 订单管理Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Service
public class OrderServiceImpl extends BaseService<OrderWrapper> implements IOrderService {
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private OrderProductMapper orderProductMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        Order query = new Order();
        query.setCode(code);
        return Optional.of(query)
                .map(orderMapper::selectOrderList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public OrderWrapper wrapper(Order order) {
        OrderWrapper wrapper = new OrderWrapper(order);
        // todo 获取子表数据
        OrderProduct query = new OrderProduct();
        query.setOrderId(order.getId());
        wrapper.setOrderProductList(orderProductMapper.selectOrderProductList(query));
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(OrderWrapper wrapper, ServiceFunction<OrderWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        StreamUtil.of(wrapper.getOrderProductList())
                .peek(product -> product.setOrderId(wrapper.getId()))
                .forEach(orderProductMapper::insertOrderProduct);
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
        orderProductMapper.deleteOrderProductByOrderIdReal(id);
    }

    /**
     * 查询订单管理
     *
     * @param id 订单管理主键
     * @return 订单管理
     */
    @Override
    public OrderWrapper selectOrderById(Long id) {
        return this.wrapper(orderMapper.selectOrderById(id));
    }

    /**
     * 查询订单管理列表
     *
     * @param order 订单管理
     * @return 订单管理
     */
    @Override
    public List<Order> selectOrderList(Order order) {
        return orderMapper.selectOrderList(order);
    }

    /**
     * 新增订单管理
     *
     * @param order 订单管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertOrder(OrderWrapper order) {
        order.setTenantId(getTenantId());
        order.setCode(Seq.getId("OD"));
        return this.addRel(order, orderMapper::insertOrder);
    }

    @Transactional
    @Override
    public int insertOrderBatch(List<OrderWrapper> orderList) {
        return StreamUtil.of(orderList)
                .mapToInt(this::insertOrder)
                .sum();
    }

    /**
     * 修改订单管理
     *
     * @param order 订单管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOrder(OrderWrapper order) {
        this.deleteRel(order.getId());
        order.setVersion(order.getVersion() + 1);
        return checkVersion(this.addRel(order, orderMapper::updateOrder));
    }

    /**
     * 修改订单管理 不包含子表数据
     *
     * @param order 订单管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOrderOrigin(OrderWrapper order) {
        order.setVersion(order.getVersion() + 1);
        return checkVersion(orderMapper.updateOrder(order));
    }

    @Transactional
    @Override
    public int updateOrderBatch(List<OrderWrapper> orderList) {
        return StreamUtil.of(orderList)
                .mapToInt(this::updateOrder)
                .sum();
    }

    /**
     * 批量删除订单管理 - (逻辑删除)
     *
     * @param ids 需要删除的订单管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return orderMapper.deleteOrderByIds(ids);
    }

    /**
     * 批量删除订单管理 - (物理删除)
     *
     * @param ids 需要删除的订单管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return orderMapper.deleteOrderByIdsReal(ids);
    }

    /**
     * 删除订单管理信息 - (逻辑删除)
     *
     * @param id 订单管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderById(Long id) {
        this.deleteRel(id);
        return orderMapper.deleteOrderById(id);
    }

    /**
     * 删除订单管理信息 - (物理删除)
     *
     * @param id 订单管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderByIdReal(Long id) {
        this.deleteRel(id);
        return orderMapper.deleteOrderByIdReal(id);
    }
}
