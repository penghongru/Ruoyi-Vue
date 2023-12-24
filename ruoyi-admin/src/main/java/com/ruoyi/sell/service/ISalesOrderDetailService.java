package com.ruoyi.sell.service;

import com.ruoyi.sell.domain.SalesOrderDetail;
import com.ruoyi.sell.domain.SalesOrderDetailLedger;
import com.ruoyi.sell.domain.SalesOrderDetailWrapper;

import java.util.List;
import java.util.Map;

/**
 * 销售订单详情Service接口
 * 
 * @author hongru
 * @date 2023-12-22
 */
public interface ISalesOrderDetailService {
    SalesOrderDetailWrapper wrapper(SalesOrderDetail salesOrder);

    SalesOrderDetailLedger ledger(SalesOrderDetail salesOrderDetail);

    /**
     * 查询销售订单详情
     * 
     * @param id 销售订单详情主键
     * @return 销售订单详情
     */
     SalesOrderDetail selectSalesOrderDetailById(Long id);

    /**
     * 查询销售订单详情列表
     *
     * @param  ids
     * @return 销售订单详情集合
     */
    List<SalesOrderDetail> selectSalesOrderDetailListByIds(Long[] ids);

    /**
     * 查询销售订单详情列表
     * 
     * @param salesOrderDetail 销售订单详情
     * @return 销售订单详情集合
     */
     List<SalesOrderDetail> selectSalesOrderDetailList(SalesOrderDetail salesOrderDetail);

    /**
     * 新增销售订单详情
     * 
     * @param salesOrderDetail 销售订单详情
     * @return 结果
     */
     SalesOrderDetail insertSalesOrderDetail(SalesOrderDetail salesOrderDetail);

    /**
     * 修改销售订单详情
     * 
     * @param salesOrderDetail 销售订单详情
     * @return 结果
     */
     SalesOrderDetail updateSalesOrderDetail(SalesOrderDetail salesOrderDetail);

    /**
     * 批量删除销售订单详情
     * 
     * @param ids 需要删除的销售订单详情主键集合
     * @return 结果
     */
     int deleteSalesOrderDetailByIds(Long[] ids);

    /**
     * 删除销售订单详情信息
     * 
     * @param id 销售订单详情主键
     * @return 结果
     */
     int deleteSalesOrderDetailById(Long id);

    int importSalesOrderDetail(List<Map<String, String>> importInfo);
}
