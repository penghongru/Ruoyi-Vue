package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.ContainerUseCountMapper;
import com.ruoyi.transport.domain.ContainerUseCount;
import com.ruoyi.transport.service.IContainerUseCountService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 集装箱使用次数Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class ContainerUseCountServiceImpl implements IContainerUseCountService {
    @Resource
    private ContainerUseCountMapper containerUseCountMapper;

    /**
     * 查询集装箱使用次数
     *
     * @param containerCode 集装箱使用次数主键
     * @return 集装箱使用次数
     */
    @Override
    public ContainerUseCount selectContainerUseCountByContainerCode(String containerCode) {
        return containerUseCountMapper.selectContainerUseCountByContainerCode(containerCode);
    }

    /**
     * 查询集装箱使用次数列表
     *
     * @param containerUseCount 集装箱使用次数
     * @return 集装箱使用次数
     */
    @Override
    public List<ContainerUseCount> selectContainerUseCountList(ContainerUseCount containerUseCount) {
        return containerUseCountMapper.selectContainerUseCountList(containerUseCount);
    }

    /**
     * 新增集装箱使用次数
     *
     * @param containerUseCount 集装箱使用次数
     * @return 结果
     */
    @Override
    public int insertContainerUseCount(ContainerUseCount containerUseCount) {
        return containerUseCountMapper.insertContainerUseCount(containerUseCount);
    }

    @Transactional
    @Override
    public int insertContainerUseCountBatch(List<ContainerUseCount> containerUseCountList) {
        return StreamUtil.of(containerUseCountList)
                .mapToInt(this::insertContainerUseCount)
                .sum();
    }

    /**
     * 修改集装箱使用次数
     *
     * @param containerUseCount 集装箱使用次数
     * @return 结果
     */
    @Override
    public int updateContainerUseCount(ContainerUseCount containerUseCount) {
        return containerUseCountMapper.updateContainerUseCount(containerUseCount);
    }

    @Transactional
    @Override
    public int updateContainerUseCountBatch(List<ContainerUseCount> containerUseCountList) {
        return StreamUtil.of(containerUseCountList)
                .mapToInt(this::updateContainerUseCount)
                .sum();
    }

    /**
     * 批量删除集装箱使用次数
     *
     * @param containerCodes 需要删除的集装箱使用次数主键
     * @return 结果
     */
    @Override
    public int deleteContainerUseCountByContainerCodes(String[] containerCodes) {
        return containerUseCountMapper.deleteContainerUseCountByContainerCodes(containerCodes);
    }

    /**
     * 删除集装箱使用次数信息
     *
     * @param containerCode 集装箱使用次数主键
     * @return 结果
     */
    @Override
    public int deleteContainerUseCountByContainerCode(String containerCode) {
        return containerUseCountMapper.deleteContainerUseCountByContainerCode(containerCode);
    }
}
