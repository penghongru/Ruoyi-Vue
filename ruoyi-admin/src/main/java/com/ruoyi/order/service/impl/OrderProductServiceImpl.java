package com.ruoyi.order.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.order.mapper.OrderProductMapper;
import com.ruoyi.order.domain.OrderProduct;
import com.ruoyi.order.domain.wrapper.OrderProductWrapper;
import com.ruoyi.order.service.IOrderProductService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 订单产品Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Service
public class OrderProductServiceImpl extends BaseService<OrderProductWrapper> implements IOrderProductService {
    @Resource
    private OrderProductMapper orderProductMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        OrderProduct query = new OrderProduct();
        query.setCode(code);
        return Optional.of(query)
                .map(orderProductMapper::selectOrderProductList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public OrderProductWrapper wrapper(OrderProduct orderProduct) {
        OrderProductWrapper wrapper = new OrderProductWrapper(orderProduct);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(OrderProductWrapper wrapper, ServiceFunction<OrderProductWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
    }

    /**
     * 查询订单产品
     *
     * @param id 订单产品主键
     * @return 订单产品
     */
    @Override
    public OrderProductWrapper selectOrderProductById(Long id) {
        return this.wrapper(orderProductMapper.selectOrderProductById(id));
    }

    /**
     * 查询订单产品列表
     *
     * @param orderProduct 订单产品
     * @return 订单产品
     */
    @Override
    public List<OrderProduct> selectOrderProductList(OrderProduct orderProduct) {
        return orderProductMapper.selectOrderProductList(orderProduct);
    }

    /**
     * 新增订单产品
     *
     * @param orderProduct 订单产品
     * @return 结果
     */
    @Transactional
    @Override
    public int insertOrderProduct(OrderProductWrapper orderProduct) {
        orderProduct.setTenantId(getTenantId());
        return this.addRel(orderProduct, orderProductMapper::insertOrderProduct);
    }

    @Transactional
    @Override
    public int insertOrderProductBatch(List<OrderProductWrapper> orderProductList) {
        return StreamUtil.of(orderProductList)
                .mapToInt(this::insertOrderProduct)
                .sum();
    }

    /**
     * 修改订单产品
     *
     * @param orderProduct 订单产品
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOrderProduct(OrderProductWrapper orderProduct) {
        this.deleteRel(orderProduct.getId());
        orderProduct.setVersion(orderProduct.getVersion() + 1);
        return checkVersion(this.addRel(orderProduct, orderProductMapper::updateOrderProduct));
    }

    /**
     * 修改订单产品 不包含子表数据
     *
     * @param orderProduct 订单产品
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOrderProductOrigin(OrderProductWrapper orderProduct) {
        orderProduct.setVersion(orderProduct.getVersion() + 1);
        return checkVersion(orderProductMapper.updateOrderProduct(orderProduct));
    }

    @Transactional
    @Override
    public int updateOrderProductBatch(List<OrderProductWrapper> orderProductList) {
        return StreamUtil.of(orderProductList)
                .mapToInt(this::updateOrderProduct)
                .sum();
    }

    /**
     * 批量删除订单产品 - (逻辑删除)
     *
     * @param ids 需要删除的订单产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderProductByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return orderProductMapper.deleteOrderProductByIds(ids);
    }

    /**
     * 批量删除订单产品 - (物理删除)
     *
     * @param ids 需要删除的订单产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderProductByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return orderProductMapper.deleteOrderProductByIdsReal(ids);
    }

    /**
     * 删除订单产品信息 - (逻辑删除)
     *
     * @param id 订单产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderProductById(Long id) {
        this.deleteRel(id);
        return orderProductMapper.deleteOrderProductById(id);
    }

    /**
     * 删除订单产品信息 - (物理删除)
     *
     * @param id 订单产品主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOrderProductByIdReal(Long id) {
        this.deleteRel(id);
        return orderProductMapper.deleteOrderProductByIdReal(id);
    }
}
