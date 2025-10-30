package com.ruoyi.business.basic.service.impl;

import com.ruoyi.business.basic.domain.BsProductionRecord;
import com.ruoyi.business.basic.domain.BsProductionRecordItem;
import com.ruoyi.business.basic.domain.BsFinishedProduct;
import com.ruoyi.business.basic.domain.dto.ProductionRecordImportDto;
import com.ruoyi.business.basic.domain.dto.ProductionRecordItemDto;
import com.ruoyi.business.basic.mapper.BsProductionRecordMapper;
import com.ruoyi.business.basic.service.IBsProductionRecordService;
import com.ruoyi.business.basic.service.IBsProductionRecordItemService;
import com.ruoyi.business.basic.service.IBsFinishedProductService;
import com.ruoyi.business.basic.service.IBsTenantApprovalOrderService;
import com.ruoyi.business.basic.service.IBsModuleApprovalConfigService;
import com.ruoyi.business.basic.utils.ApprovalDataFormatter;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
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
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 产值记录Service业务层处理
 *
 * @author hongru
 * @date 2025-04-23
 */
@Service
public class BsProductionRecordServiceImpl implements IBsProductionRecordService {
    private static final Logger log = LoggerFactory.getLogger(BsProductionRecordServiceImpl.class);

    @Resource
    private BsProductionRecordMapper bsProductionRecordMapper;
    @Resource
    private IBsProductionRecordItemService bsProductionRecordItemService;
    @Resource
    private IBsFinishedProductService bsFinishedProductService;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private IBsTenantApprovalOrderService bsTenantApprovalOrderService;
    @Resource
    private IBsModuleApprovalConfigService bsModuleApprovalConfigService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 查询产值记录
     *
     * @param id 产值记录主键
     * @return 产值记录
     */
    @Override
    public BsProductionRecord selectBsProductionRecordById(Long id) {
        BsProductionRecord record = bsProductionRecordMapper.selectBsProductionRecordById(id);
        if (record != null) {
            // 查询子表数据
            List<BsProductionRecordItem> itemList = bsProductionRecordItemService.selectBsProductionRecordItemByRecordId(id);
            record.setItemList(itemList);
        }
        return record;
    }

    /**
     * 查询产值记录列表
     *
     * @param bsProductionRecord 产值记录
     * @return 产值记录
     */
    @Override
    public List<BsProductionRecord> selectBsProductionRecordList(BsProductionRecord bsProductionRecord) {
        return bsProductionRecordMapper.selectBsProductionRecordList(bsProductionRecord);
    }

    /**
     * 新增产值记录
     *
     * @param bsProductionRecord 产值记录
     * @return 结果
     */
    @Override
    @Transactional
    public int insertBsProductionRecord(BsProductionRecord bsProductionRecord) {
        bsProductionRecord.setParams(new HashMap<>());
        Date nowDate = DateUtils.getNowDate();
        bsProductionRecord.getParams().put("beginRecordDay", DateUtils.parseDateToStr("yyyy-MM-dd", nowDate) + " 00:00:00");
        bsProductionRecord.getParams().put("endRecordDay", DateUtils.parseDateToStr("yyyy-MM-dd", nowDate) + " 23:59:59");
        if (bsProductionRecordMapper.checkRecordExists(bsProductionRecord) > 0) {
            throw new RuntimeException("当天记录已存在,不可重复录入");
        }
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

        bsProductionRecord.setCustomerId(customerId);
        bsProductionRecord.setAgentId(agentId);
        bsProductionRecord.setCustomerName(customerName);
        bsProductionRecord.setAgentName(agentName);
        bsProductionRecord.setCode(Seq.getId());

        // 设置初始审批状态
        bsProductionRecord.setApprovalStatus("pending");

        // 如果没有子表数据，产值设为0
        if (bsProductionRecord.getItemList() == null || bsProductionRecord.getItemList().isEmpty()) {
            bsProductionRecord.setProductionValue(BigDecimal.ZERO);
        } else {
            // 根据子表数据计算产值
            bsProductionRecord.calculateProductionValue();
        }

        int result = bsProductionRecordMapper.insertBsProductionRecord(bsProductionRecord);

        // 保存子表数据
        if (bsProductionRecord.getItemList() != null && !bsProductionRecord.getItemList().isEmpty()) {
            bsProductionRecordItemService.saveProductionRecordItems(
                bsProductionRecord.getId(),
                bsProductionRecord.getItemList(),
                bsProductionRecord.getCreateBy()
            );

            // 重新计算并更新产值
            updateProductionValue(bsProductionRecord.getId());
        }

        if (result > 0) {
            // 自动创建审批单
            createApprovalOrderForProductionRecord(bsProductionRecord);
        }

        return result;
    }

