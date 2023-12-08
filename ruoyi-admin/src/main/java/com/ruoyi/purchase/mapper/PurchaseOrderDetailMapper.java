package com.ruoyi.purchase.mapper;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseOrderDetail;

/**
 * 采购单详情Mapper接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface PurchaseOrderDetailMapper {
    /**
     * 查询采购单详情
     * 
     * @param id 采购单详情主键
     * @return 采购单详情
     */
     PurchaseOrderDetail selectPurchaseOrderDetailById(Long id);

    /**
     * 查询采购单详情列表
     * 
     * @param purchaseOrderDetail 采购单详情
     * @return 采购单详情集合
     */
     List<PurchaseOrderDetail> selectPurchaseOrderDetailList(PurchaseOrderDetail purchaseOrderDetail);

    /**
     * 新增采购单详情
     * 
     * @param purchaseOrderDetail 采购单详情
     * @return 结果
     */
     int insertPurchaseOrderDetail(PurchaseOrderDetail purchaseOrderDetail);

    /**
     * 修改采购单详情
     * 
     * @param purchaseOrderDetail 采购单详情
     * @return 结果
     */
     int updatePurchaseOrderDetail(PurchaseOrderDetail purchaseOrderDetail);

    /**
     * 删除采购单详情
     * 
     * @param id 采购单详情主键
     * @return 结果
     */
     int deletePurchaseOrderDetailById(Long id);

    /**
     * 批量删除采购单详情
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deletePurchaseOrderDetailByIds(Long[] ids);
}
