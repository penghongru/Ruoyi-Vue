package com.ruoyi.purchase.mapper;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseFinancingAgreement;

/**
 * 采购融资协议Mapper接口
 * 
 * @author hongru
 * @date 2023-12-01
 */
public interface PurchaseFinancingAgreementMapper {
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
     * 删除采购融资协议
     * 
     * @param id 采购融资协议主键
     * @return 结果
     */
     int deletePurchaseFinancingAgreementById(Long id);

    /**
     * 批量删除采购融资协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deletePurchaseFinancingAgreementByIds(Long[] ids);
}
