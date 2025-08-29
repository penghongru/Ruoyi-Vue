package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsCarbonEmission;
import org.apache.ibatis.annotations.Param;

/**
 * 碳排放配置Mapper接口
 * 
 * @author hongru
 * @date 2025-04-23
 */
public interface BsCarbonEmissionMapper {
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
     * 修改碳排放配置
     * 
     * @param bsCarbonEmission 碳排放配置
     * @return 结果
     */
    int updateBsCarbonEmission(BsCarbonEmission bsCarbonEmission);

    /**
     * 删除碳排放配置
     * 
     * @param id 碳排放配置主键
     * @return 结果
     */
    int deleteBsCarbonEmissionById(Long id);

    /**
     * 批量删除碳排放配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsCarbonEmissionByIds(Long[] ids);

    Double getCarbonEmissionConfig(@Param("customerId") Long customerId,@Param("agentId") Long agentId);

    BsCarbonEmission getCurrentCarbonEmissionConfig(@Param("customerId") Long customerId,@Param("agentId") Long agentId);
}
