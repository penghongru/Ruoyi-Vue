package com.ruoyi.sales.service;

import java.util.List;
import com.ruoyi.sales.domain.SalesOrderExecute;

/**
 * 销售单执行Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface ISalesOrderExecuteService {
    /**
     * 查询销售单执行
     * 
     * @param id 销售单执行主键
     * @return 销售单执行
     */
    SalesOrderExecute selectSalesOrderExecuteById(Long id);

    /**
     * 查询销售单执行列表
     * 
     * @param salesOrderExecute 销售单执行
     * @return 销售单执行集合
     */
    List<SalesOrderExecute> selectSalesOrderExecuteList(SalesOrderExecute salesOrderExecute);

    /**
     * 新增销售单执行
     * 
     * @param salesOrderExecute 销售单执行
     * @return 结果
     */
    int insertSalesOrderExecute(SalesOrderExecute salesOrderExecute);

    /**
     * 批量新增销售单执行
     *
     * @param salesOrderExecuteList 销售单执行集合
     * @return 结果
     */
    int insertSalesOrderExecuteBatch(List<SalesOrderExecute> salesOrderExecuteList);

    /**
     * 修改销售单执行
     * 
     * @param salesOrderExecute 销售单执行
     * @return 结果
     */
    int updateSalesOrderExecute(SalesOrderExecute salesOrderExecute);

    /**
     * 批量修改销售单执行
     * 
     * @param salesOrderExecuteList 销售单执行集合
     * @return 结果
     */
    int updateSalesOrderExecuteBatch(List<SalesOrderExecute> salesOrderExecuteList);

    /**
     * 批量删除销售单执行
     * 
     * @param ids 需要删除的销售单执行主键集合
     * @return 结果
     */
    int deleteSalesOrderExecuteByIds(Long[] ids);

    /**
     * 删除销售单执行信息
     * 
     * @param id 销售单执行主键
     * @return 结果
     */
    int deleteSalesOrderExecuteById(Long id);
}
