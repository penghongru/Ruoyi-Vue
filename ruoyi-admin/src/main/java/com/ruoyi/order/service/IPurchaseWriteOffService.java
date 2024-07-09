package com.ruoyi.order.service;

import java.util.List;
import com.ruoyi.order.domain.PurchaseWriteOff;

/**
 * 采购冲销Service接口
 * 
 * @author hongru
 * @date 2024-07-10
 */
public interface IPurchaseWriteOffService {
    /**
     * 查询采购冲销
     * 
     * @param id 采购冲销主键
     * @return 采购冲销
     */
    PurchaseWriteOff selectPurchaseWriteOffById(Long id);

    /**
     * 查询采购冲销列表
     * 
     * @param purchaseWriteOff 采购冲销
     * @return 采购冲销集合
     */
    List<PurchaseWriteOff> selectPurchaseWriteOffList(PurchaseWriteOff purchaseWriteOff);

    /**
     * 新增采购冲销
     * 
     * @param purchaseWriteOff 采购冲销
     * @return 结果
     */
    int insertPurchaseWriteOff(PurchaseWriteOff purchaseWriteOff);

    /**
     * 批量新增采购冲销
     *
     * @param purchaseWriteOffList 采购冲销集合
     * @return 结果
     */
    int insertPurchaseWriteOffBatch(List<PurchaseWriteOff> purchaseWriteOffList);

    /**
     * 修改采购冲销
     * 
     * @param purchaseWriteOff 采购冲销
     * @return 结果
     */
    int updatePurchaseWriteOff(PurchaseWriteOff purchaseWriteOff);

    /**
     * 批量修改采购冲销
     * 
     * @param purchaseWriteOffList 采购冲销集合
     * @return 结果
     */
    int updatePurchaseWriteOffBatch(List<PurchaseWriteOff> purchaseWriteOffList);

    /**
     * 批量删除采购冲销
     * 
     * @param ids 需要删除的采购冲销主键集合
     * @return 结果
     */
    int deletePurchaseWriteOffByIds(Long[] ids);

    /**
     * 删除采购冲销信息
     * 
     * @param id 采购冲销主键
     * @return 结果
     */
    int deletePurchaseWriteOffById(Long id);
}
