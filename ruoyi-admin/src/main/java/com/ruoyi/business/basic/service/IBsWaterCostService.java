package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsWaterCost;

/**
 * 水耗Service接口
 * 
 * @author hongru
 * @date 2025-06-21
 */
public interface IBsWaterCostService {
    /**
     * 查询水耗
     * 
     * @param id 水耗主键
     * @return 水耗
     */
    BsWaterCost selectBsWaterCostById(Long id);

    /**
     * 查询水耗列表
     * 
     * @param bsWaterCost 水耗
     * @return 水耗集合
     */
    List<BsWaterCost> selectBsWaterCostList(BsWaterCost bsWaterCost);

    /**
     * 新增水耗
     * 
     * @param bsWaterCost 水耗
     * @return 结果
     */
    int insertBsWaterCost(BsWaterCost bsWaterCost);

    /**
     * 批量新增水耗
     *
     * @param bsWaterCostList 水耗集合
     * @return 结果
     */
    int insertBsWaterCostBatch(List<BsWaterCost> bsWaterCostList);

    /**
     * 修改水耗
     * 
     * @param bsWaterCost 水耗
     * @return 结果
     */
    int updateBsWaterCost(BsWaterCost bsWaterCost);

    /**
     * 批量修改水耗
     * 
     * @param bsWaterCostList 水耗集合
     * @return 结果
     */
    int updateBsWaterCostBatch(List<BsWaterCost> bsWaterCostList);

    /**
     * 批量删除水耗
     * 
     * @param ids 需要删除的水耗主键集合
     * @return 结果
     */
    int deleteBsWaterCostByIds(Long[] ids);

    /**
     * 删除水耗信息
     * 
     * @param id 水耗主键
     * @return 结果
     */
    int deleteBsWaterCostById(Long id);

    Double sumWaterCost(Long agentId, Long customerId, String timeStart, String timeEnd);
}
