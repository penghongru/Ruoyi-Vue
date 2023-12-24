package com.ruoyi.sell.mapper;

import com.ruoyi.sell.domain.SalesOrderDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 销售订单详情Mapper接口
 * 
 * @author hongru
 * @date 2023-12-22
 */
public interface SalesOrderDetailMapper {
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
     * @param salesOrderDetail 销售订单详情
     * @return 销售订单详情集合
     */
     List<SalesOrderDetail> selectSalesOrderDetailList(SalesOrderDetail salesOrderDetail);

    /**
     * 查询销售订单详情列表
     *
     * @param  ids
     * @return 销售订单详情集合
     */
     List<SalesOrderDetail> selectSalesOrderDetailListByIds(Long[] ids);

    /**
     * 新增销售订单详情
     * 
     * @param salesOrderDetail 销售订单详情
     * @return 结果
     */
     int insertSalesOrderDetail(SalesOrderDetail salesOrderDetail);

    /**
     * 修改销售订单详情
     * 
     * @param salesOrderDetail 销售订单详情
     * @return 结果
     */
     int updateSalesOrderDetail(SalesOrderDetail salesOrderDetail);

    /**
     * 删除销售订单详情
     * 
     * @param id 销售订单详情主键
     * @return 结果
     */
     int deleteSalesOrderDetailById(Long id);

    /**
     * 批量删除销售订单详情
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteSalesOrderDetailByIds(Long[] ids);

    Long selectSalesOrderDetailByContainerId(@Param("containerId") Long containerId);
}
