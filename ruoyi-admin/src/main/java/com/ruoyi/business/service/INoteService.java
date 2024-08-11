package com.ruoyi.business.service;

import java.util.List;

import com.ruoyi.business.domain.Note;
import com.ruoyi.business.domain.NoteQuery;
import com.ruoyi.business.domain.wrapper.NoteWrapper;

/**
 * 投票Service接口
 *
 * @author hongru
 * @date 2024-06-16
 */
public interface INoteService {
    /**
     * 查询投票
     *
     * @param noteId 投票主键
     * @return 投票
     */
    NoteWrapper selectNoteByNoteId(Long noteId);

    NoteWrapper wrapper(Note note);

    /**
     * 查询投票列表
     *
     * @param note 投票
     * @return 投票集合
     */
    List<Note> selectNoteList(NoteQuery note);

    /**
     * 新增投票
     *
     * @param note 投票
     * @return 结果
     */
    int insertNote(Note note);

    /**
     * 批量新增投票
     *
     * @param noteList 投票集合
     * @return 结果
     */
    int insertNoteBatch(List<Note> noteList);

    /**
     * 修改投票
     *
     * @param note 投票
     * @return 结果
     */
    int updateNote(Note note);

    /**
     * 批量修改投票
     *
     * @param noteList 投票集合
     * @return 结果
     */
    int updateNoteBatch(List<Note> noteList);

    /**
     * 批量删除投票
     *
     * @param noteIds 需要删除的投票主键集合
     * @return 结果
     */
    int deleteNoteByNoteIds(Long[] noteIds);

    /**
     * 删除投票信息
     *
     * @param noteId 投票主键
     * @return 结果
     */
    int deleteNoteByNoteId(Long noteId);
}
