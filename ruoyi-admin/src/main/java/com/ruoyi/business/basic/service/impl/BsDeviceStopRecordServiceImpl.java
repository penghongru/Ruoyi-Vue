package com.ruoyi.business.basic.service.impl;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsDeviceStopRecord;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.mapper.BsDeviceStopRecordMapper;
import com.ruoyi.business.basic.service.IBsDeviceStopRecordService;
import com.ruoyi.business.basic.service.IBsTenantApprovalOrderService;
import com.ruoyi.business.basic.service.IBsModuleApprovalConfigService;
import com.ruoyi.business.basic.utils.ApprovalDataFormatter;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

/**
 * 设备停机记录Service业务层处理
 *
 * @author hongru
 * @date 2025-04-24
 */
@Service
public class BsDeviceStopRecordServiceImpl implements IBsDeviceStopRecordService {
    private static final Logger log = LoggerFactory.getLogger(BsDeviceStopRecordServiceImpl.class);

    @Resource
    private BsDeviceStopRecordMapper bsDeviceStopRecordMapper;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private IBsTenantApprovalOrderService bsTenantApprovalOrderService;
    @Resource
    private IBsModuleApprovalConfigService bsModuleApprovalConfigService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 查询设备停机记录
     *
     * @param id 设备停机记录主键
     * @return 设备停机记录
     */
    @Override
    public BsDeviceStopRecord selectBsDeviceStopRecordById(Long id) {
        return bsDeviceStopRecordMapper.selectBsDeviceStopRecordById(id);
    }

    /**
     * 查询设备停机记录列表
     *
     * @param bsDeviceStopRecord 设备停机记录
     * @return 设备停机记录
     */
    @Override
    public List<BsDeviceStopRecord> selectBsDeviceStopRecordList(BsDeviceStopRecord bsDeviceStopRecord) {
        return bsDeviceStopRecordMapper.selectBsDeviceStopRecordList(bsDeviceStopRecord);
    }

    /**
     * 新增设备停机记录
     *
     * @param bsDeviceStopRecord 设备停机记录
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBsDeviceStopRecord(BsDeviceStopRecord bsDeviceStopRecord) {
        Long customerId = null;
        Long agentId = null;
        String customerName = null;
        String agentName = null;

        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
            customerName = belong.getEndCustomer().getName();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
            agentName = belong.getAgent().getName();
        }

        bsDeviceStopRecord.setCustomerId(customerId);
        bsDeviceStopRecord.setAgentId(agentId);
        bsDeviceStopRecord.setCustomerName(customerName);
        bsDeviceStopRecord.setAgentName(agentName);
        bsDeviceStopRecord.setCode(Seq.getId());

        // 设置初始审批状态
        bsDeviceStopRecord.setApprovalStatus("pending");

        // 插入设备停机记录
        int result = bsDeviceStopRecordMapper.insertBsDeviceStopRecord(bsDeviceStopRecord);

        if (result > 0) {
            // 自动创建审批单
            createApprovalOrderForDeviceStop(bsDeviceStopRecord);
        }

        return result;
    }

    /**
     * 批量新增设备停机记录
     *
     * @param bsDeviceStopRecordList 设备停机记录集合
     * @return 结果
     */
    @Override
    public int insertBsDeviceStopRecordBatch(List<BsDeviceStopRecord> bsDeviceStopRecordList) {
        // 批量处理，统一设置归属信息
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        // 批量设置基础信息
        int result = 0;
        for (BsDeviceStopRecord bsDeviceStopRecord : bsDeviceStopRecordList) {
            bsDeviceStopRecord.setCustomerId(customerId);
            bsDeviceStopRecord.setAgentId(agentId);
            bsDeviceStopRecord.setCode(Seq.getId());
            result += bsDeviceStopRecordMapper.insertBsDeviceStopRecord(bsDeviceStopRecord);
        }
        return result;
    }



