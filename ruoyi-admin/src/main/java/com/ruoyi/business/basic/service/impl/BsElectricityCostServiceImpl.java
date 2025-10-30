package com.ruoyi.business.basic.service.impl;

import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.business.basic.mapper.BsElectricityCostMapper;
import com.ruoyi.business.basic.domain.BsElectricityCost;
import com.ruoyi.business.basic.service.IBsElectricityCostService;
import com.ruoyi.business.basic.service.IBsTenantApprovalOrderService;
import com.ruoyi.business.basic.service.IBsModuleApprovalConfigService;
import com.ruoyi.business.basic.utils.ApprovalDataFormatter;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 电耗Service业务层处理
 *
 * @author hongru
 * @date 2025-06-21
 */
@Service
public class BsElectricityCostServiceImpl implements IBsElectricityCostService {
    private static final Logger log = LoggerFactory.getLogger(BsElectricityCostServiceImpl.class);

    @Resource
    private BsElectricityCostMapper bsElectricityCostMapper;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private IBsTenantApprovalOrderService bsTenantApprovalOrderService;
    @Resource
    private IBsModuleApprovalConfigService bsModuleApprovalConfigService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 查询电耗
     *
     * @param id 电耗主键
     * @return 电耗
     */
    @Override
    public BsElectricityCost selectBsElectricityCostById(Long id) {
        return bsElectricityCostMapper.selectBsElectricityCostById(id);
    }

    /**
     * 查询电耗列表
     *
     * @param bsElectricityCost 电耗
     * @return 电耗
     */
    @Override
    public List<BsElectricityCost> selectBsElectricityCostList(BsElectricityCost bsElectricityCost) {
        return bsElectricityCostMapper.selectBsElectricityCostList(bsElectricityCost);
    }

    /**
     * 新增电耗
     *
     * @param bsElectricityCost 电耗
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBsElectricityCost(BsElectricityCost bsElectricityCost) {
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

        bsElectricityCost.setCustomerId(customerId);
        bsElectricityCost.setAgentId(agentId);
        bsElectricityCost.setCustomerName(customerName);
        bsElectricityCost.setAgentName(agentName);
        bsElectricityCost.setCode(Seq.getId());

        // 设置初始审批状态
        bsElectricityCost.setApprovalStatus("pending");

        // 插入电耗记录
        int result = bsElectricityCostMapper.insertBsElectricityCost(bsElectricityCost);

        if (result > 0) {
            // 自动创建审批单
            createApprovalOrderForElectricityCost(bsElectricityCost);
        }

        return result;
    }

    @Transactional
    @Override
    public int insertBsElectricityCostBatch(List<BsElectricityCost> bsElectricityCostList) {
        return StreamUtil.of(bsElectricityCostList)
                .mapToInt(this::insertBsElectricityCost)
                .sum();
    }

    /**
     * 修改电耗
     *
     * @param bsElectricityCost 电耗
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBsElectricityCost(BsElectricityCost bsElectricityCost) {
        int result = bsElectricityCostMapper.updateBsElectricityCost(bsElectricityCost);

        // 如果更新成功且有关联的审批单，同步更新审批单数据
        if (result > 0 && bsElectricityCost.getApprovalOrderId() != null) {
            try {
                // 格式化审批数据
                String updatedData = ApprovalDataFormatter.formatElectricityCostData(bsElectricityCost);

                // 构建审批内容
                String updatedContent = String.format("电耗记录审批 - 电耗值：%.2f，记录日期：%s",
                    bsElectricityCost.getValue() != null ? bsElectricityCost.getValue().doubleValue() : 0.0,
                    bsElectricityCost.getRecordDay() != null ?
                        DateUtils.parseDateToStr("yyyy-MM-dd", bsElectricityCost.getRecordDay()) : DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));

                // 同步更新审批单数据
                bsTenantApprovalOrderService.updateApprovalOrderData(
                    bsElectricityCost.getApprovalOrderId(),
                    updatedData,
                    updatedContent
                );

                log.info("电耗记录更新后同步审批单数据成功，记录ID: {}, 审批单ID: {}",
                    bsElectricityCost.getId(), bsElectricityCost.getApprovalOrderId());
            } catch (Exception e) {
                log.error("同步审批单数据失败，记录ID: {}, 审批单ID: {}",
                    bsElectricityCost.getId(), bsElectricityCost.getApprovalOrderId(), e);
                // 不抛出异常，避免影响主业务流程
            }
        }

        return result;
    }

    @Transactional
    @Override
    public int updateBsElectricityCostBatch(List<BsElectricityCost> bsElectricityCostList) {
        return StreamUtil.of(bsElectricityCostList)
                .mapToInt(this::updateBsElectricityCost)
                .sum();
    }

    /**
     * 批量删除电耗
     *
     * @param ids 需要删除的电耗主键
     * @return 结果
     */
    @Override
    public int deleteBsElectricityCostByIds(Long[] ids) {
        return bsElectricityCostMapper.deleteBsElectricityCostByIds(ids);
    }

    /**
     * 删除电耗信息
     *
     * @param id 电耗主键
     * @return 结果
     */
    @Override
    public int deleteBsElectricityCostById(Long id) {
        return bsElectricityCostMapper.deleteBsElectricityCostById(id);
    }

    @Override
    public Double sumElectricityCost(Long agentId, Long customerId, String timeStart, String timeEnd) {
        return bsElectricityCostMapper.sumElectricityCost(agentId, customerId, timeStart, timeEnd);
    }

    /**
     * 为电耗记录创建审批单
     *
     * @param record 电耗记录
     */
    private void createApprovalOrderForElectricityCost(BsElectricityCost record) {
        try {
            // 格式化日期
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String recordDayStr = record.getRecordDay() != null ? sdf.format(record.getRecordDay()) : DateUtils.parseDateToStr("yyyy-MM-dd", new Date());

            // 构建审批内容
            String content = String.format("电耗记录审批 - 电耗值：%.2f，记录日期：%s",
                record.getValue(), recordDayStr);

            // 构建格式化的审批数据
            String data = ApprovalDataFormatter.formatElectricityCostData(record);

            // 这里需要根据实际情况获取审批配置ID
            Long approvalId = getApprovalIdForElectricityCost(record.getCustomerId(), record.getAgentId());

            if (approvalId != null) {
                // 创建审批单
                int result = bsTenantApprovalOrderService.createApprovalOrder(
                    approvalId,
                    "electricity_cost",
                    record.getId(),
                    content,
                    data,
                    record.getCustomerId(),
                    record.getCustomerName(),
                    record.getAgentId(),
                    record.getAgentName()
                );

                if (result > 0) {
                    log.info("电耗记录审批单创建成功，记录ID: {}", record.getId());
                } else {
                    log.warn("电耗记录审批单创建失败，记录ID: {}", record.getId());
                }
            } else {
                log.warn("未找到电耗记录的审批配置，跳过审批单创建，记录ID: {}", record.getId());
            }

        } catch (Exception e) {
            log.error("创建电耗记录审批单失败，记录ID: {}", record.getId(), e);
            // 不抛出异常，避免影响主业务流程
        }
    }

    /**
     * 获取电耗记录的审批配置ID
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @return 审批配置ID
     */
    private Long getApprovalIdForElectricityCost(Long customerId, Long agentId) {
        return bsModuleApprovalConfigService.getApprovalIdByTenantAndModule(customerId, agentId, "electricity_cost");
    }
}
