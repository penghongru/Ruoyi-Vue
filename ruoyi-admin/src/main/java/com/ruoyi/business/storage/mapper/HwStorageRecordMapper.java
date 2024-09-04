package com.ruoyi.business.storage.mapper;

import java.util.List;
import com.ruoyi.business.storage.domain.HwStorageRecord;
import com.ruoyi.business.storage.domain.HwTransferRecord;

/**
 * 入库记录Mapper接口
 * 
 * @author hongru
 * @date 2024-09-05
 */
public interface HwStorageRecordMapper {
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
     * 修改入库记录
     * 
     * @param hwStorageRecord 入库记录
     * @return 结果
     */
    int updateHwStorageRecord(HwStorageRecord hwStorageRecord);

    /**
     * 删除入库记录
     * 
     * @param id 入库记录主键
     * @return 结果
     */
    int deleteHwStorageRecordById(Long id);

    /**
     * 批量删除入库记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteHwStorageRecordByIds(Long[] ids);

    /**
     * 批量删除转移记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteHwTransferRecordByStorageReportIds(Long[] ids);
    
    /**
     * 批量新增转移记录
     * 
     * @param hwTransferRecordList 转移记录列表
     * @return 结果
     */
    int batchHwTransferRecord(List<HwTransferRecord> hwTransferRecordList);
    

    /**
     * 通过入库记录主键删除转移记录信息
     * 
     * @param id 入库记录ID
     * @return 结果
     */
    int deleteHwTransferRecordByStorageReportId(Long id);
}
