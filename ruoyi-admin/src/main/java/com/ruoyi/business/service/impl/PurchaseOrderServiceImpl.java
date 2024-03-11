package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.mapper.PurchaseOrderMapper;
import com.ruoyi.business.service.IPurchaseOrderService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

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

    @Override
    public int addContainer(String purchaseOrderId, String containerIds) {
        List<String> containerIdList = Optional.of(containerIds).map(ids -> ids.split(",")).map(Arrays::asList).orElse(Collections.emptyList());
        if (containerIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.addContainer(purchaseOrderId, containerIdList);
    }

    @Override
    public int deleteContainer(String purchaseOrderId, String containerIds) {
        List<String> containerIdList = Optional.of(containerIds).map(ids -> ids.split(",")).map(Arrays::asList).orElse(Collections.emptyList());
        if (containerIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.deleteContainer(purchaseOrderId, containerIdList);
    }

    @Override
    public int addFinance(String purchaseOrderId, String financeIds) {
        List<String> financeIdList = Optional.of(financeIds).map(ids -> ids.split(",")).map(Arrays::asList).orElse(Collections.emptyList());
        if (financeIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.addFinance(purchaseOrderId,financeIdList);
    }

    @Override
    public int deleteFinance(String purchaseOrderId, String financeIds) {
        List<String> financeIdList = Optional.of(financeIds).map(ids -> ids.split(",")).map(Arrays::asList).orElse(Collections.emptyList());
        if (financeIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.deleteFinance(purchaseOrderId,financeIdList);
    }
}
