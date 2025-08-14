package com.ruoyi.business.basic.service.impl;

import java.util.List;

import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.utils.StringUtils;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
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

        // 1. 去重处理：对于编码重复的数据，只保留第一个
        List<BsMaterialConfig> deduplicatedList = deduplicateByCode(bsMaterialConfigList);

        // 2. 统一处理 belong 信息
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        // 3. 为每个物料配置设置 belong 信息和处理编码
        for (BsMaterialConfig config : deduplicatedList) {
            config.setCustomerId(customerId);
            config.setAgentId(agentId);

            // 如果用户没有填写编码，则自动生成
            if (StringUtils.isEmpty(config.getCode())) {
                // 批量插入时使用UUID确保code的绝对唯一性
                // 格式：时间戳 + 简化UUID（8位）
                String timePrefix = com.ruoyi.common.utils.DateUtils.dateTimeNow();
                String uuidSuffix = IdUtils.fastSimpleUUID().substring(0, 8).toUpperCase();
                config.setCode(timePrefix + uuidSuffix);
            }
        }

        // 4. 过滤掉与数据库中已有数据重复的记录
        List<BsMaterialConfig> finalList = filterExistingCodes(deduplicatedList);

        // 5. 分批处理，避免SQL过长，每批最多500条记录
        int batchSize = 500;
        int totalInserted = 0;

        for (int i = 0; i < finalList.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, finalList.size());
            List<BsMaterialConfig> batch = finalList.subList(i, endIndex);
            totalInserted += bsMaterialConfigMapper.insertBsMaterialConfigBatch(batch);
        }

        return totalInserted;
    }

    /**
     * 对导入数据按编码去重，保留第一个
     *
     * @param bsMaterialConfigList 物料配置列表
     * @return 去重后的列表
     */
    private List<BsMaterialConfig> deduplicateByCode(List<BsMaterialConfig> bsMaterialConfigList) {
        Set<String> seenCodes = new HashSet<>();
        List<BsMaterialConfig> deduplicatedList = new ArrayList<>();

        for (BsMaterialConfig config : bsMaterialConfigList) {
            String code = config.getCode();

            // 对于有编码的记录，检查是否重复
            if (StringUtils.isNotEmpty(code)) {
                if (seenCodes.add(code)) {
                    // 第一次出现，保留
                    deduplicatedList.add(config);
                }
                // 重复的直接忽略
            } else {
                // 没有编码的记录都保留（后续会自动生成唯一编码）
                deduplicatedList.add(config);
            }
        }

        return deduplicatedList;
    }

    /**
     * 过滤掉与数据库中已有数据重复编码的记录
     *
     * @param bsMaterialConfigList 物料配置列表
     * @return 过滤后的列表
     */
    private List<BsMaterialConfig> filterExistingCodes(List<BsMaterialConfig> bsMaterialConfigList) {
        List<String> codes = new ArrayList<>();
        for (BsMaterialConfig config : bsMaterialConfigList) {
            if (StringUtils.isNotEmpty(config.getCode())) {
                codes.add(config.getCode());
            }
        }

        if (codes.isEmpty()) {
            return bsMaterialConfigList;
        }

        // 查询数据库中已存在的编码
        List<BsMaterialConfig> existingConfigs = bsMaterialConfigMapper.selectBsMaterialConfigByCodes(codes);
        Set<String> existingCodes = new HashSet<>();
        for (BsMaterialConfig existing : existingConfigs) {
            existingCodes.add(existing.getCode());
        }

        // 过滤掉重复的编码
        List<BsMaterialConfig> filteredList = new ArrayList<>();
        for (BsMaterialConfig config : bsMaterialConfigList) {
            if (StringUtils.isEmpty(config.getCode()) || !existingCodes.contains(config.getCode())) {
                filteredList.add(config);
            }
        }

        return filteredList;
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
