package com.ruoyi.business.basic.service.impl;

import java.util.*;
import java.util.stream.Collectors;

import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.exception.ServiceException;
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
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 物料配置Service业务层处理
 *
 * @author hongru
 * @date 2025-04-24
 */
@Service
public class BsMaterialConfigServiceImpl implements IBsMaterialConfigService {
    private static final Logger logger = LoggerFactory.getLogger(BsMaterialConfigServiceImpl.class);

    @Resource
    private BsMaterialConfigMapper bsMaterialConfigMapper;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private SqlSessionFactory sqlSessionFactory;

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

        // 如果用户没有填写编码，则自动生成
        if (StringUtils.isEmpty(bsMaterialConfig.getCode())) {
            bsMaterialConfig.setCode(Seq.getId());
        } else {
            // 如果用户填写了编码，检查编码是否已存在
            BsMaterialConfig query = new BsMaterialConfig();
            query.setCode(bsMaterialConfig.getCode());
            List<BsMaterialConfig> existingList = bsMaterialConfigMapper.selectBsMaterialConfigList(query);
            if (existingList != null && !existingList.isEmpty()) {
                throw new ServiceException("物料配置编号【" + bsMaterialConfig.getCode() + "】已存在，请使用其他编号");
            }
        }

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

    /**
     * 批量导入物料配置数据（完整版，支持更新已存在数据）
     *
     * @param materialConfigList 物料配置数据列表
     * @param isUpdateSupport 是否更新已存在的物料配置数据
     * @return 结果
     */
    @Override
    @Transactional
    public String importMaterialConfigBatch(List<BsMaterialConfig> materialConfigList, Boolean isUpdateSupport) {
        if (materialConfigList == null || materialConfigList.isEmpty()) {
            return "导入数据为空";
        }

        long startTime = System.currentTimeMillis();

        // 1. Excel内部去重：对于编码重复的数据，只保留第一个
        List<BsMaterialConfig> deduplicatedList = deduplicateByCode(materialConfigList);
        int duplicateCount = materialConfigList.size() - deduplicatedList.size();

        // 2. 统一处理归属信息和基础字段
        setBasicFields(deduplicatedList);

        // 3. 处理与数据库中已有数据的关系（新增或更新）
        ProcessResult processResult = processExistingData(deduplicatedList, isUpdateSupport);

        // 4. 数据验证
        List<BsMaterialConfig> validInsertList = new ArrayList<>();
        List<BsMaterialConfig> validUpdateList = new ArrayList<>();
        List<String> validationErrors = new ArrayList<>();

        // 验证新增数据
        for (int i = 0; i < processResult.insertList.size(); i++) {
            BsMaterialConfig config = processResult.insertList.get(i);
            List<String> errors = validateMaterialConfig(config, i + 1);
            if (errors.isEmpty()) {
                validInsertList.add(config);
            } else {
                validationErrors.addAll(errors);
            }
        }

        // 验证更新数据
        for (int i = 0; i < processResult.updateList.size(); i++) {
            BsMaterialConfig config = processResult.updateList.get(i);
            List<String> errors = validateMaterialConfig(config, i + 1);
            if (errors.isEmpty()) {
                validUpdateList.add(config);
            } else {
                validationErrors.addAll(errors);
            }
        }

        // 5. 分批处理，避免SQL过长
        int totalInserted = 0;
        int totalUpdated = 0;
        if (!validInsertList.isEmpty()) {
            totalInserted = batchInsertMaterialConfigs(validInsertList);
        }
        if (!validUpdateList.isEmpty()) {
            totalUpdated = batchUpdateMaterialConfigs(validUpdateList);
        }

        // 6. 构建返回消息
        long endTime = System.currentTimeMillis();
        return buildResultMessage(materialConfigList.size(), duplicateCount, processResult.ignoredCount,
                                validationErrors.size(), totalInserted, totalUpdated, endTime - startTime, validationErrors);
    }

    /**
     * 处理结果内部类
     */
    private static class ProcessResult {
        List<BsMaterialConfig> insertList = new ArrayList<>();
        List<BsMaterialConfig> updateList = new ArrayList<>();
        int ignoredCount = 0;
    }

    /**
     * 设置基础字段信息
     */
    private void setBasicFields(List<BsMaterialConfig> configList) {
        // 统一处理 belong 信息
        Long customerId = null;
        String customerName = null;
        Long agentId = null;
        String agentName = null;

        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
            customerName = belong.getEndCustomer().getName();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
            agentName = belong.getAgent().getName();
        }

        String operName = SecurityUtils.getUsername();
        Date currentTime = new Date();

