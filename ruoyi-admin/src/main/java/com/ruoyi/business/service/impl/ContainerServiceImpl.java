package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.ContainerMapper;
import com.ruoyi.business.domain.Container;
import com.ruoyi.business.service.IContainerService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 集装箱Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class ContainerServiceImpl implements IContainerService {
    @Resource
    private ContainerMapper containerMapper;

    /**
     * 查询集装箱
     * 
     * @param containerId 集装箱主键
     * @return 集装箱
     */
    @Override
    public Container selectContainerByContainerId(Long containerId) {
        return containerMapper.selectContainerByContainerId(containerId);
    }

    /**
     * 查询集装箱列表
     * 
     * @param container 集装箱
     * @return 集装箱
     */
    @Override
    public List<Container> selectContainerList(Container container) {
        return containerMapper.selectContainerList(container);
    }

    /**
     * 新增集装箱
     * 
     * @param container 集装箱
     * @return 结果
     */
    @Override
    public int insertContainer(Container container) {
        return containerMapper.insertContainer(container);
    }

    @Transactional
    @Override
    public int insertContainerBatch(List<Container> containerList) {
        return StreamUtil.of(containerList)
                .mapToInt(this::insertContainer)
                .sum();
    }

    /**
     * 修改集装箱
     * 
     * @param container 集装箱
     * @return 结果
     */
    @Override
    public int updateContainer(Container container) {
        return containerMapper.updateContainer(container);
    }

    @Transactional
    @Override
    public int updateContainerBatch(List<Container> containerList) {
        return StreamUtil.of(containerList)
                .mapToInt(this::updateContainer)
                .sum();
    }

    /**
     * 批量删除集装箱
     * 
     * @param containerIds 需要删除的集装箱主键
     * @return 结果
     */
    @Override
    public int deleteContainerByContainerIds(Long[] containerIds) {
        return containerMapper.deleteContainerByContainerIds(containerIds);
    }

    /**
     * 删除集装箱信息
     * 
     * @param containerId 集装箱主键
     * @return 结果
     */
    @Override
    public int deleteContainerByContainerId(Long containerId) {
        return containerMapper.deleteContainerByContainerId(containerId);
    }
}
