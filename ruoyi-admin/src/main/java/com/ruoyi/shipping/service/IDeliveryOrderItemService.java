package com.ruoyi.shipping.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.shipping.domain.DeliveryOrderItem;
import com.ruoyi.shipping.domain.wrapper.DeliveryOrderItemWrapper;

/**
 * 送货单子Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IDeliveryOrderItemService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取送货单子包装数据
     *
     * @return
     */
    DeliveryOrderItemWrapper wrapper(DeliveryOrderItem deliveryOrderItem);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(DeliveryOrderItemWrapper wrapper, ServiceFunction<DeliveryOrderItemWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询送货单子
     *
     * @param id 送货单子主键
     * @return 送货单子
     */
    DeliveryOrderItemWrapper selectDeliveryOrderItemById(Long id);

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
    int insertDeliveryOrderItem(DeliveryOrderItemWrapper deliveryOrderItem);

    /**
     * 批量新增送货单子
     *
     * @param deliveryOrderItemList 送货单子集合
     * @return 结果
     */
    int insertDeliveryOrderItemBatch(List<DeliveryOrderItemWrapper> deliveryOrderItemList);

    /**
     * 修改送货单子
     *
     * @param deliveryOrderItem 送货单子
     * @return 结果
     */
    int updateDeliveryOrderItem(DeliveryOrderItemWrapper deliveryOrderItem);

    /**
     * 修改送货单子 不包含子表数据
     *
     * @param deliveryOrderItem 送货单子
     * @return 结果
     */
    int updateDeliveryOrderItemOrigin(DeliveryOrderItemWrapper deliveryOrderItem);

    /**
     * 批量修改送货单子
     *
     * @param deliveryOrderItemList 送货单子集合
     * @return 结果
     */
    int updateDeliveryOrderItemBatch(List<DeliveryOrderItemWrapper> deliveryOrderItemList);

    /**
     * 批量删除送货单子 - (逻辑删除)
     *
     * @param ids 需要删除的送货单子主键集合
     * @return 结果
     */
    int deleteDeliveryOrderItemByIds(Long[] ids);

    /**
     * 批量删除送货单子 - (物理删除)
     *
     * @param ids 需要删除的送货单子主键集合
     * @return 结果
     */
    int deleteDeliveryOrderItemByIdsReal(Long[] ids);

    /**
     * 删除送货单子信息 - (逻辑删除)
     *
     * @param id 送货单子主键
     * @return 结果
     */
    int deleteDeliveryOrderItemById(Long id);

    /**
     * 删除送货单子信息 - (物理删除)
     *
     * @param id 送货单子主键
     * @return 结果
     */
    int deleteDeliveryOrderItemByIdReal(Long id);
}
