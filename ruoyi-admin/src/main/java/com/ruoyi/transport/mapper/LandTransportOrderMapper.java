package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.LandTransportOrder;

/**
 * 陆运单Mapper接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface LandTransportOrderMapper {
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
     * 修改陆运单
     * 
     * @param landTransportOrder 陆运单
     * @return 结果
     */
    int updateLandTransportOrder(LandTransportOrder landTransportOrder);

    /**
     * 删除陆运单
     * 
     * @param id 陆运单主键
     * @return 结果
     */
    int deleteLandTransportOrderById(Long id);

    /**
     * 批量删除陆运单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteLandTransportOrderByIds(Long[] ids);
}
