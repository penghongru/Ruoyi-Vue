package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsElectricityCost;
import org.apache.ibatis.annotations.Param;

/**
 * 电耗Mapper接口
 * 
 * @author hongru
 * @date 2025-06-21
 */
public interface BsElectricityCostMapper {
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
     * 修改电耗
     * 
     * @param bsElectricityCost 电耗
     * @return 结果
     */
    int updateBsElectricityCost(BsElectricityCost bsElectricityCost);

    /**
     * 删除电耗
     * 
     * @param id 电耗主键
     * @return 结果
     */
    int deleteBsElectricityCostById(Long id);

    /**
     * 批量删除电耗
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsElectricityCostByIds(Long[] ids);

    Double sumElectricityCost(@Param("agentId") Long agentId,@Param("customerId") Long customerId,@Param("timeStart") String timeStart,@Param("timeEnd") String timeEnd);
}
