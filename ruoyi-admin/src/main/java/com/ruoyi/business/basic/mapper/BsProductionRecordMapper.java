package com.ruoyi.business.basic.mapper;

import java.util.Date;
import java.util.List;
import com.ruoyi.business.basic.domain.BsProductionRecord;
import org.apache.ibatis.annotations.Param;

/**
 * 产值记录Mapper接口
 * 
 * @author hongru
 * @date 2025-04-23
 */
public interface BsProductionRecordMapper {
    /**
     * 查询产值记录
     * 
     * @param id 产值记录主键
     * @return 产值记录
     */
    BsProductionRecord selectBsProductionRecordById(Long id);

    /**
     * 查询产值记录列表
     * 
     * @param bsProductionRecord 产值记录
     * @return 产值记录集合
     */
    List<BsProductionRecord> selectBsProductionRecordList(BsProductionRecord bsProductionRecord);

    /**
     * 新增产值记录
     * 
     * @param bsProductionRecord 产值记录
     * @return 结果
     */
    int insertBsProductionRecord(BsProductionRecord bsProductionRecord);

    /**
     * 修改产值记录
     * 
     * @param bsProductionRecord 产值记录
     * @return 结果
     */
    int updateBsProductionRecord(BsProductionRecord bsProductionRecord);

    /**
     * 删除产值记录
     * 
     * @param id 产值记录主键
     * @return 结果
     */
    int deleteBsProductionRecordById(Long id);

    /**
     * 批量删除产值记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsProductionRecordByIds(Long[] ids);

    Integer checkRecordExists(@Param("record") BsProductionRecord record);

    Double getSumProductionByTime(@Param("agentId") Long agentId, @Param("customerId") Long customerId,@Param("day") String day);

    Double getSumProductionByTimeRange(@Param("agentId") Long agentId, @Param("customerId") Long customerId,@Param("timeStart") String timeStart,@Param("timeEnd") String timeEnd);
}
