package com.ruoyi.distribution.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.distribution.mapper.DistributionSettleMapper;
import com.ruoyi.distribution.domain.DistributionSettle;
import com.ruoyi.distribution.service.IDistributionSettleService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 配货设置Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class DistributionSettleServiceImpl implements IDistributionSettleService {
    @Resource
    private DistributionSettleMapper distributionSettleMapper;

    /**
     * 查询配货设置
     *
     * @param id 配货设置主键
     * @return 配货设置
     */
    @Override
    public DistributionSettle selectDistributionSettleById(Long id) {
        return distributionSettleMapper.selectDistributionSettleById(id);
    }

    /**
     * 查询配货设置列表
     *
     * @param distributionSettle 配货设置
     * @return 配货设置
     */
    @Override
    public List<DistributionSettle> selectDistributionSettleList(DistributionSettle distributionSettle) {
        return distributionSettleMapper.selectDistributionSettleList(distributionSettle);
    }

    /**
     * 新增配货设置
     *
     * @param distributionSettle 配货设置
     * @return 结果
     */
    @Override
    public int insertDistributionSettle(DistributionSettle distributionSettle) {
        return distributionSettleMapper.insertDistributionSettle(distributionSettle);
    }

    @Transactional
    @Override
    public int insertDistributionSettleBatch(List<DistributionSettle> distributionSettleList) {
        return StreamUtil.of(distributionSettleList)
                .mapToInt(this::insertDistributionSettle)
                .sum();
    }

    /**
     * 修改配货设置
     *
     * @param distributionSettle 配货设置
     * @return 结果
     */
    @Override
    public int updateDistributionSettle(DistributionSettle distributionSettle) {
        return distributionSettleMapper.updateDistributionSettle(distributionSettle);
    }

    @Transactional
    @Override
    public int updateDistributionSettleBatch(List<DistributionSettle> distributionSettleList) {
        return StreamUtil.of(distributionSettleList)
                .mapToInt(this::updateDistributionSettle)
                .sum();
    }

    /**
     * 批量删除配货设置
     *
     * @param ids 需要删除的配货设置主键
     * @return 结果
     */
    @Override
    public int deleteDistributionSettleByIds(Long[] ids) {
        return distributionSettleMapper.deleteDistributionSettleByIds(ids);
    }

    /**
     * 删除配货设置信息
     *
     * @param id 配货设置主键
     * @return 结果
     */
    @Override
    public int deleteDistributionSettleById(Long id) {
        return distributionSettleMapper.deleteDistributionSettleById(id);
    }
}
