package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseOrder;

/**
 * 采购单Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface IPurchaseOrderService {
    /**
     * 查询采购单
     * 
     * @param id 采购单主键
     * @return 采购单
     */
    PurchaseOrder selectPurchaseOrderById(Long id);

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
     * 批量新增采购单
     *
     * @param purchaseOrderList 采购单集合
     * @return 结果
     */
    int insertPurchaseOrderBatch(List<PurchaseOrder> purchaseOrderList);

    /**
     * 修改采购单
     * 
     * @param purchaseOrder 采购单
     * @return 结果
     */
    int updatePurchaseOrder(PurchaseOrder purchaseOrder);

    /**
     * 批量修改采购单
     * 
     * @param purchaseOrderList 采购单集合
     * @return 结果
     */
    int updatePurchaseOrderBatch(List<PurchaseOrder> purchaseOrderList);

    /**
     * 批量删除采购单
     * 
     * @param ids 需要删除的采购单主键集合
     * @return 结果
     */
    int deletePurchaseOrderByIds(Long[] ids);

    /**
     * 删除采购单信息
     * 
     * @param id 采购单主键
     * @return 结果
     */
    int deletePurchaseOrderById(Long id);
}
