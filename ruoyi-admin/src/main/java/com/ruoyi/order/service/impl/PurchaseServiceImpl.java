package com.ruoyi.order.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.order.domain.PurchaseDetail;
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
    @Transactional
    @Override
    public int insertPurchase(Purchase purchase) {
        int rows = purchaseMapper.insertPurchase(purchase);
        insertPurchaseDetail(purchase);
        return rows;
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
    @Transactional
    @Override
    public int updatePurchase(Purchase purchase) {
        purchaseMapper.deletePurchaseDetailByPurchaseId(purchase.getId());
        insertPurchaseDetail(purchase);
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
    @Transactional
    @Override
    public int deletePurchaseByIds(Long[] ids) {
        purchaseMapper.deletePurchaseDetailByPurchaseIds(ids);
        return purchaseMapper.deletePurchaseByIds(ids);
    }

    /**
     * 删除采购单信息
     *
     * @param id 采购单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseById(Long id) {
        purchaseMapper.deletePurchaseDetailByPurchaseId(id);
        return purchaseMapper.deletePurchaseById(id);
    }

    /**
     * 新增采购单详情信息
     *
     * @param purchase 采购单对象
     */
    public void insertPurchaseDetail(Purchase purchase) {
        List<PurchaseDetail> purchaseDetailList = purchase.getPurchaseDetailList();
        Long id = purchase.getId();
        if (StringUtils.isNotNull(purchaseDetailList)) {
            List<PurchaseDetail> list = new ArrayList<PurchaseDetail>();
            for (PurchaseDetail purchaseDetail : purchaseDetailList) {
                purchaseDetail.setPurchaseId(id);
                purchaseDetail.setCreateTime(purchase.getPurchaseDate());
                list.add(purchaseDetail);
            }
            if (!list.isEmpty()) {
                purchaseMapper.batchPurchaseDetail(list);
            }
        }
    }
}
