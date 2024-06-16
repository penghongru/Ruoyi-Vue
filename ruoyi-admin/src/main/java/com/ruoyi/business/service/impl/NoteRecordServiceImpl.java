package com.ruoyi.business.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.NoteRecordMapper;
import com.ruoyi.business.domain.NoteRecord;
import com.ruoyi.business.service.INoteRecordService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 投票记录Service业务层处理
 *
 * @author hongru
 * @date 2024-06-16
 */
@Service
public class NoteRecordServiceImpl implements INoteRecordService {
    @Resource
    private NoteRecordMapper noteRecordMapper;

    /**
     * 查询投票记录
     *
     * @param recordId 投票记录主键
     * @return 投票记录
     */
    @Override
    public NoteRecord selectNoteRecordByRecordId(Long recordId) {
        return noteRecordMapper.selectNoteRecordByRecordId(recordId);
    }

    /**
     * 查询投票记录列表
     *
     * @param noteRecord 投票记录
     * @return 投票记录
     */
    @Override
    public List<NoteRecord> selectNoteRecordList(NoteRecord noteRecord) {
        return noteRecordMapper.selectNoteRecordList(noteRecord);
    }

    /**
     * 新增投票记录
     *
     * @param noteRecord 投票记录
     * @return 结果
     */
    @Override
    public int insertNoteRecord(NoteRecord noteRecord) {
        return noteRecordMapper.insertNoteRecord(noteRecord);
    }

    @Transactional
    @Override
    public int insertNoteRecordBatch(List<NoteRecord> noteRecordList) {
        return StreamUtil.of(noteRecordList)
                .mapToInt(this::insertNoteRecord)
                .sum();
    }

    /**
     * 修改投票记录
     *
     * @param noteRecord 投票记录
     * @return 结果
     */
    @Override
    public int updateNoteRecord(NoteRecord noteRecord) {
        return noteRecordMapper.updateNoteRecord(noteRecord);
    }

    @Transactional
    @Override
    public int updateNoteRecordBatch(List<NoteRecord> noteRecordList) {
        return StreamUtil.of(noteRecordList)
                .mapToInt(this::updateNoteRecord)
                .sum();
    }

    /**
     * 批量删除投票记录
     *
     * @param recordIds 需要删除的投票记录主键
     * @return 结果
     */
    @Override
    public int deleteNoteRecordByRecordIds(Long[] recordIds) {
        return noteRecordMapper.deleteNoteRecordByRecordIds(recordIds);
    }

    /**
     * 删除投票记录信息
     *
     * @param recordId 投票记录主键
     * @return 结果
     */
    @Override
    public int deleteNoteRecordByRecordId(Long recordId) {
        return noteRecordMapper.deleteNoteRecordByRecordId(recordId);
    }
}
