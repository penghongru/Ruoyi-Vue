package com.ruoyi.shipping.mapper;

import java.util.List;

import com.ruoyi.shipping.domain.ShippingOrderItem;

/**
 * 出货单明细Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface ShippingOrderItemMapper {
    /**
     * 查询出货单明细
     *
     * @param id 出货单明细主键
     * @return 出货单明细
     */
    ShippingOrderItem selectShippingOrderItemById(Long id);

    /**
     * 查询出货单明细列表
     *
     * @param shippingOrderItem 出货单明细
     * @return 出货单明细集合
     */
    List<ShippingOrderItem> selectShippingOrderItemList(ShippingOrderItem shippingOrderItem);

    /**
     * 新增出货单明细
     *
     * @param shippingOrderItem 出货单明细
     * @return 结果
     */
    int insertShippingOrderItem(ShippingOrderItem shippingOrderItem);

    /**
     * 修改出货单明细
     *
     * @param shippingOrderItem 出货单明细
     * @return 结果
     */
    int updateShippingOrderItem(ShippingOrderItem shippingOrderItem);

    /**
     * 删除出货单明细 - (逻辑删除)
     *
     * @param id 出货单明细主键
     * @return 结果
     */
    int deleteShippingOrderItemById(Long id);

    /**
     * 删除出货单明细 - (物理删除)
     *
     * @param id 出货单明细主键
     * @return 结果
     */
    int deleteShippingOrderItemByIdReal(Long id);

    /**
     * 批量删除出货单明细 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShippingOrderItemByIds(Long[] ids);

    /**
     * 批量删除出货单明细 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteShippingOrderItemByIdsReal(Long[] ids);
}
