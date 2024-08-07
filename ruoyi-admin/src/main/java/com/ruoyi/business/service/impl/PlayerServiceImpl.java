package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Note;
import com.ruoyi.business.domain.NoteRecord;
import com.ruoyi.business.domain.Player;
import com.ruoyi.business.domain.wrapper.PlayerInsert;
import com.ruoyi.business.domain.wrapper.PlayerWrapper;
import com.ruoyi.business.mapper.NoteMapper;
import com.ruoyi.business.mapper.NoteRecordMapper;
import com.ruoyi.business.mapper.PlayerMapper;
import com.ruoyi.business.schedule.AutoService;
import com.ruoyi.business.service.IPlayerService;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.system.service.ISysConfigService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 选手Service业务层处理
 *
 * @author hongru
 * @date 2024-06-18
 */
@Service
public class PlayerServiceImpl implements IPlayerService {
    @Resource
    private PlayerMapper playerMapper;
    @Resource
    private RedisCache redisCache;
    @Resource
    private AutoService autoService;
    @Resource
    private ISysConfigService configService;
    @Resource
    private NoteRecordMapper noteRecordMapper;
    @Resource
    private NoteMapper noteMapper;

    /**
     * 查询选手
     *
     * @param playerId 选手主键
     * @return 选手
     */
    @Override
    public Player selectPlayerByPlayerId(Long playerId) {
        return playerMapper.selectPlayerByPlayerId(playerId);
    }

    /**
     * 查询选手列表
     *
     * @param player 选手
     * @return 选手
     */
    @Override
    public List<PlayerWrapper> selectPlayerList(Player player) {
        return StreamUtil.of(playerMapper.selectPlayerList(player))
                .map(PlayerWrapper::new)
                .peek(wrapper -> {
                    NoteRecord recordQuery = new NoteRecord();
                    recordQuery.setPlayerId(wrapper.getPlayerId());
                    recordQuery.setNoteId(wrapper.getNoteId());
                    StreamUtil.of(noteRecordMapper.selectNoteRecordList(recordQuery))
                            .filter(record -> Optional.of(record).map(NoteRecord::getDiamondCount).orElse(0L) > 0)
                            .findFirst()
                            .ifPresent(record -> {
                                wrapper.setPayStatus(record.getStatus());
                                wrapper.setPayDate(record.getCreateTime());
                            });
                    wrapper.setRealNote(redisCache.getCacheObjectOrDefault(String.format(Constants.PLAYER_REAL_NOTE, wrapper.getNoteId(), wrapper.getPlayerId()), 0L));
                    wrapper.setTotalDiamond(redisCache.getCacheObjectOrDefault(String.format(Constants.PLAYER_TOTAL_DIAMOND, wrapper.getNoteId(), wrapper.getPlayerId()), 0L));
                    wrapper.setTodayDiamond(redisCache.getCacheObjectOrDefault(String.format(Constants.PLAYER_TODAY_DIAMOND, wrapper.getNoteId(), wrapper.getPlayerId(), DateUtils.parseDateToStr("yyyy-MM-dd", new Date())), 0L));
                })
                .collect(Collectors.toList());
    }

    /**
     * 新增选手
     *
     * @param player 选手
     * @return 结果
     */
    @Override
    public int insertPlayer(PlayerInsert player) {
        Note note = noteMapper.selectNoteByNoteId(player.getNoteId());
        if ("1".equals(note.getNeedSure()) && "1".equals(player.getInsertType())) {
            player.setStatus("4");
        } else {
            player.setStatus("0");
        }
        Player playerQuery = new Player();
        playerQuery.setNoteId(note.getNoteId());
        List<Player> players = playerMapper.selectPlayerList(playerQuery);
        player.setPlayerNo(String.valueOf(Optional.of(players).map(List::size).orElse(0) + 1));
        return playerMapper.insertPlayer(player);
    }

    @Transactional
    @Override
    public int insertPlayerBatch(List<PlayerInsert> playerList) {
        return StreamUtil.of(playerList)
                .mapToInt(this::insertPlayer)
                .sum();
    }

    /**
     * 修改选手
     *
     * @param player 选手
     * @return 结果
     */
    @Override
    public int updatePlayer(Player player) {
        Player oldData = playerMapper.selectPlayerByPlayerId(player.getPlayerId());
        if (Double.compare(oldData.getFakeNote(), player.getFakeNote()) != 0) {
            String noteFakeCacheKey = String.format(Constants.NOTE_FAKE_NOTE, player.getNoteId());
            Double fakeNote = redisCache.getCacheObjectOrDefault(noteFakeCacheKey, 0.0);
            if (fakeNote == null) {
                fakeNote = 0.0;
            }
            redisCache.setCacheObject(noteFakeCacheKey, fakeNote + (player.getFakeNote() - oldData.getFakeNote()));
        }
        return playerMapper.updatePlayer(player);
    }

    @Transactional
    @Override
    public int updatePlayerBatch(List<Player> playerList) {
        return StreamUtil.of(playerList)
                .mapToInt(this::updatePlayer)
                .sum();
    }

    /**
     * 批量删除选手
     *
     * @param playerIds 需要删除的选手主键
     * @return 结果
     */
    @Override
    public int deletePlayerByPlayerIds(Long[] playerIds) {
        return playerMapper.deletePlayerByPlayerIds(playerIds);
    }

    /**
     * 删除选手信息
     *
     * @param playerId 选手主键
     * @return 结果
     */
    @Override
    public int deletePlayerByPlayerId(Long playerId) {
        return playerMapper.deletePlayerByPlayerId(playerId);
    }

    @Override
    public String randomAddTotal(long noteId) {
        Player query = new Player();
        String increaseUnit = configService.selectConfigByKey("tn_auto_increase_unit");
        String randomUnit = configService.selectConfigByKey("tn_auto_increase_random_unit");
        query.setNoteId(noteId);
        StreamUtil.of(playerMapper.selectPlayerList(query))
                .forEach(player -> {
                    int newFakeNote = autoService.increaseFakeNote(
                            Double.parseDouble(increaseUnit),
                            player.getFakeNote(),
                            Integer.parseInt(randomUnit)
                    );
                    player.setFakeNote((double) newFakeNote);
                    playerMapper.updatePlayer(player);
                });
        return "success";
    }
}
