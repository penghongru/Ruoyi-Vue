package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsCarbonEmission;

/**
 * 碳排放配置Service接口
 * 
 * @author hongru
 * @date 2025-04-23
 */
public interface IBsCarbonEmissionService {
    /**
     * 查询碳排放配置
     * 
     * @param id 碳排放配置主键
     * @return 碳排放配置
     */
    BsCarbonEmission selectBsCarbonEmissionById(Long id);

    /**
     * 查询碳排放配置列表
     * 
     * @param bsCarbonEmission 碳排放配置
     * @return 碳排放配置集合
     */
    List<BsCarbonEmission> selectBsCarbonEmissionList(BsCarbonEmission bsCarbonEmission);

    /**
     * 新增碳排放配置
     * 
     * @param bsCarbonEmission 碳排放配置
     * @return 结果
     */
    int insertBsCarbonEmission(BsCarbonEmission bsCarbonEmission);

    /**
     * 批量新增碳排放配置
     *
     * @param bsCarbonEmissionList 碳排放配置集合
     * @return 结果
     */
    int insertBsCarbonEmissionBatch(List<BsCarbonEmission> bsCarbonEmissionList);

    /**
     * 修改碳排放配置
     * 
     * @param bsCarbonEmission 碳排放配置
     * @return 结果
     */
    int updateBsCarbonEmission(BsCarbonEmission bsCarbonEmission);

    /**
     * 批量修改碳排放配置
     * 
     * @param bsCarbonEmissionList 碳排放配置集合
     * @return 结果
     */
    int updateBsCarbonEmissionBatch(List<BsCarbonEmission> bsCarbonEmissionList);

    /**
     * 批量删除碳排放配置
     * 
     * @param ids 需要删除的碳排放配置主键集合
     * @return 结果
     */
    int deleteBsCarbonEmissionByIds(Long[] ids);

    /**
     * 删除碳排放配置信息
     * 
     * @param id 碳排放配置主键
     * @return 结果
     */
    int deleteBsCarbonEmissionById(Long id);

    Double getCarbonEmissionConfig(Long customerId, Long agentId);

    BsCarbonEmission getCurrentCarbonEmissionConfig(Long customerId, Long agentId);
}
