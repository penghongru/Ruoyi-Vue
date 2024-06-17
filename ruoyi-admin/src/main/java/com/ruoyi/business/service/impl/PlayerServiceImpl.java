package com.ruoyi.business.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.ruoyi.business.domain.NoteRecord;
import com.ruoyi.business.domain.wrapper.PlayerWrapper;
import com.ruoyi.business.mapper.NoteRecordMapper;
import com.ruoyi.common.utils.DateUtils;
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
    private NoteRecordMapper recordMapper;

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
                    NoteRecord query = new NoteRecord();
                    query.setPlayerId(wrapper.getPlayerId());
                    query.setNoteId(wrapper.getNoteId());
                    List<NoteRecord> noteRecords = recordMapper.selectNoteRecordList(query);
                    wrapper.setRealNote(StreamUtil.of(noteRecords).count());
                    wrapper.setTotalDiamond(StreamUtil.of(noteRecords).mapToDouble(NoteRecord::getDiamondCount).sum());
                    wrapper.setTodayDiamond(
                            StreamUtil.of(noteRecords)
                                    .filter(record -> DateUtils.isToday(record.getCreateTime().getTime()))
                                    .mapToDouble(NoteRecord::getDiamondCount)
                                    .sum()
                    );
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
