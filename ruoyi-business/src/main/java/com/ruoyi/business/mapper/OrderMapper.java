package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.Order;
import com.ruoyi.business.domain.OrderProduct;
import com.ruoyi.business.domain.OrderPayment;

/**
 * 订单Mapper接口
 * 
 * @author hongru.super@gmail.com
 * @date 2025-04-03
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
     * 删除订单 - (逻辑删除)
     * 
     * @param id 订单主键
     * @return 结果
     */
    int deleteOrderById(Long id);

    /**
     * 删除订单 - (物理删除)
     *
     * @param id 订单主键
     * @return 结果
     */
    int deleteOrderByIdReal(Long id);

    /**
     * 批量删除订单 - (逻辑删除)
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderByIds(Long[] ids);

    /**
     * 批量删除订单 - (物理删除)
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
     * 通过订单主键删除订单产品信息
     * 
     * @param id 订单ID
     * @return 结果
     */
    int deleteOrderProductByOrderId(Long id);

    /**
     * 批量删除订单付款
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderPaymentByOrderIds(Long[] ids);
    
    /**
     * 批量新增订单付款
     * 
     * @param orderPaymentList 订单付款列表
     * @return 结果
     */
    int batchOrderPayment(List<OrderPayment> orderPaymentList);
    

    /**
     * 通过订单主键删除订单付款信息
     * 
     * @param id 订单ID
     * @return 结果
     */
    int deleteOrderPaymentByOrderId(Long id);
}
