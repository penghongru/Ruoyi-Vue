package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsMaterialCostRecord;
import org.apache.ibatis.annotations.Param;

/**
 * 物料损耗Mapper接口
 * 
 * @author hongru
 * @date 2025-04-24
 */
public interface BsMaterialCostRecordMapper {
    /**
     * 查询物料损耗
     * 
     * @param id 物料损耗主键
     * @return 物料损耗
     */
    BsMaterialCostRecord selectBsMaterialCostRecordById(Long id);

    /**
     * 查询物料损耗列表
     * 
     * @param bsMaterialCostRecord 物料损耗
     * @return 物料损耗集合
     */
    List<BsMaterialCostRecord> selectBsMaterialCostRecordList(BsMaterialCostRecord bsMaterialCostRecord);

    /**
     * 新增物料损耗
     * 
     * @param bsMaterialCostRecord 物料损耗
     * @return 结果
     */
    int insertBsMaterialCostRecord(BsMaterialCostRecord bsMaterialCostRecord);

    /**
     * 修改物料损耗
     * 
     * @param bsMaterialCostRecord 物料损耗
     * @return 结果
     */
    int updateBsMaterialCostRecord(BsMaterialCostRecord bsMaterialCostRecord);

    /**
     * 删除物料损耗
     * 
     * @param id 物料损耗主键
     * @return 结果
     */
    int deleteBsMaterialCostRecordById(Long id);

    /**
     * 批量删除物料损耗
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsMaterialCostRecordByIds(Long[] ids);

    Double getSumCostByTime(@Param("agentId") Long agentId,@Param("customerId") Long customerId,@Param("timeStart") String timeStart, @Param("timeEnd") String timeEnd);
}
