package com.ruoyi.business.utils;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.FinanceAgreement;
import com.ruoyi.business.domain.StorageAgreement;
import com.ruoyi.business.domain.parse.FeeInfo;
import com.ruoyi.business.domain.parse.StepFeeInfo;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.domain.request.body.*;
import com.ruoyi.business.mapper.StorageAgreementMapper;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class CalculateService {

    @Resource
    private StorageAgreementMapper storageAgreementMapper;

    /**
     * 统计采购单费用信息
     *
     * @param purchaseOrderWrapper
     * @return
     */
    public void statisticsPurchaseOrder(PurchaseOrderWrapper purchaseOrderWrapper) {
        if (purchaseOrderWrapper == null || StringUtils.isBlank(purchaseOrderWrapper.getFeeInfo())) {
            return;
        }
        Map<String, Double> param = ImmutableMap.of(
                "集装箱数量", Optional.of(purchaseOrderWrapper)
                        .map(PurchaseOrderWrapper::getContainers)
                        .map(List::size)
                        .map(Double::valueOf)
                        .orElse(0.0),
                "商品数量", Optional.of(purchaseOrderWrapper)
                        .map(PurchaseOrderWrapper::getContainers)
                        .map(Collection::stream)
                        .orElse(Stream.empty())
                        .mapToDouble(Container::getProductCount)
                        .sum()
        );
        List<FeeInfo> feeInfos = Optional.of(purchaseOrderWrapper)
                .map(PurchaseOrderWrapper::getFinanceAgreements)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(FinanceAgreement::getFeeDetail)
                .filter(StringUtils::isNotEmpty)
                .map(feeInfo -> JSONObject.parseObject(feeInfo, new TypeReference<List<FeeInfo>>() {
                }))
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
        feeInfos.addAll(parseFeeInfo(purchaseOrderWrapper.getFeeInfo()));
        // 计算费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);
        // 合并不同融资协议中相同的费用条目
        Map<String, SumFeeInfo> sumFeeInfoMap = new HashMap<>();
        for (SumFeeInfo sumFeeInfo : sumFeeInfos) {
            SumFeeInfo cacheInfo = sumFeeInfoMap.get(sumFeeInfo.getFeeName() + sumFeeInfo.getOriginId());
            if (cacheInfo == null) {
                sumFeeInfoMap.put(sumFeeInfo.getFeeName() + sumFeeInfo.getOriginId(), sumFeeInfo);
            } else {
                cacheInfo.setValue(cacheInfo.getValue() + sumFeeInfo.getValue());
            }
        }
        ArrayList<SumFeeInfo> result = new ArrayList<>(sumFeeInfoMap.values());
        // 统计总费用
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfoMap.values().stream().mapToDouble(SumFeeInfo::getValue).sum());
        result.add(total);
        purchaseOrderWrapper.setSumFeeInfos(result);
    }


    /**
     * 统计入库单费用信息
     *
     * @param storageOrderWrapper
     * @return
     */
    public void statisticsStorageOrder(StorageOrderWrapper storageOrderWrapper) {
        if (storageOrderWrapper == null || StringUtils.isBlank(storageOrderWrapper.getFeeInfo())) {
            return;
        }
        Map<String, Double> param = ImmutableMap.of(
                "集装箱数量", Optional.of(storageOrderWrapper)
                        .map(StorageOrderWrapper::getContainers)
                        .map(List::size)
                        .map(Double::valueOf)
                        .orElse(0.0),
                "商品数量", Optional.of(storageOrderWrapper)
                        .map(StorageOrderWrapper::getContainers)
                        .map(Collection::stream)
                        .orElse(Stream.empty())
                        .mapToDouble(Container::getProductCount)
                        .sum()
        );
        List<FeeInfo> feeInfos = parseFeeInfo(storageOrderWrapper.getFeeInfo());
        //计算费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);
        // 统计总费用
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream()
                .filter(sumFeeInfo -> Objects.nonNull(sumFeeInfo.getValue()))
                .mapToDouble(SumFeeInfo::getValue).sum());
        sumFeeInfos.add(total);
        storageOrderWrapper.setSumFeeInfos(sumFeeInfos);
    }

    /**
     * 统计出库单费用信息
     *
     * @param outboundOrderWrapper
     * @return
     */
    public void statisticsOutboundOrder(OutboundOrderWrapper outboundOrderWrapper) {
        if (outboundOrderWrapper == null || StringUtils.isBlank(outboundOrderWrapper.getFeeInfo())) {
            return;
        }
        // 获取集装箱数量
        Double containerCount = Optional.of(outboundOrderWrapper)
                .map(OutboundOrderWrapper::getContainers)
                .map(List::size)
                .map(Double::valueOf)
                .orElse(0.0);
        // 获取关联的出库单
        List<RelStorageWrapper> storageWrappers = Optional.of(outboundOrderWrapper)
                .map(OutboundOrderWrapper::getStorageWrappers)
                .orElse(Collections.emptyList());
        // 构建各出库单的参数
        List<Map<String, Double>> paramList = new ArrayList<>();
        for (RelStorageWrapper storageWrapper : storageWrappers) {
            paramList.add(ImmutableMap.of(
                    "集装箱数量", containerCount,
                    "商品数量", storageWrapper.getProductCount(),
                    "存储天数", (double) (outboundOrderWrapper.getOutboundDate().getTime() - storageWrapper.getStorageDate().getTime()) / 24 / 60 / 60 / 1000)
            );
        }
        // 获取出库单费用信息
        List<FeeInfo> feeInfos = parseFeeInfo(outboundOrderWrapper.getFeeInfo());
        // 获取仓储协议的费用信息
        StorageAgreement storageAgreementQuery = new StorageAgreement();
        storageAgreementQuery.setCompanyId(outboundOrderWrapper.getCompanyId());
        Optional.ofNullable(storageAgreementMapper.selectStorageAgreementList(storageAgreementQuery))
                .map(Collection::stream)
                .orElse(Stream.empty())
                .findFirst()
                .ifPresent(storageAgreement -> feeInfos.addAll(parseFeeInfo(storageAgreement.getFeeDetail())));
        //计算费用
        List<SumFeeInfo> sumFeeInfos = paramList.stream()
                .map(param -> calFeeInfo(param, feeInfos))
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
        // 统计总费用
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream()
                .filter(sumFeeInfo -> Objects.nonNull(sumFeeInfo.getValue()))
                .mapToDouble(SumFeeInfo::getValue).sum());
        sumFeeInfos.add(total);
        outboundOrderWrapper.setSumFeeInfos(sumFeeInfos);
    }

    /**
     * 统计运输费用信息
     *
     * @param transportWrapper
     * @return
     */
    public void statisticsTransport(TransportWrapper transportWrapper) {
        if (transportWrapper == null || StringUtils.isBlank(transportWrapper.getFeeInfo())) {
            return;
        }
        Map<String, Double> param = ImmutableMap.of(
                "集装箱数量", Optional.of(transportWrapper)
                        .map(TransportWrapper::getContainers)
                        .map(List::size)
                        .map(Double::valueOf)
                        .orElse(0.0),
                "商品数量", Optional.of(transportWrapper)
                        .map(TransportWrapper::getContainers)
                        .map(Collection::stream)
                        .orElse(Stream.empty())
                        .mapToDouble(Container::getProductCount)
                        .sum()
        );
        List<FeeInfo> feeInfos = parseFeeInfo(transportWrapper.getFeeInfo());
        //计算费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);
        // 统计总费用
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
        sumFeeInfos.add(total);
        transportWrapper.setSumFeeInfos(sumFeeInfos);
    }

    /**
     * 统计集装箱费用信息
     *
     * @param containerWrapper
     * @return
     */
    public void statisticsContainer(ContainerWrapper containerWrapper) {
        if (containerWrapper == null || StringUtils.isBlank(containerWrapper.getFeeInfo())) {
            return;
        }
        Map<String, Double> param = ImmutableMap.of(
                "商品数量", containerWrapper.getProductCount()
        );
        List<FeeInfo> feeInfos = parseFeeInfo(containerWrapper.getFeeInfo());
        //计算费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);
        // 统计总费用
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
        sumFeeInfos.add(total);
        containerWrapper.setSumFeeInfos(sumFeeInfos);

    }

    /**
     * 统计销售单费用信息
     *
     * @param salesOrderWrapper
     * @return
     */
    public void statisticsSalesOrder(SalesOrderWrapper salesOrderWrapper) {
        if (salesOrderWrapper == null || StringUtils.isBlank(salesOrderWrapper.getFeeInfo())) {
            return;
        }
        Map<String, Double> param = ImmutableMap.of(
                "集装箱数量", Optional.of(salesOrderWrapper)
                        .map(SalesOrderWrapper::getContainers)
                        .map(List::size)
                        .map(Double::valueOf)
                        .orElse(0.0),
                "商品数量", Optional.of(salesOrderWrapper)
                        .map(SalesOrderWrapper::getContainers)
                        .map(Collection::stream)
                        .orElse(Stream.empty())
                        .mapToDouble(Container::getProductCount)
                        .sum()
        );
        List<FeeInfo> feeInfos = parseFeeInfo(salesOrderWrapper.getFeeInfo());
        //计算费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);
        // 统计总费用
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
        sumFeeInfos.add(total);
        salesOrderWrapper.setSumFeeInfos(sumFeeInfos);
        // 统计销售款信息
        List<FeeInfo> salesFeeInfos = parseFeeInfo(salesOrderWrapper.getSalesFeeInfo());
        //计算费用
        List<SumFeeInfo> sumSalesFeeInfos = calFeeInfo(param, salesFeeInfos);
        // 统计总费用
        SumFeeInfo salesTotal = new SumFeeInfo();
        salesTotal.setFeeName("总计");
        salesTotal.setValue(sumSalesFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
        sumSalesFeeInfos.add(salesTotal);
        salesOrderWrapper.setSumSalesFeeInfos(sumSalesFeeInfos);

    }


    public List<FeeInfo> parseFeeInfo(String feeInfo) {
        return Optional.ofNullable(feeInfo)
                .map(jsonStr -> JSONObject.parseObject(feeInfo, new TypeReference<List<FeeInfo>>() {
                }))
                .orElse(Collections.emptyList());
    }


    private void calCountFee(Map<String, Double> param, FeeInfo feeInfo, SumFeeInfo sumFeeInfo) {
        // 获取 阶梯区分值
        double diffValue = param.get(feeInfo.getDiff());
        // 获取当前所在阶梯索引
        int stepIndex = 0;
        for (int i = 0; i < feeInfo.getStepList().size(); i++) {
            StepFeeInfo stepFeeInfo = feeInfo.getStepList().get(i);
            if (diffValue >= stepFeeInfo.getStart() && diffValue < stepFeeInfo.getEnd()) {
                stepIndex = i;
                break;
            }
        }
        // 计算阶梯费用
        double feeValue = 0;
        for (int i = 0; i <= stepIndex; i++) {
            StepFeeInfo stepFeeInfo = feeInfo.getStepList().get(i);
            double stepCount = Math.min(diffValue, stepFeeInfo.getEnd()) - stepFeeInfo.getStart();
            feeValue += (stepCount * stepFeeInfo.getValue());
        }
        // 计算费用
        for (Map.Entry<String, Double> entry : param.entrySet()) {
            if (feeInfo.getSumType().replaceAll(feeInfo.getDiff(), "").contains(entry.getKey())) {
                feeValue *= entry.getValue();
            }
        }
        sumFeeInfo.setValue(feeValue);
    }

    private List<SumFeeInfo> calFeeInfo(Map<String, Double> param, List<FeeInfo> feeInfos) {
        return Optional.ofNullable(feeInfos)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(feeInfo -> {
                    SumFeeInfo sumFeeInfo = new SumFeeInfo();
                    sumFeeInfo.setOriginId(feeInfo.getOriginId());
                    sumFeeInfo.setOriginName(feeInfo.getOriginName());
                    sumFeeInfo.setFeeName(feeInfo.getFeeName());
                    switch (feeInfo.getFeeType()) {
                        case "固定值":
                            sumFeeInfo.setValue(feeInfo.getStepList().get(0).getValue());
                            break;
                        case "按数量计费":
                            calCountFee(param, feeInfo, sumFeeInfo);
                            break;
                    }
                    return sumFeeInfo;
                })
                .collect(Collectors.toList());
    }


}
