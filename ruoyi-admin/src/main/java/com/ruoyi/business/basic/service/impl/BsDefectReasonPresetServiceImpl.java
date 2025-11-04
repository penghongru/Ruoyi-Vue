package com.ruoyi.business.basic.service.impl;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.business.basic.domain.BsDefectReasonPreset;
import com.ruoyi.business.basic.mapper.BsDefectReasonPresetMapper;
import com.ruoyi.business.basic.service.IBsDefectReasonPresetService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * FQC不良原因预设项配置Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-04
 */
@Service
public class BsDefectReasonPresetServiceImpl implements IBsDefectReasonPresetService {
    @Resource
    private BsDefectReasonPresetMapper bsDefectReasonPresetMapper;

    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询FQC不良原因预设项配置
     *
     * @param id FQC不良原因预设项配置主键
     * @return FQC不良原因预设项配置
     */
    @Override
    public BsDefectReasonPreset selectBsDefectReasonPresetById(Long id) {
        return bsDefectReasonPresetMapper.selectBsDefectReasonPresetById(id);
    }

    /**
     * 根据租户信息查询预设项配置
     *
     * @param agentId 渠道伙伴ID
     * @param customerId 终端用户ID
     * @return FQC不良原因预设项配置
     */
    @Override
    public BsDefectReasonPreset selectByTenant(Long agentId, Long customerId) {
        return bsDefectReasonPresetMapper.selectByTenant(agentId, customerId);
    }

    /**
     * 获取当前租户的预设项列表
     *
     * @return 预设项列表
     */
    @Override
    public List<String> getCurrentTenantPresetItems() {
        Belong belong = belongUtil.getBelong();
        Long agentId = null;
        Long customerId = null;

        if (BelongType.AGENT.equals(belong.getBelongType()) && belong.getAgent() != null) {
            agentId = belong.getAgent().getId();
        } else if (BelongType.END_CUSTOMER.equals(belong.getBelongType()) && belong.getEndCustomer() != null) {
            customerId = belong.getEndCustomer().getId();
        }

        BsDefectReasonPreset preset = bsDefectReasonPresetMapper.selectByTenant(agentId, customerId);

        if (preset != null && preset.getPresetItems() != null && !preset.getPresetItems().isEmpty()) {
            try {
                return JSON.parseArray(preset.getPresetItems(), String.class);
            } catch (Exception e) {
                // JSON解析失败，返回空列表
                return new ArrayList<>();
            }
        }

        // 返回默认预设项
        List<String> defaultItems = new ArrayList<>();
        defaultItems.add("材料缺陷");
        defaultItems.add("工艺问题");
        defaultItems.add("设备故障");
        defaultItems.add("人为失误");
        defaultItems.add("其他");
        return defaultItems;
    }

    /**
     * 新增FQC不良原因预设项配置
     *
     * @param bsDefectReasonPreset FQC不良原因预设项配置
     * @return 结果
     */
    @Override
    public int insertBsDefectReasonPreset(BsDefectReasonPreset bsDefectReasonPreset) {
        String username = SecurityUtils.getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDefectReasonPreset.setCreateBy(username);
        bsDefectReasonPreset.setCreateTime(nowDate);
        bsDefectReasonPreset.setUpdateBy(username);
        bsDefectReasonPreset.setUpdateTime(nowDate);
        bsDefectReasonPreset.setDelFlag("0");
        return bsDefectReasonPresetMapper.insertBsDefectReasonPreset(bsDefectReasonPreset);
    }

    /**
     * 修改FQC不良原因预设项配置
     *
     * @param bsDefectReasonPreset FQC不良原因预设项配置
     * @return 结果
     */
    @Override
    public int updateBsDefectReasonPreset(BsDefectReasonPreset bsDefectReasonPreset) {
        String username = SecurityUtils.getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDefectReasonPreset.setUpdateBy(username);
        bsDefectReasonPreset.setUpdateTime(nowDate);
        return bsDefectReasonPresetMapper.updateBsDefectReasonPreset(bsDefectReasonPreset);
    }

    /**
     * 保存或更新当前租户的预设项配置
     *
     * @param presetItems 预设项列表
     * @return 结果
     */
    @Override
    public int saveOrUpdateCurrentTenantPreset(List<String> presetItems) {
        Belong belong = belongUtil.getBelong();
        Long agentId = null;
        Long customerId = null;

        if (BelongType.AGENT.equals(belong.getBelongType()) && belong.getAgent() != null) {
            agentId = belong.getAgent().getId();
        } else if (BelongType.END_CUSTOMER.equals(belong.getBelongType()) && belong.getEndCustomer() != null) {
            customerId = belong.getEndCustomer().getId();
        }

        // 将列表转换为JSON字符串
        String presetItemsJson = JSON.toJSONString(presetItems);

        // 查询是否已存在配置
        BsDefectReasonPreset existingPreset = bsDefectReasonPresetMapper.selectByTenant(agentId, customerId);

        if (existingPreset != null) {
            // 更新现有配置
            existingPreset.setPresetItems(presetItemsJson);
            return updateBsDefectReasonPreset(existingPreset);
        } else {
            // 新增配置
            BsDefectReasonPreset newPreset = new BsDefectReasonPreset();
            newPreset.setAgentId(agentId);
            newPreset.setCustomerId(customerId);
            newPreset.setPresetItems(presetItemsJson);
            return insertBsDefectReasonPreset(newPreset);
        }
    }

    /**
     * 删除FQC不良原因预设项配置
     *
     * @param id FQC不良原因预设项配置主键
     * @return 结果
     */
    @Override
    public int deleteBsDefectReasonPresetById(Long id) {
        return bsDefectReasonPresetMapper.deleteBsDefectReasonPresetById(id);
    }
}

