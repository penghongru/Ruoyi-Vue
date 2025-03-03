package com.ruoyi.purchase.service.impl;

import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.WrapperFunction;
import com.ruoyi.purchase.domain.PurchaseOrder;
import com.ruoyi.purchase.domain.PurchaseOrderContainer;
import com.ruoyi.purchase.domain.PurchaseOrderFinanceContract;
import com.ruoyi.purchase.domain.PurchaseOrderPayment;
import com.ruoyi.purchase.domain.wrapper.PurchaseOrderWrapper;
import com.ruoyi.purchase.mapper.PurchaseOrderMapper;
import com.ruoyi.purchase.service.IPurchaseOrderContainerService;
import com.ruoyi.purchase.service.IPurchaseOrderFinanceContractService;
import com.ruoyi.purchase.service.IPurchaseOrderPaymentService;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 采购订单Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class PurchaseOrderServiceImpl implements IPurchaseOrderService {
    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;
    @Resource
    private IPurchaseOrderContainerService containerService;
    @Resource
    private IPurchaseOrderPaymentService paymentService;
    @Resource
    private IPurchaseOrderFinanceContractService financeContractService;

    @Override
    public PurchaseOrderWrapper wrapper(PurchaseOrder purchaseOrder) {
        PurchaseOrderWrapper wrapper = new PurchaseOrderWrapper(purchaseOrder);
        Stream.of(() -> wrapper.setContainers(containerService.selectPurchaseOrderContainerList(new PurchaseOrderContainer(purchaseOrder.getId()))),
                        () -> wrapper.setPayments(paymentService.selectPurchaseOrderPaymentList(new PurchaseOrderPayment(purchaseOrder.getId()))),
                        (Runnable) () -> wrapper.setFinanceContracts(financeContractService.selectPurchaseOrderFinanceContractList(new PurchaseOrderFinanceContract(purchaseOrder.getId()))))
                .parallel()
                .peek(Runnable::run)
                .collect(Collectors.toList());
        return wrapper;
    }

    @Transactional
    public int addRel(PurchaseOrderWrapper wrapper, WrapperFunction<PurchaseOrder> function) {
        int result = function.apply(wrapper);
        containerService.insertPurchaseOrderContainerBatch(wrapper.getContainers());
        paymentService.insertPurchaseOrderPaymentBatch(wrapper.getPayments());
        financeContractService.insertPurchaseOrderFinanceContractBatch(wrapper.getFinanceContracts());
        return result;
    }

    @Transactional
    public void deleteRel(PurchaseOrderWrapper wrapper) {
        Optional.ofNullable(wrapper)
                .map(PurchaseOrderWrapper::getContainers)
                .orElse(Collections.emptyList())
                .stream()
                .map(PurchaseOrderContainer::getId)
                .forEach(containerService::deletePurchaseOrderContainerById);
        Optional.ofNullable(wrapper)
                .map(PurchaseOrderWrapper::getPayments)
                .orElse(Collections.emptyList())
                .stream()
                .map(PurchaseOrderPayment::getId)
                .forEach(paymentService::deletePurchaseOrderPaymentById);
        Optional.ofNullable(wrapper)
                .map(PurchaseOrderWrapper::getFinanceContracts)
                .orElse(Collections.emptyList())
                .stream()
                .map(PurchaseOrderFinanceContract::getId)
                .forEach(financeContractService::deletePurchaseOrderFinanceContractById);
    }

    /**
     * 查询采购订单
     *
     * @param id 采购订单主键
     * @return 采购订单
     */
    @Transactional
    @Override
    public PurchaseOrderWrapper selectPurchaseOrderById(Long id) {
        return wrapper(purchaseOrderMapper.selectPurchaseOrderById(id));
    }

    /**
     * 查询采购订单列表
     *
     * @param purchaseOrder 采购订单
     * @return 采购订单
     */
    @Transactional
    @Override
    public List<PurchaseOrder> selectPurchaseOrderList(PurchaseOrder purchaseOrder) {
        return purchaseOrderMapper.selectPurchaseOrderList(purchaseOrder);
    }

    /**
     * 新增采购订单
     *
     * @param purchaseOrder 采购订单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertPurchaseOrder(PurchaseOrderWrapper purchaseOrder) {
        return addRel(purchaseOrder, purchaseOrderMapper::insertPurchaseOrder);
    }

    @Transactional
    @Override
    public int insertPurchaseOrderBatch(List<PurchaseOrderWrapper> purchaseOrderList) {
        return StreamUtil.of(purchaseOrderList)
                .mapToInt(this::insertPurchaseOrder)
                .sum();
    }

    /**
     * 修改采购订单
     *
     * @param purchaseOrder 采购订单
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePurchaseOrder(PurchaseOrderWrapper purchaseOrder) {
        deleteRel(purchaseOrder);
        return addRel(purchaseOrder, purchaseOrderMapper::updatePurchaseOrder);
    }

    @Transactional
    @Override
    public int updatePurchaseOrderBatch(List<PurchaseOrderWrapper> purchaseOrderList) {
        return StreamUtil.of(purchaseOrderList)
                .mapToInt(this::updatePurchaseOrder)
                .sum();
    }

    /**
     * 批量删除采购订单
     *
     * @param ids 需要删除的采购订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseOrderByIds(Long[] ids) {
        Stream.of(ids)
                .map(this::selectPurchaseOrderById)
                .forEach(this::deleteRel);
        return purchaseOrderMapper.deletePurchaseOrderByIds(ids);
    }

    /**
     * 删除采购订单信息
     *
     * @param id 采购订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseOrderById(Long id) {
        deleteRel(selectPurchaseOrderById(id));
        return purchaseOrderMapper.deletePurchaseOrderById(id);
    }

    @Override
    public int updatePurchaseOrderOrigin(PurchaseOrderWrapper purchaseOrder) {
        return purchaseOrderMapper.updatePurchaseOrder(purchaseOrder);
    }
}
