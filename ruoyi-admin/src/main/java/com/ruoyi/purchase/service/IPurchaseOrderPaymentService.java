package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseOrderPayment;

/**
 * 采购单付款明细Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface IPurchaseOrderPaymentService {
    /**
     * 查询采购单付款明细
     * 
     * @param id 采购单付款明细主键
     * @return 采购单付款明细
     */
    PurchaseOrderPayment selectPurchaseOrderPaymentById(Long id);

    /**
     * 查询采购单付款明细列表
     * 
     * @param purchaseOrderPayment 采购单付款明细
     * @return 采购单付款明细集合
     */
    List<PurchaseOrderPayment> selectPurchaseOrderPaymentList(PurchaseOrderPayment purchaseOrderPayment);

    /**
     * 新增采购单付款明细
     * 
     * @param purchaseOrderPayment 采购单付款明细
     * @return 结果
     */
    int insertPurchaseOrderPayment(PurchaseOrderPayment purchaseOrderPayment);

    /**
     * 批量新增采购单付款明细
     *
     * @param purchaseOrderPaymentList 采购单付款明细集合
     * @return 结果
     */
    int insertPurchaseOrderPaymentBatch(List<PurchaseOrderPayment> purchaseOrderPaymentList);

    /**
     * 修改采购单付款明细
     * 
     * @param purchaseOrderPayment 采购单付款明细
     * @return 结果
     */
    int updatePurchaseOrderPayment(PurchaseOrderPayment purchaseOrderPayment);

    /**
     * 批量修改采购单付款明细
     * 
     * @param purchaseOrderPaymentList 采购单付款明细集合
     * @return 结果
     */
    int updatePurchaseOrderPaymentBatch(List<PurchaseOrderPayment> purchaseOrderPaymentList);

    /**
     * 批量删除采购单付款明细
     * 
     * @param ids 需要删除的采购单付款明细主键集合
     * @return 结果
     */
    int deletePurchaseOrderPaymentByIds(Long[] ids);

    /**
     * 删除采购单付款明细信息
     * 
     * @param id 采购单付款明细主键
     * @return 结果
     */
    int deletePurchaseOrderPaymentById(Long id);
}
