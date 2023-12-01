package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseFinancingAgreement;

/**
 * 采购融资协议Service接口
 * 
 * @author hongru
 * @date 2023-12-01
 */
public interface IPurchaseFinancingAgreementService {
    /**
     * 查询采购融资协议
     * 
     * @param id 采购融资协议主键
     * @return 采购融资协议
     */
     PurchaseFinancingAgreement selectPurchaseFinancingAgreementById(Long id);

    /**
     * 查询采购融资协议列表
     * 
     * @param purchaseFinancingAgreement 采购融资协议
     * @return 采购融资协议集合
     */
     List<PurchaseFinancingAgreement> selectPurchaseFinancingAgreementList(PurchaseFinancingAgreement purchaseFinancingAgreement);

    /**
     * 新增采购融资协议
     * 
     * @param purchaseFinancingAgreement 采购融资协议
     * @return 结果
     */
     int insertPurchaseFinancingAgreement(PurchaseFinancingAgreement purchaseFinancingAgreement);

    /**
     * 修改采购融资协议
     * 
     * @param purchaseFinancingAgreement 采购融资协议
     * @return 结果
     */
     int updatePurchaseFinancingAgreement(PurchaseFinancingAgreement purchaseFinancingAgreement);

    /**
     * 批量删除采购融资协议
     * 
     * @param ids 需要删除的采购融资协议主键集合
     * @return 结果
     */
     int deletePurchaseFinancingAgreementByIds(Long[] ids);

    /**
     * 删除采购融资协议信息
     * 
     * @param id 采购融资协议主键
     * @return 结果
     */
     int deletePurchaseFinancingAgreementById(Long id);
}
