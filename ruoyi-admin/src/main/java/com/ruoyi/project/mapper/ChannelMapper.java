package com.ruoyi.project.mapper;

import java.util.List;
import com.ruoyi.project.domain.Channel;

/**
 * 渠道Mapper接口
 * 
 * @author hongru
 * @date 2024-01-19
 */
public interface ChannelMapper {
    /**
     * 查询渠道
     * 
     * @param channelId 渠道主键
     * @return 渠道
     */
    Channel selectChannelByChannelId(Long channelId);

    /**
     * 查询渠道列表
     * 
     * @param channel 渠道
     * @return 渠道集合
     */
    List<Channel> selectChannelList(Channel channel);

    /**
     * 新增渠道
     * 
     * @param channel 渠道
     * @return 结果
     */
    int insertChannel(Channel channel);

    /**
     * 修改渠道
     * 
     * @param channel 渠道
     * @return 结果
     */
    int updateChannel(Channel channel);

    /**
     * 删除渠道
     * 
     * @param channelId 渠道主键
     * @return 结果
     */
    int deleteChannelByChannelId(Long channelId);

    /**
     * 批量删除渠道
     * 
     * @param channelIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteChannelByChannelIds(Long[] channelIds);
}
