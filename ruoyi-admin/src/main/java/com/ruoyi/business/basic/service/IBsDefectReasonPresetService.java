package com.ruoyi.business.basic.service;

import com.ruoyi.business.basic.domain.BsDefectReasonPreset;
import java.util.List;

/**
 * FQC不良原因预设项配置Service接口
 *
 * @author ruoyi
 * @date 2025-11-04
 */
public interface IBsDefectReasonPresetService {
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
    BsDefectReasonPreset selectByTenant(Long agentId, Long customerId);

    /**
     * 获取当前租户的预设项列表
     *
     * @return 预设项列表
     */
    List<String> getCurrentTenantPresetItems();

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
     * 保存或更新当前租户的预设项配置
     *
     * @param presetItems 预设项列表
     * @return 结果
     */
    int saveOrUpdateCurrentTenantPreset(List<String> presetItems);

    /**
     * 删除FQC不良原因预设项配置
     *
     * @param id FQC不良原因预设项配置主键
     * @return 结果
     */
    int deleteBsDefectReasonPresetById(Long id);
}

