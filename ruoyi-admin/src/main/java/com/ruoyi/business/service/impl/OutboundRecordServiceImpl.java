package com.ruoyi.business.service.impl;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.OutboundRecordMapper;
import com.ruoyi.business.domain.OutboundRecord;
import com.ruoyi.business.service.IOutboundRecordService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 出库记录Service业务层处理
 *
 * @author hongru
 * @date 2024-10-19
 */
@Service
public class OutboundRecordServiceImpl implements IOutboundRecordService {
    @Resource
    private OutboundRecordMapper outboundRecordMapper;

    /**
     * 查询出库记录
     *
     * @param id 出库记录主键
     * @return 出库记录
     */
    @Override
    public OutboundRecord selectOutboundRecordById(Long id) {
        return outboundRecordMapper.selectOutboundRecordById(id);
    }

    /**
     * 查询出库记录列表
     *
     * @param outboundRecord 出库记录
     * @return 出库记录
     */
    @Override
    public List<OutboundRecord> selectOutboundRecordList(OutboundRecord outboundRecord) {
        return outboundRecordMapper.selectOutboundRecordList(outboundRecord);
    }

    /**
     * 新增出库记录
     *
     * @param outboundRecord 出库记录
     * @return 结果
     */
    @Override
    public int insertOutboundRecord(OutboundRecord outboundRecord) {
        return outboundRecordMapper.insertOutboundRecord(outboundRecord);
    }

    @Transactional
    @Override
    public int insertOutboundRecordBatch(List<OutboundRecord> outboundRecordList) {
        return StreamUtil.of(outboundRecordList)
                .mapToInt(this::insertOutboundRecord)
                .sum();
    }

    /**
     * 修改出库记录
     *
     * @param outboundRecord 出库记录
     * @return 结果
     */
    @Override
    public int updateOutboundRecord(OutboundRecord outboundRecord) {
        return outboundRecordMapper.updateOutboundRecord(outboundRecord);
    }

    @Transactional
    @Override
    public int updateOutboundRecordBatch(List<OutboundRecord> outboundRecordList) {
        return StreamUtil.of(outboundRecordList)
                .mapToInt(this::updateOutboundRecord)
                .sum();
    }

    /**
     * 批量删除出库记录
     *
     * @param ids 需要删除的出库记录主键
     * @return 结果
     */
    @Override
    public int deleteOutboundRecordByIds(Long[] ids) {
        return outboundRecordMapper.deleteOutboundRecordByIds(ids);
    }

    /**
     * 删除出库记录信息
     *
     * @param id 出库记录主键
     * @return 结果
     */
    @Override
    public int deleteOutboundRecordById(Long id) {
        return outboundRecordMapper.deleteOutboundRecordById(id);
    }

    @Override
    public List<Map<String, Object>> sumOutBound(Date start, Date end) {
        return outboundRecordMapper.sumOutBound(start, end);
    }
}
