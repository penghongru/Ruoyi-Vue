package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.NoteRecord;
import com.ruoyi.business.mapper.NoteRecordMapper;
import com.ruoyi.business.service.INoteRecordService;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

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
    @Resource
    private RedisCache redisCache;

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
        // 缓存选手投票信息
        cachePlayerInfo(noteRecord);
        // 缓存投票信息
        return noteRecordMapper.insertNoteRecord(noteRecord);
    }

    private void cachePlayerInfo(NoteRecord noteRecord) {
        // 缓存选手真实投票数
        String realNoteCacheKey = String.format(Constants.PLAYER_REAL_NOTE, noteRecord.getNoteId(), noteRecord.getPlayerId());
        Double cacheRealNote = redisCache.getCacheObject(realNoteCacheKey);
        if (cacheRealNote == null) {
            cacheRealNote = 0.0;
        }
        redisCache.setCacheObject(realNoteCacheKey, cacheRealNote + 1);
        // 缓存选手总钻石数
        String totalDiamondCacheKey = String.format(Constants.PLAYER_TOTAL_DIAMOND, noteRecord.getNoteId(), noteRecord.getPlayerId());
        Double cacheTotalDiamond = redisCache.getCacheObject(totalDiamondCacheKey);
        if (cacheTotalDiamond == null) {
            cacheTotalDiamond = 0.0;
        }
        redisCache.setCacheObject(totalDiamondCacheKey, cacheTotalDiamond + 1);
        // 缓存选手今日钻石数
        String todayDiamondCacheKey = String.format(Constants.PLAYER_TODAY_NOTE, noteRecord.getNoteId(), noteRecord.getPlayerId(), DateUtils.parseDateToStr("yyyy-MM-dd" , new Date()));
        Double cacheTodayDiamond = redisCache.getCacheObject(todayDiamondCacheKey);
        if (cacheTodayDiamond == null) {
            cacheTodayDiamond = 0.0;
        }
        redisCache.setCacheObject(todayDiamondCacheKey, cacheTodayDiamond + 1, 1, TimeUnit.DAYS);
        // 缓存投票真实投票数
        String groupRealNoteCacheKey = String.format(Constants.NOTE_REAL_NOTE, noteRecord.getNoteId());
        Double cacheGroupRealNote = redisCache.getCacheObject(groupRealNoteCacheKey);
        if (cacheGroupRealNote == null) {
            cacheGroupRealNote = 0.0;
        }
        redisCache.setCacheObject(groupRealNoteCacheKey, cacheGroupRealNote + 1);
        // 缓存投票总钻石数
        String groupTotalDiamondCacheKey = String.format(Constants.NOTE_TOTAL_DIAMOND, noteRecord.getNoteId());
        Double cacheGroupTotalDiamond = redisCache.getCacheObject(groupTotalDiamondCacheKey);
        if (cacheGroupTotalDiamond == null) {
            cacheGroupTotalDiamond = 0.0;
        }
        redisCache.setCacheObject(groupTotalDiamondCacheKey, cacheGroupTotalDiamond + 1);
        // 缓存投票今日钻石
        String groupTodayDiamondCacheKey = String.format(Constants.NOTE_TODAY_DIAMOND, noteRecord.getNoteId(), DateUtils.parseDateToStr("yyyy-MM-dd" , new Date()));
        Double cacheGroupTodayDiamond = redisCache.getCacheObject(groupTodayDiamondCacheKey);
        if (cacheGroupTodayDiamond == null) {
            cacheGroupTodayDiamond = 0.0;
        }
        redisCache.setCacheObject(groupTodayDiamondCacheKey, cacheGroupTodayDiamond + 1, 1, TimeUnit.DAYS);
        // 缓存投票今日投票
        String groupTodayNoteCacheKey = String.format(Constants.NOTE_TODAY_NOTE, noteRecord.getNoteId(), DateUtils.parseDateToStr("yyyy-MM-dd" , new Date()));
        Double cacheGroupTodayNote = redisCache.getCacheObject(groupTodayNoteCacheKey);
        if (cacheGroupTodayNote == null) {
            cacheGroupTodayNote = 0.0;
        }
        redisCache.setCacheObject(groupTodayNoteCacheKey, cacheGroupTodayNote + 1, 1, TimeUnit.DAYS);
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

    @Override
    public void setRecordPayStatus(String wxOrderNo,boolean paySuccess) {
        NoteRecord query = new NoteRecord();
        query.setWechatOrderId(wxOrderNo);
        StreamUtil.of(selectNoteRecordList(query))
                .findFirst()
                .ifPresent(record -> {
                    record.setStatus(paySuccess ? "1" : "0");
                    updateNoteRecord(record);
                });

    }
}
