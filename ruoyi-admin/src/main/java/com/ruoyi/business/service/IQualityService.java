package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.Quality;

/**
 * 质量Service接口
 * 
 * @author hongru
 * @date 2024-03-12
 */
public interface IQualityService {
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
     * 批量新增质量
     *
     * @param qualityList 质量集合
     * @return 结果
     */
    int insertQualityBatch(List<Quality> qualityList);

    /**
     * 修改质量
     * 
     * @param quality 质量
     * @return 结果
     */
    int updateQuality(Quality quality);

    /**
     * 批量修改质量
     * 
     * @param qualityList 质量集合
     * @return 结果
     */
    int updateQualityBatch(List<Quality> qualityList);

    /**
     * 批量删除质量
     * 
     * @param qualityIds 需要删除的质量主键集合
     * @return 结果
     */
    int deleteQualityByQualityIds(Long[] qualityIds);

    /**
     * 删除质量信息
     * 
     * @param qualityId 质量主键
     * @return 结果
     */
    int deleteQualityByQualityId(Long qualityId);
}
