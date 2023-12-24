package com.ruoyi.sell.service;

import com.ruoyi.sell.domain.SalesOrder;
import com.ruoyi.sell.domain.SalesOrderWrapper;

import java.util.Date;
import java.util.List;

/**
 * 销售订单Service接口
 * 
 * @author hongru
 * @date 2023-12-22
 */
public interface ISalesOrderService {
    SalesOrderWrapper wrapper(SalesOrder salesOrder);

    /**
     * 查询销售订单
     * 
     * @param id 销售订单主键
     * @return 销售订单
     */
     SalesOrder selectSalesOrderById(Long id);

    /**
     * 查询销售订单列表
     *
     * @param  ids
     * @return 销售订单集合
     */
    List<SalesOrder> selectSalesOrderListByIds(Long[] ids);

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
     SalesOrder insertSalesOrder(SalesOrder salesOrder);

    /**
     * 修改销售订单
     * 
     * @param salesOrder 销售订单
     * @return 结果
     */
     SalesOrder updateSalesOrder(SalesOrder salesOrder);

    /**
     * 批量删除销售订单
     * 
     * @param ids 需要删除的销售订单主键集合
     * @return 结果
     */
     int deleteSalesOrderByIds(Long[] ids);

    /**
     * 删除销售订单信息
     * 
     * @param id 销售订单主键
     * @return 结果
     */
     int deleteSalesOrderById(Long id);

    int countTotal(Date date);

    Long selectSalesOrderListByOrderNum(String orderNum);
}
