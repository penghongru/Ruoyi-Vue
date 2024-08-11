package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.Player;
import com.ruoyi.business.domain.wrapper.PlayerInsert;
import com.ruoyi.business.domain.wrapper.PlayerWrapper;

/**
 * 选手Service接口
 *
 * @author hongru
 * @date 2024-06-18
 */
public interface IPlayerService {
    /**
     * 查询选手
     *
     * @param playerId 选手主键
     * @return 选手
     */
    PlayerWrapper selectPlayerByPlayerId(Long playerId);

    PlayerWrapper wrapper(Player player);

    /**
     * 查询选手列表
     *
     * @param player 选手
     * @return 选手集合
     */
    List<Player> selectPlayerList(Player player);

    /**
     * 新增选手
     *
     * @param player 选手
     * @return 结果
     */
    int insertPlayer(PlayerInsert player);

    /**
     * 批量新增选手
     *
     * @param playerList 选手集合
     * @return 结果
     */
    int insertPlayerBatch(List<PlayerInsert> playerList);

    /**
     * 修改选手
     *
     * @param player 选手
     * @return 结果
     */
    int updatePlayer(Player player);

    /**
     * 批量修改选手
     *
     * @param playerList 选手集合
     * @return 结果
     */
    int updatePlayerBatch(List<Player> playerList);

    /**
     * 批量删除选手
     *
     * @param playerIds 需要删除的选手主键集合
     * @return 结果
     */
    int deletePlayerByPlayerIds(Long[] playerIds);

    /**
     * 删除选手信息
     *
     * @param playerId 选手主键
     * @return 结果
     */
    int deletePlayerByPlayerId(Long playerId);

    String randomAddTotal(long noteId);
}
