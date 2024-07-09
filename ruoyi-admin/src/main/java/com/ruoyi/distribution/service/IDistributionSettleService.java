package com.ruoyi.distribution.service;

import java.util.List;

import com.ruoyi.distribution.domain.DistributionSettle;

/**
 * 配货设置Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IDistributionSettleService {
    /**
     * 查询配货设置
     *
     * @param id 配货设置主键
     * @return 配货设置
     */
    DistributionSettle selectDistributionSettleById(Long id);

    /**
     * 查询配货设置列表
     *
     * @param distributionSettle 配货设置
     * @return 配货设置集合
     */
    List<DistributionSettle> selectDistributionSettleList(DistributionSettle distributionSettle);

    /**
     * 新增配货设置
     *
     * @param distributionSettle 配货设置
     * @return 结果
     */
    int insertDistributionSettle(DistributionSettle distributionSettle);

    /**
     * 批量新增配货设置
     *
     * @param distributionSettleList 配货设置集合
     * @return 结果
     */
    int insertDistributionSettleBatch(List<DistributionSettle> distributionSettleList);

    /**
     * 修改配货设置
     *
     * @param distributionSettle 配货设置
     * @return 结果
     */
    int updateDistributionSettle(DistributionSettle distributionSettle);

    /**
     * 批量修改配货设置
     *
     * @param distributionSettleList 配货设置集合
     * @return 结果
     */
    int updateDistributionSettleBatch(List<DistributionSettle> distributionSettleList);

    /**
     * 批量删除配货设置
     *
     * @param ids 需要删除的配货设置主键集合
     * @return 结果
     */
    int deleteDistributionSettleByIds(Long[] ids);

    /**
     * 删除配货设置信息
     *
     * @param id 配货设置主键
     * @return 结果
     */
    int deleteDistributionSettleById(Long id);
}
