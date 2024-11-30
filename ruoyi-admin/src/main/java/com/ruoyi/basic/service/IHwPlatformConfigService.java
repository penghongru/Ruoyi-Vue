package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.HwPlatformConfig;

/**
 * 平台配置Service接口
 *
 * @author hongru
 * @date 2024-09-23
 */
public interface IHwPlatformConfigService {
    /**
     * 查询平台配置
     *
     * @param id 平台配置主键
     * @return 平台配置
     */
    HwPlatformConfig selectHwPlatformConfigById(Long id);

    /**
     * 查询平台配置列表
     *
     * @param hwPlatformConfig 平台配置
     * @return 平台配置集合
     */
    List<HwPlatformConfig> selectHwPlatformConfigList(HwPlatformConfig hwPlatformConfig);

    /**
     * 新增平台配置
     *
     * @param hwPlatformConfig 平台配置
     * @return 结果
     */
    int insertHwPlatformConfig(HwPlatformConfig hwPlatformConfig);

    /**
     * 批量新增平台配置
     *
     * @param hwPlatformConfigList 平台配置集合
     * @return 结果
     */
    int insertHwPlatformConfigBatch(List<HwPlatformConfig> hwPlatformConfigList);

    /**
     * 修改平台配置
     *
     * @param hwPlatformConfig 平台配置
     * @return 结果
     */
    int updateHwPlatformConfig(HwPlatformConfig hwPlatformConfig);

    /**
     * 批量修改平台配置
     *
     * @param hwPlatformConfigList 平台配置集合
     * @return 结果
     */
    int updateHwPlatformConfigBatch(List<HwPlatformConfig> hwPlatformConfigList);

    /**
     * 批量删除平台配置
     *
     * @param ids 需要删除的平台配置主键集合
     * @return 结果
     */
    int deleteHwPlatformConfigByIds(Long[] ids);

    /**
     * 删除平台配置信息
     *
     * @param id 平台配置主键
     * @return 结果
     */
    int deleteHwPlatformConfigById(Long id);

    int selectDefaultPlatform(Long id);

    HwPlatformConfig getDefaultPlatformConfig(String userId);
    Long getCurrentPlatformId();
}
