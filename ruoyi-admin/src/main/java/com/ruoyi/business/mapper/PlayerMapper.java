package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.Player;
import org.apache.ibatis.annotations.Param;

/**
 * 选手Mapper接口
 *
 * @author hongru
 * @date 2024-06-18
 */
public interface PlayerMapper {
    /**
     * 查询选手
     *
     * @param playerId 选手主键
     * @return 选手
     */
    Player selectPlayerByPlayerId(Long playerId);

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
    int insertPlayer(Player player);

    /**
     * 修改选手
     *
     * @param player 选手
     * @return 结果
     */
    int updatePlayer(Player player);

    /**
     * 删除选手
     *
     * @param playerId 选手主键
     * @return 结果
     */
    int deletePlayerByPlayerId(Long playerId);

    /**
     * 批量删除选手
     *
     * @param playerIds 需要删除的数据主键集合
     * @return 结果
     */
    int deletePlayerByPlayerIds(Long[] playerIds);

    int countNote(@Param("player") Player player);

    Double sumPlayerFakeNote(@Param("noteId") Long noteId);
}
