package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsFqcRecord;

/**
 * FQC不良记录Service接口
 * 
 * @author ruoyi
 * @date 2025-09-30
 */
public interface IBsFqcRecordService {
    /**
     * 查询FQC不良记录
     * 
     * @param id FQC不良记录主键
     * @return FQC不良记录
     */
    BsFqcRecord selectBsFqcRecordById(Long id);

    /**
     * 查询FQC不良记录列表
     * 
     * @param bsFqcRecord FQC不良记录
     * @return FQC不良记录集合
     */
    List<BsFqcRecord> selectBsFqcRecordList(BsFqcRecord bsFqcRecord);

    /**
     * 新增FQC不良记录
     * 
     * @param bsFqcRecord FQC不良记录
     * @return 结果
     */
    int insertBsFqcRecord(BsFqcRecord bsFqcRecord);

    /**
     * 批量新增FQC不良记录
     *
     * @param bsFqcRecordList FQC不良记录集合
     * @return 结果
     */
    int insertBsFqcRecordBatch(List<BsFqcRecord> bsFqcRecordList);

    /**
     * 修改FQC不良记录
     * 
     * @param bsFqcRecord FQC不良记录
     * @return 结果
     */
    int updateBsFqcRecord(BsFqcRecord bsFqcRecord);

    /**
     * 批量修改FQC不良记录
     * 
     * @param bsFqcRecordList FQC不良记录集合
     * @return 结果
     */
    int updateBsFqcRecordBatch(List<BsFqcRecord> bsFqcRecordList);

    /**
     * 批量删除FQC不良记录
     * 
     * @param ids 需要删除的FQC不良记录主键集合
     * @return 结果
     */
    int deleteBsFqcRecordByIds(Long[] ids);

    /**
     * 删除FQC不良记录信息
     * 
     * @param id FQC不良记录主键
     * @return 结果
     */
    int deleteBsFqcRecordById(Long id);
}

