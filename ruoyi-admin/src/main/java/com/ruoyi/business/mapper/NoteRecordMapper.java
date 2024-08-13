package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.BusinessStatistic;
import com.ruoyi.business.domain.NoteRecord;
import com.ruoyi.business.domain.RecordStatistic;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 投票记录Mapper接口
 *
 * @author hongru
 * @date 2024-06-16
 */
public interface NoteRecordMapper {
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
     * 修改投票记录
     *
     * @param noteRecord 投票记录
     * @return 结果
     */
    int updateNoteRecord(NoteRecord noteRecord);

    /**
     * 删除投票记录
     *
     * @param recordId 投票记录主键
     * @return 结果
     */
    int deleteNoteRecordByRecordId(Long recordId);

    /**
     * 批量删除投票记录
     *
     * @param recordIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteNoteRecordByRecordIds(Long[] recordIds);

    double sumDiamond(@Param("query") NoteRecord query);

    double countRealNote(@Param("query") NoteRecord query);

    Double statisticTotalReceive();


    Double statisticTodayReceive(@Param("start") String start, @Param("end") String end);

    List<BusinessStatistic> statisticBusiness();

    List<RecordStatistic> statisticRecord();

    Double sumTotalReceive(NoteRecord noteRecord);

    NoteRecord selectLastPayRecord(@Param("noteId") Long noteId, @Param("playerId") Long playerId);

    Double getPlayerTotalDiamond(@Param("noteId") Long noteId, @Param("playerId") Long playerId);

    Double getPlayerTodayDiamond(@Param("noteId") Long noteId, @Param("playerId") Long playerId, @Param("startDate") String startDate, @Param("endDate") String endDate);

    Double getUserNoteCount(@Param("noteId") Long noteId, @Param("userId") Long userId);

    Double getUserTodayNoteCount(@Param("noteId") Long noteId, @Param("userId") Long userId, @Param("startDate") String startDate, @Param("endDate") String endDate);

    Double getUserPlayerNoteCount(@Param("noteId") Long noteId, @Param("userId") Long userId, @Param("playerId") Long playerId);

    Double getNoteTotalRealNote(@Param("noteId") Long noteId);

    Double getNoteTodayNote(@Param("noteId") Long noteId, @Param("startDate") String startDate, @Param("endDate") String endDate);

    Double getPlayerTotalNote(@Param("noteId") Long noteId, @Param("playerId") Long playerId);
}
