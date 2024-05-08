package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.PurchaseOrder;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 采购单Mapper接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface PurchaseOrderMapper {
    /**
     * 查询采购单
     *
     * @param purchaseOrderId 采购单主键
     * @return 采购单
     */
    PurchaseOrder selectPurchaseOrderByPurchaseOrderId(Long purchaseOrderId);

    /**
     * 查询采购单列表
     *
     * @param purchaseOrder 采购单
     * @return 采购单集合
     */
    List<PurchaseOrder> selectPurchaseOrderList(PurchaseOrder purchaseOrder);

    /**
     * 新增采购单
     *
     * @param purchaseOrder 采购单
     * @return 结果
     */
    int insertPurchaseOrder(PurchaseOrder purchaseOrder);

    /**
     * 修改采购单
     *
     * @param purchaseOrder 采购单
     * @return 结果
     */
    int updatePurchaseOrder(PurchaseOrder purchaseOrder);

    /**
     * 删除采购单
     *
     * @param purchaseOrderId 采购单主键
     * @return 结果
     */
    int deletePurchaseOrderByPurchaseOrderId(Long purchaseOrderId);

    /**
     * 批量删除采购单
     *
     * @param purchaseOrderIds 需要删除的数据主键集合
     * @return 结果
     */
    int deletePurchaseOrderByPurchaseOrderIds(Long[] purchaseOrderIds);

    int addContainer(@Param("purchaseOrderId") Long purchaseOrderId, @Param("containerIds") List<Long> containerIds);

    int deleteContainer(@Param("purchaseOrderId") Long purchaseOrderId, @Param("containerIds") List<Long> containerIds);

    List<PurchaseOrder> selectPurchaseByContainerId(@Param("containerId") Long containerId);

    int addFinance(@Param("purchaseOrderId") Long purchaseOrderId, @Param("financeIds") List<Long> financeIdList);

    int deleteFinance(@Param("purchaseOrderId") Long purchaseOrderId, @Param("financeIds") List<Long> financeIdList);

    int addStorage(@Param("purchaseOrderId") Long purchaseOrderId, @Param("storageIds") List<Long> storageIdList);

    int deleteStorage(@Param("purchaseOrderId") Long purchaseOrderId, @Param("storageIds") List<Long> storageIdList);

    List<PurchaseOrder> selectPurchaseByStorageOrderId(@Param("storageOrderId") Long storageOrderId);

    List<PurchaseOrder> selectPurchaseByOutboundOrderId(@Param("outboundOrderId") Long outboundOrderId);

    List<PurchaseOrder> selectPurchaseByTransportId(@Param("transportId") Long transportId);

    List<PurchaseOrder> selectPurchaseBySalesOrderId(@Param("salesOrderId") Long salesOrderId);
}