    @Transactional
    @Override
    public int insertBsProductionRecordBatch(List<BsProductionRecord> bsProductionRecordList) {
        return StreamUtil.of(bsProductionRecordList)
                .mapToInt(this::insertBsProductionRecord)
                .sum();
    }

    /**
     * 修改产值记录
     *
     * @param bsProductionRecord 产值记录
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBsProductionRecord(BsProductionRecord bsProductionRecord) {
        // 如果有子表数据，先保存子表数据
        if (bsProductionRecord.getItemList() != null) {
            // 删除原有子表数据
            bsProductionRecordItemService.deleteBsProductionRecordItemByRecordId(bsProductionRecord.getId());

            if (!bsProductionRecord.getItemList().isEmpty()) {
                // 保存新的子表数据
                bsProductionRecordItemService.saveProductionRecordItems(
                    bsProductionRecord.getId(),
                    bsProductionRecord.getItemList(),
                    bsProductionRecord.getUpdateBy()
                );
            }

            // 重新计算产值
            updateProductionValue(bsProductionRecord.getId());
        }

        int result = bsProductionRecordMapper.updateBsProductionRecord(bsProductionRecord);

        // 如果更新成功且有关联的审批单，同步更新审批单数据
        if (result > 0 && bsProductionRecord.getApprovalOrderId() != null) {
            try {
                // 格式化审批数据
                String updatedData = ApprovalDataFormatter.formatProductionRecordData(bsProductionRecord);

                // 构建审批内容
                String updatedContent = String.format("产值记录审批 - 产值：%.2f，记录日期：%s",
                    bsProductionRecord.getProductionValue() != null ? bsProductionRecord.getProductionValue().doubleValue() : 0.0,
                    bsProductionRecord.getRecordDay() != null ?
                        DateUtils.parseDateToStr("yyyy-MM-dd", bsProductionRecord.getRecordDay()) : DateUtils.parseDateToStr("yyyy-MM-dd", new Date()));

                // 同步更新审批单数据
                bsTenantApprovalOrderService.updateApprovalOrderData(
                    bsProductionRecord.getApprovalOrderId(),
                    updatedData,
                    updatedContent
                );

                log.info("产值记录更新后同步审批单数据成功，记录ID: {}, 审批单ID: {}",
                    bsProductionRecord.getId(), bsProductionRecord.getApprovalOrderId());
            } catch (Exception e) {
                log.error("同步审批单数据失败，记录ID: {}, 审批单ID: {}",
                    bsProductionRecord.getId(), bsProductionRecord.getApprovalOrderId(), e);
                // 不抛出异常，避免影响主业务流程
            }
        }

        return result;
    }

    @Transactional
    @Override
    public int updateBsProductionRecordBatch(List<BsProductionRecord> bsProductionRecordList) {
        return StreamUtil.of(bsProductionRecordList)
                .mapToInt(this::updateBsProductionRecord)
                .sum();
    }

    /**
     * 批量删除产值记录
     *
     * @param ids 需要删除的产值记录主键
     * @return 结果
     */
    @Override
    public int deleteBsProductionRecordByIds(Long[] ids) {
        return bsProductionRecordMapper.deleteBsProductionRecordByIds(ids);
    }

    /**
     * 删除产值记录信息
     *
     * @param id 产值记录主键
     * @return 结果
     */
    @Override
    public int deleteBsProductionRecordById(Long id) {
        return bsProductionRecordMapper.deleteBsProductionRecordById(id);
    }

    @Override
    public Double getSumProductionByTime(Long agentId, Long customerId, String day) {
        return bsProductionRecordMapper.getSumProductionByTime(agentId, customerId, day);
    }

    @Override
    public Double getSumProductionByTimeRange(Long agentId, Long customerId, String currentStart, String currentEnd) {
        return Optional.ofNullable(bsProductionRecordMapper.getSumProductionByTimeRange(agentId, customerId, currentStart, currentEnd)).orElse(0.0);
    }

    /**
     * 更新产值记录的产值字段（基于子表数据计算）
     *
     * @param productionRecordId 产值记录ID
     */
    private void updateProductionValue(Long productionRecordId) {
        Double totalValue = bsProductionRecordItemService.calculateTotalValue(productionRecordId);
        BsProductionRecord record = new BsProductionRecord();
        record.setId(productionRecordId);
        record.setProductionValue(BigDecimal.valueOf(totalValue != null ? totalValue : 0.0));
        bsProductionRecordMapper.updateBsProductionRecord(record);
    }

