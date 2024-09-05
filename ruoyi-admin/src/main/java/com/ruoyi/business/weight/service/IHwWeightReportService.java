package com.ruoyi.business.weight.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.business.weight.domain.HwWeightReport;

/**
 * 称重上报Service接口
 *
 * @author hongru
 * @date 2024-09-05
 */
public interface IHwWeightReportService {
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
     * 批量新增称重上报
     *
     * @param hwWeightReportList 称重上报集合
     * @return 结果
     */
    int insertHwWeightReportBatch(List<HwWeightReport> hwWeightReportList);

    /**
     * 修改称重上报
     *
     * @param hwWeightReport 称重上报
     * @return 结果
     */
    int updateHwWeightReport(HwWeightReport hwWeightReport);

    /**
     * 批量修改称重上报
     *
     * @param hwWeightReportList 称重上报集合
     * @return 结果
     */
    int updateHwWeightReportBatch(List<HwWeightReport> hwWeightReportList);

    /**
     * 批量删除称重上报
     *
     * @param ids 需要删除的称重上报主键集合
     * @return 结果
     */
    int deleteHwWeightReportByIds(Long[] ids);

    /**
     * 删除称重上报信息
     *
     * @param id 称重上报主键
     * @return 结果
     */
    int deleteHwWeightReportById(Long id);

    Map<String,Object> getCurrentWeightInfo();
}
