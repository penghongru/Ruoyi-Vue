package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.SeaTransportOrder;

/**
 * 海运单Mapper接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface SeaTransportOrderMapper {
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
     * 修改海运单
     * 
     * @param seaTransportOrder 海运单
     * @return 结果
     */
    int updateSeaTransportOrder(SeaTransportOrder seaTransportOrder);

    /**
     * 删除海运单
     * 
     * @param id 海运单主键
     * @return 结果
     */
    int deleteSeaTransportOrderById(Long id);

    /**
     * 批量删除海运单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteSeaTransportOrderByIds(Long[] ids);
}
