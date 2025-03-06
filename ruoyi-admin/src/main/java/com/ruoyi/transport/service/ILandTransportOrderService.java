package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.LandTransportOrder;

/**
 * 陆运单Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface ILandTransportOrderService {
    /**
     * 查询陆运单
     * 
     * @param id 陆运单主键
     * @return 陆运单
     */
    LandTransportOrder selectLandTransportOrderById(Long id);

    /**
     * 查询陆运单列表
     * 
     * @param landTransportOrder 陆运单
     * @return 陆运单集合
     */
    List<LandTransportOrder> selectLandTransportOrderList(LandTransportOrder landTransportOrder);

    /**
     * 新增陆运单
     * 
     * @param landTransportOrder 陆运单
     * @return 结果
     */
    int insertLandTransportOrder(LandTransportOrder landTransportOrder);

    /**
     * 批量新增陆运单
     *
     * @param landTransportOrderList 陆运单集合
     * @return 结果
     */
    int insertLandTransportOrderBatch(List<LandTransportOrder> landTransportOrderList);

    /**
     * 修改陆运单
     * 
     * @param landTransportOrder 陆运单
     * @return 结果
     */
    int updateLandTransportOrder(LandTransportOrder landTransportOrder);

    /**
     * 批量修改陆运单
     * 
     * @param landTransportOrderList 陆运单集合
     * @return 结果
     */
    int updateLandTransportOrderBatch(List<LandTransportOrder> landTransportOrderList);

    /**
     * 批量删除陆运单
     * 
     * @param ids 需要删除的陆运单主键集合
     * @return 结果
     */
    int deleteLandTransportOrderByIds(Long[] ids);

    /**
     * 删除陆运单信息
     * 
     * @param id 陆运单主键
     * @return 结果
     */
    int deleteLandTransportOrderById(Long id);
}
