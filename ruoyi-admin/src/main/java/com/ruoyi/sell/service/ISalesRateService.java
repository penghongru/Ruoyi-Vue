package com.ruoyi.sell.service;

import java.util.List;
import com.ruoyi.sell.domain.SalesRate;
import com.ruoyi.sell.domain.SalesRateWrapper;

/**
 * 销售评分Service接口
 * 
 * @author hongru
 * @date 2023-12-17
 */
public interface ISalesRateService {
    SalesRateWrapper wrapper(SalesRate salesOrder);

    /**
     * 查询销售评分
     * 
     * @param id 销售评分主键
     * @return 销售评分
     */
     SalesRate selectSalesRateById(Long id);

    /**
     * 查询销售评分列表
     *
     * @param  ids
     * @return 销售评分集合
     */
    List<SalesRate> selectSalesRateListByIds(Long[] ids);

    /**
     * 查询销售评分列表
     * 
     * @param salesRate 销售评分
     * @return 销售评分集合
     */
     List<SalesRate> selectSalesRateList(SalesRate salesRate);

    /**
     * 新增销售评分
     * 
     * @param salesRate 销售评分
     * @return 结果
     */
     SalesRate insertSalesRate(SalesRate salesRate);

    /**
     * 修改销售评分
     * 
     * @param salesRate 销售评分
     * @return 结果
     */
     SalesRate updateSalesRate(SalesRate salesRate);

    /**
     * 批量删除销售评分
     * 
     * @param ids 需要删除的销售评分主键集合
     * @return 结果
     */
     int deleteSalesRateByIds(Long[] ids);

    /**
     * 删除销售评分信息
     * 
     * @param id 销售评分主键
     * @return 结果
     */
     int deleteSalesRateById(Long id);
}
