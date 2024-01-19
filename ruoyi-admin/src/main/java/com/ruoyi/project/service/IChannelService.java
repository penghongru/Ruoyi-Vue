package com.ruoyi.project.service;

import java.util.List;
import com.ruoyi.project.domain.Channel;

/**
 * 渠道Service接口
 * 
 * @author hongru
 * @date 2024-01-19
 */
public interface IChannelService {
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
     * 批量新增渠道
     *
     * @param channelList 渠道集合
     * @return 结果
     */
    int insertChannelBatch(List<Channel> channelList);

    /**
     * 修改渠道
     * 
     * @param channel 渠道
     * @return 结果
     */
    int updateChannel(Channel channel);

    /**
     * 批量修改渠道
     * 
     * @param channelList 渠道集合
     * @return 结果
     */
    int updateChannelBatch(List<Channel> channelList);

    /**
     * 批量删除渠道
     * 
     * @param channelIds 需要删除的渠道主键集合
     * @return 结果
     */
    int deleteChannelByChannelIds(Long[] channelIds);

    /**
     * 删除渠道信息
     * 
     * @param channelId 渠道主键
     * @return 结果
     */
    int deleteChannelByChannelId(Long channelId);
}
