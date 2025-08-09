package com.ruoyi.business.basic.service.impl;

import com.ruoyi.business.basic.domain.BsProductionRecord;
import com.ruoyi.business.basic.domain.BsProductionRecordItem;
import com.ruoyi.business.basic.mapper.BsProductionRecordMapper;
import com.ruoyi.business.basic.service.IBsProductionRecordService;
import com.ruoyi.business.basic.service.IBsProductionRecordItemService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

/**
 * 产值记录Service业务层处理
 *
 * @author hongru
 * @date 2025-04-23
 */
@Service
public class BsProductionRecordServiceImpl implements IBsProductionRecordService {
    @Resource
    private BsProductionRecordMapper bsProductionRecordMapper;
    @Resource
    private IBsProductionRecordItemService bsProductionRecordItemService;
    @Resource
    private BelongUtil belongUtil;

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
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        bsProductionRecord.setCustomerId(customerId);
        bsProductionRecord.setAgentId(agentId);
        bsProductionRecord.setCode(Seq.getId());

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
    @Transactional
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

        return bsProductionRecordMapper.updateBsProductionRecord(bsProductionRecord);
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
        return Optional.ofNullable(bsProductionRecordMapper.getSumProductionByTimeRange(agentId, customerId, currentStart, currentEnd)).orElse(1.0);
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
}
