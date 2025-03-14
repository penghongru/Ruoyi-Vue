package com.ruoyi.order.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.order.domain.OrderProduct;
import com.ruoyi.order.domain.wrapper.OrderProductWrapper;

/**
 * 订单产品Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface IOrderProductService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取订单产品包装数据
     *
     * @return
     */
    OrderProductWrapper wrapper(OrderProduct orderProduct);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(OrderProductWrapper wrapper, ServiceFunction<OrderProductWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询订单产品
     *
     * @param id 订单产品主键
     * @return 订单产品
     */
    OrderProductWrapper selectOrderProductById(Long id);

    /**
     * 查询订单产品列表
     *
     * @param orderProduct 订单产品
     * @return 订单产品集合
     */
    List<OrderProduct> selectOrderProductList(OrderProduct orderProduct);

    /**
     * 新增订单产品
     *
     * @param orderProduct 订单产品
     * @return 结果
     */
    int insertOrderProduct(OrderProductWrapper orderProduct);

    /**
     * 批量新增订单产品
     *
     * @param orderProductList 订单产品集合
     * @return 结果
     */
    int insertOrderProductBatch(List<OrderProductWrapper> orderProductList);

    /**
     * 修改订单产品
     *
     * @param orderProduct 订单产品
     * @return 结果
     */
    int updateOrderProduct(OrderProductWrapper orderProduct);

    /**
     * 修改订单产品 不包含子表数据
     *
     * @param orderProduct 订单产品
     * @return 结果
     */
    int updateOrderProductOrigin(OrderProductWrapper orderProduct);

    /**
     * 批量修改订单产品
     *
     * @param orderProductList 订单产品集合
     * @return 结果
     */
    int updateOrderProductBatch(List<OrderProductWrapper> orderProductList);

    /**
     * 批量删除订单产品 - (逻辑删除)
     *
     * @param ids 需要删除的订单产品主键集合
     * @return 结果
     */
    int deleteOrderProductByIds(Long[] ids);

    /**
     * 批量删除订单产品 - (物理删除)
     *
     * @param ids 需要删除的订单产品主键集合
     * @return 结果
     */
    int deleteOrderProductByIdsReal(Long[] ids);

    /**
     * 删除订单产品信息 - (逻辑删除)
     *
     * @param id 订单产品主键
     * @return 结果
     */
    int deleteOrderProductById(Long id);

    /**
     * 删除订单产品信息 - (物理删除)
     *
     * @param id 订单产品主键
     * @return 结果
     */
    int deleteOrderProductByIdReal(Long id);
}
