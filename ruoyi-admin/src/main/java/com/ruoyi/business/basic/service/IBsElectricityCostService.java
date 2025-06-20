package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsElectricityCost;

/**
 * 电耗Service接口
 * 
 * @author hongru
 * @date 2025-06-21
 */
public interface IBsElectricityCostService {
    /**
     * 查询电耗
     * 
     * @param id 电耗主键
     * @return 电耗
     */
    BsElectricityCost selectBsElectricityCostById(Long id);

    /**
     * 查询电耗列表
     * 
     * @param bsElectricityCost 电耗
     * @return 电耗集合
     */
    List<BsElectricityCost> selectBsElectricityCostList(BsElectricityCost bsElectricityCost);

    /**
     * 新增电耗
     * 
     * @param bsElectricityCost 电耗
     * @return 结果
     */
    int insertBsElectricityCost(BsElectricityCost bsElectricityCost);

    /**
     * 批量新增电耗
     *
     * @param bsElectricityCostList 电耗集合
     * @return 结果
     */
    int insertBsElectricityCostBatch(List<BsElectricityCost> bsElectricityCostList);

    /**
     * 修改电耗
     * 
     * @param bsElectricityCost 电耗
     * @return 结果
     */
    int updateBsElectricityCost(BsElectricityCost bsElectricityCost);

    /**
     * 批量修改电耗
     * 
     * @param bsElectricityCostList 电耗集合
     * @return 结果
     */
    int updateBsElectricityCostBatch(List<BsElectricityCost> bsElectricityCostList);

    /**
     * 批量删除电耗
     * 
     * @param ids 需要删除的电耗主键集合
     * @return 结果
     */
    int deleteBsElectricityCostByIds(Long[] ids);

    /**
     * 删除电耗信息
     * 
     * @param id 电耗主键
     * @return 结果
     */
    int deleteBsElectricityCostById(Long id);

    Double sumElectricityCost(Long agentId, Long customerId, String timeStart, String timeEnd);
}
