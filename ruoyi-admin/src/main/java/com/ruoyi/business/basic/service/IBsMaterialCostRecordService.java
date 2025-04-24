package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsMaterialCostRecord;

/**
 * 物料损耗Service接口
 * 
 * @author hongru
 * @date 2025-04-24
 */
public interface IBsMaterialCostRecordService {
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
     * 批量新增物料损耗
     *
     * @param bsMaterialCostRecordList 物料损耗集合
     * @return 结果
     */
    int insertBsMaterialCostRecordBatch(List<BsMaterialCostRecord> bsMaterialCostRecordList);

    /**
     * 修改物料损耗
     * 
     * @param bsMaterialCostRecord 物料损耗
     * @return 结果
     */
    int updateBsMaterialCostRecord(BsMaterialCostRecord bsMaterialCostRecord);

    /**
     * 批量修改物料损耗
     * 
     * @param bsMaterialCostRecordList 物料损耗集合
     * @return 结果
     */
    int updateBsMaterialCostRecordBatch(List<BsMaterialCostRecord> bsMaterialCostRecordList);

    /**
     * 批量删除物料损耗
     * 
     * @param ids 需要删除的物料损耗主键集合
     * @return 结果
     */
    int deleteBsMaterialCostRecordByIds(Long[] ids);

    /**
     * 删除物料损耗信息
     * 
     * @param id 物料损耗主键
     * @return 结果
     */
    int deleteBsMaterialCostRecordById(Long id);

    Double getSumCostByTime(Long agentId, Long customerId, String timeStart, String timeEnd);
}
