package com.ruoyi.business.service;

import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.FinanceAgreement;
import com.ruoyi.business.domain.PurchaseOrder;

import java.util.List;

/**
 * 采购单Service接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface IPurchaseOrderService {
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
     * @param purchaseOrderIds 需要删除的采购单主键集合
     * @return 结果
     */
    int deletePurchaseOrderByPurchaseOrderIds(Long[] purchaseOrderIds);

    /**
     * 删除采购单信息
     *
     * @param purchaseOrderId 采购单主键
     * @return 结果
     */
    int deletePurchaseOrderByPurchaseOrderId(Long purchaseOrderId);

    int addContainer(Long purchaseOrderId, String containerIds);

    int deleteContainer(Long purchaseOrderId, String containerIds);

    int addFinance(Long purchaseOrderId, String financeIds);

    int deleteFinance(Long purchaseOrderId, String financeIds);

    List<Container> selectContainerByPurchaseOrderId(Long purchaseOrderId);

    List<FinanceAgreement> selectFinanceAgreementByPurchaseOrderId(Long purchaseOrderId);
}
