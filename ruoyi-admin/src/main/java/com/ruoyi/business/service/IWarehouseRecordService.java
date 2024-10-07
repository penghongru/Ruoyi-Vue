package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.WarehouseRecord;

/**
 * 入库记录Service接口
 * 
 * @author hongru
 * @date 2024-10-01
 */
public interface IWarehouseRecordService {
    /**
     * 查询入库记录
     * 
     * @param id 入库记录主键
     * @return 入库记录
     */
    WarehouseRecord selectWarehouseRecordById(Long id);

    /**
     * 查询入库记录列表
     * 
     * @param warehouseRecord 入库记录
     * @return 入库记录集合
     */
    List<WarehouseRecord> selectWarehouseRecordList(WarehouseRecord warehouseRecord);

    /**
     * 新增入库记录
     * 
     * @param warehouseRecord 入库记录
     * @return 结果
     */
    int insertWarehouseRecord(WarehouseRecord warehouseRecord);

    /**
     * 批量新增入库记录
     *
     * @param warehouseRecordList 入库记录集合
     * @return 结果
     */
    int insertWarehouseRecordBatch(List<WarehouseRecord> warehouseRecordList);

    /**
     * 修改入库记录
     * 
     * @param warehouseRecord 入库记录
     * @return 结果
     */
    int updateWarehouseRecord(WarehouseRecord warehouseRecord);

    /**
     * 批量修改入库记录
     * 
     * @param warehouseRecordList 入库记录集合
     * @return 结果
     */
    int updateWarehouseRecordBatch(List<WarehouseRecord> warehouseRecordList);

    /**
     * 批量删除入库记录
     * 
     * @param ids 需要删除的入库记录主键集合
     * @return 结果
     */
    int deleteWarehouseRecordByIds(Long[] ids);

    /**
     * 删除入库记录信息
     * 
     * @param id 入库记录主键
     * @return 结果
     */
    int deleteWarehouseRecordById(Long id);
}
