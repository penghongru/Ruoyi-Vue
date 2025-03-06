package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseOrderProduct;

/**
 * 采购单商品Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface IPurchaseOrderProductService {
    /**
     * 查询采购单商品
     * 
     * @param id 采购单商品主键
     * @return 采购单商品
     */
    PurchaseOrderProduct selectPurchaseOrderProductById(Long id);

    /**
     * 查询采购单商品列表
     * 
     * @param purchaseOrderProduct 采购单商品
     * @return 采购单商品集合
     */
    List<PurchaseOrderProduct> selectPurchaseOrderProductList(PurchaseOrderProduct purchaseOrderProduct);

    /**
     * 新增采购单商品
     * 
     * @param purchaseOrderProduct 采购单商品
     * @return 结果
     */
    int insertPurchaseOrderProduct(PurchaseOrderProduct purchaseOrderProduct);

    /**
     * 批量新增采购单商品
     *
     * @param purchaseOrderProductList 采购单商品集合
     * @return 结果
     */
    int insertPurchaseOrderProductBatch(List<PurchaseOrderProduct> purchaseOrderProductList);

    /**
     * 修改采购单商品
     * 
     * @param purchaseOrderProduct 采购单商品
     * @return 结果
     */
    int updatePurchaseOrderProduct(PurchaseOrderProduct purchaseOrderProduct);

    /**
     * 批量修改采购单商品
     * 
     * @param purchaseOrderProductList 采购单商品集合
     * @return 结果
     */
    int updatePurchaseOrderProductBatch(List<PurchaseOrderProduct> purchaseOrderProductList);

    /**
     * 批量删除采购单商品
     * 
     * @param ids 需要删除的采购单商品主键集合
     * @return 结果
     */
    int deletePurchaseOrderProductByIds(Long[] ids);

    /**
     * 删除采购单商品信息
     * 
     * @param id 采购单商品主键
     * @return 结果
     */
    int deletePurchaseOrderProductById(Long id);
}
