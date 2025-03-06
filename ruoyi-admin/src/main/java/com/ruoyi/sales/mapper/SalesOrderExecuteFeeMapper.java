package com.ruoyi.sales.mapper;

import java.util.List;
import com.ruoyi.sales.domain.SalesOrderExecuteFee;

/**
 * 销售执行费用Mapper接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface SalesOrderExecuteFeeMapper {
    /**
     * 查询销售执行费用
     * 
     * @param id 销售执行费用主键
     * @return 销售执行费用
     */
    SalesOrderExecuteFee selectSalesOrderExecuteFeeById(Long id);

    /**
     * 查询销售执行费用列表
     * 
     * @param salesOrderExecuteFee 销售执行费用
     * @return 销售执行费用集合
     */
    List<SalesOrderExecuteFee> selectSalesOrderExecuteFeeList(SalesOrderExecuteFee salesOrderExecuteFee);

    /**
     * 新增销售执行费用
     * 
     * @param salesOrderExecuteFee 销售执行费用
     * @return 结果
     */
    int insertSalesOrderExecuteFee(SalesOrderExecuteFee salesOrderExecuteFee);

    /**
     * 修改销售执行费用
     * 
     * @param salesOrderExecuteFee 销售执行费用
     * @return 结果
     */
    int updateSalesOrderExecuteFee(SalesOrderExecuteFee salesOrderExecuteFee);

    /**
     * 删除销售执行费用
     * 
     * @param id 销售执行费用主键
     * @return 结果
     */
    int deleteSalesOrderExecuteFeeById(Long id);

    /**
     * 批量删除销售执行费用
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteSalesOrderExecuteFeeByIds(Long[] ids);
}
