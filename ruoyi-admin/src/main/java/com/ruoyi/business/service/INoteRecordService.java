package com.ruoyi.business.service;

import java.util.List;

import com.ruoyi.business.domain.NoteRecord;

/**
 * 投票记录Service接口
 *
 * @author hongru
 * @date 2024-06-16
 */
public interface INoteRecordService {
    /**
     * 查询投票记录
     *
     * @param recordId 投票记录主键
     * @return 投票记录
     */
    NoteRecord selectNoteRecordByRecordId(Long recordId);

    /**
     * 查询投票记录列表
     *
     * @param noteRecord 投票记录
     * @return 投票记录集合
     */
    List<NoteRecord> selectNoteRecordList(NoteRecord noteRecord);

    /**
     * 新增投票记录
     *
     * @param noteRecord 投票记录
     * @return 结果
     */
    int insertNoteRecord(NoteRecord noteRecord);

    /**
     * 批量新增投票记录
     *
     * @param noteRecordList 投票记录集合
     * @return 结果
     */
    int insertNoteRecordBatch(List<NoteRecord> noteRecordList);

    /**
     * 修改投票记录
     *
     * @param noteRecord 投票记录
     * @return 结果
     */
    int updateNoteRecord(NoteRecord noteRecord);

    /**
     * 批量修改投票记录
     *
     * @param noteRecordList 投票记录集合
     * @return 结果
     */
    int updateNoteRecordBatch(List<NoteRecord> noteRecordList);

    /**
     * 批量删除投票记录
     *
     * @param recordIds 需要删除的投票记录主键集合
     * @return 结果
     */
    int deleteNoteRecordByRecordIds(Long[] recordIds);

    /**
     * 删除投票记录信息
     *
     * @param recordId 投票记录主键
     * @return 结果
     */
    int deleteNoteRecordByRecordId(Long recordId);

    void setRecordPayStatus(String wxOrderNo,boolean paySuccess);

    Double sumTotalReceive(NoteRecord noteRecord);
}
