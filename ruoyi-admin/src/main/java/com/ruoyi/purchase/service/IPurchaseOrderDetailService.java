package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseOrderDetail;
import com.ruoyi.purchase.domain.PurchaseOrderDetailWrapper;

/**
 * 采购单详情Service接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface IPurchaseOrderDetailService {
    PurchaseOrderDetailWrapper wrapper(PurchaseOrderDetail purchaseOrderDetail);

    /**
     * 查询采购单详情
     * 
     * @param id 采购单详情主键
     * @return 采购单详情
     */
     PurchaseOrderDetail selectPurchaseOrderDetailById(Long id);

    /**
     * 查询采购单详情列表
     * 
     * @param purchaseOrderDetail 采购单详情
     * @return 采购单详情集合
     */
     List<PurchaseOrderDetail> selectPurchaseOrderDetailList(PurchaseOrderDetail purchaseOrderDetail);

    /**
     * 新增采购单详情
     * 
     * @param purchaseOrderDetail 采购单详情
     * @return 结果
     */
     PurchaseOrderDetail insertPurchaseOrderDetail(PurchaseOrderDetail purchaseOrderDetail);

    /**
     * 修改采购单详情
     * 
     * @param purchaseOrderDetail 采购单详情
     * @return 结果
     */
     PurchaseOrderDetail updatePurchaseOrderDetail(PurchaseOrderDetail purchaseOrderDetail);

    /**
     * 批量删除采购单详情
     * 
     * @param ids 需要删除的采购单详情主键集合
     * @return 结果
     */
     int deletePurchaseOrderDetailByIds(Long[] ids);

    /**
     * 删除采购单详情信息
     * 
     * @param id 采购单详情主键
     * @return 结果
     */
     int deletePurchaseOrderDetailById(Long id);
}
