package com.ruoyi.business.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.business.domain.Note;
import com.ruoyi.business.domain.NoteRecord;
import com.ruoyi.business.domain.Player;
import com.ruoyi.business.mapper.NoteMapper;
import com.ruoyi.business.mapper.NoteRecordMapper;
import com.ruoyi.business.mapper.PlayerMapper;
import com.ruoyi.business.service.INoteRecordService;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.framework.web.domain.PublicSettle;
import com.ruoyi.system.service.ISysConfigService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Optional;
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
    private NoteMapper noteMapper;
    @Resource
    private NoteRecordMapper noteRecordMapper;
    @Resource
    private RedisCache redisCache;
    @Resource
    private PlayerMapper playerMapper;
    @Resource
    private ISysConfigService configService;


    public PublicSettle getPublicSettle() {
        return JSONObject.parseObject(configService.selectConfigById(102L).getConfigValue(), PublicSettle.class);
    }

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
        noteRecord.setNoteName(noteMapper.selectNoteByNoteId(noteRecord.getNoteId()).getTitle());
        // 检查投票是否有效
        checkNoteAble(noteRecord);
        // 缓存选手投票信息
        cachePlayerInfo(noteRecord);
        // 缓存投票信息
        return noteRecordMapper.insertNoteRecord(noteRecord);
    }

    private void checkNoteAble(NoteRecord noteRecord) {
        Long noteId = noteRecord.getNoteId();
        Note note = noteMapper.selectNoteByNoteId(noteId);
        if (note == null) {
            throw new ServiceException("当前投票活动不存在");
        }
        Date nowDate = DateUtils.getNowDate();
        if (nowDate.before(note.getNoteStartDate()) || nowDate.after(note.getNoteEndDate())) {
            throw new ServiceException("当前不在投票时间");
        }
        Player player = playerMapper.selectPlayerByPlayerId(noteRecord.getPlayerId());
        if ("1".equals(player.getStatus())) {
            throw new ServiceException("当前选手禁止投票");
        } else if ("2".equals(player.getStatus()) && noteRecord.getDiamondCount() > 0) {
            throw new ServiceException("当前选手禁止钻石投票");
        } else if ("3".equals(player.getStatus()) && noteRecord.getDiamondCount() == 0) {
            throw new ServiceException("当前选手禁止普通投票");
        } else if ("4".equals(player.getStatus()) && noteRecord.getDiamondCount() > 0) {
            throw new ServiceException("当前选手正在审核中");
        }
        Long userId = noteRecord.getCustomerId();
        String userNoteCountKey = String.format(Constants.USER_NOTE_COUNT, noteId, userId);
        Long userNoteCount = redisCache.getCacheObjectOrDefault(userNoteCountKey, 0L);
        if (userNoteCount >= note.getPersonNoteMaxCount() && noteRecord.getDiamondCount() == null) {
            throw new ServiceException("您的达到投票上限, 无法继续投票");
        }
        String todayStr = DateUtils.parseDateToStr("yyyy-MM-dd", nowDate);
        String userDayNoteCountKey = String.format(Constants.USER_DAY_NOTE_COUNT, noteId, userId, todayStr);
        Long userDayNoteCount = redisCache.getCacheObjectOrDefault(userDayNoteCountKey, 0L);
        if (userDayNoteCount >= note.getPersonDayNoteMaxCount() && noteRecord.getDiamondCount() == null) {
            throw new ServiceException("已达到该活动今日投票上限");
        }
        Long playerId = noteRecord.getPlayerId();
        String userPlayerNoteCountKey = String.format(Constants.USER_PLAY_NOTE_COUNT, noteId, userId, playerId);
        Long userPlayerNoteCount = redisCache.getCacheObjectOrDefault(userPlayerNoteCountKey, 0L);
        if (userPlayerNoteCount >= note.getPersonOneNoteMaxCount() && noteRecord.getDiamondCount() == null) {
            throw new ServiceException("已达到该选手的投票上限");
        }
        int timeout = (int) ((note.getNoteEndDate().getTime() - new Date().getTime()) / 1000);
        redisCache.setCacheObject(userNoteCountKey, userNoteCount + 1, timeout, TimeUnit.SECONDS);
        redisCache.setCacheObject(userDayNoteCountKey, userDayNoteCount + 1, 1, TimeUnit.DAYS);
        redisCache.setCacheObject(userPlayerNoteCountKey, userPlayerNoteCount + 1, timeout, TimeUnit.SECONDS);
    }

    private void cachePlayerInfo(NoteRecord noteRecord) {
        // 缓存选手今日钻石数
        if (Optional.of(noteRecord).map(NoteRecord::getDiamondCount).orElse(0L) > 0 && "1".equals(Optional.of(noteRecord).map(NoteRecord::getStatus).orElse("0"))) {
            long diamondCount = Optional.of(noteRecord).map(NoteRecord::getDiamondCount).orElse(0L);
            addDiamond(noteRecord,diamondCount);
            long noteCount = Long.parseLong(getPublicSettle().getDiamondProp()) * diamondCount;
            addNote(noteRecord,noteCount);
        } else {
            addNote(noteRecord,1L);
        }
    }

    private void addNote(NoteRecord noteRecord, Long noteCount) {
        if (noteCount == null || noteCount == 0) {
            return;
        }
        String todayStr = DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getNowDate());
        Long noteId = noteRecord.getNoteId();
        Long playerId = noteRecord.getPlayerId();
        // 缓存选手真实投票数
        String realNoteCacheKey = String.format(Constants.PLAYER_REAL_NOTE, noteId, playerId);
        redisCache.getAndSetCacheLong(realNoteCacheKey, value -> value + noteCount);
        // 缓存选手今日投票数
        String todayNoteCacheKey = String.format(Constants.PLAYER_TODAY_NOTE, noteId, playerId, todayStr);
        redisCache.getAndSetCacheLong(todayNoteCacheKey, value -> value + noteCount, 1, TimeUnit.DAYS);
        // 缓存投票真实投票数
        String groupRealNoteCacheKey = String.format(Constants.NOTE_REAL_NOTE, noteId);
        redisCache.getAndSetCacheLong(groupRealNoteCacheKey, value -> value + noteCount);
        // 缓存投票今日投票
        String groupTodayNoteCacheKey = String.format(Constants.NOTE_TODAY_NOTE, noteId, todayStr);
        redisCache.getAndSetCacheLong(groupTodayNoteCacheKey, value -> value + noteCount, 1, TimeUnit.DAYS);
    }

    private void addDiamond(NoteRecord noteRecord, Long diamondCount) {
        if (diamondCount == null || diamondCount == 0L) {
            return;
        }
        String todayStr = DateUtils.parseDateToStr("yyyy-MM-dd", DateUtils.getNowDate());
        Long noteId = noteRecord.getNoteId();
        Long playerId = noteRecord.getPlayerId();
        // 缓存投票今日钻石
        String groupTodayDiamondCacheKey = String.format(Constants.NOTE_TODAY_DIAMOND, noteId, todayStr);
        redisCache.getAndSetCacheLong(groupTodayDiamondCacheKey, value -> value + diamondCount, 1, TimeUnit.DAYS);
        // 缓存投票总钻石数
        String groupTotalDiamondCacheKey = String.format(Constants.NOTE_TOTAL_DIAMOND, noteId);
        redisCache.getAndSetCacheLong(groupTotalDiamondCacheKey, value -> value + diamondCount);
        // 缓存选手总钻石数
        String totalDiamondCacheKey = String.format(Constants.PLAYER_TOTAL_DIAMOND, noteId, playerId);
        redisCache.getAndSetCacheLong(totalDiamondCacheKey, value -> value + diamondCount);
        String todayDiamondCacheKey = String.format(Constants.PLAYER_TODAY_DIAMOND, noteId, playerId, todayStr);
        redisCache.getAndSetCacheLong(todayDiamondCacheKey, value -> value + diamondCount, 1, TimeUnit.DAYS);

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
    public void setRecordPayStatus(String wxOrderNo, boolean paySuccess) {
        NoteRecord query = new NoteRecord();
        query.setWechatOrderId(wxOrderNo);
        StreamUtil.of(selectNoteRecordList(query))
                .findFirst()
                .ifPresent(record -> {
                    record.setStatus(paySuccess ? "1" : "0");
                    updateNoteRecord(record);
                });

    }

    @Override
    public Double sumTotalReceive(NoteRecord noteRecord) {
        return Optional.ofNullable(noteRecordMapper.sumTotalReceive(noteRecord)).orElse(0.0);
    }
}
