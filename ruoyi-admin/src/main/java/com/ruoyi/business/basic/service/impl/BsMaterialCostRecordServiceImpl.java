package com.ruoyi.business.basic.service.impl;

import java.util.List;
import java.util.Optional;

import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsMaterialCostRecordMapper;
import com.ruoyi.business.basic.domain.BsMaterialCostRecord;
import com.ruoyi.business.basic.service.IBsMaterialCostRecordService;
import com.ruoyi.business.basic.service.IBsTenantApprovalOrderService;
import com.ruoyi.business.basic.service.IBsModuleApprovalConfigService;
import com.ruoyi.business.basic.utils.ApprovalDataFormatter;
import com.ruoyi.common.exception.ServiceException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 物料损耗Service业务层处理
 *
 * @author hongru
 * @date 2025-04-24
 */
@Service
public class BsMaterialCostRecordServiceImpl implements IBsMaterialCostRecordService {
    private static final Logger log = LoggerFactory.getLogger(BsMaterialCostRecordServiceImpl.class);

    @Resource
    private BsMaterialCostRecordMapper bsMaterialCostRecordMapper;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private IBsTenantApprovalOrderService bsTenantApprovalOrderService;
    @Resource
    private IBsModuleApprovalConfigService bsModuleApprovalConfigService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 查询物料损耗
     *
     * @param id 物料损耗主键
     * @return 物料损耗
     */
    @Override
    public BsMaterialCostRecord selectBsMaterialCostRecordById(Long id) {
        return bsMaterialCostRecordMapper.selectBsMaterialCostRecordById(id);
    }

    /**
     * 查询物料损耗列表
     *
     * @param bsMaterialCostRecord 物料损耗
     * @return 物料损耗
     */
    @Override
    public List<BsMaterialCostRecord> selectBsMaterialCostRecordList(BsMaterialCostRecord bsMaterialCostRecord) {
        return bsMaterialCostRecordMapper.selectBsMaterialCostRecordList(bsMaterialCostRecord);
    }

    /**
     * 新增物料损耗
     *
     * @param bsMaterialCostRecord 物料损耗
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBsMaterialCostRecord(BsMaterialCostRecord bsMaterialCostRecord) {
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

        bsMaterialCostRecord.setCustomerId(customerId);
        bsMaterialCostRecord.setAgentId(agentId);
        bsMaterialCostRecord.setCustomerName(customerName);
        bsMaterialCostRecord.setAgentName(agentName);
        bsMaterialCostRecord.setCode(Seq.getId());

        // 设置初始审批状态
        bsMaterialCostRecord.setApprovalStatus("pending");

        // 插入物料损耗记录
        int result = bsMaterialCostRecordMapper.insertBsMaterialCostRecord(bsMaterialCostRecord);

        if (result > 0) {
            // 自动创建审批单
            createApprovalOrderForMaterialCost(bsMaterialCostRecord);
        }

        return result;
    }

    @Transactional
    @Override
    public int insertBsMaterialCostRecordBatch(List<BsMaterialCostRecord> bsMaterialCostRecordList) {
        return StreamUtil.of(bsMaterialCostRecordList)
                .mapToInt(this::insertBsMaterialCostRecord)
                .sum();
    }

    /**
     * 修改物料损耗
     *
     * @param bsMaterialCostRecord 物料损耗
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBsMaterialCostRecord(BsMaterialCostRecord bsMaterialCostRecord) {
        int result = bsMaterialCostRecordMapper.updateBsMaterialCostRecord(bsMaterialCostRecord);

        // 如果更新成功且有关联的审批单，同步更新审批单数据
        if (result > 0 && bsMaterialCostRecord.getApprovalOrderId() != null) {
            try {
                // 格式化审批数据
                String updatedData = ApprovalDataFormatter.formatMaterialCostData(bsMaterialCostRecord);

                // 构建审批内容（与新增时格式保持一致）
                String updatedContent = String.format("物料损耗记录审批 - 物料：%s，数量：%d，单价：%.2f，总金额：%.2f",
                    bsMaterialCostRecord.getName(),
                    bsMaterialCostRecord.getCount(),
                    bsMaterialCostRecord.getPrice(),
                    bsMaterialCostRecord.getPrice().multiply(java.math.BigDecimal.valueOf(bsMaterialCostRecord.getCount())));

                // 同步更新审批单数据
                bsTenantApprovalOrderService.updateApprovalOrderData(
                    bsMaterialCostRecord.getApprovalOrderId(),
                    updatedData,
                    updatedContent
                );

                log.info("物料损耗记录更新后同步审批单数据成功，记录ID: {}, 审批单ID: {}",
                    bsMaterialCostRecord.getId(), bsMaterialCostRecord.getApprovalOrderId());
            } catch (Exception e) {
                log.error("同步审批单数据失败，记录ID: {}, 审批单ID: {}",
                    bsMaterialCostRecord.getId(), bsMaterialCostRecord.getApprovalOrderId(), e);
                // 不抛出异常，避免影响主业务流程
            }
        }

        return result;
    }

    @Transactional
    @Override
    public int updateBsMaterialCostRecordBatch(List<BsMaterialCostRecord> bsMaterialCostRecordList) {
        return StreamUtil.of(bsMaterialCostRecordList)
                .mapToInt(this::updateBsMaterialCostRecord)
                .sum();
    }

    /**
     * 批量删除物料损耗
     *
     * @param ids 需要删除的物料损耗主键
     * @return 结果
     */
    @Override
    public int deleteBsMaterialCostRecordByIds(Long[] ids) {
        return bsMaterialCostRecordMapper.deleteBsMaterialCostRecordByIds(ids);
    }

