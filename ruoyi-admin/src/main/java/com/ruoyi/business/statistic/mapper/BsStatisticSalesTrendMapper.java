package com.ruoyi.business.statistic.mapper;

import java.util.List;
import com.ruoyi.business.statistic.domain.BsStatisticSalesTrend;

/**
 * 销售趋势统计报表Mapper接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface BsStatisticSalesTrendMapper {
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
     * 修改销售趋势统计报表
     * 
     * @param bsStatisticSalesTrend 销售趋势统计报表
     * @return 结果
     */
    int updateBsStatisticSalesTrend(BsStatisticSalesTrend bsStatisticSalesTrend);

    /**
     * 删除销售趋势统计报表
     * 
     * @param id 销售趋势统计报表主键
     * @return 结果
     */
    int deleteBsStatisticSalesTrendById(Long id);

    /**
     * 批量删除销售趋势统计报表
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsStatisticSalesTrendByIds(Long[] ids);
}
