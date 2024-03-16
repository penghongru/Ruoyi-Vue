package com.ruoyi.business.service;

import com.ruoyi.business.domain.OutboundOrder;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.request.body.OutboundOrderWrapper;
import com.ruoyi.business.domain.request.body.RelOutboundStorage;
import com.ruoyi.business.domain.request.body.RelStorageWrapper;
import com.ruoyi.business.domain.request.body.StorageOrderWrapper;

import java.util.List;

/**
 * 出库单Service接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface IOutboundOrderService {
    /**
     * 查询出库单
     *
     * @param outboundOrderId 出库单主键
     * @return 出库单
     */
    OutboundOrderWrapper selectOutboundOrderByOutboundOrderId(Long outboundOrderId);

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
    int insertOutboundOrder(OutboundOrderWrapper outboundOrder);

    /**
     * 批量新增出库单
     *
     * @param outboundOrderList 出库单集合
     * @return 结果
     */
    int insertOutboundOrderBatch(List<OutboundOrderWrapper> outboundOrderList);

    /**
     * 修改出库单
     *
     * @param outboundOrder 出库单
     * @return 结果
     */
    int updateOutboundOrder(OutboundOrderWrapper outboundOrder);

    /**
     * 批量修改出库单
     *
     * @param outboundOrderList 出库单集合
     * @return 结果
     */
    int updateOutboundOrderBatch(List<OutboundOrderWrapper> outboundOrderList);

    /**
     * 批量删除出库单
     *
     * @param outboundOrderIds 需要删除的出库单主键集合
     * @return 结果
     */
    int deleteOutboundOrderByOutboundOrderIds(Long[] outboundOrderIds);

    /**
     * 删除出库单信息
     *
     * @param outboundOrderId 出库单主键
     * @return 结果
     */
    int deleteOutboundOrderByOutboundOrderId(Long outboundOrderId);

    int addContainer(Long outboundOrderId, String containerIds);

    int deleteContainer(Long outboundOrderId, String containerIds);

    List<PurchaseOrder> selectPurchaseOrderByOutboundOrderId(Long outboundOrderId);

    List<StorageOrderWrapper> selectSuggestStorageOrderByProductId(Long companyId, String suggestType, Long productId, Double productCount);

    int addStorage(Long outboundOrderId, Long storageOrderId, Double productCount);

    int deleteStorage(Long outboundOrderId);

    int addStorageBatch(List<RelOutboundStorage> relOutboundStorages);
}