    @Override
    public Object importProductionRecordData(List<ProductionRecordImportDto> importList) {
        if (importList == null || importList.isEmpty()) {
            Map<String, Object> result = new HashMap<>();
            result.put("items", Collections.emptyList());
            result.put("duplicateInfo", Collections.emptyList());
            result.put("overrideInfo", Collections.emptyList());
            return result;
        }

        // 1. Excel内部去重处理
        Map<String, ProductionRecordImportDto> deduplicatedMap = new LinkedHashMap<>();
        List<String> duplicateInfo = new ArrayList<>();

        for (ProductionRecordImportDto item : importList) {
            // 检查item是否为null
            if (item == null) {
                continue; // 跳过null项
            }

            // 检查产成品编码是否为空
            if (StringUtils.isEmpty(item.getFinishedProductCode())) {
                continue; // 跳过空编码
            }

            String code = item.getFinishedProductCode().trim();
            if (deduplicatedMap.containsKey(code)) {
                duplicateInfo.add(code);
            } else {
                deduplicatedMap.put(code, item);
            }
        }

        // 2. 根据产成品编码查询产成品信息
        List<String> productCodes = new ArrayList<>(deduplicatedMap.keySet());
        List<BsFinishedProduct> finishedProducts = bsFinishedProductService.selectBsFinishedProductByCodes(productCodes);

        // 3. 构建产成品编码到产成品信息的映射
        Map<String, BsFinishedProduct> productMap = finishedProducts.stream()
                .collect(Collectors.toMap(BsFinishedProduct::getCode, product -> product, (existing, replacement) -> existing));

        // 4. 构建返回的产成品列表数据
        List<ProductionRecordItemDto> resultItems = new ArrayList<>();
        List<String> notFoundCodes = new ArrayList<>();

        for (Map.Entry<String, ProductionRecordImportDto> entry : deduplicatedMap.entrySet()) {
            String code = entry.getKey();
            ProductionRecordImportDto importDto = entry.getValue();
            BsFinishedProduct product = productMap.get(code);

            if (product != null) {
                ProductionRecordItemDto itemDto = new ProductionRecordItemDto();
                itemDto.setFinishedProductId(product.getId());
                itemDto.setFinishedProductCode(product.getCode());
                itemDto.setFinishedProductName(product.getName());
                itemDto.setSpec(product.getSpec());
                itemDto.setMarketPrice(product.getMarketPrice());
                itemDto.setQuantity(importDto.getQuantity() != null ? importDto.getQuantity() : BigDecimal.ONE);

                // 计算小计金额
                BigDecimal totalValue = product.getMarketPrice().multiply(itemDto.getQuantity());
                itemDto.setTotalValue(totalValue);
                itemDto.setSelected(true);

                resultItems.add(itemDto);
            } else {
                notFoundCodes.add(code);
            }
        }

        // 5. 构建返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("items", resultItems);
        result.put("duplicateInfo", duplicateInfo);
        result.put("overrideInfo", Collections.emptyList()); // 前端处理覆盖逻辑

        if (!notFoundCodes.isEmpty()) {
            result.put("notFoundCodes", notFoundCodes);
        }

        return result;
    }

    /**
     * 为产值记录创建审批单
     *
     * @param record 产值记录
     */
    private void createApprovalOrderForProductionRecord(BsProductionRecord record) {
        try {
            // 格式化日期
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String recordDayStr = record.getRecordDay() != null ? sdf.format(record.getRecordDay()) : sdf.format(new Date());

            // 构建审批内容
            String content = String.format("产值记录审批 - 产值：%.2f，记录日期：%s",
                record.getProductionValue(), recordDayStr);

            // 构建格式化的审批数据
            String data = ApprovalDataFormatter.formatProductionRecordData(record);

            // 这里需要根据实际情况获取审批配置ID
            Long approvalId = getApprovalIdForProductionRecord(record.getCustomerId(), record.getAgentId());

            if (approvalId != null) {
                // 创建审批单
                int result = bsTenantApprovalOrderService.createApprovalOrder(
                    approvalId,
                    "production_record",
                    record.getId(),
                    content,
                    data,
                    record.getCustomerId(),
                    record.getCustomerName(),
                    record.getAgentId(),
                    record.getAgentName()
                );

                if (result > 0) {
                    log.info("产值记录审批单创建成功，记录ID: {}", record.getId());
                } else {
                    log.warn("产值记录审批单创建失败，记录ID: {}", record.getId());
                }
            } else {
                log.warn("未找到产值记录的审批配置，跳过审批单创建，记录ID: {}", record.getId());
            }

        } catch (Exception e) {
            log.error("创建产值记录审批单失败，记录ID: {}", record.getId(), e);
            // 不抛出异常，避免影响主业务流程
        }
    }

    /**
     * 获取产值记录的审批配置ID
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @return 审批配置ID
     */
    private Long getApprovalIdForProductionRecord(Long customerId, Long agentId) {
        return bsModuleApprovalConfigService.getApprovalIdByTenantAndModule(customerId, agentId, "production_record");
    }
}
