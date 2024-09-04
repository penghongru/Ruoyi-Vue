package com.ruoyi.business.weight.mapper;

import java.util.List;
import com.ruoyi.business.weight.domain.HwWeightReport;

/**
 * 称重上报Mapper接口
 * 
 * @author hongru
 * @date 2024-09-05
 */
public interface HwWeightReportMapper {
    /**
     * 查询称重上报
     * 
     * @param id 称重上报主键
     * @return 称重上报
     */
    HwWeightReport selectHwWeightReportById(Long id);

    /**
     * 查询称重上报列表
     * 
     * @param hwWeightReport 称重上报
     * @return 称重上报集合
     */
    List<HwWeightReport> selectHwWeightReportList(HwWeightReport hwWeightReport);

    /**
     * 新增称重上报
     * 
     * @param hwWeightReport 称重上报
     * @return 结果
     */
    int insertHwWeightReport(HwWeightReport hwWeightReport);

    /**
     * 修改称重上报
     * 
     * @param hwWeightReport 称重上报
     * @return 结果
     */
    int updateHwWeightReport(HwWeightReport hwWeightReport);

    /**
     * 删除称重上报
     * 
     * @param id 称重上报主键
     * @return 结果
     */
    int deleteHwWeightReportById(Long id);

    /**
     * 批量删除称重上报
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteHwWeightReportByIds(Long[] ids);
}
