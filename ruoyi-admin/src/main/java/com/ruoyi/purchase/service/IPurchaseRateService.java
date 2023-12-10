package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseRate;
import com.ruoyi.purchase.domain.PurchaseRateWrapper;

/**
 * 采购评分Service接口
 * 
 * @author hongru
 * @date 2023-12-10
 */
public interface IPurchaseRateService {
    PurchaseRateWrapper wrapper(PurchaseRate purchaseRate);

    /**
     * 查询采购评分
     * 
     * @param id 采购评分主键
     * @return 采购评分
     */
     PurchaseRate selectPurchaseRateById(Long id);

    /**
     * 查询采购评分列表
     * 
     * @param purchaseRate 采购评分
     * @return 采购评分集合
     */
     List<PurchaseRate> selectPurchaseRateList(PurchaseRate purchaseRate);

    /**
     * 新增采购评分
     * 
     * @param purchaseRate 采购评分
     * @return 结果
     */
     PurchaseRate insertPurchaseRate(PurchaseRate purchaseRate);

    /**
     * 修改采购评分
     * 
     * @param purchaseRate 采购评分
     * @return 结果
     */
     PurchaseRate updatePurchaseRate(PurchaseRate purchaseRate);

    /**
     * 批量删除采购评分
     * 
     * @param ids 需要删除的采购评分主键集合
     * @return 结果
     */
     int deletePurchaseRateByIds(Long[] ids);

    /**
     * 删除采购评分信息
     * 
     * @param id 采购评分主键
     * @return 结果
     */
     int deletePurchaseRateById(Long id);
}
