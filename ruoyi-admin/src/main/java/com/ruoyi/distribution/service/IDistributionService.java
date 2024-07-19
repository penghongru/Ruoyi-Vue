package com.ruoyi.distribution.service;

import com.ruoyi.distribution.domain.Distribution;

import java.util.List;

/**
 * 配货Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IDistributionService {
    /**
     * 查询配货
     *
     * @param id 配货主键
     * @return 配货
     */
    Distribution selectDistributionById(Long id);

    /**
     * 查询配货列表
     *
     * @param distribution 配货
     * @return 配货集合
     */
    List<Distribution> selectDistributionList(Distribution distribution);

    /**
     * 新增配货
     *
     * @param distribution 配货
     * @return 结果
     */
    int insertDistribution(Distribution distribution);

    /**
     * 批量新增配货
     *
     * @param distributionList 配货集合
     * @return 结果
     */
    int insertDistributionBatch(List<Distribution> distributionList);

    /**
     * 修改配货
     *
     * @param distribution 配货
     * @return 结果
     */
    int updateDistribution(Distribution distribution);

    /**
     * 批量修改配货
     *
     * @param distributionList 配货集合
     * @return 结果
     */
    int updateDistributionBatch(List<Distribution> distributionList);

    /**
     * 批量删除配货
     *
     * @param ids 需要删除的配货主键集合
     * @return 结果
     */
    int deleteDistributionByIds(Long[] ids);

    /**
     * 删除配货信息
     *
     * @param id 配货主键
     * @return 结果
     */
    int deleteDistributionById(Long id);
}