    /**
     * 删除物料损耗信息
     *
     * @param id 物料损耗主键
     * @return 结果
     */
    @Override
    public int deleteBsMaterialCostRecordById(Long id) {
        return bsMaterialCostRecordMapper.deleteBsMaterialCostRecordById(id);
    }

    @Override
    public Double getSumCostByTime(Long agentId, Long customerId, String timeStart, String timeEnd) {
        return Optional.ofNullable(bsMaterialCostRecordMapper.getSumCostByTime(agentId, customerId, timeStart, timeEnd)).orElse(0.0);
    }

    /**
     * 为物料损耗记录创建审批单
     *
     * @param record 物料损耗记录
     */
    private void createApprovalOrderForMaterialCost(BsMaterialCostRecord record) {
        try {
            // 构建审批内容
            String content = String.format("物料损耗记录审批 - 物料：%s，数量：%d，单价：%.2f，总金额：%.2f",
                record.getName(), record.getCount(), record.getPrice(),
                record.getPrice().multiply(java.math.BigDecimal.valueOf(record.getCount())));

            // 构建格式化的审批数据
            String data = ApprovalDataFormatter.formatMaterialCostData(record);

            // 这里需要根据实际情况获取审批配置ID
            // 可以通过租户信息查询对应的审批配置
            Long approvalId = getApprovalIdForMaterialCost(record.getCustomerId(), record.getAgentId());

            if (approvalId != null) {
                // 创建审批单
                int result = bsTenantApprovalOrderService.createApprovalOrder(
                    approvalId,
                    "material_cost",
                    record.getId(),
                    content,
                    data,
                    record.getCustomerId(),
                    record.getCustomerName(),
                    record.getAgentId(),
                    record.getAgentName()
                );

                if (result > 0) {
                    log.info("物料损耗记录审批单创建成功，记录ID: {}", record.getId());
                } else {
                    log.warn("物料损耗记录审批单创建失败，记录ID: {}", record.getId());
                }
            } else {
                log.warn("未找到物料损耗的审批配置，跳过审批单创建，记录ID: {}", record.getId());
            }

        } catch (Exception e) {
            log.error("创建物料损耗审批单失败，记录ID: {}", record.getId(), e);
            // 不抛出异常，避免影响主业务流程
        }
    }

    /**
     * 获取物料损耗的审批配置ID
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @return 审批配置ID
     */
    private Long getApprovalIdForMaterialCost(Long customerId, Long agentId) {
        return bsModuleApprovalConfigService.getApprovalIdByTenantAndModule(customerId, agentId, "material_cost");
    }
}
