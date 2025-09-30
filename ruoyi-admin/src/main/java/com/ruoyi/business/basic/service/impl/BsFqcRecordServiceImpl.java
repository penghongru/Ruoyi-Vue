package com.ruoyi.business.basic.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import javax.annotation.Resource;

import com.ruoyi.common.utils.uuid.Seq;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsFqcRecordMapper;
import com.ruoyi.business.basic.domain.BsFqcRecord;
import com.ruoyi.business.basic.domain.BsFqcRecordExportVO;
import com.ruoyi.business.basic.service.IBsFqcRecordService;
import com.ruoyi.business.basic.service.IBsFqcRecordItemService;
import com.ruoyi.business.basic.service.IBsModuleApprovalConfigService;
import com.ruoyi.business.basic.service.IBsTenantApprovalOrderService;
import com.ruoyi.business.basic.utils.ApprovalDataFormatter;
import com.ruoyi.utils.BelongUtil;

/**
 * FQC不良记录Service业务层处理
 *
 * @author ruoyi
 * @date 2025-09-30
 */
@Service
public class BsFqcRecordServiceImpl implements IBsFqcRecordService {
    private static final Logger log = LoggerFactory.getLogger(BsFqcRecordServiceImpl.class);

    @Resource
    private BsFqcRecordMapper bsFqcRecordMapper;
    @Resource
    private IBsFqcRecordItemService bsFqcRecordItemService;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private IBsTenantApprovalOrderService bsTenantApprovalOrderService;
    @Resource
    private IBsModuleApprovalConfigService bsModuleApprovalConfigService;

    /**
     * 查询FQC不良记录
     *
     * @param id FQC不良记录主键
     * @return FQC不良记录
     */
    @Override
    public BsFqcRecord selectBsFqcRecordById(Long id) {
        BsFqcRecord record = bsFqcRecordMapper.selectBsFqcRecordById(id);
        if (record != null) {
            // 加载子表数据
            record.setItemList(bsFqcRecordItemService.selectBsFqcRecordItemByRecordId(id));
        }
        return record;
    }

    /**
     * 查询FQC不良记录列表
     *
     * @param bsFqcRecord FQC不良记录
     * @return FQC不良记录
     */
    @Override
    public List<BsFqcRecord> selectBsFqcRecordList(BsFqcRecord bsFqcRecord) {
        return bsFqcRecordMapper.selectBsFqcRecordList(bsFqcRecord);
    }

    /**
     * 新增FQC不良记录
     *
     * @param bsFqcRecord FQC不良记录
     * @return 结果
     */
    @Override
    @Transactional
    public int insertBsFqcRecord(BsFqcRecord bsFqcRecord) {
        // 检查当天是否已有记录
//        bsFqcRecord.setParams(new HashMap<>());
//        Date nowDate = DateUtils.getNowDate();
//        bsFqcRecord.getParams().put("beginRecordDay", DateUtils.parseDateToStr("yyyy-MM-dd", nowDate) + " 00:00:00");
//        bsFqcRecord.getParams().put("endRecordDay", DateUtils.parseDateToStr("yyyy-MM-dd", nowDate) + " 23:59:59");
//        if (bsFqcRecordMapper.checkRecordExists(bsFqcRecord) > 0) {
//            throw new RuntimeException("当天记录已存在,不可重复录入");
//        }

        // 设置归属信息
        Long customerId = bsFqcRecord.getCustomerId();
        Long agentId = bsFqcRecord.getAgentId();
        String customerName = bsFqcRecord.getCustomerName();
        String agentName = bsFqcRecord.getAgentName();

        bsFqcRecord.setCustomerId(customerId);
        bsFqcRecord.setAgentId(agentId);
        bsFqcRecord.setCustomerName(customerName);
        bsFqcRecord.setAgentName(agentName);
        bsFqcRecord.setCode(Seq.getId());

        // 设置初始审批状态
        bsFqcRecord.setApprovalStatus("pending");

        int result = bsFqcRecordMapper.insertBsFqcRecord(bsFqcRecord);

        // 保存子表数据
        if (bsFqcRecord.getItemList() != null && !bsFqcRecord.getItemList().isEmpty()) {
            bsFqcRecordItemService.saveFqcRecordItems(
                bsFqcRecord.getId(),
                bsFqcRecord.getItemList(),
                bsFqcRecord.getCreateBy()
            );
        }

        if (result > 0) {
            // 自动创建审批单
            createApprovalOrderForFqcRecord(bsFqcRecord);
        }

        return result;
    }

    @Transactional
    @Override
    public int insertBsFqcRecordBatch(List<BsFqcRecord> bsFqcRecordList) {
        return StreamUtil.of(bsFqcRecordList)
                .mapToInt(this::insertBsFqcRecord)
                .sum();
    }

    /**
     * 修改FQC不良记录
     *
     * @param bsFqcRecord FQC不良记录
     * @return 结果
     */
    @Override
    @Transactional
    public int updateBsFqcRecord(BsFqcRecord bsFqcRecord) {
        bsFqcRecord.setUpdateTime(DateUtils.getNowDate());
        
        // 更新子表数据
        if (bsFqcRecord.getItemList() != null) {
            // 先删除原有子表数据
            bsFqcRecordItemService.deleteBsFqcRecordItemByRecordId(bsFqcRecord.getId());
            
            // 重新保存子表数据
            if (!bsFqcRecord.getItemList().isEmpty()) {
                bsFqcRecordItemService.saveFqcRecordItems(
                    bsFqcRecord.getId(),
                    bsFqcRecord.getItemList(),
                    bsFqcRecord.getUpdateBy()
                );
            }
        }
        
        return bsFqcRecordMapper.updateBsFqcRecord(bsFqcRecord);
    }

