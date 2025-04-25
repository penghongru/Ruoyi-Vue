package com.ruoyi.business.basic.service.impl;

import java.util.List;
import java.util.Optional;

import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsMaterialCostRecordMapper;
import com.ruoyi.business.basic.domain.BsMaterialCostRecord;
import com.ruoyi.business.basic.service.IBsMaterialCostRecordService;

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
    @Resource
    private BsMaterialCostRecordMapper bsMaterialCostRecordMapper;
    @Resource
    private BelongUtil belongUtil;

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
    public int insertBsMaterialCostRecord(BsMaterialCostRecord bsMaterialCostRecord) {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        bsMaterialCostRecord.setCustomerId(customerId);
        bsMaterialCostRecord.setAgentId(agentId);
        bsMaterialCostRecord.setCode(Seq.getId());
        return bsMaterialCostRecordMapper.insertBsMaterialCostRecord(bsMaterialCostRecord);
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
    public int updateBsMaterialCostRecord(BsMaterialCostRecord bsMaterialCostRecord) {
        return bsMaterialCostRecordMapper.updateBsMaterialCostRecord(bsMaterialCostRecord);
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
}
