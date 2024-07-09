package com.ruoyi.order.mapper;

import java.util.List;
import com.ruoyi.order.domain.PurchaseWriteOff;

/**
 * 采购冲销Mapper接口
 * 
 * @author hongru
 * @date 2024-07-10
 */
public interface PurchaseWriteOffMapper {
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
     * 修改采购冲销
     * 
     * @param purchaseWriteOff 采购冲销
     * @return 结果
     */
    int updatePurchaseWriteOff(PurchaseWriteOff purchaseWriteOff);

    /**
     * 删除采购冲销
     * 
     * @param id 采购冲销主键
     * @return 结果
     */
    int deletePurchaseWriteOffById(Long id);

    /**
     * 批量删除采购冲销
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePurchaseWriteOffByIds(Long[] ids);
}
