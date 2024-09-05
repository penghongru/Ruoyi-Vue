package com.ruoyi.business.weight.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.google.common.collect.ImmutableMap;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.weight.mapper.HwWeightReportMapper;
import com.ruoyi.business.weight.domain.HwWeightReport;
import com.ruoyi.business.weight.service.IHwWeightReportService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 称重上报Service业务层处理
 *
 * @author hongru
 * @date 2024-09-05
 */
@Service
public class HwWeightReportServiceImpl implements IHwWeightReportService {
    @Resource
    private HwWeightReportMapper hwWeightReportMapper;

    /**
     * 查询称重上报
     *
     * @param id 称重上报主键
     * @return 称重上报
     */
    @Override
    public HwWeightReport selectHwWeightReportById(Long id) {
        return hwWeightReportMapper.selectHwWeightReportById(id);
    }

    /**
     * 查询称重上报列表
     *
     * @param hwWeightReport 称重上报
     * @return 称重上报
     */
    @Override
    public List<HwWeightReport> selectHwWeightReportList(HwWeightReport hwWeightReport) {
        return hwWeightReportMapper.selectHwWeightReportList(hwWeightReport);
    }

    /**
     * 新增称重上报
     *
     * @param hwWeightReport 称重上报
     * @return 结果
     */
    @Override
    public int insertHwWeightReport(HwWeightReport hwWeightReport) {
        return hwWeightReportMapper.insertHwWeightReport(hwWeightReport);
    }

    @Transactional
    @Override
    public int insertHwWeightReportBatch(List<HwWeightReport> hwWeightReportList) {
        return StreamUtil.of(hwWeightReportList)
                .mapToInt(this::insertHwWeightReport)
                .sum();
    }

    /**
     * 修改称重上报
     *
     * @param hwWeightReport 称重上报
     * @return 结果
     */
    @Override
    public int updateHwWeightReport(HwWeightReport hwWeightReport) {
        return hwWeightReportMapper.updateHwWeightReport(hwWeightReport);
    }

    @Transactional
    @Override
    public int updateHwWeightReportBatch(List<HwWeightReport> hwWeightReportList) {
        return StreamUtil.of(hwWeightReportList)
                .mapToInt(this::updateHwWeightReport)
                .sum();
    }

    /**
     * 批量删除称重上报
     *
     * @param ids 需要删除的称重上报主键
     * @return 结果
     */
    @Override
    public int deleteHwWeightReportByIds(Long[] ids) {
        return hwWeightReportMapper.deleteHwWeightReportByIds(ids);
    }

    /**
     * 删除称重上报信息
     *
     * @param id 称重上报主键
     * @return 结果
     */
    @Override
    public int deleteHwWeightReportById(Long id) {
        return hwWeightReportMapper.deleteHwWeightReportById(id);
    }

    @Override
    public Map<String, Object> getCurrentWeightInfo() {
        return ImmutableMap.of("weight",Math.random() * 100);
    }
}
