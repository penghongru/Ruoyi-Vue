package com.ruoyi.business.service;

import com.ruoyi.business.domain.SalesOrder;
import com.ruoyi.business.domain.request.body.SalesOrderWrapper;

import java.util.List;

/**
 * 销售订单Service接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface ISalesOrderService {
    /**
     * 查询销售订单
     *
     * @param salesOrderId 销售订单主键
     * @return 销售订单
     */
    SalesOrderWrapper selectSalesOrderBySalesOrderId(Long salesOrderId);

    /**
     * 查询销售订单列表
     *
     * @param salesOrder 销售订单
     * @return 销售订单集合
     */
    List<SalesOrder> selectSalesOrderList(SalesOrder salesOrder);

    /**
     * 新增销售订单
     *
     * @param salesOrder 销售订单
     * @return 结果
     */
    int insertSalesOrder(SalesOrderWrapper salesOrder);

    /**
     * 批量新增销售订单
     *
     * @param salesOrderList 销售订单集合
     * @return 结果
     */
    int insertSalesOrderBatch(List<SalesOrderWrapper> salesOrderList);

    /**
     * 修改销售订单
     *
     * @param salesOrder 销售订单
     * @return 结果
     */
    int updateSalesOrder(SalesOrderWrapper salesOrder);

    /**
     * 批量修改销售订单
     *
     * @param salesOrderList 销售订单集合
     * @return 结果
     */
    int updateSalesOrderBatch(List<SalesOrderWrapper> salesOrderList);

    /**
     * 批量删除销售订单
     *
     * @param salesOrderIds 需要删除的销售订单主键集合
     * @return 结果
     */
    int deleteSalesOrderBySalesOrderIds(Long[] salesOrderIds);

    /**
     * 删除销售订单信息
     *
     * @param salesOrderId 销售订单主键
     * @return 结果
     */
    int deleteSalesOrderBySalesOrderId(Long salesOrderId);

    int deleteContainer(Long salesOrderId, String containerIds);

    int addContainer(Long salesOrderId, String containerIds);
}
