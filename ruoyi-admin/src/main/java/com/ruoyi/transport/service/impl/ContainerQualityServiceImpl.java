package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.ContainerQualityMapper;
import com.ruoyi.transport.domain.ContainerQuality;
import com.ruoyi.transport.service.IContainerQualityService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 集装箱质检Service业务层处理
 *
 * @author hongru
 * @date 2025-03-03
 */
@Service
public class ContainerQualityServiceImpl implements IContainerQualityService {
    @Resource
    private ContainerQualityMapper containerQualityMapper;

    /**
     * 查询集装箱质检
     *
     * @param id 集装箱质检主键
     * @return 集装箱质检
     */
    @Override
    public ContainerQuality selectContainerQualityById(Long id) {
        return containerQualityMapper.selectContainerQualityById(id);
    }

    /**
     * 查询集装箱质检列表
     *
     * @param containerQuality 集装箱质检
     * @return 集装箱质检
     */
    @Override
    public List<ContainerQuality> selectContainerQualityList(ContainerQuality containerQuality) {
        return containerQualityMapper.selectContainerQualityList(containerQuality);
    }

    /**
     * 新增集装箱质检
     *
     * @param containerQuality 集装箱质检
     * @return 结果
     */
    @Override
    public int insertContainerQuality(ContainerQuality containerQuality) {
        return containerQualityMapper.insertContainerQuality(containerQuality);
    }

    @Transactional
    @Override
    public int insertContainerQualityBatch(List<ContainerQuality> containerQualityList) {
        return StreamUtil.of(containerQualityList)
                .mapToInt(this::insertContainerQuality)
                .sum();
    }

    /**
     * 修改集装箱质检
     *
     * @param containerQuality 集装箱质检
     * @return 结果
     */
    @Override
    public int updateContainerQuality(ContainerQuality containerQuality) {
        return containerQualityMapper.updateContainerQuality(containerQuality);
    }

    @Transactional
    @Override
    public int updateContainerQualityBatch(List<ContainerQuality> containerQualityList) {
        return StreamUtil.of(containerQualityList)
                .mapToInt(this::updateContainerQuality)
                .sum();
    }

    /**
     * 批量删除集装箱质检
     *
     * @param ids 需要删除的集装箱质检主键
     * @return 结果
     */
    @Override
    public int deleteContainerQualityByIds(Long[] ids) {
        return containerQualityMapper.deleteContainerQualityByIds(ids);
    }

    /**
     * 删除集装箱质检信息
     *
     * @param id 集装箱质检主键
     * @return 结果
     */
    @Override
    public int deleteContainerQualityById(Long id) {
        return containerQualityMapper.deleteContainerQualityById(id);
    }

    @Override
    public int deleteContainerQualityByIContainerId(Long containerId) {
        return containerQualityMapper.deleteContainerQualityByIContainerId(containerId);
    }
}
