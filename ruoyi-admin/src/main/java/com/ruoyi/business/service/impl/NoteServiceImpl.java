package com.ruoyi.business.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.NoteMapper;
import com.ruoyi.business.domain.Note;
import com.ruoyi.business.service.INoteService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 投票Service业务层处理
 *
 * @author hongru
 * @date 2024-06-16
 */
@Service
public class NoteServiceImpl implements INoteService {
    @Resource
    private NoteMapper noteMapper;

    /**
     * 查询投票
     *
     * @param noteId 投票主键
     * @return 投票
     */
    @Override
    public Note selectNoteByNoteId(Long noteId) {
        return noteMapper.selectNoteByNoteId(noteId);
    }

    /**
     * 查询投票列表
     *
     * @param note 投票
     * @return 投票
     */
    @Override
    public List<Note> selectNoteList(Note note) {
        return noteMapper.selectNoteList(note);
    }

    /**
     * 新增投票
     *
     * @param note 投票
     * @return 结果
     */
    @Override
    public int insertNote(Note note) {
        return noteMapper.insertNote(note);
    }

    @Transactional
    @Override
    public int insertNoteBatch(List<Note> noteList) {
        return StreamUtil.of(noteList)
                .mapToInt(this::insertNote)
                .sum();
    }

    /**
     * 修改投票
     *
     * @param note 投票
     * @return 结果
     */
    @Override
    public int updateNote(Note note) {
        return noteMapper.updateNote(note);
    }

    @Transactional
    @Override
    public int updateNoteBatch(List<Note> noteList) {
        return StreamUtil.of(noteList)
                .mapToInt(this::updateNote)
                .sum();
    }

    /**
     * 批量删除投票
     *
     * @param noteIds 需要删除的投票主键
     * @return 结果
     */
    @Override
    public int deleteNoteByNoteIds(Long[] noteIds) {
        return noteMapper.deleteNoteByNoteIds(noteIds);
    }

    /**
     * 删除投票信息
     *
     * @param noteId 投票主键
     * @return 结果
     */
    @Override
    public int deleteNoteByNoteId(Long noteId) {
        return noteMapper.deleteNoteByNoteId(noteId);
    }
}
