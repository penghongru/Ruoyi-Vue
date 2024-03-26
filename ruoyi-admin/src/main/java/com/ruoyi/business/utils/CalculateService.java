package com.ruoyi.business.utils;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.parse.FeeInfo;
import com.ruoyi.business.domain.parse.StepFeeInfo;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.domain.request.body.*;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Component;

import java.util.*;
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
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(
                ImmutableMap.of(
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
                ),
                Optional.of(purchaseOrderWrapper)
                        .map(PurchaseOrder::getFeeInfo)
                        .filter(StringUtils::isNotEmpty)
                        .map(feeInfo -> JSONObject.parseObject(feeInfo, new TypeReference<List<FeeInfo>>() {
                        }))
                        .orElse(new ArrayList<>())
        );
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
        sumFeeInfos.add(total);
        purchaseOrderWrapper.setSumFeeInfos(sumFeeInfos);
    }

    private List<SumFeeInfo> calFeeInfo(ImmutableMap<String, Double> param, List<FeeInfo> feeInfos) {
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

    private void calCountFee(ImmutableMap<String, Double> param, FeeInfo feeInfo, SumFeeInfo sumFeeInfo) {
        // 获取 阶梯区分值
        double diffValue = param.get(feeInfo.getDiff());
        // 获取 阶梯费用值
        double feeValue = 0;
        for (StepFeeInfo stepFeeInfo : feeInfo.getStepList()) {
            if (diffValue >= stepFeeInfo.getStart() && diffValue < stepFeeInfo.getEnd()) {
                feeValue = stepFeeInfo.getValue();
                break;
            }
        }
        // 计算费用
        for (Map.Entry<String, Double> entry : param.entrySet()) {
            if (feeInfo.getSumType().contains(entry.getKey())) {
                feeValue *= entry.getValue();
            }
        }
        sumFeeInfo.setValue(feeValue);
    }


    /**
     * 统计入库单费用信息
     *
     * @param storageOrderWrapper
     * @return
     */
    public Map<String, Double> statisticsStorageOrder(StorageOrderWrapper storageOrderWrapper) {
        Map<String, Double> result = new HashMap<>();
        return result;
    }

    /**
     * 统计出库单费用信息
     *
     * @param outboundOrderWrapper
     * @return
     */
    public Map<String, Double> statisticsOutboundOrder(OutboundOrderWrapper outboundOrderWrapper) {
        Map<String, Double> result = new HashMap<>();
        return result;
    }

    /**
     * 统计运输费用信息
     *
     * @param transportWrapper
     * @return
     */
    public Map<String, Double> statisticsTransport(TransportWrapper transportWrapper) {
        Map<String, Double> result = new HashMap<>();
        return result;
    }

    /**
     * 统计销售单费用信息
     *
     * @param salesOrderWrapper
     * @return
     */
    public Map<String, Double> statisticsSalesOrder(SalesOrderWrapper salesOrderWrapper) {
        Map<String, Double> result = new HashMap<>();
        return result;
    }


}
