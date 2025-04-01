package com.ruoyi.shipping.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.shipping.domain.DeliveryOrder;
import com.ruoyi.shipping.domain.dto.DeliveryOrderStatisticsDTO;
import com.ruoyi.shipping.domain.wrapper.DeliveryOrderWrapper;
import org.springframework.transaction.annotation.Transactional;

/**
 * 送货单Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IDeliveryOrderService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取送货单包装数据
     *
     * @return
     */
    DeliveryOrderWrapper wrapper(DeliveryOrder deliveryOrder);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(DeliveryOrderWrapper wrapper, ServiceFunction<DeliveryOrderWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询送货单
     *
     * @param id 送货单主键
     * @return 送货单
     */
    DeliveryOrderWrapper selectDeliveryOrderById(Long id);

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
    int insertDeliveryOrder(DeliveryOrderWrapper deliveryOrder);

    /**
     * 批量新增送货单
     *
     * @param deliveryOrderList 送货单集合
     * @return 结果
     */
    int insertDeliveryOrderBatch(List<DeliveryOrderWrapper> deliveryOrderList);

    /**
     * 修改送货单
     *
     * @param deliveryOrder 送货单
     * @return 结果
     */
    int updateDeliveryOrder(DeliveryOrderWrapper deliveryOrder);

    /**
     * 修改送货单 不包含子表数据
     *
     * @param deliveryOrder 送货单
     * @return 结果
     */
    int updateDeliveryOrderOrigin(DeliveryOrderWrapper deliveryOrder);

    /**
     * 批量修改送货单
     *
     * @param deliveryOrderList 送货单集合
     * @return 结果
     */
    int updateDeliveryOrderBatch(List<DeliveryOrderWrapper> deliveryOrderList);

    /**
     * 批量删除送货单 - (逻辑删除)
     *
     * @param ids 需要删除的送货单主键集合
     * @return 结果
     */
    int deleteDeliveryOrderByIds(Long[] ids);

    /**
     * 批量删除送货单 - (物理删除)
     *
     * @param ids 需要删除的送货单主键集合
     * @return 结果
     */
    int deleteDeliveryOrderByIdsReal(Long[] ids);

    /**
     * 删除送货单信息 - (逻辑删除)
     *
     * @param id 送货单主键
     * @return 结果
     */
    int deleteDeliveryOrderById(Long id);

    /**
     * 删除送货单信息 - (物理删除)
     *
     * @param id 送货单主键
     * @return 结果
     */
    int deleteDeliveryOrderByIdReal(Long id);

    @Transactional(rollbackFor = Exception.class)
    int createFromShippingOrder(Long shippingOrderId);

    String cancel(Long id);

    String deliver(Long id);

    /**
     * 获取送货单统计数据
     * 
     * @param deliveryOrder 送货单查询条件
     * @return 统计数据
     */
    DeliveryOrderStatisticsDTO selectDeliveryOrderStatistics(DeliveryOrder deliveryOrder);
}
