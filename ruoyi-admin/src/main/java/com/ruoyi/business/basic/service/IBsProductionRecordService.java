package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsProductionRecord;
import com.ruoyi.business.basic.domain.dto.ProductionRecordImportDto;

/**
 * 产值记录Service接口
 * 
 * @author hongru
 * @date 2025-04-23
 */
public interface IBsProductionRecordService {
    /**
     * 查询产值记录
     * 
     * @param id 产值记录主键
     * @return 产值记录
     */
    BsProductionRecord selectBsProductionRecordById(Long id);

    /**
     * 查询产值记录列表
     * 
     * @param bsProductionRecord 产值记录
     * @return 产值记录集合
     */
    List<BsProductionRecord> selectBsProductionRecordList(BsProductionRecord bsProductionRecord);

    /**
     * 新增产值记录
     * 
     * @param bsProductionRecord 产值记录
     * @return 结果
     */
    int insertBsProductionRecord(BsProductionRecord bsProductionRecord);

    /**
     * 批量新增产值记录
     *
     * @param bsProductionRecordList 产值记录集合
     * @return 结果
     */
    int insertBsProductionRecordBatch(List<BsProductionRecord> bsProductionRecordList);

    /**
     * 修改产值记录
     * 
     * @param bsProductionRecord 产值记录
     * @return 结果
     */
    int updateBsProductionRecord(BsProductionRecord bsProductionRecord);

    /**
     * 批量修改产值记录
     * 
     * @param bsProductionRecordList 产值记录集合
     * @return 结果
     */
    int updateBsProductionRecordBatch(List<BsProductionRecord> bsProductionRecordList);

    /**
     * 批量删除产值记录
     * 
     * @param ids 需要删除的产值记录主键集合
     * @return 结果
     */
    int deleteBsProductionRecordByIds(Long[] ids);

    /**
     * 删除产值记录信息
     * 
     * @param id 产值记录主键
     * @return 结果
     */
    int deleteBsProductionRecordById(Long id);

    Double getSumProductionByTime(Long agentId, Long customerId, String day);

    Double getSumProductionByTimeRange(Long agentId, Long customerId, String currentStart, String currentEnd);

    /**
     * 导入产值记录数据
     *
     * @param importList 导入数据列表
     * @return 导入结果
     */
    Object importProductionRecordData(List<ProductionRecordImportDto> importList);
}
