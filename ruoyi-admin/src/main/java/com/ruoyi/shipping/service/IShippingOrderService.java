package com.ruoyi.shipping.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.shipping.domain.ShippingOrder;
import com.ruoyi.shipping.domain.dto.ShippingOrderStatisticsDTO;
import com.ruoyi.shipping.domain.wrapper.ShippingOrderWrapper;

/**
 * 出货单Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IShippingOrderService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取出货单包装数据
     *
     * @return
     */
    ShippingOrderWrapper wrapper(ShippingOrder shippingOrder);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(ShippingOrderWrapper wrapper, ServiceFunction<ShippingOrderWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询出货单
     *
     * @param id 出货单主键
     * @return 出货单
     */
    ShippingOrderWrapper selectShippingOrderById(Long id);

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
    int insertShippingOrder(ShippingOrderWrapper shippingOrder);

    /**
     * 批量新增出货单
     *
     * @param shippingOrderList 出货单集合
     * @return 结果
     */
    int insertShippingOrderBatch(List<ShippingOrderWrapper> shippingOrderList);

    /**
     * 修改出货单
     *
     * @param shippingOrder 出货单
     * @return 结果
     */
    int updateShippingOrder(ShippingOrderWrapper shippingOrder);

    /**
     * 修改出货单 不包含子表数据
     *
     * @param shippingOrder 出货单
     * @return 结果
     */
    int updateShippingOrderOrigin(ShippingOrderWrapper shippingOrder);

    /**
     * 批量修改出货单
     *
     * @param shippingOrderList 出货单集合
     * @return 结果
     */
    int updateShippingOrderBatch(List<ShippingOrderWrapper> shippingOrderList);

    /**
     * 批量删除出货单 - (逻辑删除)
     *
     * @param ids 需要删除的出货单主键集合
     * @return 结果
     */
    int deleteShippingOrderByIds(Long[] ids);

    /**
     * 批量删除出货单 - (物理删除)
     *
     * @param ids 需要删除的出货单主键集合
     * @return 结果
     */
    int deleteShippingOrderByIdsReal(Long[] ids);

    /**
     * 删除出货单信息 - (逻辑删除)
     *
     * @param id 出货单主键
     * @return 结果
     */
    int deleteShippingOrderById(Long id);

    /**
     * 删除出货单信息 - (物理删除)
     *
     * @param id 出货单主键
     * @return 结果
     */
    int deleteShippingOrderByIdReal(Long id);

    /**
     * 检查订单对应的产品库存是否充足
     *
     * @param orderId 订单ID
     * @return 库存是否充足
     */
    boolean checkStockSufficient(Long orderId);

    /**
     * 从订单创建出货单
     *
     * @param orderId 订单ID
     * @return 出货单包装数据
     */
    ShippingOrderWrapper createFromOrder(Long orderId);

    /**
     * 获取出货单统计数据
     * 
     * @param shippingOrder 出货单查询条件
     * @return 统计数据
     */
    ShippingOrderStatisticsDTO selectShippingOrderStatistics(ShippingOrder shippingOrder);

    String cancel(Long id);
}
