package com.ruoyi.business.service.impl;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.business.domain.NoteQuery;
import com.ruoyi.business.domain.NoteRecord;
import com.ruoyi.business.domain.Player;
import com.ruoyi.business.domain.wrapper.NoteWrapper;
import com.ruoyi.business.mapper.NoteRecordMapper;
import com.ruoyi.business.mapper.PlayerMapper;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.framework.web.domain.PublicSettle;
import com.ruoyi.system.service.ISysConfigService;
import org.springframework.data.redis.core.RedisTemplate;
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
    @Resource
    private RedisCache redisCache;
    @Resource
    private ISysConfigService configService;


    public PublicSettle getPublicSettle() {
        return JSONObject.parseObject(configService.selectConfigById(102L).getConfigValue(), PublicSettle.class);
    }

    /**
     * 查询投票
     *
     * @param noteId 投票主键
     * @return 投票
     */
    @Override
    public NoteWrapper selectNoteByNoteId(Long noteId) {
        return wrapper(noteMapper.selectNoteByNoteId(noteId));
    }

    public NoteWrapper wrapper(Note note) {
        NoteWrapper wrapper = new NoteWrapper(note);
        PublicSettle publicSettle = getPublicSettle();
        String todayStr = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        wrapper.setTotalRealNote(redisCache.getCacheObjectOrDefault(String.format(Constants.NOTE_REAL_NOTE, wrapper.getNoteId()),0L));
        wrapper.setTotalDiamond(redisCache.getCacheObjectOrDefault(String.format(Constants.NOTE_TOTAL_DIAMOND, wrapper.getNoteId()),0L));
        wrapper.setTodayCash(redisCache.getCacheObjectOrDefault(String.format(Constants.NOTE_TODAY_DIAMOND, wrapper.getNoteId(), todayStr),0L));
        wrapper.setTodayNote(redisCache.getCacheObjectOrDefault(String.format(Constants.NOTE_TODAY_NOTE, wrapper.getNoteId(), todayStr),0L));
        wrapper.setTotalNote(
                (Double) redisCache.getCacheObjectOrDefault(String.format(Constants.NOTE_FAKE_NOTE, wrapper.getNoteId()),0.0)
                        +
                        wrapper.getTotalRealNote()
                        +
                        wrapper.getTotalDiamond() * Double.parseDouble(publicSettle.getDiamondProp())
        );
        return wrapper;
    }

    /**
     * 查询投票列表
     *
     * @param note 投票
     * @return 投票
     */
    @Override
    public List<NoteWrapper> selectNoteList(NoteQuery note) {
        return StreamUtil.of(noteMapper.selectNoteList(note))
                .map(this::wrapper)
                .collect(Collectors.toList());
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
