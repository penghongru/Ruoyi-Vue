package com.ruoyi.business.basic.mapper;

import com.ruoyi.business.basic.domain.BsDefectReasonPreset;
import org.apache.ibatis.annotations.Param;

/**
 * FQC不良原因预设项配置Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-04
 */
public interface BsDefectReasonPresetMapper {
    /**
     * 查询FQC不良原因预设项配置
     *
     * @param id FQC不良原因预设项配置主键
     * @return FQC不良原因预设项配置
     */
    BsDefectReasonPreset selectBsDefectReasonPresetById(Long id);

    /**
     * 根据租户信息查询预设项配置
     *
     * @param agentId 渠道伙伴ID
     * @param customerId 终端用户ID
     * @return FQC不良原因预设项配置
     */
    BsDefectReasonPreset selectByTenant(@Param("agentId") Long agentId, @Param("customerId") Long customerId);

    /**
     * 新增FQC不良原因预设项配置
     *
     * @param bsDefectReasonPreset FQC不良原因预设项配置
     * @return 结果
     */
    int insertBsDefectReasonPreset(BsDefectReasonPreset bsDefectReasonPreset);

    /**
     * 修改FQC不良原因预设项配置
     *
     * @param bsDefectReasonPreset FQC不良原因预设项配置
     * @return 结果
     */
    int updateBsDefectReasonPreset(BsDefectReasonPreset bsDefectReasonPreset);

    /**
     * 删除FQC不良原因预设项配置
     *
     * @param id FQC不良原因预设项配置主键
     * @return 结果
     */
    int deleteBsDefectReasonPresetById(Long id);
}

