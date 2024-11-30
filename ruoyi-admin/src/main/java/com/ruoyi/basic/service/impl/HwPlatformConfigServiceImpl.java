package com.ruoyi.basic.service.impl;

import com.ruoyi.basic.domain.HwPlatformConfig;
import com.ruoyi.basic.mapper.HwPlatformConfigMapper;
import com.ruoyi.basic.service.IHwPlatformConfigService;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 平台配置Service业务层处理
 *
 * @author hongru
 * @date 2024-09-23
 */
@Service
public class HwPlatformConfigServiceImpl implements IHwPlatformConfigService {
    @Resource
    private HwPlatformConfigMapper hwPlatformConfigMapper;

    /**
     * 查询平台配置
     *
     * @param id 平台配置主键
     * @return 平台配置
     */
    @Override
    public HwPlatformConfig selectHwPlatformConfigById(Long id) {
        return hwPlatformConfigMapper.selectHwPlatformConfigById(id);
    }

    /**
     * 查询平台配置列表
     *
     * @param hwPlatformConfig 平台配置
     * @return 平台配置
     */
    @Override
    public List<HwPlatformConfig> selectHwPlatformConfigList(HwPlatformConfig hwPlatformConfig) {
        return hwPlatformConfigMapper.selectHwPlatformConfigList(hwPlatformConfig);
    }

    /**
     * 新增平台配置
     *
     * @param hwPlatformConfig 平台配置
     * @return 结果
     */
    @Override
    public int insertHwPlatformConfig(HwPlatformConfig hwPlatformConfig) {
        return hwPlatformConfigMapper.insertHwPlatformConfig(hwPlatformConfig);
    }

    @Transactional
    @Override
    public int insertHwPlatformConfigBatch(List<HwPlatformConfig> hwPlatformConfigList) {
        return StreamUtil.of(hwPlatformConfigList)
                .mapToInt(this::insertHwPlatformConfig)
                .sum();
    }

    /**
     * 修改平台配置
     *
     * @param hwPlatformConfig 平台配置
     * @return 结果
     */
    @Override
    public int updateHwPlatformConfig(HwPlatformConfig hwPlatformConfig) {
        return hwPlatformConfigMapper.updateHwPlatformConfig(hwPlatformConfig);
    }

    @Transactional
    @Override
    public int updateHwPlatformConfigBatch(List<HwPlatformConfig> hwPlatformConfigList) {
        return StreamUtil.of(hwPlatformConfigList)
                .mapToInt(this::updateHwPlatformConfig)
                .sum();
    }

    /**
     * 批量删除平台配置
     *
     * @param ids 需要删除的平台配置主键
     * @return 结果
     */
    @Override
    public int deleteHwPlatformConfigByIds(Long[] ids) {
        return hwPlatformConfigMapper.deleteHwPlatformConfigByIds(ids);
    }

    /**
     * 删除平台配置信息
     *
     * @param id 平台配置主键
     * @return 结果
     */
    @Override
    public int deleteHwPlatformConfigById(Long id) {
        return hwPlatformConfigMapper.deleteHwPlatformConfigById(id);
    }

    @Transactional
    @Override
    public int selectDefaultPlatform(Long id) {
        hwPlatformConfigMapper.unDefaultAll();
        HwPlatformConfig hwPlatformConfig = hwPlatformConfigMapper.selectHwPlatformConfigById(id);
        hwPlatformConfig.setDefFlag("1");
        return hwPlatformConfigMapper.updateHwPlatformConfig(hwPlatformConfig);
    }

    @Override
    public HwPlatformConfig getDefaultPlatformConfig(String userId) {
        return hwPlatformConfigMapper.getDefaultPlatformConfig(userId);
    }

    @Override
    public Long getCurrentPlatformId() {
        return getDefaultPlatformConfig(SecurityUtils.getUserId().toString()).getId();
    }

}
