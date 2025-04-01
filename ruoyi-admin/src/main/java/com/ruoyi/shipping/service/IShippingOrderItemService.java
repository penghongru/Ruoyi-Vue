package com.ruoyi.shipping.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.shipping.domain.ShippingOrderItem;
import com.ruoyi.shipping.domain.wrapper.ShippingOrderItemWrapper;

/**
 * 出货单明细Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IShippingOrderItemService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取出货单明细包装数据
     *
     * @return
     */
    ShippingOrderItemWrapper wrapper(ShippingOrderItem shippingOrderItem);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(ShippingOrderItemWrapper wrapper, ServiceFunction<ShippingOrderItemWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询出货单明细
     *
     * @param id 出货单明细主键
     * @return 出货单明细
     */
    ShippingOrderItemWrapper selectShippingOrderItemById(Long id);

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
    int insertShippingOrderItem(ShippingOrderItemWrapper shippingOrderItem);

    /**
     * 批量新增出货单明细
     *
     * @param shippingOrderItemList 出货单明细集合
     * @return 结果
     */
    int insertShippingOrderItemBatch(List<ShippingOrderItemWrapper> shippingOrderItemList);

    /**
     * 修改出货单明细
     *
     * @param shippingOrderItem 出货单明细
     * @return 结果
     */
    int updateShippingOrderItem(ShippingOrderItemWrapper shippingOrderItem);

    /**
     * 修改出货单明细 不包含子表数据
     *
     * @param shippingOrderItem 出货单明细
     * @return 结果
     */
    int updateShippingOrderItemOrigin(ShippingOrderItemWrapper shippingOrderItem);

    /**
     * 批量修改出货单明细
     *
     * @param shippingOrderItemList 出货单明细集合
     * @return 结果
     */
    int updateShippingOrderItemBatch(List<ShippingOrderItemWrapper> shippingOrderItemList);

    /**
     * 批量删除出货单明细 - (逻辑删除)
     *
     * @param ids 需要删除的出货单明细主键集合
     * @return 结果
     */
    int deleteShippingOrderItemByIds(Long[] ids);

    /**
     * 批量删除出货单明细 - (物理删除)
     *
     * @param ids 需要删除的出货单明细主键集合
     * @return 结果
     */
    int deleteShippingOrderItemByIdsReal(Long[] ids);

    /**
     * 删除出货单明细信息 - (逻辑删除)
     *
     * @param id 出货单明细主键
     * @return 结果
     */
    int deleteShippingOrderItemById(Long id);

    /**
     * 删除出货单明细信息 - (物理删除)
     *
     * @param id 出货单明细主键
     * @return 结果
     */
    int deleteShippingOrderItemByIdReal(Long id);
}
