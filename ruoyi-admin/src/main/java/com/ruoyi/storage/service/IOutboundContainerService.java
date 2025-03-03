package com.ruoyi.storage.service;

import java.util.List;
import com.ruoyi.storage.domain.OutboundContainer;

/**
 * 出库集装箱Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IOutboundContainerService {
    /**
     * 查询出库集装箱
     * 
     * @param id 出库集装箱主键
     * @return 出库集装箱
     */
    OutboundContainer selectOutboundContainerById(Long id);

    /**
     * 查询出库集装箱列表
     * 
     * @param outboundContainer 出库集装箱
     * @return 出库集装箱集合
     */
    List<OutboundContainer> selectOutboundContainerList(OutboundContainer outboundContainer);

    /**
     * 新增出库集装箱
     * 
     * @param outboundContainer 出库集装箱
     * @return 结果
     */
    int insertOutboundContainer(OutboundContainer outboundContainer);

    /**
     * 批量新增出库集装箱
     *
     * @param outboundContainerList 出库集装箱集合
     * @return 结果
     */
    int insertOutboundContainerBatch(List<OutboundContainer> outboundContainerList);

    /**
     * 修改出库集装箱
     * 
     * @param outboundContainer 出库集装箱
     * @return 结果
     */
    int updateOutboundContainer(OutboundContainer outboundContainer);

    /**
     * 批量修改出库集装箱
     * 
     * @param outboundContainerList 出库集装箱集合
     * @return 结果
     */
    int updateOutboundContainerBatch(List<OutboundContainer> outboundContainerList);

    /**
     * 批量删除出库集装箱
     * 
     * @param ids 需要删除的出库集装箱主键集合
     * @return 结果
     */
    int deleteOutboundContainerByIds(Long[] ids);

    /**
     * 删除出库集装箱信息
     * 
     * @param id 出库集装箱主键
     * @return 结果
     */
    int deleteOutboundContainerById(Long id);
}
