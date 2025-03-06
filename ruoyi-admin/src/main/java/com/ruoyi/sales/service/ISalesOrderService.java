package com.ruoyi.sales.service;

import java.util.List;
import com.ruoyi.sales.domain.SalesOrder;

/**
 * 销售单Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface ISalesOrderService {
    /**
     * 查询销售单
     * 
     * @param id 销售单主键
     * @return 销售单
     */
    SalesOrder selectSalesOrderById(Long id);

    /**
     * 查询销售单列表
     * 
     * @param salesOrder 销售单
     * @return 销售单集合
     */
    List<SalesOrder> selectSalesOrderList(SalesOrder salesOrder);

    /**
     * 新增销售单
     * 
     * @param salesOrder 销售单
     * @return 结果
     */
    int insertSalesOrder(SalesOrder salesOrder);

    /**
     * 批量新增销售单
     *
     * @param salesOrderList 销售单集合
     * @return 结果
     */
    int insertSalesOrderBatch(List<SalesOrder> salesOrderList);

    /**
     * 修改销售单
     * 
     * @param salesOrder 销售单
     * @return 结果
     */
    int updateSalesOrder(SalesOrder salesOrder);

    /**
     * 批量修改销售单
     * 
     * @param salesOrderList 销售单集合
     * @return 结果
     */
    int updateSalesOrderBatch(List<SalesOrder> salesOrderList);

    /**
     * 批量删除销售单
     * 
     * @param ids 需要删除的销售单主键集合
     * @return 结果
     */
    int deleteSalesOrderByIds(Long[] ids);

    /**
     * 删除销售单信息
     * 
     * @param id 销售单主键
     * @return 结果
     */
    int deleteSalesOrderById(Long id);
}
