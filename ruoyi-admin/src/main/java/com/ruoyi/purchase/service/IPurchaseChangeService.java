package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseChange;

/**
 * 采购单变更记录Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface IPurchaseChangeService {
    /**
     * 查询采购单变更记录
     * 
     * @param id 采购单变更记录主键
     * @return 采购单变更记录
     */
    PurchaseChange selectPurchaseChangeById(Long id);

    /**
     * 查询采购单变更记录列表
     * 
     * @param purchaseChange 采购单变更记录
     * @return 采购单变更记录集合
     */
    List<PurchaseChange> selectPurchaseChangeList(PurchaseChange purchaseChange);

    /**
     * 新增采购单变更记录
     * 
     * @param purchaseChange 采购单变更记录
     * @return 结果
     */
    int insertPurchaseChange(PurchaseChange purchaseChange);

    /**
     * 批量新增采购单变更记录
     *
     * @param purchaseChangeList 采购单变更记录集合
     * @return 结果
     */
    int insertPurchaseChangeBatch(List<PurchaseChange> purchaseChangeList);

    /**
     * 修改采购单变更记录
     * 
     * @param purchaseChange 采购单变更记录
     * @return 结果
     */
    int updatePurchaseChange(PurchaseChange purchaseChange);

    /**
     * 批量修改采购单变更记录
     * 
     * @param purchaseChangeList 采购单变更记录集合
     * @return 结果
     */
    int updatePurchaseChangeBatch(List<PurchaseChange> purchaseChangeList);

    /**
     * 批量删除采购单变更记录
     * 
     * @param ids 需要删除的采购单变更记录主键集合
     * @return 结果
     */
    int deletePurchaseChangeByIds(Long[] ids);

    /**
     * 删除采购单变更记录信息
     * 
     * @param id 采购单变更记录主键
     * @return 结果
     */
    int deletePurchaseChangeById(Long id);
}
