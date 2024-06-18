package com.ruoyi.business.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.ruoyi.business.domain.NoteRecord;
import com.ruoyi.business.domain.wrapper.PlayerWrapper;
import com.ruoyi.business.mapper.NoteRecordMapper;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.PlayerMapper;
import com.ruoyi.business.domain.Player;
import com.ruoyi.business.service.IPlayerService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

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
                    wrapper.setRealNote(redisCache.getCacheObject(String.format(Constants.PLAYER_REAL_NOTE, wrapper.getNoteId(), wrapper.getPlayerId())));
                    wrapper.setTotalDiamond(redisCache.getCacheObject(String.format(Constants.PLAYER_TOTAL_DIAMOND, wrapper.getNoteId(), wrapper.getPlayerId())));
                    wrapper.setTodayDiamond(redisCache.getCacheObject(String.format(Constants.PLAYER_TODAY_NOTE, wrapper.getNoteId(), wrapper.getPlayerId(), DateUtils.parseDateToStr("yyyy-MM-dd", new Date()))));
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
    public int insertPlayer(Player player) {
        return playerMapper.insertPlayer(player);
    }

    @Transactional
    @Override
    public int insertPlayerBatch(List<Player> playerList) {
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
            Double fakeNote = redisCache.getCacheObject(noteFakeCacheKey);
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
}