    /**
     * 修改设备停机记录
     *
     * @param bsDeviceStopRecord 设备停机记录
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBsDeviceStopRecord(BsDeviceStopRecord bsDeviceStopRecord) {
        int result = bsDeviceStopRecordMapper.updateBsDeviceStopRecord(bsDeviceStopRecord);

        // 如果更新成功且有关联的审批单，同步更新审批单数据
        if (result > 0 && bsDeviceStopRecord.getApprovalOrderId() != null) {
            try {
                // 计算停机时长（秒）
                long stopDuration = 0;
                if (bsDeviceStopRecord.getStartTime() != null && bsDeviceStopRecord.getEndTime() != null) {
                    stopDuration = (bsDeviceStopRecord.getEndTime().getTime() - bsDeviceStopRecord.getStartTime().getTime()) / 1000;
                }

                // 格式化审批数据
                String updatedData = ApprovalDataFormatter.formatDeviceStopData(bsDeviceStopRecord);

                // 构建审批内容
                String updatedContent = String.format("设备停机记录审批 - 设备：%s，停机时长：%d秒，关联影响设备数：%d",
                    bsDeviceStopRecord.getDeviceName() != null ? bsDeviceStopRecord.getDeviceName() : "",
                    stopDuration,
                    bsDeviceStopRecord.getLinkCount() != null ? bsDeviceStopRecord.getLinkCount() : 0);

                // 同步更新审批单数据
                bsTenantApprovalOrderService.updateApprovalOrderData(
                    bsDeviceStopRecord.getApprovalOrderId(),
                    updatedData,
                    updatedContent
                );

                log.info("设备停机记录更新后同步审批单数据成功，记录ID: {}, 审批单ID: {}",
                    bsDeviceStopRecord.getId(), bsDeviceStopRecord.getApprovalOrderId());
            } catch (Exception e) {
                log.error("同步审批单数据失败，记录ID: {}, 审批单ID: {}",
                    bsDeviceStopRecord.getId(), bsDeviceStopRecord.getApprovalOrderId(), e);
                // 不抛出异常，避免影响主业务流程
            }
        }

        return result;
    }

    @Transactional
    @Override
    public int updateBsDeviceStopRecordBatch(List<BsDeviceStopRecord> bsDeviceStopRecordList) {
        return StreamUtil.of(bsDeviceStopRecordList)
                .mapToInt(this::updateBsDeviceStopRecord)
                .sum();
    }

    /**
     * 批量删除设备停机记录
     *
     * @param ids 需要删除的设备停机记录主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceStopRecordByIds(Long[] ids) {
        return bsDeviceStopRecordMapper.deleteBsDeviceStopRecordByIds(ids);
    }

    /**
     * 删除设备停机记录信息
     *
     * @param id 设备停机记录主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceStopRecordById(Long id) {
        return bsDeviceStopRecordMapper.deleteBsDeviceStopRecordById(id);
    }

    @Override
    public Long getDeviceStopTime(List<Long> deviceIds, String timeStart, String timeEnd) {
        return Optional.ofNullable(bsDeviceStopRecordMapper.getDeviceStopTime(deviceIds, timeStart, timeEnd)).orElse(0L);
    }

    @Override
    public List<Map<String, String>> selectBsDeviceStopRecordByTimeRange(List<Long> deviceIds, String timeStart, String timeEnd) {
        Belong belong = belongUtil.getBelong();
        Long agentId = Optional.ofNullable(belong).map(Belong::getAgent).map(BsAgent::getId).orElse(null);
        Long customerId = Optional.ofNullable(belong).map(Belong::getEndCustomer).map(BsEndCustomer::getId).orElse(null);
        List<BsDeviceStopRecord> records = bsDeviceStopRecordMapper.selectBsDeviceStopRecordByTimeRange(agentId,customerId, timeStart, timeEnd);
        Map<String, Long> stopTimeMap = new HashMap<>();
        for (BsDeviceStopRecord record : records) {
            String recordDay = DateUtils.parseDateToStr("yyyy-MM-dd", record.getRecordTime());
            if (!stopTimeMap.containsKey(recordDay)) {
                stopTimeMap.put(recordDay, 0L);
            }
            Long stopTime = stopTimeMap.get(recordDay);
            stopTime += (record.getEndTime().getTime() - record.getStartTime().getTime()) * (1 + Optional.of(record).map(BsDeviceStopRecord::getLinkCount).orElse(0L));
            stopTimeMap.put(recordDay, stopTime);
        }
        List<Map<String, String>> stopTimeResult = new ArrayList<>();
        for (Map.Entry<String, Long> data : stopTimeMap.entrySet()) {
            Map<String, String> map = new HashMap<>();
            map.put("time", data.getKey());
            map.put("value", String.valueOf(data.getValue() / 1000));
            stopTimeResult.add(map);
        }
        return stopTimeResult;
    }

    @Override
    public List<BsDeviceStopRecord> selectBsDeviceStopRecordByRange(String start, String end) {
        Belong belong = belongUtil.getBelong();
        Long agentId = Optional.ofNullable(belong).map(Belong::getAgent).map(BsAgent::getId).orElse(null);
        Long customerId = Optional.ofNullable(belong).map(Belong::getEndCustomer).map(BsEndCustomer::getId).orElse(null);
        return bsDeviceStopRecordMapper.selectBsDeviceStopRecordByTimeRange(agentId,customerId, start, end);
    }

    /**
     * 为设备停机记录创建审批单
     *
     * @param record 设备停机记录
     */
    private void createApprovalOrderForDeviceStop(BsDeviceStopRecord record) {
        try {
            // 计算停机时长（秒）
            long stopDuration = 0;
            if (record.getStartTime() != null && record.getEndTime() != null) {
                stopDuration = (record.getEndTime().getTime() - record.getStartTime().getTime()) / 1000;
            }

            // 构建审批内容
            String content = String.format("设备停机记录审批 - 设备：%s，停机时长：%d秒，关联影响设备数：%d",
                record.getDeviceName(), stopDuration,
                record.getLinkCount() != null ? record.getLinkCount() : 0);

            // 构建格式化的审批数据
            String data = ApprovalDataFormatter.formatDeviceStopData(record);

            // 这里需要根据实际情况获取审批配置ID
            Long approvalId = getApprovalIdForDeviceStop(record.getCustomerId(), record.getAgentId());

            if (approvalId != null) {
                // 创建审批单
                int result = bsTenantApprovalOrderService.createApprovalOrder(
                    approvalId,
                    "device_stop",
                    record.getId(),
                    content,
                    data,
                    record.getCustomerId(),
                    record.getCustomerName(),
                    record.getAgentId(),
                    record.getAgentName()
                );

                if (result > 0) {
                    log.info("设备停机记录审批单创建成功，记录ID: {}", record.getId());
                } else {
                    log.warn("设备停机记录审批单创建失败，记录ID: {}", record.getId());
                }
            } else {
                log.warn("未找到设备停机记录的审批配置，跳过审批单创建，记录ID: {}", record.getId());
            }

        } catch (Exception e) {
            log.error("创建设备停机记录审批单失败，记录ID: {}", record.getId(), e);
            // 不抛出异常，避免影响主业务流程
        }
    }

    /**
     * 获取设备停机记录的审批配置ID
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @return 审批配置ID
     */
    private Long getApprovalIdForDeviceStop(Long customerId, Long agentId) {
        return bsModuleApprovalConfigService.getApprovalIdByTenantAndModule(customerId, agentId, "device_stop");
    }
}
