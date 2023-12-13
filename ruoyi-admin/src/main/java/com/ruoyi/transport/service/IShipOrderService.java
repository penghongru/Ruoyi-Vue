package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.ShipOrder;
import com.ruoyi.transport.domain.ShipOrderWrapper;

/**
 * 商船预定Service接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface IShipOrderService {
    ShipOrderWrapper wrapper(ShipOrder storeOutboundDetail);

    /**
     * 查询商船预定
     * 
     * @param id 商船预定主键
     * @return 商船预定
     */
     ShipOrder selectShipOrderById(Long id);

    /**
     * 查询商船预定列表
     *
     * @param  ids
     * @return 商船预定集合
     */
    List<ShipOrder> selectShipOrderListByIds(Long[] ids);

    /**
     * 查询商船预定列表
     * 
     * @param shipOrder 商船预定
     * @return 商船预定集合
     */
     List<ShipOrder> selectShipOrderList(ShipOrder shipOrder);

    /**
     * 新增商船预定
     * 
     * @param shipOrder 商船预定
     * @return 结果
     */
     ShipOrder insertShipOrder(ShipOrder shipOrder);

    /**
     * 修改商船预定
     * 
     * @param shipOrder 商船预定
     * @return 结果
     */
     ShipOrder updateShipOrder(ShipOrder shipOrder);

    /**
     * 批量删除商船预定
     * 
     * @param ids 需要删除的商船预定主键集合
     * @return 结果
     */
     int deleteShipOrderByIds(Long[] ids);

    /**
     * 删除商船预定信息
     * 
     * @param id 商船预定主键
     * @return 结果
     */
     int deleteShipOrderById(Long id);
}
