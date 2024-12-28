package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.OutboundRecord;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 出库记录Mapper接口
 *
 * @author hongru
 * @date 2024-10-19
 */
public interface OutboundRecordMapper {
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
     * 修改出库记录
     *
     * @param outboundRecord 出库记录
     * @return 结果
     */
    int updateOutboundRecord(OutboundRecord outboundRecord);

    /**
     * 删除出库记录
     *
     * @param id 出库记录主键
     * @return 结果
     */
    int deleteOutboundRecordById(Long id);

    /**
     * 批量删除出库记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOutboundRecordByIds(Long[] ids);

    List<Map<String, Object>> sumOutBound(@Param("start") Date start, @Param("end") Date end, @Param("platformConfigId") long platformConfigId);
}
