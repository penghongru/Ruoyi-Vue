package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.ContainerPoundMapper;
import com.ruoyi.transport.domain.ContainerPound;
import com.ruoyi.transport.service.IContainerPoundService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 集装箱称重Service业务层处理
 *
 * @author hongru
 * @date 2025-03-03
 */
@Service
public class ContainerPoundServiceImpl implements IContainerPoundService {
    @Resource
    private ContainerPoundMapper containerPoundMapper;

    /**
     * 查询集装箱称重
     *
     * @param id 集装箱称重主键
     * @return 集装箱称重
     */
    @Override
    public ContainerPound selectContainerPoundById(Long id) {
        return containerPoundMapper.selectContainerPoundById(id);
    }

    /**
     * 查询集装箱称重列表
     *
     * @param containerPound 集装箱称重
     * @return 集装箱称重
     */
    @Override
    public List<ContainerPound> selectContainerPoundList(ContainerPound containerPound) {
        return containerPoundMapper.selectContainerPoundList(containerPound);
    }

    /**
     * 新增集装箱称重
     *
     * @param containerPound 集装箱称重
     * @return 结果
     */
    @Override
    public int insertContainerPound(ContainerPound containerPound) {
        return containerPoundMapper.insertContainerPound(containerPound);
    }

    @Transactional
    @Override
    public int insertContainerPoundBatch(List<ContainerPound> containerPoundList) {
        return StreamUtil.of(containerPoundList)
                .mapToInt(this::insertContainerPound)
                .sum();
    }

    /**
     * 修改集装箱称重
     *
     * @param containerPound 集装箱称重
     * @return 结果
     */
    @Override
    public int updateContainerPound(ContainerPound containerPound) {
        return containerPoundMapper.updateContainerPound(containerPound);
    }

    @Transactional
    @Override
    public int updateContainerPoundBatch(List<ContainerPound> containerPoundList) {
        return StreamUtil.of(containerPoundList)
                .mapToInt(this::updateContainerPound)
                .sum();
    }

    /**
     * 批量删除集装箱称重
     *
     * @param ids 需要删除的集装箱称重主键
     * @return 结果
     */
    @Override
    public int deleteContainerPoundByIds(Long[] ids) {
        return containerPoundMapper.deleteContainerPoundByIds(ids);
    }

    /**
     * 删除集装箱称重信息
     *
     * @param id 集装箱称重主键
     * @return 结果
     */
    @Override
    public int deleteContainerPoundById(Long id) {
        return containerPoundMapper.deleteContainerPoundById(id);
    }

    @Override
    public int deleteContainerPoundByContainerId(Long containerId) {
        return containerPoundMapper.deleteContainerPoundByContainerId(containerId);
    }
}
