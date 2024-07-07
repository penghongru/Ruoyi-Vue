package com.ruoyi.business.utils;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.*;
import com.ruoyi.business.domain.parse.FeeInfo;
import com.ruoyi.business.domain.parse.StepFeeInfo;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.domain.request.body.*;
import com.ruoyi.business.mapper.PoundMapper;
import com.ruoyi.business.mapper.StorageAgreementMapper;
import com.ruoyi.common.utils.StreamUtil;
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
    @Resource
    private PoundMapper poundMapper;

    /**
     * 统计采购单费用信息
     *
     * @param purchaseOrderWrapper 采购单包装对象
     * @return 无返回值
     */
    public void statisticsPurchaseOrder(PurchaseOrderWrapper purchaseOrderWrapper) {
        // 检查采购单包装对象是否为空或费用信息是否为空
        if (purchaseOrderWrapper == null || StringUtils.isBlank(purchaseOrderWrapper.getFeeInfo())) {
            return;
        }

        // 创建参数映射，包括集装箱数量和商品数量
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
                        .filter(container -> Objects.nonNull(container.getProductCount()))
                        .mapToDouble(Container::getProductCount)
                        .sum()
        );

        // 获取融资协议中的费用明细，并过滤掉空字符串的费用条目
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

        // 解析采购单费用信息，并添加到费用明细列表中
        feeInfos.addAll(parseFeeInfo(purchaseOrderWrapper.getFeeInfo()));


        // 计算费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);
        // 计算商品采购费用
        sumFeeInfos.add(new SumFeeInfo(
                "商品采购费用",
                Optional.of(purchaseOrderWrapper)
                        .map(PurchaseOrderWrapper::getContainers)
                        .map(Collection::stream)
                        .orElse(Stream.empty())
                        .filter(container -> Objects.nonNull(container.getProductCount()))
                        .filter(container -> Objects.nonNull(container.getProductPurchasePrice()))
                        .mapToDouble(container -> container.getProductCount() * container.getProductPurchasePrice())
                        .sum(),
                purchaseOrderWrapper.getSupplierName(),
                purchaseOrderWrapper.getSupplierId()
        ));
        // 计算商品中的采购相关费用
        sumFeeInfos.addAll(calContainerFeeInfo(purchaseOrderWrapper.getContainers(), "0"));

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

        // 将合并后的费用条目添加到结果列表中
        ArrayList<SumFeeInfo> result = new ArrayList<>(sumFeeInfoMap.values());

        // 统计总费用
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfoMap.values().stream().mapToDouble(SumFeeInfo::getValue).sum());
        result.add(total);

        // 将统计结果设置到采购单包装对象中
        purchaseOrderWrapper.setSumFeeInfos(result);
    }

    private List<SumFeeInfo> calContainerFeeInfo(List<Container> containers, String ownerType) {
        // 统计集装箱费用
        return Optional.of(containers)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .flatMap(container -> calFeeInfo(
                        ImmutableMap.of("商品数量", Optional.of(container).map(Container::getProductCount).orElse(0.0)),
                        parseFeeInfo(container.getFeeInfo()).stream()
                                .filter(feeInfo -> ownerType.equals(feeInfo.getOwnershipExpenses()))
                                .collect(Collectors.toList())
                ).stream())
                .collect(Collectors.toList());
    }


    /**
     * 统计入库单费用信息
     *
     * @param storageOrderWrapper 入库单包装对象
     * @return 无返回值
     */
    public void statisticsStorageOrder(StorageOrderWrapper storageOrderWrapper) {
        // 如果入库单包装对象为空或者费用信息为空，则直接返回
        if (storageOrderWrapper == null || StringUtils.isBlank(storageOrderWrapper.getFeeInfo())) {
            return;
        }
        // 构造参数map，用于计算费用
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
                        .mapToDouble(container -> Optional.of(container).map(Container::getProductCount).orElse(0.0))
                        .sum()
        );
        // 解析费用信息
        List<FeeInfo> feeInfos = parseFeeInfo(storageOrderWrapper.getFeeInfo());
        // 计算费用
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
     * @param outboundOrderWrapper 出库单封装对象
     */
    public void statisticsOutboundOrder(OutboundOrderWrapper outboundOrderWrapper) {
        // 判断出库单封装对象是否为空或者费用信息为空
        if (outboundOrderWrapper == null || StringUtils.isBlank(outboundOrderWrapper.getFeeInfo())) {
            return; // 如果为空则返回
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
                    "商品数量", Optional.of(storageWrapper).map(RelStorageWrapper::getProductCount).orElse(0.0),
                    "存储天数", (double) (
                            Optional.of(outboundOrderWrapper).map(OutboundOrder::getOutboundDate).map(Date::getTime).orElse(0L)
                                    -
                                    Optional.of(storageWrapper).map(StorageOrder::getStorageDate).map(Date::getTime).orElse(0L)
                    ) / 24 / 60 / 60 / 1000)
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

        // 计算费用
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

        outboundOrderWrapper.setSumFeeInfos(sumFeeInfos); // 设置出库单总费用信息
    }

    /**
     * 统计运输费用信息
     *
     * @param transportWrapper 运输包装对象
     * @return 无
     */
    public void statisticsTransport(TransportWrapper transportWrapper) {
        // 检查运输包装对象是否为空或费用信息是否为空
        if (transportWrapper == null || StringUtils.isBlank(transportWrapper.getFeeInfo())) {
            return;
        }

        // 构建统计参数，包括集装箱数量和商品数量
        Map<String, Double> param = ImmutableMap.of(
                "集装箱数量", Optional.of(transportWrapper) // 使用Optional处理可能为空的对象
                        .map(TransportWrapper::getContainers) // 获取运输包装对象中的集装箱列表
                        .map(List::size) // 计算集装箱数量
                        .map(Double::valueOf) // 将集装箱数量转为Double类型
                        .orElse(0.0), // 如果返回值为空，则设置默认值0.0
                "商品数量", Optional.of(transportWrapper)
                        .map(TransportWrapper::getContainers)
                        .map(Collection::stream) // 将集装箱列表转为Stream流
                        .orElse(Stream.empty()) // 如果返回值为空，则返回一个空的Stream流
                        .mapToDouble(Container::getProductCount) // 获取每个集装箱的商品数量，并转为double类型
                        .sum() // 对所有商品数量进行求和
        );

        // 解析费用信息
        List<FeeInfo> feeInfos = parseFeeInfo(transportWrapper.getFeeInfo());

        // 计算费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);

        // 计算商品中的运输相关费用
        sumFeeInfos.addAll(calContainerFeeInfo(transportWrapper.getContainers(), "1"));

        // 统计总费用
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
        sumFeeInfos.add(total);

        // 将统计结果设置到运输包装对象中
        transportWrapper.setSumFeeInfos(sumFeeInfos);
    }

    /**
     * 统计集装箱费用信息
     *
     * @param containerWrapper 集装箱包装类对象，包含费用信息和商品数量
     * @return 无
     */
    public void statisticsContainer(ContainerWrapper containerWrapper) {
        // 如果集装箱包装类对象为空或费用信息为空，则直接返回
        if (containerWrapper == null || StringUtils.isBlank(containerWrapper.getFeeInfo())) {
            return;
        }
        // 准备参数，将商品数量放入参数Map中
        Map<String, Double> param = ImmutableMap.of(
                "商品数量", Optional.of(containerWrapper).map(Container::getProductCount).orElse(0.0)
        );
        // 解析费用信息
        List<FeeInfo> feeInfos = parseFeeInfo(containerWrapper.getFeeInfo());
        // 计算费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);
        // 统计总费用
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
        sumFeeInfos.add(total);
        // 将统计结果设置到集装箱包装类对象中
        containerWrapper.setSumFeeInfos(sumFeeInfos);

    }


    /**
     * 统计销售单费用信息
     *
     * @param salesOrderWrapper 销售单对象
     * @return 无返回值
     */
    public void statisticsSalesOrder(SalesOrderWrapper salesOrderWrapper) {
        // 检查销售单对象和费用信息是否为空
        if (salesOrderWrapper == null || StringUtils.isBlank(salesOrderWrapper.getFeeInfo())) {
            return;
        }

        // 构造参数Map，用于计算费用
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
                        .mapToDouble(container -> StreamUtil.of(poundMapper.selectPoundByContainerId(container.getContainerId()))
                                .filter(pound -> "2".equals(pound.getPoundType()))
                                .map(Pound::getPoundWeight)
                                .findFirst()
                                .orElse(0.0))
                        .sum()
        );

        // 解析费用信息
        List<FeeInfo> feeInfos = parseFeeInfo(salesOrderWrapper.getFeeInfo());

        // 计算费用
        List<SumFeeInfo> sumFeeInfos = calFeeInfo(param, feeInfos);
        // 计算商品采购费用
        sumFeeInfos.add(new SumFeeInfo(
                "商品采购费用",
                Optional.of(salesOrderWrapper)
                        .map(SalesOrderWrapper::getContainers)
                        .map(Collection::stream)
                        .orElse(Stream.empty())
                        .mapToDouble(container -> container.getProductCount() * container.getProductSalesPrice())
                        .sum(),
                salesOrderWrapper.getCompanyName(),
                salesOrderWrapper.getCompanyId()
        ));
        // 计算商品中的采购相关费用
        sumFeeInfos.addAll(calContainerFeeInfo(salesOrderWrapper.getContainers(), "2"));

        // 统计总费用
        SumFeeInfo total = new SumFeeInfo();
        total.setFeeName("总计");
        total.setValue(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
        sumFeeInfos.add(total);

        // 设置销售单的总费用信息
        salesOrderWrapper.setSumFeeInfos(sumFeeInfos);

        // 解析销售款信息
        List<FeeInfo> salesFeeInfos = parseFeeInfo(salesOrderWrapper.getSalesFeeInfo());

        // 计算费用
        List<SumFeeInfo> sumSalesFeeInfos = calFeeInfo(param, salesFeeInfos);

        // 统计总费用
        SumFeeInfo salesTotal = new SumFeeInfo();
        salesTotal.setFeeName("总计");
        salesTotal.setValue(sumSalesFeeInfos.stream().mapToDouble(info -> Optional.of(info)
                .map(SumFeeInfo::getValue)
                .orElse(0.0)).sum());
        sumSalesFeeInfos.add(salesTotal);

        // 设置销售单的总销售费用信息
        salesOrderWrapper.setSumSalesFeeInfos(sumSalesFeeInfos);
    }


    /**
     * 解析费用信息。
     *
     * @param feeInfo 费用信息的字符串表示。
     * @return 解析后的费用信息列表。
     */
    public List<FeeInfo> parseFeeInfo(String feeInfo) {
        return Optional.ofNullable(feeInfo)
                .map(jsonStr -> JSONObject.parseObject(jsonStr, new TypeReference<List<FeeInfo>>() {
                }))
                .orElse(Collections.emptyList());
    }


    /**
     * 计算费用总数
     *
     * @param param      参数列表，包含阶梯计算所需的值
     * @param feeInfo    费用信息，包含阶梯计算的配置
     * @param sumFeeInfo 费用总数信息，用于存储计算结果
     */
    private void calCountFee(Map<String, Double> param, FeeInfo feeInfo, SumFeeInfo sumFeeInfo) {
        // 获取 阶梯区分值
        double diffValue = param.get(feeInfo.getDiff());

        // 获取当前所在阶梯索引
        int stepIndex = 0;
        for (int i = 0; i < feeInfo.getStepList().size(); i++) {
            StepFeeInfo stepFeeInfo = feeInfo.getStepList().get(i);
            // 判断阶梯区间
            if (diffValue >= stepFeeInfo.getStart() && diffValue < stepFeeInfo.getEnd()) {
                stepIndex = i;
                break;
            }
        }

        // 计算阶梯费用
        double feeValue = 0;
        for (int i = 0; i <= stepIndex; i++) {
            StepFeeInfo stepFeeInfo = feeInfo.getStepList().get(i);
            // 计算该阶梯的数量，取值范围为当前阶梯的结束值与参数值的较小值减去阶梯的起始值
            double stepCount = Math.min(diffValue, stepFeeInfo.getEnd()) - stepFeeInfo.getStart();
            feeValue += (stepCount * stepFeeInfo.getValue());
        }

        // 计算费用
        for (Map.Entry<String, Double> entry : param.entrySet()) {
            if (feeInfo.getSumType().replaceAll(feeInfo.getDiff(), "").contains(entry.getKey())) {
                feeValue *= entry.getValue();
            }
        }

        // 存储计算结果
        sumFeeInfo.setValue(feeValue);
    }

    private List<SumFeeInfo> calFeeInfo(Map<String, Double> param, List<FeeInfo> feeInfos) {
        // 对传入的 feeInfos 进行空判断，如果为空则返回一个空流，否则返回 feeInfos 的流
        return Optional.ofNullable(feeInfos)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(feeInfo -> {
                    // 创建一个 SumFeeInfo 对象
                    SumFeeInfo sumFeeInfo = new SumFeeInfo();

                    // 将 feeInfo 中的属性值设置到 sumFeeInfo 中
                    sumFeeInfo.setOriginId(feeInfo.getOriginId());
                    sumFeeInfo.setOriginName(feeInfo.getOriginName());
                    sumFeeInfo.setFeeName(feeInfo.getFeeName());

                    // 根据 feeType 属性的值进行不同的计算
                    switch (feeInfo.getFeeType()) {
                        // 如果 feeType 是 "固定值"，将第一个 stepList 中的 value 设置到 sumFeeInfo 中
                        case "固定值":
                            sumFeeInfo.setValue(feeInfo.getStepList().get(0).getValue());
                            break;
                        // 如果 feeType 是 "按数量计费"，调用 calCountFee 方法计算费用，并将结果设置到 sumFeeInfo 中
                        case "按数量计费":
                            calCountFee(param, feeInfo, sumFeeInfo);
                            break;
                    }
                    return sumFeeInfo;
                })
                // 将流中的元素收集到一个 List 中，并返回
                .collect(Collectors.toList());
    }


}
