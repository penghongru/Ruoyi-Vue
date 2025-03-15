package com.ruoyi.order.mapper;

import java.util.List;

import com.ruoyi.order.domain.OrderProduct;
import org.apache.ibatis.annotations.Param;

/**
 * 订单产品Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface OrderProductMapper {
    /**
     * 查询订单产品
     *
     * @param id 订单产品主键
     * @return 订单产品
     */
    OrderProduct selectOrderProductById(Long id);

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
    int insertOrderProduct(OrderProduct orderProduct);

    /**
     * 修改订单产品
     *
     * @param orderProduct 订单产品
     * @return 结果
     */
    int updateOrderProduct(OrderProduct orderProduct);

    /**
     * 删除订单产品 - (逻辑删除)
     *
     * @param id 订单产品主键
     * @return 结果
     */
    int deleteOrderProductById(Long id);

    /**
     * 删除订单产品 - (物理删除)
     *
     * @param id 订单产品主键
     * @return 结果
     */
    int deleteOrderProductByIdReal(Long id);

    /**
     * 批量删除订单产品 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderProductByIds(Long[] ids);

    /**
     * 批量删除订单产品 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderProductByIdsReal(Long[] ids);

    int deleteOrderProductByOrderIdReal(@Param("orderId") Long OrderId);
}
