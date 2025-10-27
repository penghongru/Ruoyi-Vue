package com.ruoyi.business.basic.service.impl;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.business.basic.mapper.BsModuleApprovalConfigMapper;
import com.ruoyi.business.basic.domain.BsModuleApprovalConfig;
import com.ruoyi.business.basic.service.IBsModuleApprovalConfigService;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.Resource;

/**
 * 基础数据模块审批配置Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@Service
public class BsModuleApprovalConfigServiceImpl implements IBsModuleApprovalConfigService 
{
    private static final Logger log = LoggerFactory.getLogger(BsModuleApprovalConfigServiceImpl.class);

    @Resource
    private BsModuleApprovalConfigMapper bsModuleApprovalConfigMapper;
    
    @Resource
    private BelongUtil belongUtil;

    // 模块类型常量
    private static final String[] MODULE_TYPES = {
        "material_cost", "device_stop", "electricity_cost", "water_cost", "production_record", "dispatch_repair", "fqc_record"
    };

    private static final String[] MODULE_NAMES = {
        "物料损耗", "设备停机记录", "电耗", "水耗", "产值记录", "派工审批", "FQC不良"
    };

    /**
     * 查询基础数据模块审批配置
     * 
     * @param id 基础数据模块审批配置主键
     * @return 基础数据模块审批配置
     */
    @Override
    public BsModuleApprovalConfig selectBsModuleApprovalConfigById(Long id)
    {
        return bsModuleApprovalConfigMapper.selectBsModuleApprovalConfigById(id);
    }

    /**
     * 查询基础数据模块审批配置列表
     * 
     * @param bsModuleApprovalConfig 基础数据模块审批配置
     * @return 基础数据模块审批配置
     */
    @Override
    public List<BsModuleApprovalConfig> selectBsModuleApprovalConfigList(BsModuleApprovalConfig bsModuleApprovalConfig)
    {
        return bsModuleApprovalConfigMapper.selectBsModuleApprovalConfigList(bsModuleApprovalConfig);
    }

    /**
     * 新增基础数据模块审批配置
     * 
     * @param bsModuleApprovalConfig 基础数据模块审批配置
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBsModuleApprovalConfig(BsModuleApprovalConfig bsModuleApprovalConfig)
    {
        // 检查配置是否已存在
        if (bsModuleApprovalConfigMapper.checkConfigExists(bsModuleApprovalConfig) > 0) {
            throw new ServiceException("该租户的该模块配置已存在");
        }
        
        // 设置租户信息
        setTenantInfo(bsModuleApprovalConfig);
        
        bsModuleApprovalConfig.setCreateTime(DateUtils.getNowDate());
        bsModuleApprovalConfig.setCreateBy(SecurityUtils.getUsername());
        bsModuleApprovalConfig.setDelFlag("0");
        if (bsModuleApprovalConfig.getStatus() == null) {
            bsModuleApprovalConfig.setStatus("0");
        }
        
        return bsModuleApprovalConfigMapper.insertBsModuleApprovalConfig(bsModuleApprovalConfig);
    }

    /**
     * 修改基础数据模块审批配置
     * 
     * @param bsModuleApprovalConfig 基础数据模块审批配置
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBsModuleApprovalConfig(BsModuleApprovalConfig bsModuleApprovalConfig)
    {
        // 检查配置是否已存在（排除自己）
        if (bsModuleApprovalConfigMapper.checkConfigExists(bsModuleApprovalConfig) > 0) {
            throw new ServiceException("该租户的该模块配置已存在");
        }
        
        bsModuleApprovalConfig.setUpdateTime(DateUtils.getNowDate());
        bsModuleApprovalConfig.setUpdateBy(SecurityUtils.getUsername());
        return bsModuleApprovalConfigMapper.updateBsModuleApprovalConfig(bsModuleApprovalConfig);
    }

    /**
     * 批量删除基础数据模块审批配置
     * 
     * @param ids 需要删除的基础数据模块审批配置主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBsModuleApprovalConfigByIds(Long[] ids)
    {
        return bsModuleApprovalConfigMapper.deleteBsModuleApprovalConfigByIds(ids);
    }

    /**
     * 删除基础数据模块审批配置信息
     * 
     * @param id 基础数据模块审批配置主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBsModuleApprovalConfigById(Long id)
    {
        return bsModuleApprovalConfigMapper.deleteBsModuleApprovalConfigById(id);
    }

    /**
     * 根据租户和模块类型查询审批配置ID
     * 
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @param moduleType 模块类型
     * @return 审批配置ID
     */
    @Override
    public Long getApprovalIdByTenantAndModule(Long customerId, Long agentId, String moduleType)
    {
        try {
            return bsModuleApprovalConfigMapper.selectApprovalIdByTenantAndModule(customerId, agentId, moduleType);
        } catch (Exception e) {
            log.error("查询审批配置ID失败，customerId: {}, agentId: {}, moduleType: {}", customerId, agentId, moduleType, e);
            return null;
        }
    }

    /**
     * 根据租户和模块类型查询配置
     * 
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @param moduleType 模块类型
     * @return 配置信息
     */
    @Override
    public BsModuleApprovalConfig getConfigByTenantAndModule(Long customerId, Long agentId, String moduleType)
    {
        return bsModuleApprovalConfigMapper.selectConfigByTenantAndModule(customerId, agentId, moduleType);
    }

    /**
     * 获取当前租户的所有模块配置
     *
     * @return 配置列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<BsModuleApprovalConfig> getCurrentTenantConfigs()
    {
        BsModuleApprovalConfig queryConfig = new BsModuleApprovalConfig();
        setTenantInfo(queryConfig);

        // 添加日志,帮助调试
        log.info("查询模块配置 - customerId: {}, customerName: {}, agentId: {}, agentName: {}",
            queryConfig.getCustomerId(), null,
            queryConfig.getAgentId(), null);

        List<BsModuleApprovalConfig> existingConfigs = bsModuleApprovalConfigMapper.selectBsModuleApprovalConfigList(queryConfig);

        log.info("查询到的配置数量: {}", existingConfigs.size());

        // 如果没有配置，创建默认配置并保存到数据库
        if (existingConfigs.isEmpty()) {
            log.info("未找到配置,创建默认配置");
            existingConfigs = createAndSaveDefaultConfigs();
        } else {
            // 检查是否有缺失的模块配置，如果有则补充并保存
            log.info("找到配置,检查是否需要补充");
            existingConfigs = ensureAndSaveAllModuleConfigs(existingConfigs);
        }

        return existingConfigs;
    }

    /**
     * 批量保存或更新配置
     * 
     * @param configs 配置列表
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int batchSaveOrUpdateConfigs(List<BsModuleApprovalConfig> configs)
    {
        int result = 0;
        for (BsModuleApprovalConfig config : configs) {
            if (config.getId() != null) {
                result += updateBsModuleApprovalConfig(config);
            } else {
                result += insertBsModuleApprovalConfig(config);
            }
        }
        return result;
    }

    /**
     * 设置租户信息
     */
    private void setTenantInfo(BsModuleApprovalConfig config) {
        try {
            Belong belong = belongUtil.getBelong();
            if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
                config.setCustomerId(belong.getEndCustomer().getId());
            } else if (BelongType.AGENT.equals(belong.getBelongType())) {
                config.setAgentId(belong.getAgent().getId());
            }
        } catch (Exception e) {
            log.warn("获取租户信息失败", e);
        }
    }

    /**
     * 创建默认配置并保存到数据库
     */
    private List<BsModuleApprovalConfig> createAndSaveDefaultConfigs() {
        List<BsModuleApprovalConfig> configs = new ArrayList<>();
        String username = SecurityUtils.getUsername();

        for (int i = 0; i < MODULE_TYPES.length; i++) {
            BsModuleApprovalConfig config = new BsModuleApprovalConfig();
            setTenantInfo(config);
            config.setModuleType(MODULE_TYPES[i]);
            config.setModuleName(MODULE_NAMES[i]);
            config.setStatus("1"); // 默认停用，需要用户配置
            config.setCreateBy(username);
            config.setCreateTime(DateUtils.getNowDate());
            config.setDelFlag("0");

            // 保存到数据库
            try {
                bsModuleApprovalConfigMapper.insertBsModuleApprovalConfig(config);
                log.info("为租户创建默认模块配置: {}", MODULE_NAMES[i]);
            } catch (Exception e) {
                log.error("创建默认模块配置失败: {}", MODULE_NAMES[i], e);
            }

            configs.add(config);
        }

        return configs;
    }

    /**
     * 确保所有模块配置都存在，如果有缺失则补充并保存
     */
    private List<BsModuleApprovalConfig> ensureAndSaveAllModuleConfigs(List<BsModuleApprovalConfig> existingConfigs) {
        // 获取已存在的模块类型
        Set<String> existingTypes = existingConfigs.stream()
                .map(BsModuleApprovalConfig::getModuleType)
                .collect(Collectors.toSet());

        // 检查是否有缺失的模块类型
        List<BsModuleApprovalConfig> allConfigs = new ArrayList<>(existingConfigs);
        String username = SecurityUtils.getUsername();

        for (int i = 0; i < MODULE_TYPES.length; i++) {
            String moduleType = MODULE_TYPES[i];
            if (!existingTypes.contains(moduleType)) {
                // 创建缺失的配置
                BsModuleApprovalConfig config = new BsModuleApprovalConfig();
                setTenantInfo(config);
                config.setModuleType(moduleType);
                config.setModuleName(MODULE_NAMES[i]);
                config.setStatus("1"); // 默认停用，需要用户配置
                config.setCreateBy(username);
                config.setCreateTime(DateUtils.getNowDate());
                config.setDelFlag("0");

                // 保存到数据库
                try {
                    bsModuleApprovalConfigMapper.insertBsModuleApprovalConfig(config);
                    allConfigs.add(config);
                    log.info("为租户补充缺失的模块配置: {}", MODULE_NAMES[i]);
                } catch (Exception e) {
                    log.error("补充模块配置失败: {}", MODULE_NAMES[i], e);
                }
            }
        }

        return allConfigs;
    }

    /**
     * 根据审批配置ID查询关联的模块类型列表
     *
     * @param approvalId 审批配置ID
     * @return 模块类型列表
     */
    public List<String> getModuleTypesByApprovalId(Long approvalId)
    {
        BsModuleApprovalConfig queryConfig = new BsModuleApprovalConfig();
        queryConfig.setApprovalId(approvalId);
        setTenantInfo(queryConfig);

        List<BsModuleApprovalConfig> configs = bsModuleApprovalConfigMapper.selectBsModuleApprovalConfigList(queryConfig);
        return configs.stream()
                .map(BsModuleApprovalConfig::getModuleType)
                .collect(Collectors.toList());
    }

    /**
     * 更新模块与审批配置的关联关系
     *
     * @param approvalId 审批配置ID
     * @param approvalName 审批配置名称
     * @param moduleTypes 要关联的模块类型列表
     */
    public void updateModuleApprovalRelations(Long approvalId, String approvalName, List<String> moduleTypes)
    {
        if (moduleTypes == null) {
            return;
        }

        String username = SecurityUtils.getUsername();

        // 获取当前租户的所有模块配置
        List<BsModuleApprovalConfig> allConfigs = getCurrentTenantConfigs();

        for (BsModuleApprovalConfig config : allConfigs) {
            boolean shouldLink = moduleTypes.contains(config.getModuleType());
            boolean isLinked = approvalId.equals(config.getApprovalId());

            // 如果需要关联且当前未关联，或者不需要关联但当前已关联，则需要更新
            if (shouldLink && !isLinked) {
                // 关联到当前审批配置
                config.setApprovalId(approvalId);
                config.setApprovalName(approvalName);
                config.setUpdateBy(username);
                config.setUpdateTime(DateUtils.getNowDate());

                if (config.getId() != null) {
                    bsModuleApprovalConfigMapper.updateBsModuleApprovalConfig(config);
                } else {
                    bsModuleApprovalConfigMapper.insertBsModuleApprovalConfig(config);
                }

                log.info("模块 {} 关联到审批配置 {}", config.getModuleName(), approvalName);
            } else if (!shouldLink && isLinked) {
                // 取消关联
                config.setApprovalId(null);
                config.setApprovalName(null);
                config.setUpdateBy(username);
                config.setUpdateTime(DateUtils.getNowDate());

                if (config.getId() != null) {
                    bsModuleApprovalConfigMapper.updateBsModuleApprovalConfig(config);
                }

                log.info("模块 {} 取消关联审批配置 {}", config.getModuleName(), approvalName);
            }
        }
    }
}
