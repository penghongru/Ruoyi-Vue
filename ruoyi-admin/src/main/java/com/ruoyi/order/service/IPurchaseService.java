package com.ruoyi.order.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.order.domain.Purchase;
import com.ruoyi.order.domain.wrapper.PurchaseWrapper;

/**
 * 采购单Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IPurchaseService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取采购单包装数据
     *
     * @return
     */
    PurchaseWrapper wrapper(Purchase purchase);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(PurchaseWrapper wrapper, ServiceFunction<PurchaseWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询采购单
     *
     * @param id 采购单主键
     * @return 采购单
     */
    PurchaseWrapper selectPurchaseById(Long id);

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
    int insertPurchase(PurchaseWrapper purchase);

    /**
     * 批量新增采购单
     *
     * @param purchaseList 采购单集合
     * @return 结果
     */
    int insertPurchaseBatch(List<PurchaseWrapper> purchaseList);

    /**
     * 修改采购单
     *
     * @param purchase 采购单
     * @return 结果
     */
    int updatePurchase(PurchaseWrapper purchase);

    /**
     * 修改采购单 不包含子表数据
     *
     * @param purchase 采购单
     * @return 结果
     */
    int updatePurchaseOrigin(PurchaseWrapper purchase);

    /**
     * 批量修改采购单
     *
     * @param purchaseList 采购单集合
     * @return 结果
     */
    int updatePurchaseBatch(List<PurchaseWrapper> purchaseList);

    /**
     * 批量删除采购单 - (逻辑删除)
     *
     * @param ids 需要删除的采购单主键集合
     * @return 结果
     */
    int deletePurchaseByIds(Long[] ids);

    /**
     * 批量删除采购单 - (物理删除)
     *
     * @param ids 需要删除的采购单主键集合
     * @return 结果
     */
    int deletePurchaseByIdsReal(Long[] ids);

    /**
     * 删除采购单信息 - (逻辑删除)
     *
     * @param id 采购单主键
     * @return 结果
     */
    int deletePurchaseById(Long id);

    /**
     * 删除采购单信息 - (物理删除)
     *
     * @param id 采购单主键
     * @return 结果
     */
    int deletePurchaseByIdReal(Long id);

    String purchaseFinish(Long id);
}