    @Transactional
    @Override
    public int updateBsFqcRecordBatch(List<BsFqcRecord> bsFqcRecordList) {
        return StreamUtil.of(bsFqcRecordList)
                .mapToInt(this::updateBsFqcRecord)
                .sum();
    }

    /**
     * 批量删除FQC不良记录
     *
     * @param ids 需要删除的FQC不良记录主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteBsFqcRecordByIds(Long[] ids) {
        // 删除子表数据
        for (Long id : ids) {
            bsFqcRecordItemService.deleteBsFqcRecordItemByRecordId(id);
        }
        return bsFqcRecordMapper.deleteBsFqcRecordByIds(ids);
    }

    /**
     * 删除FQC不良记录信息
     *
     * @param id FQC不良记录主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteBsFqcRecordById(Long id) {
        // 删除子表数据
        bsFqcRecordItemService.deleteBsFqcRecordItemByRecordId(id);
        return bsFqcRecordMapper.deleteBsFqcRecordById(id);
    }

    /**
     * 为FQC不良记录创建审批单
     *
     * @param record FQC不良记录
     */
    private void createApprovalOrderForFqcRecord(BsFqcRecord record) {
        try {
            // 构建审批内容
            String content = String.format("FQC不良记录审批 - %s", record.getCode());

            // 构建格式化的审批数据
            String data = ApprovalDataFormatter.formatFqcRecordData(record);

            // 获取审批配置ID
            Long approvalId = getApprovalIdForFqcRecord(record.getCustomerId(), record.getAgentId());

            if (approvalId != null) {
                // 创建审批单
                int result = bsTenantApprovalOrderService.createApprovalOrder(
                    approvalId,
                    "fqc_record",
                    record.getId(),
                    content,
                    data,
                    record.getCustomerId(),
                    record.getCustomerName(),
                    record.getAgentId(),
                    record.getAgentName()
                );

                if (result > 0) {
                    log.info("FQC不良记录审批单创建成功，记录ID: {}", record.getId());
                } else {
                    log.warn("FQC不良记录审批单创建失败，记录ID: {}", record.getId());
                }
            } else {
                log.warn("未找到FQC不良记录的审批配置，跳过审批单创建，记录ID: {}", record.getId());
            }

        } catch (Exception e) {
            log.error("创建FQC不良记录审批单失败，记录ID: {}", record.getId(), e);
            // 不抛出异常，避免影响主业务流程
        }
    }

    /**
     * 获取FQC不良记录的审批配置ID
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @return 审批配置ID
     */
    private Long getApprovalIdForFqcRecord(Long customerId, Long agentId) {
        return bsModuleApprovalConfigService.getApprovalIdByTenantAndModule(customerId, agentId, "fqc_record");
    }

    /**
     * 统计时间范围内的FQC不良率
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 不良率（百分比，如：5.23表示5.23%）
     */
    @Override
    public BigDecimal calculateDefectRate(Long customerId, Long agentId, Date startTime, Date endTime) {
        log.info("开始统计FQC不良率 - customerId: {}, agentId: {}, startTime: {}, endTime: {}",
                 customerId, agentId, startTime, endTime);

        try {
            BigDecimal defectRate = bsFqcRecordMapper.calculateDefectRate(customerId, agentId, startTime, endTime);

            // 如果返回null，设置为0
            if (defectRate == null) {
                defectRate = BigDecimal.ZERO;
            }

            // 保留2位小数
            defectRate = defectRate.setScale(2, BigDecimal.ROUND_HALF_UP);

            log.info("FQC不良率统计完成 - 不良率: {}%", defectRate);
            return defectRate;
        } catch (Exception e) {
            log.error("统计FQC不良率失败", e);
            throw new RuntimeException("统计FQC不良率失败: " + e.getMessage());
        }
    }

    @Override
    public double calculateDefectRate(Long customerId, Long agentId, String start, String end) {
        Date startDate = DateUtils.parseDate(start);
        Date endDate = DateUtils.parseDate(end);
        return Optional.ofNullable(calculateDefectRate(customerId, agentId, startDate, endDate))
                .map(BigDecimal::doubleValue)
                .orElse(0.0);
    }

    /**
     * 查询FQC不良记录导出列表（主子表数据展开）
     *
     * @param bsFqcRecord FQC不良记录查询条件
     * @return FQC不良记录导出VO列表
     */
    @Override
    public List<BsFqcRecordExportVO> selectFqcRecordExportList(BsFqcRecord bsFqcRecord) {
        log.info("开始查询FQC不良记录导出列表");

        try {
            // 应用数据权限过滤
            BelongUtil.belongSet(bsFqcRecord,belongUtil.getBelong());

            // 查询导出数据
            List<BsFqcRecordExportVO> exportList = bsFqcRecordMapper.selectFqcRecordExportList(bsFqcRecord);

            log.info("FQC不良记录导出列表查询完成，共 {} 条数据", exportList.size());
            return exportList;
        } catch (Exception e) {
            log.error("查询FQC不良记录导出列表失败", e);
            throw new RuntimeException("查询FQC不良记录导出列表失败: " + e.getMessage());
        }
    }
}

