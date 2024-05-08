package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.OutboundOrder;
import com.ruoyi.business.domain.request.body.RelOutboundStorage;
import com.ruoyi.business.domain.request.body.RelOutboundWrapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 出库单Mapper接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface OutboundOrderMapper {
    /**
     * 查询出库单
     *
     * @param outboundOrderId 出库单主键
     * @return 出库单
     */
    OutboundOrder selectOutboundOrderByOutboundOrderId(Long outboundOrderId);

    /**
     * 查询出库单列表
     *
     * @param outboundOrder 出库单
     * @return 出库单集合
     */
    List<OutboundOrder> selectOutboundOrderList(OutboundOrder outboundOrder);

    /**
     * 新增出库单
     *
     * @param outboundOrder 出库单
     * @return 结果
     */
    int insertOutboundOrder(OutboundOrder outboundOrder);

    /**
     * 修改出库单
     *
     * @param outboundOrder 出库单
     * @return 结果
     */
    int updateOutboundOrder(OutboundOrder outboundOrder);

    /**
     * 删除出库单
     *
     * @param outboundOrderId 出库单主键
     * @return 结果
     */
    int deleteOutboundOrderByOutboundOrderId(Long outboundOrderId);

    /**
     * 批量删除出库单
     *
     * @param outboundOrderIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOutboundOrderByOutboundOrderIds(Long[] outboundOrderIds);

    List<OutboundOrder> selectOutboundOrderByContainerId(@Param("containerId") Long containerId);

    int addContainer(@Param("outboundOrderId") Long outboundOrderId, @Param("containerIds") List<Long> containerIdList);

    int deleteContainer(@Param("outboundOrderId") Long outboundOrderId, @Param("containerIds") List<Long> containerIdList);

    int addStorage(@Param("outboundOrderId") Long outboundOrderId, @Param("storageOrderId") Long storageOrderId, @Param("productCount") Double productCount);

    int deleteStorage(@Param("outboundOrderId") Long outboundOrderId);

    int addStorageBatch(@Param("relList") List<RelOutboundStorage> relOutboundStorages);

    List<RelOutboundWrapper> selectRelOutboundOrderByStorageOrderId(@Param("storageOrderId") Long storageOrderId);

    Double selectOutboundProductStock(@Param("companyId") Long companyId, @Param("productId") Long productId);

    List<OutboundOrder> selectOutboundOrderBySalesId(@Param("salesOrderId") Long salesOrderId);
}
