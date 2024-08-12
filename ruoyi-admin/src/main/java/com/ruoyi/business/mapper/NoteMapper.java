package com.ruoyi.business.mapper;

import java.util.List;

import com.ruoyi.business.domain.Note;
import com.ruoyi.business.domain.NoteQuery;
import org.apache.ibatis.annotations.Param;

/**
 * 投票Mapper接口
 *
 * @author hongru
 * @date 2024-06-16
 */
public interface NoteMapper {
    /**
     * 查询投票
     *
     * @param noteId 投票主键
     * @return 投票
     */
    Note selectNoteByNoteId(Long noteId);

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
     * 修改投票
     *
     * @param note 投票
     * @return 结果
     */
    int updateNote(Note note);

    /**
     * 删除投票
     *
     * @param noteId 投票主键
     * @return 结果
     */
    int deleteNoteByNoteId(Long noteId);

    /**
     * 批量删除投票
     *
     * @param noteIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteNoteByNoteIds(Long[] noteIds);

    Double getTotalDiamond(@Param("noteId") Long noteId);

    Double getTodayDiamond(@Param("noteId") Long noteId, @Param("startDate") String startDate, @Param("endDate") String endDate);
}
