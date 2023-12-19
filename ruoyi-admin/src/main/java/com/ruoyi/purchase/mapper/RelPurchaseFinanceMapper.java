package com.ruoyi.purchase.mapper;

import java.util.List;
import com.ruoyi.purchase.domain.RelPurchaseFinance;

/**
 * 采购单融资协议关系Mapper接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface RelPurchaseFinanceMapper {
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
     * @param relPurchaseFinance 采购单融资协议关系
     * @return 采购单融资协议关系集合
     */
     List<RelPurchaseFinance> selectRelPurchaseFinanceList(RelPurchaseFinance relPurchaseFinance);

    /**
     * 查询采购单融资协议关系列表
     *
     * @param  purchaseOrderIds
     * @return 采购单融资协议关系集合
     */
     List<RelPurchaseFinance> selectRelPurchaseFinanceListByPurchaseOrderIds(Long[] purchaseOrderIds);

    /**
     * 新增采购单融资协议关系
     * 
     * @param relPurchaseFinance 采购单融资协议关系
     * @return 结果
     */
     int insertRelPurchaseFinance(RelPurchaseFinance relPurchaseFinance);

    /**
     * 修改采购单融资协议关系
     * 
     * @param relPurchaseFinance 采购单融资协议关系
     * @return 结果
     */
     int updateRelPurchaseFinance(RelPurchaseFinance relPurchaseFinance);

    /**
     * 删除采购单融资协议关系
     * 
     * @param purchaseOrderId 采购单融资协议关系主键
     * @return 结果
     */
     int deleteRelPurchaseFinanceByPurchaseOrderId(Long purchaseOrderId);

    /**
     * 批量删除采购单融资协议关系
     * 
     * @param purchaseOrderIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteRelPurchaseFinanceByPurchaseOrderIds(Long[] purchaseOrderIds);
}
