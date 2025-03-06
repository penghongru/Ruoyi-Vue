package com.ruoyi.purchase.mapper;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseOrderProduct;

/**
 * 采购单商品Mapper接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface PurchaseOrderProductMapper {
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
     * 修改采购单商品
     * 
     * @param purchaseOrderProduct 采购单商品
     * @return 结果
     */
    int updatePurchaseOrderProduct(PurchaseOrderProduct purchaseOrderProduct);

    /**
     * 删除采购单商品
     * 
     * @param id 采购单商品主键
     * @return 结果
     */
    int deletePurchaseOrderProductById(Long id);

    /**
     * 批量删除采购单商品
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePurchaseOrderProductByIds(Long[] ids);
}
