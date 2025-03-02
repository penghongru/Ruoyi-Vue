package com.ruoyi.business.purchase.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.purchase.mapper.PurchaseOrderPaymentMapper;
import com.ruoyi.business.purchase.domain.PurchaseOrderPayment;
import com.ruoyi.business.purchase.service.IPurchaseOrderPaymentService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购订单付款明细Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class PurchaseOrderPaymentServiceImpl implements IPurchaseOrderPaymentService {
    @Resource
    private PurchaseOrderPaymentMapper purchaseOrderPaymentMapper;

    /**
     * 查询采购订单付款明细
     *
     * @param id 采购订单付款明细主键
     * @return 采购订单付款明细
     */
    @Override
    public PurchaseOrderPayment selectPurchaseOrderPaymentById(Long id) {
        return purchaseOrderPaymentMapper.selectPurchaseOrderPaymentById(id);
    }

    /**
     * 查询采购订单付款明细列表
     *
     * @param purchaseOrderPayment 采购订单付款明细
     * @return 采购订单付款明细
     */
    @Override
    public List<PurchaseOrderPayment> selectPurchaseOrderPaymentList(PurchaseOrderPayment purchaseOrderPayment) {
        return purchaseOrderPaymentMapper.selectPurchaseOrderPaymentList(purchaseOrderPayment);
    }

    /**
     * 新增采购订单付款明细
     *
     * @param purchaseOrderPayment 采购订单付款明细
     * @return 结果
     */
    @Override
    public int insertPurchaseOrderPayment(PurchaseOrderPayment purchaseOrderPayment) {
        return purchaseOrderPaymentMapper.insertPurchaseOrderPayment(purchaseOrderPayment);
    }

    @Transactional
    @Override
    public int insertPurchaseOrderPaymentBatch(List<PurchaseOrderPayment> purchaseOrderPaymentList) {
        return StreamUtil.of(purchaseOrderPaymentList)
                .mapToInt(this::insertPurchaseOrderPayment)
                .sum();
    }

    /**
     * 修改采购订单付款明细
     *
     * @param purchaseOrderPayment 采购订单付款明细
     * @return 结果
     */
    @Override
    public int updatePurchaseOrderPayment(PurchaseOrderPayment purchaseOrderPayment) {
        return purchaseOrderPaymentMapper.updatePurchaseOrderPayment(purchaseOrderPayment);
    }

    @Transactional
    @Override
    public int updatePurchaseOrderPaymentBatch(List<PurchaseOrderPayment> purchaseOrderPaymentList) {
        return StreamUtil.of(purchaseOrderPaymentList)
                .mapToInt(this::updatePurchaseOrderPayment)
                .sum();
    }

    /**
     * 批量删除采购订单付款明细
     *
     * @param ids 需要删除的采购订单付款明细主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderPaymentByIds(Long[] ids) {
        return purchaseOrderPaymentMapper.deletePurchaseOrderPaymentByIds(ids);
    }

    /**
     * 删除采购订单付款明细信息
     *
     * @param id 采购订单付款明细主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderPaymentById(Long id) {
        return purchaseOrderPaymentMapper.deletePurchaseOrderPaymentById(id);
    }
}
