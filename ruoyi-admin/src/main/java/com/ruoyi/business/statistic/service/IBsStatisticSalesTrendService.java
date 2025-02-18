package com.ruoyi.business.statistic.service;

import java.util.List;
import com.ruoyi.business.statistic.domain.BsStatisticSalesTrend;

/**
 * 销售趋势统计报表Service接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface IBsStatisticSalesTrendService {
    /**
     * 查询销售趋势统计报表
     * 
     * @param id 销售趋势统计报表主键
     * @return 销售趋势统计报表
     */
    BsStatisticSalesTrend selectBsStatisticSalesTrendById(Long id);

    /**
     * 查询销售趋势统计报表列表
     * 
     * @param bsStatisticSalesTrend 销售趋势统计报表
     * @return 销售趋势统计报表集合
     */
    List<BsStatisticSalesTrend> selectBsStatisticSalesTrendList(BsStatisticSalesTrend bsStatisticSalesTrend);

    /**
     * 新增销售趋势统计报表
     * 
     * @param bsStatisticSalesTrend 销售趋势统计报表
     * @return 结果
     */
    int insertBsStatisticSalesTrend(BsStatisticSalesTrend bsStatisticSalesTrend);

    /**
     * 批量新增销售趋势统计报表
     *
     * @param bsStatisticSalesTrendList 销售趋势统计报表集合
     * @return 结果
     */
    int insertBsStatisticSalesTrendBatch(List<BsStatisticSalesTrend> bsStatisticSalesTrendList);

    /**
     * 修改销售趋势统计报表
     * 
     * @param bsStatisticSalesTrend 销售趋势统计报表
     * @return 结果
     */
    int updateBsStatisticSalesTrend(BsStatisticSalesTrend bsStatisticSalesTrend);

    /**
     * 批量修改销售趋势统计报表
     * 
     * @param bsStatisticSalesTrendList 销售趋势统计报表集合
     * @return 结果
     */
    int updateBsStatisticSalesTrendBatch(List<BsStatisticSalesTrend> bsStatisticSalesTrendList);

    /**
     * 批量删除销售趋势统计报表
     * 
     * @param ids 需要删除的销售趋势统计报表主键集合
     * @return 结果
     */
    int deleteBsStatisticSalesTrendByIds(Long[] ids);

    /**
     * 删除销售趋势统计报表信息
     * 
     * @param id 销售趋势统计报表主键
     * @return 结果
     */
    int deleteBsStatisticSalesTrendById(Long id);
}
