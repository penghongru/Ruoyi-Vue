package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.SalesOrder;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 销售订单Mapper接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface SalesOrderMapper {
    /**
     * 查询销售订单
     *
     * @param salesOrderId 销售订单主键
     * @return 销售订单
     */
    SalesOrder selectSalesOrderBySalesOrderId(Long salesOrderId);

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
    int insertSalesOrder(SalesOrder salesOrder);

    /**
     * 修改销售订单
     *
     * @param salesOrder 销售订单
     * @return 结果
     */
    int updateSalesOrder(SalesOrder salesOrder);

    /**
     * 删除销售订单
     *
     * @param salesOrderId 销售订单主键
     * @return 结果
     */
    int deleteSalesOrderBySalesOrderId(Long salesOrderId);

    /**
     * 批量删除销售订单
     *
     * @param salesOrderIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteSalesOrderBySalesOrderIds(Long[] salesOrderIds);

    List<SalesOrder> selectSalesOrderByContainerId(@Param("containerId") Long containerId);

    int deleteContainer(@Param("salesOrderId") Long salesOrderId, @Param("containerIds") List<Long> containerIdList);

    int addContainer(@Param("salesOrderId") Long salesOrderId, @Param("containerIds") List<Long> containerIdList);

    List<SalesOrder> selectSalesOrderByTransportId(@Param("transportId") Long transportId);

    int addStorage(@Param("salesOrderId") Long salesOrderId,@Param("storageOrderId") Long storageOrderId);

    int addOutBound(@Param("salesOrderId") Long salesOrderId,@Param("outboundOrderId") Long outboundOrderId);

    int deleteStorage(@Param("salesOrderId") Long salesOrderId);

    int deleteOutbound(@Param("salesOrderId") Long salesOrderId);
}
