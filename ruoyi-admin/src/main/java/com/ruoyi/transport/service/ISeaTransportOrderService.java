package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.SeaTransportOrder;

/**
 * 海运单Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface ISeaTransportOrderService {
    /**
     * 查询海运单
     * 
     * @param id 海运单主键
     * @return 海运单
     */
    SeaTransportOrder selectSeaTransportOrderById(Long id);

    /**
     * 查询海运单列表
     * 
     * @param seaTransportOrder 海运单
     * @return 海运单集合
     */
    List<SeaTransportOrder> selectSeaTransportOrderList(SeaTransportOrder seaTransportOrder);

    /**
     * 新增海运单
     * 
     * @param seaTransportOrder 海运单
     * @return 结果
     */
    int insertSeaTransportOrder(SeaTransportOrder seaTransportOrder);

    /**
     * 批量新增海运单
     *
     * @param seaTransportOrderList 海运单集合
     * @return 结果
     */
    int insertSeaTransportOrderBatch(List<SeaTransportOrder> seaTransportOrderList);

    /**
     * 修改海运单
     * 
     * @param seaTransportOrder 海运单
     * @return 结果
     */
    int updateSeaTransportOrder(SeaTransportOrder seaTransportOrder);

    /**
     * 批量修改海运单
     * 
     * @param seaTransportOrderList 海运单集合
     * @return 结果
     */
    int updateSeaTransportOrderBatch(List<SeaTransportOrder> seaTransportOrderList);

    /**
     * 批量删除海运单
     * 
     * @param ids 需要删除的海运单主键集合
     * @return 结果
     */
    int deleteSeaTransportOrderByIds(Long[] ids);

    /**
     * 删除海运单信息
     * 
     * @param id 海运单主键
     * @return 结果
     */
    int deleteSeaTransportOrderById(Long id);
}
