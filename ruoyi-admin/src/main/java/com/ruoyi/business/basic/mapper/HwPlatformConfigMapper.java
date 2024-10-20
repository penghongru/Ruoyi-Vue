package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.HwPlatformConfig;
import org.apache.ibatis.annotations.Param;

/**
 * 平台配置Mapper接口
 *
 * @author hongru
 * @date 2024-09-23
 */
public interface HwPlatformConfigMapper {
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
     * 修改平台配置
     *
     * @param hwPlatformConfig 平台配置
     * @return 结果
     */
    int updateHwPlatformConfig(HwPlatformConfig hwPlatformConfig);

    /**
     * 删除平台配置
     *
     * @param id 平台配置主键
     * @return 结果
     */
    int deleteHwPlatformConfigById(Long id);

    /**
     * 批量删除平台配置
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteHwPlatformConfigByIds(Long[] ids);

    int unDefaultAll();

    HwPlatformConfig getDefaultPlatformConfig(@Param("userId") String userId);
}
