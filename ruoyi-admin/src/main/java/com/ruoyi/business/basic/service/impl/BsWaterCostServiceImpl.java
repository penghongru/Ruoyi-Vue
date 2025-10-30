package com.ruoyi.business.basic.service.impl;

import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.business.basic.mapper.BsWaterCostMapper;
import com.ruoyi.business.basic.domain.BsWaterCost;
import com.ruoyi.business.basic.service.IBsWaterCostService;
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
 * 水耗Service业务层处理
 *
 * @author hongru
 * @date 2025-06-21
 */
@Service
public class BsWaterCostServiceImpl implements IBsWaterCostService {
    private static final Logger log = LoggerFactory.getLogger(BsWaterCostServiceImpl.class);

    @Resource
    private BsWaterCostMapper bsWaterCostMapper;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private IBsTenantApprovalOrderService bsTenantApprovalOrderService;
    @Resource
    private IBsModuleApprovalConfigService bsModuleApprovalConfigService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 查询水耗
     *
     * @param id 水耗主键
     * @return 水耗
     */
    @Override
    public BsWaterCost selectBsWaterCostById(Long id) {
        return bsWaterCostMapper.selectBsWaterCostById(id);
    }

    /**
     * 查询水耗列表
     *
     * @param bsWaterCost 水耗
     * @return 水耗
     */
    @Override
    public List<BsWaterCost> selectBsWaterCostList(BsWaterCost bsWaterCost) {
        return bsWaterCostMapper.selectBsWaterCostList(bsWaterCost);
    }

    /**
     * 新增水耗
     *
     * @param bsWaterCost 水耗
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBsWaterCost(BsWaterCost bsWaterCost) {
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

        bsWaterCost.setCustomerId(customerId);
        bsWaterCost.setAgentId(agentId);
        bsWaterCost.setCustomerName(customerName);
        bsWaterCost.setAgentName(agentName);
        bsWaterCost.setCode(Seq.getId());

        // 设置初始审批状态
        bsWaterCost.setApprovalStatus("pending");

        // 插入水耗记录
        int result = bsWaterCostMapper.insertBsWaterCost(bsWaterCost);

        if (result > 0) {
            // 自动创建审批单
            createApprovalOrderForWaterCost(bsWaterCost);
        }

        return result;
    }

    @Transactional
    @Override
    public int insertBsWaterCostBatch(List<BsWaterCost> bsWaterCostList) {
        return StreamUtil.of(bsWaterCostList)
                .mapToInt(this::insertBsWaterCost)
                .sum();
    }

    /**
     * 修改水耗
     *
     * @param bsWaterCost 水耗
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBsWaterCost(BsWaterCost bsWaterCost) {
        int result = bsWaterCostMapper.updateBsWaterCost(bsWaterCost);

        // 如果更新成功且有关联的审批单，同步更新审批单数据
        if (result > 0 && bsWaterCost.getApprovalOrderId() != null) {
            try {
                // 格式化审批数据
                String updatedData = ApprovalDataFormatter.formatWaterCostData(bsWaterCost);

                // 构建审批内容
                String updatedContent = String.format("水耗记录审批 - 水耗值：%.2f，记录日期：%s",
                    bsWaterCost.getValue() != null ? bsWaterCost.getValue().doubleValue() : 0.0,
                    bsWaterCost.getRecordDay() != null ?
                        DateUtils.parseDateToStr("yyyy-MM-dd", bsWaterCost.getRecordDay()) : DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));

                // 同步更新审批单数据
                bsTenantApprovalOrderService.updateApprovalOrderData(
                    bsWaterCost.getApprovalOrderId(),
                    updatedData,
                    updatedContent
                );

                log.info("水耗记录更新后同步审批单数据成功，记录ID: {}, 审批单ID: {}",
                    bsWaterCost.getId(), bsWaterCost.getApprovalOrderId());
            } catch (Exception e) {
                log.error("同步审批单数据失败，记录ID: {}, 审批单ID: {}",
                    bsWaterCost.getId(), bsWaterCost.getApprovalOrderId(), e);
                // 不抛出异常，避免影响主业务流程
            }
        }

        return result;
    }

    @Transactional
    @Override
    public int updateBsWaterCostBatch(List<BsWaterCost> bsWaterCostList) {
        return StreamUtil.of(bsWaterCostList)
                .mapToInt(this::updateBsWaterCost)
                .sum();
    }

    /**
     * 批量删除水耗
     *
     * @param ids 需要删除的水耗主键
     * @return 结果
     */
    @Override
    public int deleteBsWaterCostByIds(Long[] ids) {
        return bsWaterCostMapper.deleteBsWaterCostByIds(ids);
    }

    /**
     * 删除水耗信息
     *
     * @param id 水耗主键
     * @return 结果
     */
    @Override
    public int deleteBsWaterCostById(Long id) {
        return bsWaterCostMapper.deleteBsWaterCostById(id);
    }

    @Override
    public Double sumWaterCost(Long agentId, Long customerId, String timeStart, String timeEnd) {
        return bsWaterCostMapper.sumWaterCost(agentId,customerId,timeStart,timeEnd);
    }

    /**
     * 为水耗记录创建审批单
     *
     * @param record 水耗记录
     */
    private void createApprovalOrderForWaterCost(BsWaterCost record) {
        try {
            // 格式化日期
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String recordDayStr = record.getRecordDay() != null ? sdf.format(record.getRecordDay()) : DateUtils.parseDateToStr("yyyy-MM-dd", new Date());

            // 构建审批内容
            String content = String.format("水耗记录审批 - 水耗值：%.2f，记录日期：%s",
                record.getValue(), recordDayStr);

            // 构建格式化的审批数据
            String data = ApprovalDataFormatter.formatWaterCostData(record);

            // 这里需要根据实际情况获取审批配置ID
            Long approvalId = getApprovalIdForWaterCost(record.getCustomerId(), record.getAgentId());

            if (approvalId != null) {
                // 创建审批单
                int result = bsTenantApprovalOrderService.createApprovalOrder(
                    approvalId,
                    "water_cost",
                    record.getId(),
                    content,
                    data,
                    record.getCustomerId(),
                    record.getCustomerName(),
                    record.getAgentId(),
                    record.getAgentName()
                );

                if (result > 0) {
                    log.info("水耗记录审批单创建成功，记录ID: {}", record.getId());
                } else {
                    log.warn("水耗记录审批单创建失败，记录ID: {}", record.getId());
                }
            } else {
                log.warn("未找到水耗记录的审批配置，跳过审批单创建，记录ID: {}", record.getId());
            }

        } catch (Exception e) {
            log.error("创建水耗记录审批单失败，记录ID: {}", record.getId(), e);
            // 不抛出异常，避免影响主业务流程
        }
    }

    /**
     * 获取水耗记录的审批配置ID
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @return 审批配置ID
     */
    private Long getApprovalIdForWaterCost(Long customerId, Long agentId) {
        return bsModuleApprovalConfigService.getApprovalIdByTenantAndModule(customerId, agentId, "water_cost");
    }
}
