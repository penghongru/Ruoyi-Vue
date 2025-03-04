package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.ContainerStatusMapper;
import com.ruoyi.transport.domain.ContainerStatus;
import com.ruoyi.transport.service.IContainerStatusService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 集装箱状态Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class ContainerStatusServiceImpl implements IContainerStatusService {
    @Resource
    private ContainerStatusMapper containerStatusMapper;

    /**
     * 查询集装箱状态
     *
     * @param containerCode 集装箱状态主键
     * @return 集装箱状态
     */
    @Override
    public ContainerStatus selectContainerStatusByContainerCode(String containerCode) {
        return containerStatusMapper.selectContainerStatusByContainerCode(containerCode);
    }

    /**
     * 查询集装箱状态列表
     *
     * @param containerStatus 集装箱状态
     * @return 集装箱状态
     */
    @Override
    public List<ContainerStatus> selectContainerStatusList(ContainerStatus containerStatus) {
        return containerStatusMapper.selectContainerStatusList(containerStatus);
    }

    /**
     * 新增集装箱状态
     *
     * @param containerStatus 集装箱状态
     * @return 结果
     */
    @Override
    public int insertContainerStatus(ContainerStatus containerStatus) {
        return containerStatusMapper.insertContainerStatus(containerStatus);
    }

    @Transactional
    @Override
    public int insertContainerStatusBatch(List<ContainerStatus> containerStatusList) {
        return StreamUtil.of(containerStatusList)
                .mapToInt(this::insertContainerStatus)
                .sum();
    }

    /**
     * 修改集装箱状态
     *
     * @param containerStatus 集装箱状态
     * @return 结果
     */
    @Override
    public int updateContainerStatus(ContainerStatus containerStatus) {
        return containerStatusMapper.updateContainerStatus(containerStatus);
    }

    @Transactional
    @Override
    public int updateContainerStatusBatch(List<ContainerStatus> containerStatusList) {
        return StreamUtil.of(containerStatusList)
                .mapToInt(this::updateContainerStatus)
                .sum();
    }

    /**
     * 批量删除集装箱状态
     *
     * @param containerCodes 需要删除的集装箱状态主键
     * @return 结果
     */
    @Override
    public int deleteContainerStatusByContainerCodes(String[] containerCodes) {
        return containerStatusMapper.deleteContainerStatusByContainerCodes(containerCodes);
    }

    /**
     * 删除集装箱状态信息
     *
     * @param containerCode 集装箱状态主键
     * @return 结果
     */
    @Override
    public int deleteContainerStatusByContainerCode(String containerCode) {
        return containerStatusMapper.deleteContainerStatusByContainerCode(containerCode);
    }
}
