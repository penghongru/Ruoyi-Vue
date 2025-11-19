package com.ruoyi.order.mapper;

import com.ruoyi.business.domain.PurchaseAnalyzeQuery;
import com.ruoyi.business.domain.PurchaseAnalyzeRes;
import com.ruoyi.business.domain.PurchaseStatisticsQuery;
import com.ruoyi.business.domain.PurchaseStatisticsRes;
import com.ruoyi.order.domain.Purchase;
import com.ruoyi.order.domain.PurchaseDetail;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 采购单Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface PurchaseMapper {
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
     * 修改采购单
     *
     * @param purchase 采购单
     * @return 结果
     */
    int updatePurchase(Purchase purchase);

    /**
     * 删除采购单
     *
     * @param id 采购单主键
     * @return 结果
     */
    int deletePurchaseById(Long id);

    /**
     * 批量删除采购单
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePurchaseByIds(Long[] ids);

    /**
     * 批量删除采购单详情
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePurchaseDetailByPurchaseIds(Long[] ids);

    /**
     * 批量新增采购单详情
     *
     * @param purchaseDetailList 采购单详情列表
     * @return 结果
     */
    int batchPurchaseDetail(List<PurchaseDetail> purchaseDetailList);


    /**
     * 通过采购单主键删除采购单详情信息
     *
     * @param id 采购单ID
     * @return 结果
     */
    int deletePurchaseDetailByPurchaseId(Long id);

    List<PurchaseDetail> selectPurchaseDetailByProductId(@Param("productId") Long productId, @Param("supplierId") Long supplierId);

    int updatePurchaseDetail(PurchaseDetail purchaseDetail);

    int countIncrease(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    List<PurchaseStatisticsRes> purchaseStatistics(PurchaseStatisticsQuery query);

    List<PurchaseAnalyzeRes> purchaseAnalyze(PurchaseAnalyzeQuery query);

    int clearPreIn(@Param("purchaseId") Long purchaseId);

    /**
     * 查询供应商待入库商品明细
     *
     * @param query 查询参数
     * @return 待入库商品列表
     */
    List<com.ruoyi.business.domain.SupplierPendingInboundRes> selectSupplierPendingInbound(com.ruoyi.business.domain.SupplierPendingInboundQuery query);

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
