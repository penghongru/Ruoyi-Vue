package com.ruoyi.business.purchase.mapper;

import java.util.List;
import com.ruoyi.business.purchase.domain.PurchaseOrderPayment;

/**
 * 采购订单付款明细Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface PurchaseOrderPaymentMapper {
    /**
     * 查询采购订单付款明细
     * 
     * @param id 采购订单付款明细主键
     * @return 采购订单付款明细
     */
    PurchaseOrderPayment selectPurchaseOrderPaymentById(Long id);

    /**
     * 查询采购订单付款明细列表
     * 
     * @param purchaseOrderPayment 采购订单付款明细
     * @return 采购订单付款明细集合
     */
    List<PurchaseOrderPayment> selectPurchaseOrderPaymentList(PurchaseOrderPayment purchaseOrderPayment);

    /**
     * 新增采购订单付款明细
     * 
     * @param purchaseOrderPayment 采购订单付款明细
     * @return 结果
     */
    int insertPurchaseOrderPayment(PurchaseOrderPayment purchaseOrderPayment);

    /**
     * 修改采购订单付款明细
     * 
     * @param purchaseOrderPayment 采购订单付款明细
     * @return 结果
     */
    int updatePurchaseOrderPayment(PurchaseOrderPayment purchaseOrderPayment);

    /**
     * 删除采购订单付款明细
     * 
     * @param id 采购订单付款明细主键
     * @return 结果
     */
    int deletePurchaseOrderPaymentById(Long id);

    /**
     * 批量删除采购订单付款明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePurchaseOrderPaymentByIds(Long[] ids);
}
