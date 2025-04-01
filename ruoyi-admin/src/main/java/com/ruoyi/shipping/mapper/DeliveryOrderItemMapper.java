package com.ruoyi.shipping.mapper;

import java.util.List;

import com.ruoyi.shipping.domain.DeliveryOrderItem;

/**
 * 送货单子Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface DeliveryOrderItemMapper {
    /**
     * 查询送货单子
     *
     * @param id 送货单子主键
     * @return 送货单子
     */
    DeliveryOrderItem selectDeliveryOrderItemById(Long id);

    /**
     * 查询送货单子列表
     *
     * @param deliveryOrderItem 送货单子
     * @return 送货单子集合
     */
    List<DeliveryOrderItem> selectDeliveryOrderItemList(DeliveryOrderItem deliveryOrderItem);

    /**
     * 新增送货单子
     *
     * @param deliveryOrderItem 送货单子
     * @return 结果
     */
    int insertDeliveryOrderItem(DeliveryOrderItem deliveryOrderItem);

    /**
     * 修改送货单子
     *
     * @param deliveryOrderItem 送货单子
     * @return 结果
     */
    int updateDeliveryOrderItem(DeliveryOrderItem deliveryOrderItem);

    /**
     * 删除送货单子 - (逻辑删除)
     *
     * @param id 送货单子主键
     * @return 结果
     */
    int deleteDeliveryOrderItemById(Long id);

    /**
     * 删除送货单子 - (物理删除)
     *
     * @param id 送货单子主键
     * @return 结果
     */
    int deleteDeliveryOrderItemByIdReal(Long id);

    /**
     * 批量删除送货单子 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDeliveryOrderItemByIds(Long[] ids);

    /**
     * 批量删除送货单子 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDeliveryOrderItemByIdsReal(Long[] ids);
}
