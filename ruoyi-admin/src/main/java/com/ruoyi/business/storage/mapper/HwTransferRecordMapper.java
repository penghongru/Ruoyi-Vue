package com.ruoyi.business.storage.mapper;

import java.util.List;
import com.ruoyi.business.storage.domain.HwTransferRecord;

/**
 * 转移记录Mapper接口
 * 
 * @author hongru
 * @date 2024-09-05
 */
public interface HwTransferRecordMapper {
    /**
     * 查询转移记录
     * 
     * @param id 转移记录主键
     * @return 转移记录
     */
    HwTransferRecord selectHwTransferRecordById(Long id);

    /**
     * 查询转移记录列表
     * 
     * @param hwTransferRecord 转移记录
     * @return 转移记录集合
     */
    List<HwTransferRecord> selectHwTransferRecordList(HwTransferRecord hwTransferRecord);

    /**
     * 新增转移记录
     * 
     * @param hwTransferRecord 转移记录
     * @return 结果
     */
    int insertHwTransferRecord(HwTransferRecord hwTransferRecord);

    /**
     * 修改转移记录
     * 
     * @param hwTransferRecord 转移记录
     * @return 结果
     */
    int updateHwTransferRecord(HwTransferRecord hwTransferRecord);

    /**
     * 删除转移记录
     * 
     * @param id 转移记录主键
     * @return 结果
     */
    int deleteHwTransferRecordById(Long id);

    /**
     * 批量删除转移记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteHwTransferRecordByIds(Long[] ids);
}
