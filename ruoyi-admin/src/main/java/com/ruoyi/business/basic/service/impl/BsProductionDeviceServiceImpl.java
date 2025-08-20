package com.ruoyi.business.basic.service.impl;

import java.util.*;
import java.util.stream.Collectors;

import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.business.basic.mapper.BsProductionDeviceMapper;
import com.ruoyi.business.basic.domain.BsProductionDevice;
import com.ruoyi.business.basic.service.IBsProductionDeviceService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 生产设备Service业务层处理
 *
 * @author hongru
 * @date 2025-06-09
 */
@Service
public class BsProductionDeviceServiceImpl implements IBsProductionDeviceService {
    private static final Logger logger = LoggerFactory.getLogger(BsProductionDeviceServiceImpl.class);

    @Resource
    private BsProductionDeviceMapper bsProductionDeviceMapper;

    @Resource
    private BelongUtil belongUtil;
    @Resource
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询生产设备
     *
     * @param id 生产设备主键
     * @return 生产设备
     */
    @Override
    public BsProductionDevice selectBsProductionDeviceById(Long id) {
        return bsProductionDeviceMapper.selectBsProductionDeviceById(id);
    }

    /**
     * 查询生产设备列表
     *
     * @param bsProductionDevice 生产设备
     * @return 生产设备
     */
    @Override
    public List<BsProductionDevice> selectBsProductionDeviceList(BsProductionDevice bsProductionDevice) {
        return bsProductionDeviceMapper.selectBsProductionDeviceList(bsProductionDevice);
    }

    /**
     * 新增生产设备
     *
     * @param bsProductionDevice 生产设备
     * @return 结果
     */
    @Override
    public int insertBsProductionDevice(BsProductionDevice bsProductionDevice) {
        return bsProductionDeviceMapper.insertBsProductionDevice(bsProductionDevice);
    }

    @Transactional
    @Override
    public int insertBsProductionDeviceBatch(List<BsProductionDevice> bsProductionDeviceList) {
        if (bsProductionDeviceList == null || bsProductionDeviceList.isEmpty()) {
            return 0;
        }

        // 1. 去重处理：对于编码重复的数据，只保留第一个
        List<BsProductionDevice> deduplicatedList = deduplicateByCode(bsProductionDeviceList);

        // 2. 统一处理 belong 信息
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        // 3. 为每个生产设备设置 belong 信息和处理编码
        for (BsProductionDevice device : deduplicatedList) {
            device.setCustomerId(customerId);
            device.setAgentId(agentId);

            // 如果用户没有填写编码，则自动生成
            if (StringUtils.isEmpty(device.getCode())) {
                // 批量插入时使用UUID确保code的绝对唯一性
                // 格式：时间戳 + 简化UUID（8位）
                String timePrefix = com.ruoyi.common.utils.DateUtils.dateTimeNow();
                String uuidSuffix = IdUtils.fastSimpleUUID().substring(0, 8).toUpperCase();
                device.setCode(timePrefix + uuidSuffix);
            }
        }

        // 4. 过滤掉与数据库中已有数据重复的记录
        List<BsProductionDevice> finalList = filterExistingCodes(deduplicatedList);

        // 5. 分批处理，避免SQL过长，每批最多500条记录
        int batchSize = 500;
        int totalInserted = 0;

        for (int i = 0; i < finalList.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, finalList.size());
            List<BsProductionDevice> batch = finalList.subList(i, endIndex);
            totalInserted += bsProductionDeviceMapper.insertBsProductionDeviceBatch(batch);
        }

