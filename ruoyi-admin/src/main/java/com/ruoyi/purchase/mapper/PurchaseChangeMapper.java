package com.ruoyi.purchase.mapper;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseChange;

/**
 * 采购单变更记录Mapper接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface PurchaseChangeMapper {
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
     * 修改采购单变更记录
     * 
     * @param purchaseChange 采购单变更记录
     * @return 结果
     */
    int updatePurchaseChange(PurchaseChange purchaseChange);

    /**
     * 删除采购单变更记录
     * 
     * @param id 采购单变更记录主键
     * @return 结果
     */
    int deletePurchaseChangeById(Long id);

    /**
     * 批量删除采购单变更记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePurchaseChangeByIds(Long[] ids);
}
