package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.QualityMapper;
import com.ruoyi.business.domain.Quality;
import com.ruoyi.business.service.IQualityService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 质量Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class QualityServiceImpl implements IQualityService {
    @Resource
    private QualityMapper qualityMapper;

    /**
     * 查询质量
     * 
     * @param qualityId 质量主键
     * @return 质量
     */
    @Override
    public Quality selectQualityByQualityId(Long qualityId) {
        return qualityMapper.selectQualityByQualityId(qualityId);
    }

    /**
     * 查询质量列表
     * 
     * @param quality 质量
     * @return 质量
     */
    @Override
    public List<Quality> selectQualityList(Quality quality) {
        return qualityMapper.selectQualityList(quality);
    }

    /**
     * 新增质量
     * 
     * @param quality 质量
     * @return 结果
     */
    @Override
    public int insertQuality(Quality quality) {
        return qualityMapper.insertQuality(quality);
    }

    @Transactional
    @Override
    public int insertQualityBatch(List<Quality> qualityList) {
        return StreamUtil.of(qualityList)
                .mapToInt(this::insertQuality)
                .sum();
    }

    /**
     * 修改质量
     * 
     * @param quality 质量
     * @return 结果
     */
    @Override
    public int updateQuality(Quality quality) {
        return qualityMapper.updateQuality(quality);
    }

    @Transactional
    @Override
    public int updateQualityBatch(List<Quality> qualityList) {
        return StreamUtil.of(qualityList)
                .mapToInt(this::updateQuality)
                .sum();
    }

    /**
     * 批量删除质量
     * 
     * @param qualityIds 需要删除的质量主键
     * @return 结果
     */
    @Override
    public int deleteQualityByQualityIds(Long[] qualityIds) {
        return qualityMapper.deleteQualityByQualityIds(qualityIds);
    }

    /**
     * 删除质量信息
     * 
     * @param qualityId 质量主键
     * @return 结果
     */
    @Override
    public int deleteQualityByQualityId(Long qualityId) {
        return qualityMapper.deleteQualityByQualityId(qualityId);
    }
}
