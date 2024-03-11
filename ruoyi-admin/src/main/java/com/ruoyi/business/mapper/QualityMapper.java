package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Quality;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 质量Mapper接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface QualityMapper {
    /**
     * 查询质量
     *
     * @param qualityId 质量主键
     * @return 质量
     */
    Quality selectQualityByQualityId(Long qualityId);

    /**
     * 查询质量列表
     *
     * @param quality 质量
     * @return 质量集合
     */
    List<Quality> selectQualityList(Quality quality);

    /**
     * 新增质量
     *
     * @param quality 质量
     * @return 结果
     */
    int insertQuality(Quality quality);

    /**
     * 修改质量
     *
     * @param quality 质量
     * @return 结果
     */
    int updateQuality(Quality quality);

    /**
     * 删除质量
     *
     * @param qualityId 质量主键
     * @return 结果
     */
    int deleteQualityByQualityId(Long qualityId);

    /**
     * 批量删除质量
     *
     * @param qualityIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteQualityByQualityIds(Long[] qualityIds);

    List<Quality> selectQualityByContainerId(@Param("containerId") Long containerId);
}
