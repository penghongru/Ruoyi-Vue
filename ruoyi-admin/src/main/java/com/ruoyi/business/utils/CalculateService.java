package com.ruoyi.business.utils;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.FinanceAgreement;
import com.ruoyi.business.domain.parse.FeeInfo;
import com.ruoyi.business.domain.parse.StepFeeInfo;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.domain.request.body.*;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class CalculateService {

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
                "商品数量", Optional.of(purchaseOrderWrapper)
                        .map(PurchaseOrderWrapper::getContainers)
                        .map(List::size)
                        .map(Double::valueOf)
                        .orElse(0.0),
                "集装箱数量", Optional.of(purchaseOrderWrapper)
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
        // 统计总费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
        sumFeeInfos.add(total);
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
        purchaseOrderWrapper.setSumFeeInfos(new ArrayList<>(sumFeeInfoMap.values()));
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
                "商品数量", Optional.of(storageOrderWrapper)
                        .map(StorageOrderWrapper::getContainers)
                        .map(List::size)
                        .map(Double::valueOf)
                        .orElse(0.0),
                "集装箱数量", Optional.of(storageOrderWrapper)
                        .map(StorageOrderWrapper::getContainers)
                        .map(Collection::stream)
                        .orElse(Stream.empty())
                        .mapToDouble(Container::getProductCount)
                        .sum()
        );
        List<FeeInfo> feeInfos = parseFeeInfo(storageOrderWrapper.getFeeInfo());
        // 统计总费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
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
    }

    /**
     * 统计运输费用信息
     *
     * @param transportWrapper
     * @return
     */
    public void statisticsTransport(TransportWrapper transportWrapper) {
    }

    /**
     * 统计销售单费用信息
     *
     * @param salesOrderWrapper
     * @return
     */
    public void statisticsSalesOrder(SalesOrderWrapper salesOrderWrapper) {

    }





    private List<FeeInfo> parseFeeInfo(String feeInfo) {
        return JSONObject.parseObject(feeInfo, new TypeReference<List<FeeInfo>>() {
        });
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
            if (feeInfo.getSumType().replaceAll(feeInfo.getDiff(),"").contains(entry.getKey())) {
                feeValue *= entry.getValue();
            }
        }
        sumFeeInfo.setValue(feeValue);
    }

    private List<SumFeeInfo> calFeeInfo(Map<String, Double> param, List<FeeInfo> feeInfos) {
        List<SumFeeInfo> result = new ArrayList<>();
        for (FeeInfo feeInfo : feeInfos) {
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
            result.add(sumFeeInfo);
        }
        return result;
    }


}
