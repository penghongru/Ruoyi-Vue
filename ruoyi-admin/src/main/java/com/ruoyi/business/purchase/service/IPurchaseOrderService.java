package com.ruoyi.business.purchase.service;

import java.util.List;
import com.ruoyi.business.purchase.domain.PurchaseOrder;
import com.ruoyi.business.purchase.domain.wrapper.PurchaseOrderWrapper;

/**
 * 采购订单Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface IPurchaseOrderService {
    PurchaseOrderWrapper wrapper(PurchaseOrder purchaseOrder);

    /**
     * 查询采购订单
     * 
     * @param id 采购订单主键
     * @return 采购订单
     */
    PurchaseOrderWrapper selectPurchaseOrderById(Long id);

    /**
     * 查询采购订单列表
     * 
     * @param purchaseOrder 采购订单
     * @return 采购订单集合
     */
    List<PurchaseOrder> selectPurchaseOrderList(PurchaseOrder purchaseOrder);

    /**
     * 新增采购订单
     * 
     * @param purchaseOrder 采购订单
     * @return 结果
     */
    int insertPurchaseOrder(PurchaseOrderWrapper purchaseOrder);

    /**
     * 批量新增采购订单
     *
     * @param purchaseOrderList 采购订单集合
     * @return 结果
     */
    int insertPurchaseOrderBatch(List<PurchaseOrderWrapper> purchaseOrderList);

    /**
     * 修改采购订单
     * 
     * @param purchaseOrder 采购订单
     * @return 结果
     */
    int updatePurchaseOrder(PurchaseOrderWrapper purchaseOrder);

    /**
     * 批量修改采购订单
     * 
     * @param purchaseOrderList 采购订单集合
     * @return 结果
     */
    int updatePurchaseOrderBatch(List<PurchaseOrderWrapper> purchaseOrderList);

    /**
     * 批量删除采购订单
     * 
     * @param ids 需要删除的采购订单主键集合
     * @return 结果
     */
    int deletePurchaseOrderByIds(Long[] ids);

    /**
     * 删除采购订单信息
     * 
     * @param id 采购订单主键
     * @return 结果
     */
    int deletePurchaseOrderById(Long id);

    int updatePurchaseOrderOrigin(PurchaseOrderWrapper purchaseOrder);
}
