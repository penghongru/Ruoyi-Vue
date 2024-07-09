package com.ruoyi.distribution.mapper;

import java.util.List;

import com.ruoyi.distribution.domain.DistributionSettle;

/**
 * 配货设置Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface DistributionSettleMapper {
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
     * 修改配货设置
     *
     * @param distributionSettle 配货设置
     * @return 结果
     */
    int updateDistributionSettle(DistributionSettle distributionSettle);

    /**
     * 删除配货设置
     *
     * @param id 配货设置主键
     * @return 结果
     */
    int deleteDistributionSettleById(Long id);

    /**
     * 批量删除配货设置
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDistributionSettleByIds(Long[] ids);
}
