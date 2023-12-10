package com.ruoyi.purchase.mapper;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseRate;

/**
 * 采购评分Mapper接口
 * 
 * @author hongru
 * @date 2023-12-10
 */
public interface PurchaseRateMapper {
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
     int insertPurchaseRate(PurchaseRate purchaseRate);

    /**
     * 修改采购评分
     * 
     * @param purchaseRate 采购评分
     * @return 结果
     */
     int updatePurchaseRate(PurchaseRate purchaseRate);

    /**
     * 删除采购评分
     * 
     * @param id 采购评分主键
     * @return 结果
     */
     int deletePurchaseRateById(Long id);

    /**
     * 批量删除采购评分
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deletePurchaseRateByIds(Long[] ids);
}
