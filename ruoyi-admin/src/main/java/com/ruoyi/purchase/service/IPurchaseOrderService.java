package com.ruoyi.purchase.service;

import com.ruoyi.purchase.domain.PurchaseOrder;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;

import java.util.Date;
import java.util.List;

/**
 * 采购单Service接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface IPurchaseOrderService {
    PurchaseOrderWrapper wrapper(PurchaseOrder purchaseOrder);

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
     * @param  ids
     * @return 采购单集合
     */
    List<PurchaseOrder> selectPurchaseOrderListByIds(Long[] ids);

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
     PurchaseOrder insertPurchaseOrder(PurchaseOrderWrapper purchaseOrder);

    /**
     * 修改采购单
     * 
     * @param purchaseOrder 采购单
     * @return 结果
     */
     PurchaseOrder updatePurchaseOrder(PurchaseOrderWrapper purchaseOrder);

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

    int countTotal(Date date);

    Long selectPurchaseOrderByOrderNum(String orderNum);
}
