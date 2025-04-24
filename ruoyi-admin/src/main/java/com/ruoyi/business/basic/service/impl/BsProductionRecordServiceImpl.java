package com.ruoyi.business.basic.service.impl;

import com.ruoyi.business.basic.domain.BsProductionRecord;
import com.ruoyi.business.basic.mapper.BsProductionRecordMapper;
import com.ruoyi.business.basic.service.IBsProductionRecordService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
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
    private BelongUtil belongUtil;

    /**
     * 查询产值记录
     *
     * @param id 产值记录主键
     * @return 产值记录
     */
    @Override
    public BsProductionRecord selectBsProductionRecordById(Long id) {
        return bsProductionRecordMapper.selectBsProductionRecordById(id);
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
        return bsProductionRecordMapper.insertBsProductionRecord(bsProductionRecord);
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
    public int updateBsProductionRecord(BsProductionRecord bsProductionRecord) {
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
}
