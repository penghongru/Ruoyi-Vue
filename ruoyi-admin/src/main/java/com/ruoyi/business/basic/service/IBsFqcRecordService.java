package com.ruoyi.business.basic.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.ruoyi.business.basic.domain.BsFqcRecord;
import com.ruoyi.business.basic.domain.BsFqcRecordExportVO;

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

    /**
     * 统计时间范围内的FQC不良率
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 不良率（百分比，如：5.23表示5.23%）
     */
    BigDecimal calculateDefectRate(Long customerId, Long agentId, Date startTime, Date endTime);

    double calculateDefectRate(Long customerId, Long agentId, String start, String end);

    /**
     * 查询FQC不良记录导出列表（主子表数据展开）
     *
     * @param bsFqcRecord FQC不良记录查询条件
     * @return FQC不良记录导出VO列表
     */
    List<BsFqcRecordExportVO> selectFqcRecordExportList(BsFqcRecord bsFqcRecord);
}