        return totalInserted;
    }

    /**
     * 对导入数据按编码去重，保留第一个
     *
     * @param bsProductionDeviceList 生产设备列表
     * @return 去重后的列表
     */
    private List<BsProductionDevice> deduplicateByCode(List<BsProductionDevice> bsProductionDeviceList) {
        Set<String> seenCodes = new HashSet<>();
        List<BsProductionDevice> deduplicatedList = new ArrayList<>();

        for (BsProductionDevice device : bsProductionDeviceList) {
            String code = device.getCode();

            // 对于有编码的记录，检查是否重复
            if (StringUtils.isNotEmpty(code)) {
                if (seenCodes.add(code)) {
                    // 第一次出现，保留
                    deduplicatedList.add(device);
                }
                // 重复的直接忽略
            } else {
                // 没有编码的记录都保留（后续会自动生成唯一编码）
                deduplicatedList.add(device);
            }
        }

        return deduplicatedList;
    }

    /**
     * 过滤掉与数据库中已有数据重复编码的记录
     *
     * @param bsProductionDeviceList 生产设备列表
     * @return 过滤后的列表
     */
    private List<BsProductionDevice> filterExistingCodes(List<BsProductionDevice> bsProductionDeviceList) {
        List<String> codes = new ArrayList<>();
        for (BsProductionDevice device : bsProductionDeviceList) {
            if (StringUtils.isNotEmpty(device.getCode())) {
                codes.add(device.getCode());
            }
        }

        if (codes.isEmpty()) {
            return bsProductionDeviceList;
        }

        // 查询数据库中已存在的编码
        List<BsProductionDevice> existingDevices = bsProductionDeviceMapper.selectBsProductionDeviceByCodes(codes);
        Set<String> existingCodes = new HashSet<>();
        for (BsProductionDevice existing : existingDevices) {
            existingCodes.add(existing.getCode());
        }

        // 过滤掉重复的编码
        List<BsProductionDevice> filteredList = new ArrayList<>();
        for (BsProductionDevice device : bsProductionDeviceList) {
            if (StringUtils.isEmpty(device.getCode()) || !existingCodes.contains(device.getCode())) {
                filteredList.add(device);
            }
        }

        return filteredList;
    }

    /**
     * 修改生产设备
     *
     * @param bsProductionDevice 生产设备
     * @return 结果
     */
    @Override
    public int updateBsProductionDevice(BsProductionDevice bsProductionDevice) {
        return bsProductionDeviceMapper.updateBsProductionDevice(bsProductionDevice);
    }

    @Transactional
    @Override
    public int updateBsProductionDeviceBatch(List<BsProductionDevice> bsProductionDeviceList) {
        return StreamUtil.of(bsProductionDeviceList)
                .mapToInt(this::updateBsProductionDevice)
                .sum();
    }

    /**
     * 批量删除生产设备
     *
     * @param ids 需要删除的生产设备主键
     * @return 结果
     */
    @Override
    public int deleteBsProductionDeviceByIds(Long[] ids) {
        return bsProductionDeviceMapper.deleteBsProductionDeviceByIds(ids);
    }

    /**
     * 删除生产设备信息
     *
     * @param id 生产设备主键
     * @return 结果
     */
    @Override
    public int deleteBsProductionDeviceById(Long id) {
        return bsProductionDeviceMapper.deleteBsProductionDeviceById(id);
    }

    /**
     * 批量导入生产设备数据（完整版，支持更新已存在数据）
     *
     * @param productionDeviceList 生产设备数据列表
     * @param isUpdateSupport 是否更新已存在的生产设备数据
     * @return 结果
     */
    @Override
    @Transactional
    public String importProductionDeviceBatch(List<BsProductionDevice> productionDeviceList, Boolean isUpdateSupport) {
        if (productionDeviceList == null || productionDeviceList.isEmpty()) {
            return "导入数据为空";
        }

        long startTime = System.currentTimeMillis();

        // 1. Excel内部去重：对于编码重复的数据，只保留第一个
        List<BsProductionDevice> deduplicatedList = deduplicateByCode(productionDeviceList);
        int duplicateCount = productionDeviceList.size() - deduplicatedList.size();

        // 2. 统一处理归属信息和基础字段
        setBasicFields(deduplicatedList);

        // 3. 处理与数据库中已有数据的关系（新增或更新）
        ProcessResult processResult = processExistingData(deduplicatedList, isUpdateSupport);

        // 4. 数据验证
        List<BsProductionDevice> validInsertList = new ArrayList<>();
        List<BsProductionDevice> validUpdateList = new ArrayList<>();
        List<String> validationErrors = new ArrayList<>();

        // 验证新增数据
        for (int i = 0; i < processResult.insertList.size(); i++) {
            BsProductionDevice device = processResult.insertList.get(i);
            List<String> errors = validateDevice(device, i + 1);
            if (errors.isEmpty()) {
                validInsertList.add(device);
            } else {
                validationErrors.addAll(errors);
            }
        }

        // 验证更新数据
        for (int i = 0; i < processResult.updateList.size(); i++) {
            BsProductionDevice device = processResult.updateList.get(i);
            List<String> errors = validateDevice(device, i + 1);
            if (errors.isEmpty()) {
                validUpdateList.add(device);
            } else {
                validationErrors.addAll(errors);
            }
        }

        // 5. 分批处理，避免SQL过长
        int totalInserted = 0;
        int totalUpdated = 0;
        if (!validInsertList.isEmpty()) {
            totalInserted = batchInsertDevices(validInsertList);
        }
        if (!validUpdateList.isEmpty()) {
            totalUpdated = batchUpdateDevices(validUpdateList);
        }

        // 6. 构建返回消息
        long endTime = System.currentTimeMillis();
        return buildResultMessage(productionDeviceList.size(), duplicateCount, processResult.ignoredCount,
                                validationErrors.size(), totalInserted, totalUpdated, endTime - startTime, validationErrors);
    }

    /**
     * 处理结果内部类
     */
    private static class ProcessResult {
        List<BsProductionDevice> insertList = new ArrayList<>();
        List<BsProductionDevice> updateList = new ArrayList<>();
        int ignoredCount = 0;
    }

    /**
     * 设置基础字段信息
     */
    private void setBasicFields(List<BsProductionDevice> deviceList) {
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

        for (BsProductionDevice device : deviceList) {
            device.setCustomerId(customerId);
            device.setCustomerName(customerName);
            device.setAgentId(agentId);
            device.setAgentName(agentName);
            device.setCreateBy(operName);
            device.setUpdateBy(operName);
            device.setCreateTime(currentTime);
            device.setUpdateTime(currentTime);
            device.setDelFlag("0");
        }
    }

    /**
     * 处理与数据库中已有数据的关系
     */
    private ProcessResult processExistingData(List<BsProductionDevice> deviceList, Boolean isUpdateSupport) {
        ProcessResult result = new ProcessResult();

        // 获取所有编码
        List<String> codes = new ArrayList<>();
        for (BsProductionDevice device : deviceList) {
            if (StringUtils.isNotEmpty(device.getCode())) {
                codes.add(device.getCode());
            }
        }

        // 查询数据库中已存在的生产设备
        Map<String, BsProductionDevice> existingDeviceMap = new HashMap<>();
        if (!codes.isEmpty()) {
            List<BsProductionDevice> existingDevices = bsProductionDeviceMapper.selectBsProductionDeviceByCodes(codes);
            for (BsProductionDevice existing : existingDevices) {
                existingDeviceMap.put(existing.getCode(), existing);
            }
        }

        // 分类处理
        for (BsProductionDevice device : deviceList) {
            String code = device.getCode();

            // 空编码的数据不参与编码相关判断，直接进入新增列表
            if (StringUtils.isEmpty(code)) {
                result.insertList.add(device);
                continue;
            }

            BsProductionDevice existingDevice = existingDeviceMap.get(code);

            if (existingDevice == null) {
                // 不存在，新增
                result.insertList.add(device);
            } else if (Boolean.TRUE.equals(isUpdateSupport)) {
                // 存在且支持更新
                device.setId(existingDevice.getId());
                // 保持原有的归属信息
                device.setCustomerId(existingDevice.getCustomerId());
                device.setCustomerName(existingDevice.getCustomerName());
                device.setAgentId(existingDevice.getAgentId());
                device.setAgentName(existingDevice.getAgentName());
                result.updateList.add(device);
            } else {
                // 存在但不支持更新，忽略
                result.ignoredCount++;
            }
        }

        return result;
    }

    /**
     * 验证生产设备数据
     */
    private List<String> validateDevice(BsProductionDevice device, int rowNum) {
        List<String> errors = new ArrayList<>();

        if (StringUtils.isEmpty(device.getName())) {
            errors.add("第" + rowNum + "行：生产设备名称不能为空");
        }

        if (StringUtils.isEmpty(device.getModel())) {
            errors.add("第" + rowNum + "行：设备型号不能为空");
        }

        return errors;
    }

    /**
     * 分批插入生产设备数据
     */
    private int batchInsertDevices(List<BsProductionDevice> deviceList) {
        // 为空编码的数据生成编码
        for (BsProductionDevice device : deviceList) {
            if (StringUtils.isEmpty(device.getCode())) {
                String timePrefix = DateUtils.dateTimeNow();
                String uuidSuffix = IdUtils.fastSimpleUUID().substring(0, 6).toUpperCase();
                device.setCode("DEV" + timePrefix + uuidSuffix);
            }
        }

        int batchSize = 500;
        int totalInserted = 0;

        for (int i = 0; i < deviceList.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, deviceList.size());
            List<BsProductionDevice> batch = deviceList.subList(i, endIndex);
            totalInserted += bsProductionDeviceMapper.insertBsProductionDeviceBatch(batch);
        }

        return totalInserted;
    }

    /**
     * 分批更新生产设备数据 - 使用MyBatis BatchExecutor
     */
    private int batchUpdateDevices(List<BsProductionDevice> deviceList) {
        if (deviceList.isEmpty()) {
            return 0;
        }

        int totalUpdated = 0;
        SqlSession batchSqlSession = null;

        try {
            // 创建批量执行的SqlSession
            batchSqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
            BsProductionDeviceMapper batchMapper = batchSqlSession.getMapper(BsProductionDeviceMapper.class);

            // 分批处理，每批500条
            int batchSize = 500;
            for (int i = 0; i < deviceList.size(); i += batchSize) {
                int endIndex = Math.min(i + batchSize, deviceList.size());
                List<BsProductionDevice> batch = deviceList.subList(i, endIndex);

                // 批量执行更新
                for (BsProductionDevice device : batch) {
                    batchMapper.updateBsProductionDevice(device);
                }

                // 执行批量操作
                batchSqlSession.flushStatements();
                totalUpdated += batch.size();
            }

            // 提交事务
            batchSqlSession.commit();

        } catch (Exception e) {
            logger.error("批量更新生产设备失败: {}", e.getMessage(), e);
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
