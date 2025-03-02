package com.ruoyi.business.purchase.mapper;

import java.util.List;
import com.ruoyi.business.purchase.domain.PurchaseOrderContainer;

/**
 * 采购订单集装箱Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface PurchaseOrderContainerMapper {
    /**
     * 查询采购订单集装箱
     * 
     * @param id 采购订单集装箱主键
     * @return 采购订单集装箱
     */
    PurchaseOrderContainer selectPurchaseOrderContainerById(Long id);

    /**
     * 查询采购订单集装箱列表
     * 
     * @param purchaseOrderContainer 采购订单集装箱
     * @return 采购订单集装箱集合
     */
    List<PurchaseOrderContainer> selectPurchaseOrderContainerList(PurchaseOrderContainer purchaseOrderContainer);

    /**
     * 新增采购订单集装箱
     * 
     * @param purchaseOrderContainer 采购订单集装箱
     * @return 结果
     */
    int insertPurchaseOrderContainer(PurchaseOrderContainer purchaseOrderContainer);

    /**
     * 修改采购订单集装箱
     * 
     * @param purchaseOrderContainer 采购订单集装箱
     * @return 结果
     */
    int updatePurchaseOrderContainer(PurchaseOrderContainer purchaseOrderContainer);

    /**
     * 删除采购订单集装箱
     * 
     * @param id 采购订单集装箱主键
     * @return 结果
     */
    int deletePurchaseOrderContainerById(Long id);

    /**
     * 批量删除采购订单集装箱
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePurchaseOrderContainerByIds(Long[] ids);
}