        for (BsMaterialConfig config : configList) {
            config.setCustomerId(customerId);
            config.setCustomerName(customerName);
            config.setAgentId(agentId);
            config.setAgentName(agentName);
            config.setCreateBy(operName);
            config.setUpdateBy(operName);
            config.setCreateTime(currentTime);
            config.setUpdateTime(currentTime);
            config.setDelFlag("0");
        }
    }

    /**
     * 处理与数据库中已有数据的关系
     */
    private ProcessResult processExistingData(List<BsMaterialConfig> configList, Boolean isUpdateSupport) {
        ProcessResult result = new ProcessResult();

        // 获取所有编码
        List<String> codes = new ArrayList<>();
        for (BsMaterialConfig config : configList) {
            if (StringUtils.isNotEmpty(config.getCode())) {
                codes.add(config.getCode());
            }
        }

        // 查询数据库中已存在的物料配置
        Map<String, BsMaterialConfig> existingConfigMap = new HashMap<>();
        if (!codes.isEmpty()) {
            List<BsMaterialConfig> existingConfigs = bsMaterialConfigMapper.selectBsMaterialConfigByCodes(codes);
            for (BsMaterialConfig existing : existingConfigs) {
                existingConfigMap.put(existing.getCode(), existing);
            }
        }

        // 分类处理
        for (BsMaterialConfig config : configList) {
            String code = config.getCode();

            // 空编码的数据不参与编码相关判断，直接进入新增列表
            if (StringUtils.isEmpty(code)) {
                result.insertList.add(config);
                continue;
            }

            BsMaterialConfig existingConfig = existingConfigMap.get(code);

            if (existingConfig == null) {
                // 不存在，新增
                result.insertList.add(config);
            } else if (Boolean.TRUE.equals(isUpdateSupport)) {
                // 存在且支持更新
                config.setId(existingConfig.getId());
                // 保持原有的归属信息
                config.setCustomerId(existingConfig.getCustomerId());
                config.setCustomerName(existingConfig.getCustomerName());
                config.setAgentId(existingConfig.getAgentId());
                config.setAgentName(existingConfig.getAgentName());
                result.updateList.add(config);
            } else {
                // 存在但不支持更新，忽略
                result.ignoredCount++;
            }
        }

        return result;
    }

    /**
     * 验证物料配置数据
     */
    private List<String> validateMaterialConfig(BsMaterialConfig config, int rowNum) {
        List<String> errors = new ArrayList<>();

        // 物料名称允许为空，不进行验证
        // if (StringUtils.isEmpty(config.getName())) {
        //     errors.add("第" + rowNum + "行：物料名称不能为空");
        // }

        if (config.getPrice() == null) {
            errors.add("第" + rowNum + "行：物料价格不能为空");
        } else if (config.getPrice().doubleValue() < 0) {
            errors.add("第" + rowNum + "行：物料价格不能为负数");
        }

        return errors;
    }

    /**
     * 分批插入物料配置数据
     */
    private int batchInsertMaterialConfigs(List<BsMaterialConfig> configList) {
        // 为空编码的数据生成编码
        for (BsMaterialConfig config : configList) {
            if (StringUtils.isEmpty(config.getCode())) {
                String timePrefix = DateUtils.dateTimeNow();
                String uuidSuffix = IdUtils.fastSimpleUUID().substring(0, 6).toUpperCase();
                config.setCode("MAT" + timePrefix + uuidSuffix);
            }
        }

        int batchSize = 500;
        int totalInserted = 0;

        for (int i = 0; i < configList.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, configList.size());
            List<BsMaterialConfig> batch = configList.subList(i, endIndex);
            totalInserted += bsMaterialConfigMapper.insertBsMaterialConfigBatch(batch);
        }

        return totalInserted;
    }

    /**
     * 分批更新物料配置数据 - 使用MyBatis BatchExecutor
     */
    private int batchUpdateMaterialConfigs(List<BsMaterialConfig> configList) {
        if (configList.isEmpty()) {
            return 0;
        }

        int totalUpdated = 0;
        SqlSession batchSqlSession = null;

        try {
            // 创建批量执行的SqlSession
            batchSqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
            BsMaterialConfigMapper batchMapper = batchSqlSession.getMapper(BsMaterialConfigMapper.class);

            // 分批处理，每批500条
            int batchSize = 500;
            for (int i = 0; i < configList.size(); i += batchSize) {
                int endIndex = Math.min(i + batchSize, configList.size());
                List<BsMaterialConfig> batch = configList.subList(i, endIndex);

                // 批量执行更新
                for (BsMaterialConfig config : batch) {
                    batchMapper.updateBsMaterialConfig(config);
                }

                // 执行批量操作
                batchSqlSession.flushStatements();
                totalUpdated += batch.size();
            }

            // 提交事务
            batchSqlSession.commit();

        } catch (Exception e) {
            logger.error("批量更新物料配置失败: {}", e.getMessage(), e);
            if (batchSqlSession != null) {
                batchSqlSession.rollback();
            }
            throw new RuntimeException("批量更新失败: " + e.getMessage());
        } finally {
            if (batchSqlSession != null) {
                batchSqlSession.close();
            }
        }

        return totalUpdated;
    }

    /**
     * 构建结果消息
     */
    private String buildResultMessage(int totalCount, int duplicateCount, int ignoredCount,
                                    int validationErrorCount, int insertedCount, int updatedCount,
                                    long timeMs, List<String> validationErrors) {
        StringBuilder result = new StringBuilder();

        // 主要结果
        result.append("导入完成！总计处理 ").append(totalCount).append(" 条数据");

        if (insertedCount > 0) {
            result.append("，新增 ").append(insertedCount).append(" 条");
        }

        if (updatedCount > 0) {
            result.append("，更新 ").append(updatedCount).append(" 条");
        }

        if (duplicateCount > 0) {
            result.append("，跳过Excel内部重复 ").append(duplicateCount).append(" 条");
        }

        if (ignoredCount > 0) {
            result.append("，忽略已存在数据 ").append(ignoredCount).append(" 条");
        }

        if (validationErrorCount > 0) {
            result.append("，数据验证失败 ").append(validationErrorCount).append(" 条");
        }

        result.append("，耗时 ").append(timeMs).append(" 毫秒");

        // 详细错误信息
        if (!validationErrors.isEmpty()) {
            result.append("<br/><br/>数据验证错误详情：");
            for (String error : validationErrors) {
                result.append("<br/>").append(error);
            }
        }

        return result.toString();
    }
}
