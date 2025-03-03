package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.OutboundContainerMapper;
import com.ruoyi.storage.domain.OutboundContainer;
import com.ruoyi.storage.service.IOutboundContainerService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 出库集装箱Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class OutboundContainerServiceImpl implements IOutboundContainerService {
    @Resource
    private OutboundContainerMapper outboundContainerMapper;

    /**
     * 查询出库集装箱
     *
     * @param id 出库集装箱主键
     * @return 出库集装箱
     */
    @Override
    public OutboundContainer selectOutboundContainerById(Long id) {
        return outboundContainerMapper.selectOutboundContainerById(id);
    }

    /**
     * 查询出库集装箱列表
     *
     * @param outboundContainer 出库集装箱
     * @return 出库集装箱
     */
    @Override
    public List<OutboundContainer> selectOutboundContainerList(OutboundContainer outboundContainer) {
        return outboundContainerMapper.selectOutboundContainerList(outboundContainer);
    }

    /**
     * 新增出库集装箱
     *
     * @param outboundContainer 出库集装箱
     * @return 结果
     */
    @Override
    public int insertOutboundContainer(OutboundContainer outboundContainer) {
        return outboundContainerMapper.insertOutboundContainer(outboundContainer);
    }

    @Transactional
    @Override
    public int insertOutboundContainerBatch(List<OutboundContainer> outboundContainerList) {
        return StreamUtil.of(outboundContainerList)
                .mapToInt(this::insertOutboundContainer)
                .sum();
    }

    /**
     * 修改出库集装箱
     *
     * @param outboundContainer 出库集装箱
     * @return 结果
     */
    @Override
    public int updateOutboundContainer(OutboundContainer outboundContainer) {
        return outboundContainerMapper.updateOutboundContainer(outboundContainer);
    }

    @Transactional
    @Override
    public int updateOutboundContainerBatch(List<OutboundContainer> outboundContainerList) {
        return StreamUtil.of(outboundContainerList)
                .mapToInt(this::updateOutboundContainer)
                .sum();
    }

    /**
     * 批量删除出库集装箱
     *
     * @param ids 需要删除的出库集装箱主键
     * @return 结果
     */
    @Override
    public int deleteOutboundContainerByIds(Long[] ids) {
        return outboundContainerMapper.deleteOutboundContainerByIds(ids);
    }

    /**
     * 删除出库集装箱信息
     *
     * @param id 出库集装箱主键
     * @return 结果
     */
    @Override
    public int deleteOutboundContainerById(Long id) {
        return outboundContainerMapper.deleteOutboundContainerById(id);
    }
}
