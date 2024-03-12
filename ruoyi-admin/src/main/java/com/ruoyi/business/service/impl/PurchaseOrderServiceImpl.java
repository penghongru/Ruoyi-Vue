package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.FinanceAgreement;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.mapper.ContainerMapper;
import com.ruoyi.business.mapper.FinanceAgreementMapper;
import com.ruoyi.business.mapper.PurchaseOrderMapper;
import com.ruoyi.business.service.IPurchaseOrderService;
import com.ruoyi.common.utils.StreamUtil;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    @Resource
    private ContainerMapper containerMapper;

    @Resource
    private FinanceAgreementMapper financeAgreementMapper;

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
    public int addContainer(Long purchaseOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Arrays::asList)
                .orElse(Collections.emptyList())
                .stream()
                .map(Long::parseLong)
                .collect(Collectors.toList());
        if (containerIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.addContainer(purchaseOrderId, containerIdList);
    }

    @Override
    public int deleteContainer(Long purchaseOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Arrays::asList)
                .orElse(Collections.emptyList())
                .stream()
                .map(Long::parseLong)
                .collect(Collectors.toList());
        if (containerIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.deleteContainer(purchaseOrderId, containerIdList);
    }

    @Override
    public int addFinance(Long purchaseOrderId, String financeIds) {
        List<Long> financeIdList = Optional.of(financeIds)
                .map(ids -> ids.split(","))
                .map(Arrays::asList)
                .orElse(Collections.emptyList())
                .stream()
                .map(Long::parseLong)
                .collect(Collectors.toList());
        if (financeIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.addFinance(purchaseOrderId,financeIdList);
    }

    @Override
    public int deleteFinance(Long purchaseOrderId, String financeIds) {
        List<Long> financeIdList = Optional.of(financeIds)
                .map(ids -> ids.split(","))
                .map(Arrays::asList)
                .orElse(Collections.emptyList())
                .stream()
                .map(Long::parseLong)
                .collect(Collectors.toList());
        if (financeIdList.isEmpty()) {
            return 0;
        }
        return purchaseOrderMapper.deleteFinance(purchaseOrderId,financeIdList);
    }

    @Override
    public List<Container> selectContainerByPurchaseOrderId(Long purchaseOrderId) {
        return containerMapper.selectContainerByPurchaseOrderId(purchaseOrderId);
    }

    @Override
    public List<FinanceAgreement> selectFinanceAgreementByPurchaseOrderId(Long purchaseOrderId) {
        return financeAgreementMapper.selectFinanceAgreementByPurchaseOrderId(purchaseOrderId);
    }
}
