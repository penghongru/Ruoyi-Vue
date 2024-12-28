package com.ruoyi.business.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.ruoyi.business.domain.OutboundRecord;

/**
 * 出库记录Service接口
 *
 * @author hongru
 * @date 2024-10-19
 */
public interface IOutboundRecordService {
    /**
     * 查询出库记录
     *
     * @param id 出库记录主键
     * @return 出库记录
     */
    OutboundRecord selectOutboundRecordById(Long id);

    /**
     * 查询出库记录列表
     *
     * @param outboundRecord 出库记录
     * @return 出库记录集合
     */
    List<OutboundRecord> selectOutboundRecordList(OutboundRecord outboundRecord);

    /**
     * 新增出库记录
     *
     * @param outboundRecord 出库记录
     * @return 结果
     */
    int insertOutboundRecord(OutboundRecord outboundRecord);

    /**
     * 批量新增出库记录
     *
     * @param outboundRecordList 出库记录集合
     * @return 结果
     */
    int insertOutboundRecordBatch(List<OutboundRecord> outboundRecordList);

    /**
     * 修改出库记录
     *
     * @param outboundRecord 出库记录
     * @return 结果
     */
    int updateOutboundRecord(OutboundRecord outboundRecord);

    /**
     * 批量修改出库记录
     *
     * @param outboundRecordList 出库记录集合
     * @return 结果
     */
    int updateOutboundRecordBatch(List<OutboundRecord> outboundRecordList);

    /**
     * 批量删除出库记录
     *
     * @param ids 需要删除的出库记录主键集合
     * @return 结果
     */
    int deleteOutboundRecordByIds(Long[] ids);

    /**
     * 删除出库记录信息
     *
     * @param id 出库记录主键
     * @return 结果
     */
    int deleteOutboundRecordById(Long id);

    List<Map<String,Object>> sumOutBound(Date start, Date end, long platformConfigId);

    String checkRecord(Long recordId);
}
