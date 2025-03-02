package com.ruoyi.business.purchase.mapper;

import java.util.List;
import com.ruoyi.business.purchase.domain.PurchaseOrderFinanceContract;

/**
 * 采购订单融资协议Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface PurchaseOrderFinanceContractMapper {
    /**
     * 查询采购订单融资协议
     * 
     * @param id 采购订单融资协议主键
     * @return 采购订单融资协议
     */
    PurchaseOrderFinanceContract selectPurchaseOrderFinanceContractById(Long id);

    /**
     * 查询采购订单融资协议列表
     * 
     * @param purchaseOrderFinanceContract 采购订单融资协议
     * @return 采购订单融资协议集合
     */
    List<PurchaseOrderFinanceContract> selectPurchaseOrderFinanceContractList(PurchaseOrderFinanceContract purchaseOrderFinanceContract);

    /**
     * 新增采购订单融资协议
     * 
     * @param purchaseOrderFinanceContract 采购订单融资协议
     * @return 结果
     */
    int insertPurchaseOrderFinanceContract(PurchaseOrderFinanceContract purchaseOrderFinanceContract);

    /**
     * 修改采购订单融资协议
     * 
     * @param purchaseOrderFinanceContract 采购订单融资协议
     * @return 结果
     */
    int updatePurchaseOrderFinanceContract(PurchaseOrderFinanceContract purchaseOrderFinanceContract);

    /**
     * 删除采购订单融资协议
     * 
     * @param id 采购订单融资协议主键
     * @return 结果
     */
    int deletePurchaseOrderFinanceContractById(Long id);

    /**
     * 批量删除采购订单融资协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePurchaseOrderFinanceContractByIds(Long[] ids);
}
