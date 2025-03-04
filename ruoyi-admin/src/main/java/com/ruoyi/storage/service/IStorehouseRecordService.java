package com.ruoyi.storage.service;

import java.util.List;
import com.ruoyi.storage.domain.StorehouseRecord;

/**
 * 出入库明细Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IStorehouseRecordService {
    /**
     * 查询出入库明细
     * 
     * @param id 出入库明细主键
     * @return 出入库明细
     */
    StorehouseRecord selectStorehouseRecordById(Long id);

    /**
     * 查询出入库明细列表
     * 
     * @param storehouseRecord 出入库明细
     * @return 出入库明细集合
     */
    List<StorehouseRecord> selectStorehouseRecordList(StorehouseRecord storehouseRecord);

    /**
     * 新增出入库明细
     * 
     * @param storehouseRecord 出入库明细
     * @return 结果
     */
    int insertStorehouseRecord(StorehouseRecord storehouseRecord);

    /**
     * 批量新增出入库明细
     *
     * @param storehouseRecordList 出入库明细集合
     * @return 结果
     */
    int insertStorehouseRecordBatch(List<StorehouseRecord> storehouseRecordList);

    /**
     * 修改出入库明细
     * 
     * @param storehouseRecord 出入库明细
     * @return 结果
     */
    int updateStorehouseRecord(StorehouseRecord storehouseRecord);

    /**
     * 批量修改出入库明细
     * 
     * @param storehouseRecordList 出入库明细集合
     * @return 结果
     */
    int updateStorehouseRecordBatch(List<StorehouseRecord> storehouseRecordList);

    /**
     * 批量删除出入库明细
     * 
     * @param ids 需要删除的出入库明细主键集合
     * @return 结果
     */
    int deleteStorehouseRecordByIds(Long[] ids);

    /**
     * 删除出入库明细信息
     * 
     * @param id 出入库明细主键
     * @return 结果
     */
    int deleteStorehouseRecordById(Long id);
}
