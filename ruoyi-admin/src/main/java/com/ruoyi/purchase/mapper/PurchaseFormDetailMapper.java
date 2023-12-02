package com.ruoyi.purchase.mapper;

import java.util.List;
import com.ruoyi.purchase.domain.PurchaseFormDetail;

/**
 * 采购单详情Mapper接口
 * 
 * @author hongru
 * @date 2023-12-02
 */
public interface PurchaseFormDetailMapper {
    /**
     * 查询采购单详情
     * 
     * @param id 采购单详情主键
     * @return 采购单详情
     */
     PurchaseFormDetail selectPurchaseFormDetailById(Long id);

    /**
     * 查询采购单详情列表
     * 
     * @param purchaseFormDetail 采购单详情
     * @return 采购单详情集合
     */
     List<PurchaseFormDetail> selectPurchaseFormDetailList(PurchaseFormDetail purchaseFormDetail);

    /**
     * 新增采购单详情
     * 
     * @param purchaseFormDetail 采购单详情
     * @return 结果
     */
     int insertPurchaseFormDetail(PurchaseFormDetail purchaseFormDetail);

    /**
     * 修改采购单详情
     * 
     * @param purchaseFormDetail 采购单详情
     * @return 结果
     */
     int updatePurchaseFormDetail(PurchaseFormDetail purchaseFormDetail);

    /**
     * 删除采购单详情
     * 
     * @param id 采购单详情主键
     * @return 结果
     */
     int deletePurchaseFormDetailById(Long id);

    /**
     * 批量删除采购单详情
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deletePurchaseFormDetailByIds(Long[] ids);
}
