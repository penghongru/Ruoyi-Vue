package com.ruoyi.business.storage.service;

import java.util.List;
import com.ruoyi.business.storage.domain.HwStorageRecord;

/**
 * 入库记录Service接口
 * 
 * @author hongru
 * @date 2024-09-05
 */
public interface IHwStorageRecordService {
    /**
     * 查询入库记录
     * 
     * @param id 入库记录主键
     * @return 入库记录
     */
    HwStorageRecord selectHwStorageRecordById(Long id);

    /**
     * 查询入库记录列表
     * 
     * @param hwStorageRecord 入库记录
     * @return 入库记录集合
     */
    List<HwStorageRecord> selectHwStorageRecordList(HwStorageRecord hwStorageRecord);

    /**
     * 新增入库记录
     * 
     * @param hwStorageRecord 入库记录
     * @return 结果
     */
    int insertHwStorageRecord(HwStorageRecord hwStorageRecord);

    /**
     * 批量新增入库记录
     *
     * @param hwStorageRecordList 入库记录集合
     * @return 结果
     */
    int insertHwStorageRecordBatch(List<HwStorageRecord> hwStorageRecordList);

    /**
     * 修改入库记录
     * 
     * @param hwStorageRecord 入库记录
     * @return 结果
     */
    int updateHwStorageRecord(HwStorageRecord hwStorageRecord);

    /**
     * 批量修改入库记录
     * 
     * @param hwStorageRecordList 入库记录集合
     * @return 结果
     */
    int updateHwStorageRecordBatch(List<HwStorageRecord> hwStorageRecordList);

    /**
     * 批量删除入库记录
     * 
     * @param ids 需要删除的入库记录主键集合
     * @return 结果
     */
    int deleteHwStorageRecordByIds(Long[] ids);

    /**
     * 删除入库记录信息
     * 
     * @param id 入库记录主键
     * @return 结果
     */
    int deleteHwStorageRecordById(Long id);
}
