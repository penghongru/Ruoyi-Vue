package com.ruoyi.distribution.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.distribution.mapper.DistributionMapper;
import com.ruoyi.distribution.domain.Distribution;
import com.ruoyi.distribution.service.IDistributionService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 配货Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class DistributionServiceImpl implements IDistributionService {
    @Resource
    private DistributionMapper distributionMapper;

    /**
     * 查询配货
     *
     * @param id 配货主键
     * @return 配货
     */
    @Override
    public Distribution selectDistributionById(Long id) {
        return distributionMapper.selectDistributionById(id);
    }

    /**
     * 查询配货列表
     *
     * @param distribution 配货
     * @return 配货
     */
    @Override
    public List<Distribution> selectDistributionList(Distribution distribution) {
        return distributionMapper.selectDistributionList(distribution);
    }

    /**
     * 新增配货
     *
     * @param distribution 配货
     * @return 结果
     */
    @Override
    public int insertDistribution(Distribution distribution) {
        return distributionMapper.insertDistribution(distribution);
    }

    @Transactional
    @Override
    public int insertDistributionBatch(List<Distribution> distributionList) {
        return StreamUtil.of(distributionList)
                .mapToInt(this::insertDistribution)
                .sum();
    }

    /**
     * 修改配货
     *
     * @param distribution 配货
     * @return 结果
     */
    @Override
    public int updateDistribution(Distribution distribution) {
        return distributionMapper.updateDistribution(distribution);
    }

    @Transactional
    @Override
    public int updateDistributionBatch(List<Distribution> distributionList) {
        return StreamUtil.of(distributionList)
                .mapToInt(this::updateDistribution)
                .sum();
    }

    /**
     * 批量删除配货
     *
     * @param ids 需要删除的配货主键
     * @return 结果
     */
    @Override
    public int deleteDistributionByIds(Long[] ids) {
        return distributionMapper.deleteDistributionByIds(ids);
    }

    /**
     * 删除配货信息
     *
     * @param id 配货主键
     * @return 结果
     */
    @Override
    public int deleteDistributionById(Long id) {
        return distributionMapper.deleteDistributionById(id);
    }
}
