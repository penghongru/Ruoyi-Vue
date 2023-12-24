package com.ruoyi.purchase.mapper;

import com.ruoyi.purchase.domain.PurchaseOrder;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 采购单Mapper接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface PurchaseOrderMapper {
    /**
     * 查询采购单
     * 
     * @param id 采购单主键
     * @return 采购单
     */
     PurchaseOrder selectPurchaseOrderById(Long id);

    /**
     * 查询采购单列表
     * 
     * @param purchaseOrder 采购单
     * @return 采购单集合
     */
     List<PurchaseOrder> selectPurchaseOrderList(PurchaseOrder purchaseOrder);

    /**
     * 查询采购单列表
     *
     * @param  ids
     * @return 采购单集合
     */
     List<PurchaseOrder> selectPurchaseOrderListByIds(Long[] ids);

    /**
     * 新增采购单
     * 
     * @param purchaseOrder 采购单
     * @return 结果
     */
     int insertPurchaseOrder(PurchaseOrder purchaseOrder);

    /**
     * 修改采购单
     * 
     * @param purchaseOrder 采购单
     * @return 结果
     */
     int updatePurchaseOrder(PurchaseOrder purchaseOrder);

    /**
     * 删除采购单
     * 
     * @param id 采购单主键
     * @return 结果
     */
     int deletePurchaseOrderById(Long id);

    /**
     * 批量删除采购单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deletePurchaseOrderByIds(Long[] ids);

    int countTotal(@Param("date") Date date);

    Long selectPurchaseOrderByOrderNum(@Param("orderNum") String orderNum);
}
