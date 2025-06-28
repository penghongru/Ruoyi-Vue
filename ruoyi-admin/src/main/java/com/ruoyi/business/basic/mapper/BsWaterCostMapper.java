package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsWaterCost;
import org.apache.ibatis.annotations.Param;

/**
 * 水耗Mapper接口
 * 
 * @author hongru
 * @date 2025-06-21
 */
public interface BsWaterCostMapper {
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
     * 修改水耗
     * 
     * @param bsWaterCost 水耗
     * @return 结果
     */
    int updateBsWaterCost(BsWaterCost bsWaterCost);

    /**
     * 删除水耗
     * 
     * @param id 水耗主键
     * @return 结果
     */
    int deleteBsWaterCostById(Long id);

    /**
     * 批量删除水耗
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsWaterCostByIds(Long[] ids);

    Double sumWaterCost(@Param("agentId") Long agentId,@Param("customerId") Long customerId,@Param("timeStart") String timeStart,@Param("timeEnd") String timeEnd);
}
