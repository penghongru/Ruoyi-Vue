package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.PurchaseOrderMapper;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.service.IPurchaseOrderService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购单Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class PurchaseOrderServiceImpl implements IPurchaseOrderService {
    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;

    /**
     * 查询采购单
     * 
     * @param purchaseOrderId 采购单主键
     * @return 采购单
     */
    @Override
    public PurchaseOrder selectPurchaseOrderByPurchaseOrderId(Long purchaseOrderId) {
        return purchaseOrderMapper.selectPurchaseOrderByPurchaseOrderId(purchaseOrderId);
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
     * @param purchaseOrderIds 需要删除的采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderByPurchaseOrderIds(Long[] purchaseOrderIds) {
        return purchaseOrderMapper.deletePurchaseOrderByPurchaseOrderIds(purchaseOrderIds);
    }

    /**
     * 删除采购单信息
     * 
     * @param purchaseOrderId 采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderByPurchaseOrderId(Long purchaseOrderId) {
        return purchaseOrderMapper.deletePurchaseOrderByPurchaseOrderId(purchaseOrderId);
    }
}
