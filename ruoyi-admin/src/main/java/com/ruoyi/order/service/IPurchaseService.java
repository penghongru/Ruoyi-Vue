package com.ruoyi.order.service;

import com.ruoyi.business.domain.PurchaseAnalyzeQuery;
import com.ruoyi.business.domain.PurchaseStatisticsQuery;
import com.ruoyi.order.domain.*;

import java.util.List;

/**
 * 采购单Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IPurchaseService {
    /**
     * 查询采购单
     *
     * @param id 采购单主键
     * @return 采购单
     */
    Purchase selectPurchaseById(Long id);

    /**
     * 查询采购单列表
     *
     * @param purchase 采购单
     * @return 采购单集合
     */
    List<Purchase> selectPurchaseList(Purchase purchase);

    /**
     * 新增采购单
     *
     * @param purchase 采购单
     * @return 结果
     */
    int insertPurchase(Purchase purchase);

    /**
     * 批量新增采购单
     *
     * @param purchaseList 采购单集合
     * @return 结果
     */
    int insertPurchaseBatch(List<Purchase> purchaseList);

    /**
     * 修改采购单
     *
     * @param purchase 采购单
     * @return 结果
     */
    int updatePurchase(Purchase purchase);

    /**
     * 批量修改采购单
     *
     * @param purchaseList 采购单集合
     * @return 结果
     */
    int updatePurchaseBatch(List<Purchase> purchaseList);

    /**
     * 批量删除采购单
     *
     * @param ids 需要删除的采购单主键集合
     * @return 结果
     */
    int deletePurchaseByIds(Long[] ids);

    /**
     * 删除采购单信息
     *
     * @param id 采购单主键
     * @return 结果
     */
    int deletePurchaseById(Long id);

    List<Purchase> reactImportData(List<PurchaseImport> importList);

    List<PurchaseDetail> reactProductImportData(List<PurchaseProductImport> importList);

    int clearPreIn(Long purchaseId);

    /**
     * 完成采购单
     *
     * @param id 采购单ID
     * @return 结果
     */
    int completePurchase(Long id);

    /**
     * 取消完成采购单
     *
     * @param id 采购单ID
     * @return 结果
     */
    int uncompletePurchase(Long id);

    /**
     * 根据采购单统计条件查询采购单列表
     *
     * @param query 查询条件
     * @return 采购单列表
     */
    List<Purchase> selectPurchaseListByStatisticsCondition(PurchaseStatisticsQuery query);

    /**
     * 根据采购单分析条件查询采购单列表
     *
     * @param query 查询条件
     * @return 采购单列表
     */
    List<Purchase> selectPurchaseListByAnalyzeCondition(PurchaseAnalyzeQuery query);
}
