package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseScore;

/**
 * 采购评分Service接口
 * 
 * @author hongru
 * @date 2023-12-02
 */
public interface IPurchaseScoreService {
    /**
     * 查询采购评分
     * 
     * @param id 采购评分主键
     * @return 采购评分
     */
     PurchaseScore selectPurchaseScoreById(Long id);

    /**
     * 查询采购评分列表
     * 
     * @param purchaseScore 采购评分
     * @return 采购评分集合
     */
     List<PurchaseScore> selectPurchaseScoreList(PurchaseScore purchaseScore);

    /**
     * 新增采购评分
     * 
     * @param purchaseScore 采购评分
     * @return 结果
     */
     int insertPurchaseScore(PurchaseScore purchaseScore);

    /**
     * 修改采购评分
     * 
     * @param purchaseScore 采购评分
     * @return 结果
     */
     int updatePurchaseScore(PurchaseScore purchaseScore);

    /**
     * 批量删除采购评分
     * 
     * @param ids 需要删除的采购评分主键集合
     * @return 结果
     */
     int deletePurchaseScoreByIds(Long[] ids);

    /**
     * 删除采购评分信息
     * 
     * @param id 采购评分主键
     * @return 结果
     */
     int deletePurchaseScoreById(Long id);
}
