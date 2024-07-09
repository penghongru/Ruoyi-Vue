package com.ruoyi.order.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.order.mapper.PurchaseMapper;
import com.ruoyi.order.domain.Purchase;
import com.ruoyi.order.service.IPurchaseService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 采购单Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class PurchaseServiceImpl implements IPurchaseService {
    @Resource
    private PurchaseMapper purchaseMapper;

    /**
     * 查询采购单
     *
     * @param id 采购单主键
     * @return 采购单
     */
    @Override
    public Purchase selectPurchaseById(Long id) {
        return purchaseMapper.selectPurchaseById(id);
    }

    /**
     * 查询采购单列表
     *
     * @param purchase 采购单
     * @return 采购单
     */
    @Override
    public List<Purchase> selectPurchaseList(Purchase purchase) {
        return purchaseMapper.selectPurchaseList(purchase);
    }

    /**
     * 新增采购单
     *
     * @param purchase 采购单
     * @return 结果
     */
    @Override
    public int insertPurchase(Purchase purchase) {
        return purchaseMapper.insertPurchase(purchase);
    }

    @Transactional
    @Override
    public int insertPurchaseBatch(List<Purchase> purchaseList) {
        return StreamUtil.of(purchaseList)
                .mapToInt(this::insertPurchase)
                .sum();
    }

    /**
     * 修改采购单
     *
     * @param purchase 采购单
     * @return 结果
     */
    @Override
    public int updatePurchase(Purchase purchase) {
        return purchaseMapper.updatePurchase(purchase);
    }

    @Transactional
    @Override
    public int updatePurchaseBatch(List<Purchase> purchaseList) {
        return StreamUtil.of(purchaseList)
                .mapToInt(this::updatePurchase)
                .sum();
    }

    /**
     * 批量删除采购单
     *
     * @param ids 需要删除的采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseByIds(Long[] ids) {
        return purchaseMapper.deletePurchaseByIds(ids);
    }

    /**
     * 删除采购单信息
     *
     * @param id 采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseById(Long id) {
        return purchaseMapper.deletePurchaseById(id);
    }
}
