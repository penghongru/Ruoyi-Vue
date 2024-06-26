package com.ruoyi.business.service.impl;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.PaymentBill;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.domain.request.body.*;
import com.ruoyi.business.mapper.PaymentBillMapper;
import com.ruoyi.business.service.*;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 付款单Service业务层处理
 *
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class PaymentBillServiceImpl implements IPaymentBillService {
    @Resource
    private PaymentBillMapper paymentBillMapper;
    @Resource
    private IPurchaseOrderService purchaseOrderService;
    @Resource
    private IStorageOrderService storageOrderService;
    @Resource
    private IOutboundOrderService outboundOrderService;
    @Resource
    private ITransportService transportService;
    @Resource
    private ISalesOrderService salesOrderService;

    @Override
    @Transactional
    public AjaxResult createPaymentBillByOrder(String paymentType, Long originId) {
        String originName;
        List<SumFeeInfo> feeInfos;
        switch (paymentType) {
            case PaymentBill.PaymentType.purchaseOrder:
                Optional<PurchaseOrderWrapper> purchaseOrderWrapper = Optional.ofNullable(purchaseOrderService.selectPurchaseOrderByPurchaseOrderId(originId));
                originName = purchaseOrderWrapper.map(PurchaseOrder::getPurchaseOrderNo).orElse(StringUtils.EMPTY);
                feeInfos = purchaseOrderWrapper.map(PurchaseOrderWrapper::getSumFeeInfos).orElse(Collections.emptyList());
                break;
            case PaymentBill.PaymentType.storageOrder:
                Optional<StorageOrderWrapper> storageOrderWrapper = Optional.ofNullable(storageOrderService.selectStorageOrderByStorageOrderId(originId));
                originName = storageOrderWrapper.map(StorageOrderWrapper::getStorageOrderNo).orElse(StringUtils.EMPTY);
                feeInfos = storageOrderWrapper.map(StorageOrderWrapper::getSumFeeInfos).orElse(Collections.emptyList());
                break;
            case PaymentBill.PaymentType.outboundOrder:
                Optional<OutboundOrderWrapper> outboundOrderWrapper = Optional.ofNullable(outboundOrderService.selectOutboundOrderByOutboundOrderId(originId));
                originName = outboundOrderWrapper.map(OutboundOrderWrapper::getOutboundOrderNo).orElse(StringUtils.EMPTY);
                feeInfos = outboundOrderWrapper.map(OutboundOrderWrapper::getSumFeeInfos).orElse(Collections.emptyList());
                break;
            case PaymentBill.PaymentType.transport:
                Optional<TransportWrapper> transportWrapper = Optional.ofNullable(transportService.selectTransportByTransportId(originId));
                originName = transportWrapper.map(TransportWrapper::getTransportNo).orElse(StringUtils.EMPTY);
                feeInfos = transportWrapper.map(TransportWrapper::getSumFeeInfos).orElse(Collections.emptyList());
                break;
            case PaymentBill.PaymentType.salesOrder:
                Optional<SalesOrderWrapper> salesOrderWrapper = Optional.ofNullable(salesOrderService.selectSalesOrderBySalesOrderId(originId));
                originName = salesOrderWrapper.map(SalesOrderWrapper::getSalesOrderNo).orElse(StringUtils.EMPTY);
                feeInfos = salesOrderWrapper.map(SalesOrderWrapper::getSumFeeInfos).orElse(Collections.emptyList());
                break;
            default:
                originName = StringUtils.EMPTY;
                feeInfos = Collections.emptyList();
                break;
        }
        Map<Long, List<SumFeeInfo>> sumFeeInfoMap = feeInfos.stream()
                .filter(feeInfo -> !"总计".equals(feeInfo.getFeeName()))
                .collect(Collectors.groupingBy(SumFeeInfo::getOriginId));
        int createCount = 0;
        int refreshCount = 0;
        for (List<SumFeeInfo> sumFeeInfos : sumFeeInfoMap.values()) {
            PaymentBill paymentBill = new PaymentBill();
            paymentBill.setPaymentType(paymentType);
            paymentBill.setOriginId(originId);
            paymentBill.setOriginName(originName);
            paymentBill.setCompanyId(sumFeeInfos.stream().findFirst().map(SumFeeInfo::getOriginId).orElse(0L));
            paymentBill.setCompanyName(sumFeeInfos.stream().findFirst().map(SumFeeInfo::getOriginName).orElse(StringUtils.EMPTY));
            List<PaymentBill> paymentBills = paymentBillMapper.selectPaymentBillList(paymentBill);
            paymentBill.setTotalAmount(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
            if (CollectionUtils.isEmpty(paymentBills)) {
                insertPaymentBill(paymentBill);
                createCount++;
            } else {
                PaymentBill oldBill = paymentBills.get(0);
                if (!"2".equals(oldBill.getPaymentStatus())) {
                    paymentBill.setPaymentBillId(paymentBills.get(0).getPaymentBillId());
                    paymentBillMapper.updatePaymentBill(paymentBill);
                    refreshCount++;
                }
            }
        }
        return AjaxResult.success(ImmutableMap.of("createCount", createCount, "refreshCount", refreshCount));
    }

    /**
     * 刷新付款单费用信息
     *
     * @param paymentBill
     */
    public void refreshFeeInfo(PaymentBill paymentBill) {
        paymentBill.setTotalAmount(getOriginFeeInfo(paymentBill).stream()
                .filter(feeInfo -> Objects.equals(feeInfo.getOriginId(), paymentBill.getCompanyId()))
                .mapToDouble(SumFeeInfo::getValue)
                .sum());
    }

    private List<SumFeeInfo> getOriginFeeInfo(PaymentBill paymentBill) {
        Long originId = paymentBill.getOriginId();
        List<SumFeeInfo> feeInfos;
        switch (paymentBill.getPaymentType()) {
            case PaymentBill.PaymentType.purchaseOrder:
                feeInfos = Optional.ofNullable(purchaseOrderService.selectPurchaseOrderByPurchaseOrderId(originId))
                        .map(PurchaseOrderWrapper::getSumFeeInfos)
                        .orElse(Collections.emptyList());
                break;
            case PaymentBill.PaymentType.storageOrder:
                feeInfos = Optional.ofNullable(storageOrderService.selectStorageOrderByStorageOrderId(originId))
                        .map(StorageOrderWrapper::getSumFeeInfos)
                        .orElse(Collections.emptyList());
                break;
            case PaymentBill.PaymentType.outboundOrder:
                feeInfos = Optional.ofNullable(outboundOrderService.selectOutboundOrderByOutboundOrderId(originId))
                        .map(OutboundOrderWrapper::getSumFeeInfos)
                        .orElse(Collections.emptyList());
                break;
            case PaymentBill.PaymentType.transport:
                feeInfos = Optional.ofNullable(transportService.selectTransportByTransportId(originId))
                        .map(TransportWrapper::getSumFeeInfos)
                        .orElse(Collections.emptyList());
                break;
            case PaymentBill.PaymentType.salesOrder:
                feeInfos = Optional.ofNullable(salesOrderService.selectSalesOrderBySalesOrderId(originId))
                        .map(SalesOrderWrapper::getSumFeeInfos)
                        .orElse(Collections.emptyList());
                break;
            default:
                feeInfos = Collections.emptyList();
                break;
        }
        return feeInfos;
    }


    /**
     * 查询付款单
     *
     * @param paymentBillId 付款单主键
     * @return 付款单
     */
    @Override
    public PaymentBill selectPaymentBillByPaymentBillId(Long paymentBillId) {
        return paymentBillMapper.selectPaymentBillByPaymentBillId(paymentBillId);
    }

    /**
     * 查询付款单列表
     *
     * @param paymentBill 付款单
     * @return 付款单
     */
    @Override
    public List<PaymentBill> selectPaymentBillList(PaymentBill paymentBill) {
        return paymentBillMapper.selectPaymentBillList(paymentBill);
    }

    /**
     * 新增付款单
     *
     * @param paymentBill 付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertPaymentBill(PaymentBill paymentBill) {
        int result = paymentBillMapper.insertPaymentBill(paymentBill);
        refreshFeeInfo(paymentBill);
        return result;
    }

    @Transactional
    @Override
    public int insertPaymentBillBatch(List<PaymentBill> paymentBillList) {
        return StreamUtil.of(paymentBillList)
                .mapToInt(this::insertPaymentBill)
                .sum();
    }

    /**
     * 修改付款单
     *
     * @param paymentBill 付款单
     * @return 结果
     */
    @Override
    public int updatePaymentBill(PaymentBill paymentBill) {
        int result = paymentBillMapper.updatePaymentBill(paymentBill);
        refreshFeeInfo(paymentBill);
        return result;
    }

    @Transactional
    @Override
    public int updatePaymentBillBatch(List<PaymentBill> paymentBillList) {
        return StreamUtil.of(paymentBillList)
                .mapToInt(this::updatePaymentBill)
                .sum();
    }

    /**
     * 批量删除付款单
     *
     * @param paymentBillIds 需要删除的付款单主键
     * @return 结果
     */
    @Override
    public int deletePaymentBillByPaymentBillIds(Long[] paymentBillIds) {
        return paymentBillMapper.deletePaymentBillByPaymentBillIds(paymentBillIds);
    }

    /**
     * 删除付款单信息
     *
     * @param paymentBillId 付款单主键
     * @return 结果
     */
    @Override
    public int deletePaymentBillByPaymentBillId(Long paymentBillId) {
        return paymentBillMapper.deletePaymentBillByPaymentBillId(paymentBillId);
    }

    @Override
    public int refreshBillFee(Long paymentBillId) {
        PaymentBill paymentBill = paymentBillMapper.selectPaymentBillByPaymentBillId(paymentBillId);
        refreshFeeInfo(paymentBill);
        return updatePaymentBill(paymentBill);
    }
}
