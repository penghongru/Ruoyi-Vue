package com.ruoyi.business.basic.service.impl;

import java.util.List;

import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsMaterialConfigMapper;
import com.ruoyi.business.basic.domain.BsMaterialConfig;
import com.ruoyi.business.basic.service.IBsMaterialConfigService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 物料配置Service业务层处理
 *
 * @author hongru
 * @date 2025-04-24
 */
@Service
public class BsMaterialConfigServiceImpl implements IBsMaterialConfigService {
    @Resource
    private BsMaterialConfigMapper bsMaterialConfigMapper;
    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询物料配置
     *
     * @param id 物料配置主键
     * @return 物料配置
     */
    @Override
    public BsMaterialConfig selectBsMaterialConfigById(Long id) {
        return bsMaterialConfigMapper.selectBsMaterialConfigById(id);
    }

    /**
     * 查询物料配置列表
     *
     * @param bsMaterialConfig 物料配置
     * @return 物料配置
     */
    @Override
    public List<BsMaterialConfig> selectBsMaterialConfigList(BsMaterialConfig bsMaterialConfig) {
        return bsMaterialConfigMapper.selectBsMaterialConfigList(bsMaterialConfig);
    }

    /**
     * 根据ID数组查询物料配置列表
     *
     * @param ids 物料配置主键数组
     * @return 物料配置集合
     */
    @Override
    public List<BsMaterialConfig> selectBsMaterialConfigByIds(Long[] ids) {
        return bsMaterialConfigMapper.selectBsMaterialConfigByIds(ids);
    }

    /**
     * 新增物料配置
     *
     * @param bsMaterialConfig 物料配置
     * @return 结果
     */
    @Override
    public int insertBsMaterialConfig(BsMaterialConfig bsMaterialConfig) {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        bsMaterialConfig.setCustomerId(customerId);
        bsMaterialConfig.setAgentId(agentId);
        bsMaterialConfig.setCode(Seq.getId());
        return bsMaterialConfigMapper.insertBsMaterialConfig(bsMaterialConfig);
    }

    @Transactional
    @Override
    public int insertBsMaterialConfigBatch(List<BsMaterialConfig> bsMaterialConfigList) {
        if (bsMaterialConfigList == null || bsMaterialConfigList.isEmpty()) {
            return 0;
        }

        // 统一处理 belong 信息和生成 code
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        // 为每个物料配置设置统一的 belong 信息和生成唯一 code
        // 批量插入时，为避免Seq.getId()在短时间内生成重复code，使用UUID确保唯一性
        for (BsMaterialConfig config : bsMaterialConfigList) {
            config.setCustomerId(customerId);
            config.setAgentId(agentId);

            // 批量插入时使用UUID确保code的绝对唯一性
            // 格式：时间戳 + 简化UUID（8位）
            String timePrefix = com.ruoyi.common.utils.DateUtils.dateTimeNow();
            String uuidSuffix = IdUtils.fastSimpleUUID().substring(0, 8).toUpperCase();
            config.setCode(timePrefix + uuidSuffix);
        }

        // 分批处理，避免SQL过长，每批最多500条记录
        int batchSize = 500;
        int totalInserted = 0;

        for (int i = 0; i < bsMaterialConfigList.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, bsMaterialConfigList.size());
            List<BsMaterialConfig> batch = bsMaterialConfigList.subList(i, endIndex);
            totalInserted += bsMaterialConfigMapper.insertBsMaterialConfigBatch(batch);
        }

        return totalInserted;
    }

    /**
     * 修改物料配置
     *
     * @param bsMaterialConfig 物料配置
     * @return 结果
     */
    @Override
    public int updateBsMaterialConfig(BsMaterialConfig bsMaterialConfig) {
        return bsMaterialConfigMapper.updateBsMaterialConfig(bsMaterialConfig);
    }

    @Transactional
    @Override
    public int updateBsMaterialConfigBatch(List<BsMaterialConfig> bsMaterialConfigList) {
        return StreamUtil.of(bsMaterialConfigList)
                .mapToInt(this::updateBsMaterialConfig)
                .sum();
    }

    /**
     * 批量删除物料配置
     *
     * @param ids 需要删除的物料配置主键
     * @return 结果
     */
    @Override
    public int deleteBsMaterialConfigByIds(Long[] ids) {
        return bsMaterialConfigMapper.deleteBsMaterialConfigByIds(ids);
    }

    /**
     * 删除物料配置信息
     *
     * @param id 物料配置主键
     * @return 结果
     */
    @Override
    public int deleteBsMaterialConfigById(Long id) {
        return bsMaterialConfigMapper.deleteBsMaterialConfigById(id);
    }
}
