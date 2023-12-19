package com.ruoyi.purchase.service;

import java.util.List;
import com.ruoyi.purchase.domain.RelPurchaseFinance;

/**
 * 采购单融资协议关系Service接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface IRelPurchaseFinanceService {
    /**
     * 查询采购单融资协议关系
     * 
     * @param purchaseOrderId 采购单融资协议关系主键
     * @return 采购单融资协议关系
     */
     RelPurchaseFinance selectRelPurchaseFinanceByPurchaseOrderId(Long purchaseOrderId);

    /**
     * 查询采购单融资协议关系列表
     *
     * @param  purchaseOrderIds
     * @return 采购单融资协议关系集合
     */
    List<RelPurchaseFinance> selectRelPurchaseFinanceListByPurchaseOrderIds(Long[] purchaseOrderIds);

    /**
     * 查询采购单融资协议关系列表
     * 
     * @param relPurchaseFinance 采购单融资协议关系
     * @return 采购单融资协议关系集合
     */
     List<RelPurchaseFinance> selectRelPurchaseFinanceList(RelPurchaseFinance relPurchaseFinance);

    /**
     * 新增采购单融资协议关系
     * 
     * @param relPurchaseFinance 采购单融资协议关系
     * @return 结果
     */
     RelPurchaseFinance insertRelPurchaseFinance(RelPurchaseFinance relPurchaseFinance);

    /**
     * 修改采购单融资协议关系
     * 
     * @param relPurchaseFinance 采购单融资协议关系
     * @return 结果
     */
     RelPurchaseFinance updateRelPurchaseFinance(RelPurchaseFinance relPurchaseFinance);

    /**
     * 批量删除采购单融资协议关系
     * 
     * @param purchaseOrderIds 需要删除的采购单融资协议关系主键集合
     * @return 结果
     */
     int deleteRelPurchaseFinanceByPurchaseOrderIds(Long[] purchaseOrderIds);

    /**
     * 删除采购单融资协议关系信息
     * 
     * @param purchaseOrderId 采购单融资协议关系主键
     * @return 结果
     */
     int deleteRelPurchaseFinanceByPurchaseOrderId(Long purchaseOrderId);
}
