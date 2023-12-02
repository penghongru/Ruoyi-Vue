package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseForm;
import com.ruoyi.purchase.domain.PurchaseFormWrapper;

/**
 * 采购单Service接口
 * 
 * @author hongru
 * @date 2023-12-01
 */
public interface IPurchaseFormService {
    /**
     * 查询采购单
     * 
     * @param id 采购单主键
     * @return 采购单
     */
     PurchaseForm selectPurchaseFormById(Long id);

    /**
     * 查询采购单列表
     * 
     * @param purchaseForm 采购单
     * @return 采购单集合
     */
     List<PurchaseForm> selectPurchaseFormList(PurchaseForm purchaseForm);

    PurchaseFormWrapper wrapper(PurchaseForm purchaseForm);

    /**
     * 新增采购单
     * 
     * @param purchaseForm 采购单
     * @return 结果
     */
     int insertPurchaseForm(PurchaseForm purchaseForm);

    /**
     * 修改采购单
     * 
     * @param purchaseForm 采购单
     * @return 结果
     */
     int updatePurchaseForm(PurchaseForm purchaseForm);

    /**
     * 批量删除采购单
     * 
     * @param ids 需要删除的采购单主键集合
     * @return 结果
     */
     int deletePurchaseFormByIds(Long[] ids);

    /**
     * 删除采购单信息
     * 
     * @param id 采购单主键
     * @return 结果
     */
     int deletePurchaseFormById(Long id);
}
