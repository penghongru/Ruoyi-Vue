package com.ruoyi.distribution.mapper;

import java.util.List;

import com.ruoyi.distribution.domain.Distribution;

/**
 * 配货Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface DistributionMapper {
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
     * 修改配货
     *
     * @param distribution 配货
     * @return 结果
     */
    int updateDistribution(Distribution distribution);

    /**
     * 删除配货
     *
     * @param id 配货主键
     * @return 结果
     */
    int deleteDistributionById(Long id);

    /**
     * 批量删除配货
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteDistributionByIds(Long[] ids);
}
