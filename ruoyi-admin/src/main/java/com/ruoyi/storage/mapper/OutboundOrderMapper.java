package com.ruoyi.storage.mapper;

import java.util.List;
import com.ruoyi.storage.domain.OutboundOrder;

/**
 * 出库单Mapper接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface OutboundOrderMapper {
    /**
     * 查询出库单
     * 
     * @param id 出库单主键
     * @return 出库单
     */
    OutboundOrder selectOutboundOrderById(Long id);

    /**
     * 查询出库单列表
     * 
     * @param outboundOrder 出库单
     * @return 出库单集合
     */
    List<OutboundOrder> selectOutboundOrderList(OutboundOrder outboundOrder);

    /**
     * 新增出库单
     * 
     * @param outboundOrder 出库单
     * @return 结果
     */
    int insertOutboundOrder(OutboundOrder outboundOrder);

    /**
     * 修改出库单
     * 
     * @param outboundOrder 出库单
     * @return 结果
     */
    int updateOutboundOrder(OutboundOrder outboundOrder);

    /**
     * 删除出库单
     * 
     * @param id 出库单主键
     * @return 结果
     */
    int deleteOutboundOrderById(Long id);

    /**
     * 批量删除出库单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOutboundOrderByIds(Long[] ids);
}
