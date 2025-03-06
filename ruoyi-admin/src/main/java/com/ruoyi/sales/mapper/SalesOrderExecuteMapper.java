package com.ruoyi.sales.mapper;

import java.util.List;
import com.ruoyi.sales.domain.SalesOrderExecute;

/**
 * 销售单执行Mapper接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface SalesOrderExecuteMapper {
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
     * 修改销售单执行
     * 
     * @param salesOrderExecute 销售单执行
     * @return 结果
     */
    int updateSalesOrderExecute(SalesOrderExecute salesOrderExecute);

    /**
     * 删除销售单执行
     * 
     * @param id 销售单执行主键
     * @return 结果
     */
    int deleteSalesOrderExecuteById(Long id);

    /**
     * 批量删除销售单执行
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteSalesOrderExecuteByIds(Long[] ids);
}
