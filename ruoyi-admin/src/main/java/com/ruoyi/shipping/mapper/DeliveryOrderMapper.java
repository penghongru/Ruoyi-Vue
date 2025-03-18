package com.ruoyi.shipping.mapper;

import java.util.List;

import com.ruoyi.shipping.domain.DeliveryOrder;
import com.ruoyi.shipping.domain.DeliveryOrderItem;
import com.ruoyi.shipping.domain.dto.DeliveryOrderStatisticsDTO;

/**
 * 送货单Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface DeliveryOrderMapper {
    /**
     * 查询送货单
     *
     * @param id 送货单主键
     * @return 送货单
     */
    DeliveryOrder selectDeliveryOrderById(Long id);

    /**
     * 查询送货单列表
     *
     * @param deliveryOrder 送货单
     * @return 送货单集合
     */
    List<DeliveryOrder> selectDeliveryOrderList(DeliveryOrder deliveryOrder);

    /**
     * 新增送货单
     *
     * @param deliveryOrder 送货单
     * @return 结果
     */
    int insertDeliveryOrder(DeliveryOrder deliveryOrder);

    /**
     * 修改送货单
     *
     * @param deliveryOrder 送货单
     * @return 结果
     */
    int updateDeliveryOrder(DeliveryOrder deliveryOrder);

    /**
     * 删除送货单 - (逻辑删除)
     *
     * @param id 送货单主键
     * @return 结果
     */
    int deleteDeliveryOrderById(Long id);

    /**
     * 删除送货单 - (物理删除)
     *
     * @param id 送货单主键
     * @return 结果
     */
    int deleteDeliveryOrderByIdReal(Long id);

    /**
     * 批量删除送货单 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDeliveryOrderByIds(Long[] ids);

    /**
     * 批量删除送货单 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDeliveryOrderByIdsReal(Long[] ids);

    /**
     * 批量删除送货单子
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDeliveryOrderItemByOrderIds(Long[] ids);

    /**
     * 批量新增送货单子
     *
     * @param deliveryOrderItemList 送货单子列表
     * @return 结果
     */
    int batchDeliveryOrderItem(List<DeliveryOrderItem> deliveryOrderItemList);


    /**
     * 通过送货单主键删除送货单明细信息
     *
     * @param id 送货单ID
     * @return 结果
     */
    int deleteDeliveryOrderItemByOrderId(Long id);

    /**
     * 获取送货单统计数据
     * 
     * @param deliveryOrder 送货单查询条件
     * @return 统计数据
     */
    DeliveryOrderStatisticsDTO selectDeliveryOrderStatistics(DeliveryOrder deliveryOrder);
}
