package com.ruoyi.project.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.project.mapper.ChannelMapper;
import com.ruoyi.project.domain.Channel;
import com.ruoyi.project.service.IChannelService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 渠道Service业务层处理
 * 
 * @author hongru
 * @date 2024-01-19
 */
@Service
public class ChannelServiceImpl implements IChannelService {
    @Resource
    private ChannelMapper channelMapper;

    /**
     * 查询渠道
     * 
     * @param channelId 渠道主键
     * @return 渠道
     */
    @Override
    public Channel selectChannelByChannelId(Long channelId) {
        return channelMapper.selectChannelByChannelId(channelId);
    }

    /**
     * 查询渠道列表
     * 
     * @param channel 渠道
     * @return 渠道
     */
    @Override
    public List<Channel> selectChannelList(Channel channel) {
        return channelMapper.selectChannelList(channel);
    }

    /**
     * 新增渠道
     * 
     * @param channel 渠道
     * @return 结果
     */
    @Override
    public int insertChannel(Channel channel) {
        return channelMapper.insertChannel(channel);
    }

    @Transactional
    @Override
    public int insertChannelBatch(List<Channel> channelList) {
        return StreamUtil.of(channelList)
                .mapToInt(this::insertChannel)
                .sum();
    }

    /**
     * 修改渠道
     * 
     * @param channel 渠道
     * @return 结果
     */
    @Override
    public int updateChannel(Channel channel) {
        return channelMapper.updateChannel(channel);
    }

    @Transactional
    @Override
    public int updateChannelBatch(List<Channel> channelList) {
        return StreamUtil.of(channelList)
                .mapToInt(this::updateChannel)
                .sum();
    }

    /**
     * 批量删除渠道
     * 
     * @param channelIds 需要删除的渠道主键
     * @return 结果
     */
    @Override
    public int deleteChannelByChannelIds(Long[] channelIds) {
        return channelMapper.deleteChannelByChannelIds(channelIds);
    }

    /**
     * 删除渠道信息
     * 
     * @param channelId 渠道主键
     * @return 结果
     */
    @Override
    public int deleteChannelByChannelId(Long channelId) {
        return channelMapper.deleteChannelByChannelId(channelId);
    }
}
