package com.ruoyi.shipping.mapper;

import java.util.List;

import com.ruoyi.shipping.domain.ShippingOrder;
import com.ruoyi.shipping.domain.ShippingOrderItem;
import com.ruoyi.shipping.domain.dto.ShippingOrderStatisticsDTO;

/**
 * 出货单Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface ShippingOrderMapper {
    /**
     * 查询出货单
     *
     * @param id 出货单主键
     * @return 出货单
     */
    ShippingOrder selectShippingOrderById(Long id);

    /**
     * 查询出货单列表
     *
     * @param shippingOrder 出货单
     * @return 出货单集合
     */
    List<ShippingOrder> selectShippingOrderList(ShippingOrder shippingOrder);

    /**
     * 新增出货单
     *
     * @param shippingOrder 出货单
     * @return 结果
     */
    int insertShippingOrder(ShippingOrder shippingOrder);

    /**
     * 修改出货单
     *
     * @param shippingOrder 出货单
     * @return 结果
     */
    int updateShippingOrder(ShippingOrder shippingOrder);

    /**
     * 删除出货单 - (逻辑删除)
     *
     * @param id 出货单主键
     * @return 结果
     */
    int deleteShippingOrderById(Long id);

    /**
     * 删除出货单 - (物理删除)
     *
     * @param id 出货单主键
     * @return 结果
     */
    int deleteShippingOrderByIdReal(Long id);

    /**
     * 批量删除出货单 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShippingOrderByIds(Long[] ids);

    /**
     * 批量删除出货单 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShippingOrderByIdsReal(Long[] ids);

    /**
     * 批量删除出货单明细
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShippingOrderItemByOrderIds(Long[] ids);

    /**
     * 批量新增出货单明细
     *
     * @param shippingOrderItemList 出货单明细列表
     * @return 结果
     */
    int batchShippingOrderItem(List<ShippingOrderItem> shippingOrderItemList);

    /**
     * 通过出货单主键删除出货单明细信息
     *
     * @param id 出货单ID
     * @return 结果
     */
    int deleteShippingOrderItemByOrderId(Long id);
    
    /**
     * 获取出货单统计数据
     * 
     * @param shippingOrder 出货单查询条件
     * @return 统计数据
     */
    ShippingOrderStatisticsDTO selectShippingOrderStatistics(ShippingOrder shippingOrder);
}
