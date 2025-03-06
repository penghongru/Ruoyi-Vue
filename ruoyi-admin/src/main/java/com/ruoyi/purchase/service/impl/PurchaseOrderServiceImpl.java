package com.ruoyi.purchase.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.purchase.mapper.PurchaseOrderMapper;
import com.ruoyi.purchase.domain.PurchaseOrder;
import com.ruoyi.purchase.service.IPurchaseOrderService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购单Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class PurchaseOrderServiceImpl implements IPurchaseOrderService {
    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;

    /**
     * 查询采购单
     *
     * @param id 采购单主键
     * @return 采购单
     */
    @Override
    public PurchaseOrder selectPurchaseOrderById(Long id) {
        return purchaseOrderMapper.selectPurchaseOrderById(id);
    }

    /**
     * 查询采购单列表
     *
     * @param purchaseOrder 采购单
     * @return 采购单
     */
    @Override
    public List<PurchaseOrder> selectPurchaseOrderList(PurchaseOrder purchaseOrder) {
        return purchaseOrderMapper.selectPurchaseOrderList(purchaseOrder);
    }

    /**
     * 新增采购单
     *
     * @param purchaseOrder 采购单
     * @return 结果
     */
    @Override
    public int insertPurchaseOrder(PurchaseOrder purchaseOrder) {
        return purchaseOrderMapper.insertPurchaseOrder(purchaseOrder);
    }

    @Transactional
    @Override
    public int insertPurchaseOrderBatch(List<PurchaseOrder> purchaseOrderList) {
        return StreamUtil.of(purchaseOrderList)
                .mapToInt(this::insertPurchaseOrder)
                .sum();
    }

    /**
     * 修改采购单
     *
     * @param purchaseOrder 采购单
     * @return 结果
     */
    @Override
    public int updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        return purchaseOrderMapper.updatePurchaseOrder(purchaseOrder);
    }

    @Transactional
    @Override
    public int updatePurchaseOrderBatch(List<PurchaseOrder> purchaseOrderList) {
        return StreamUtil.of(purchaseOrderList)
                .mapToInt(this::updatePurchaseOrder)
                .sum();
    }

    /**
     * 批量删除采购单
     *
     * @param ids 需要删除的采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderByIds(Long[] ids) {
        return purchaseOrderMapper.deletePurchaseOrderByIds(ids);
    }

    /**
     * 删除采购单信息
     *
     * @param id 采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderById(Long id) {
        return purchaseOrderMapper.deletePurchaseOrderById(id);
    }
}
