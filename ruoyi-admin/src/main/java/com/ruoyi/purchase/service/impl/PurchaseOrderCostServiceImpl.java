package com.ruoyi.purchase.service.impl;

import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.purchase.domain.FinanceAgreement;
import com.ruoyi.purchase.domain.PurchaseOrder;
import com.ruoyi.purchase.domain.PurchaseOrderCost;
import com.ruoyi.purchase.domain.PurchaseOrderDetail;
import com.ruoyi.purchase.service.IFinanceAgreementService;
import com.ruoyi.purchase.service.IFinanceUnitService;
import com.ruoyi.purchase.service.IPurchaseOrderDetailService;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.store.domain.*;
import com.ruoyi.store.service.*;
import com.ruoyi.transport.domain.*;
import com.ruoyi.transport.service.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class PurchaseOrderCostServiceImpl implements IFinanceUnitService.IPurchaseOrderCostService {

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private IPurchaseOrderDetailService purchaseOrderDetailService;

    @Resource
    private IFinanceAgreementService financeAgreementService;

    @Resource
    private IStoreAgreementService storeAgreementService;

    @Resource
    private IStoreStorageService storeStorageService;

    @Resource
    private IStoreStorageDetailService storeStorageDetailService;

    @Resource
    private IStoreOutboundService storeOutboundService;

    @Resource
    private IStoreOutboundDetailService storeOutboundDetailService;

    @Resource
    private ITransportPanelService transportPanelService;

    @Resource
    private IShipOrderService shipOrderService;

    @Resource
    private IShipPackageService shipPackageService;

    @Resource
    private IShipPackageFeeService shipPackageFeeService;

    @Resource
    private IPackageExceptionService packageExceptionService;

    @Resource
    private ILandTransportService landTransportService;

    @Override
    public PurchaseOrderCost calculate(Long id) {
        PurchaseOrder purchaseOrder = purchaseOrderService.selectPurchaseOrderById(id);
        PurchaseOrderCost cost = new PurchaseOrderCost();
        sumOrderDetail(purchaseOrder, cost);
        sumFinanceAgreement(purchaseOrder, cost);
        sumStore(purchaseOrder, cost);
        sumTransport(purchaseOrder, cost);
        return cost;
    }

    /**
     * 计算运输成本
     *
     * @param purchaseOrder 采购单
     * @param cost          成本数据模板
     */
    public void sumTransport(PurchaseOrder purchaseOrder, PurchaseOrderCost cost) {
        // 获取采购单对应的运输面板
        TransportPanel transportPanelQuery = new TransportPanel();
        transportPanelQuery.setPurchaseOrderId(purchaseOrder.getId());
        // 获取运输面板对应的集装箱
        List<ShipPackage> shipPackageList = StreamUtil.listStream(transportPanelService.selectTransportPanelList(transportPanelQuery))
                .flatMap((Function<TransportPanel, Stream<ShipOrder>>) transportPanel -> {
                    ShipOrder shipOrderQuery = new ShipOrder();
                    shipOrderQuery.setTransportPanelId(transportPanel.getId());
                    return StreamUtil.listStream(shipOrderService.selectShipOrderList(shipOrderQuery));
                })
                .flatMap((Function<ShipOrder, Stream<ShipPackage>>) shipOrder -> {
                    ShipPackage shipPackageQuery = new ShipPackage();
                    shipPackageQuery.setShipOrderId(shipOrder.getId());
                    List<ShipPackage> shipPackages = shipPackageService.selectShipPackageList(shipPackageQuery);
                    // 获取子箱
                    List<ShipPackage> result = new ArrayList<>();
                    StreamUtil.listStream(shipPackages).map(ShipPackage::getId).forEach(shipPackageId -> {
                        ShipPackage childPackageQuery = new ShipPackage();
                        childPackageQuery.setParentPackageId(shipPackageId);
                        result.addAll(shipPackageService.selectShipPackageList(childPackageQuery));
                    });
                    result.addAll(shipPackages);
                    return StreamUtil.listStream(result);
                }).collect(Collectors.toList());
        // 统计集装箱费用
        StreamUtil.listStream(shipPackageList).flatMap((Function<ShipPackage, Stream<ShipPackageFee>>) shipPackage -> {
            ShipPackageFee shipPackageFeeQuery = new ShipPackageFee();
            shipPackageFeeQuery.setPackageId(shipPackage.getId());
            return StreamUtil.listStream(shipPackageFeeService.selectShipPackageFeeList(shipPackageFeeQuery));
        }).forEach(shipPackageFee -> {
            cost.transportSea += Double.parseDouble(shipPackageFee.getSeaTransportFee());
            cost.transportTruck += Double.parseDouble(shipPackageFee.getTruckTransportFee());
            cost.transportPortCharge += Double.parseDouble(shipPackageFee.getPortChargeFee());
            cost.transportBill += Double.parseDouble(shipPackageFee.getBillFee());
            cost.transportOrder += Double.parseDouble(shipPackageFee.getOrderFee());
            cost.transportInsurance += Double.parseDouble(shipPackageFee.getInsuranceFee());
            cost.transportRent += Double.parseDouble(shipPackageFee.getRent());
            cost.transportOutPoundFee += Double.parseDouble(shipPackageFee.getOutPoundFee());
            cost.transportStore += Double.parseDouble(shipPackageFee.getStoreFee());
            cost.transportRail += Double.parseDouble(shipPackageFee.getRailTransportFee());
            cost.transportInterest += Double.parseDouble(shipPackageFee.getInterest());
        });
        cost.total += cost.transportSea;
        cost.total += cost.transportTruck;
        cost.total += cost.transportPortCharge;
        cost.total += cost.transportOrder;
        cost.total += cost.transportInsurance;
        cost.total += cost.transportRent;
        cost.total += cost.transportOutPoundFee;
        cost.total += cost.transportStore;
        cost.total += cost.transportRail;
        cost.total += cost.transportInterest;

        // 统计集装箱异常费用
        StreamUtil.listStream(shipPackageList).flatMap((Function<ShipPackage, Stream<PackageException>>) shipPackage -> {
            PackageException exceptionQuery = new PackageException();
            exceptionQuery.setPackageId(shipPackage.getId());
            return StreamUtil.listStream(packageExceptionService.selectPackageExceptionList(exceptionQuery));
        }).forEach(packageException -> cost.exceptionDeal += Double.parseDouble(packageException.getDealFee()));
        cost.total += cost.exceptionDeal;
        // 统计陆运费用
        StreamUtil.listStream(shipPackageList).flatMap((Function<ShipPackage, Stream<LandTransport>>) shipPackage -> {
            LandTransport landTransportQuery = new LandTransport();
            landTransportQuery.setPackageId(shipPackage.getId());
            return StreamUtil.listStream(landTransportService.selectLandTransportList(landTransportQuery));
        }).forEach(landTransport -> cost.transportLandTrailer = Double.parseDouble(landTransport.getTrailerFee()));
        cost.total += cost.transportLandTrailer;
    }

    /**
     * 计算仓储成本
     *
     * @param purchaseOrder 采购单
     * @param cost          成本数据模板
     */
    public void sumStore(PurchaseOrder purchaseOrder, PurchaseOrderCost cost) {
        StoreOutbound storeOutboundQuery = new StoreOutbound();
        storeOutboundQuery.setPurchaseOrderId(purchaseOrder.getId());
        List<StoreOutbound> storeOutbounds = storeOutboundService.selectStoreOutboundList(storeOutboundQuery);
        StreamUtil.listStream(storeOutbounds)
                .flatMap(storeOutbound -> {
                    StoreOutboundDetail storeOutboundDetailQuery = new StoreOutboundDetail();
                    storeOutboundDetailQuery.setStoreOutboundId(storeOutbound.getId());
                    List<StoreOutboundDetail> storeOutboundDetails = storeOutboundDetailService.selectStoreOutboundDetailList(storeOutboundDetailQuery);
                    return StreamUtil.listStream(storeOutboundDetails);
                })
                .forEach(storeOutboundDetail -> {
                    // 查询出库单详情对应的入库单
                    StoreStorage storeStorage = storeStorageService.selectStoreStorageById(storeOutboundDetail.getStoreStorageId());
                    // 查询出库单产品对应的入库单详情
                    StoreStorageDetail storeStorageQuery = new StoreStorageDetail();
                    storeStorageQuery.setStoreStorageId(storeStorage.getId());
                    storeStorageQuery.setProductId(storeOutboundDetail.getProductId());
                    List<StoreStorageDetail> storeStorageDetails = storeStorageDetailService.selectStoreStorageDetailList(storeStorageQuery);
                    // 统计各入库单详情产品的剩余库存
                    Map<Long, StoreStorageDetailProductStock> storageProductStockMap = new HashMap<>();
                    StreamUtil.listStream(storeStorageDetails).forEach(storeStorageDetail -> {
                        // 查询对应入库单产品的出库信息
                        StoreOutboundDetail storeOutboundDetailQuery = new StoreOutboundDetail();
                        storeOutboundDetailQuery.setStoreStorageId(storeStorageDetail.getStoreStorageId());
                        storeOutboundDetailQuery.setProductId(storeStorageDetail.getProductId());
                        List<StoreOutboundDetail> storeOutboundDetails = storeOutboundDetailService.selectStoreOutboundDetailList(storeOutboundDetailQuery);
                        // 统计入库单详情产品的出库产品数量 过滤掉当前出库单信息
                        int outboundCount = StreamUtil.listStream(storeOutboundDetails)
                                .filter(detail -> !detail.getId().equals(storeOutboundDetail.getId()))
                                .map(StoreOutboundDetail::getProductCount)
                                .mapToInt(Integer::parseInt)
                                .sum();
                        Long stock = Long.parseLong(storeStorageDetail.getProductCount()) - outboundCount;
                        storageProductStockMap.put(storeStorageDetail.getId(), new StoreStorageDetailProductStock(storeStorageDetail.getProductId(), stock));
                    });
                    // 获取当前需要出库产品数量
                    long outboundProductCount = Long.parseLong(storeOutboundDetail.getProductCount());
                    // 将入库单从旧到新重新排序
                    List<StoreStorageDetail> sortedStoreStorageDetails = StreamUtil.listStream(storeStorageDetails).sorted(Comparator.comparing(StoreStorageDetail::getStorageDate)).collect(Collectors.toList());
                    for (StoreStorageDetail sortedStoreStorageDetail : sortedStoreStorageDetails) {
                        if (outboundProductCount <= 0) {
                            // 当前需出库产品已全部出库, 结束出库费用统计
                            break;
                        }
                        // 获取当前入库单产品库存
                        StoreStorageDetailProductStock productStock = storageProductStockMap.get(sortedStoreStorageDetail.getId());
                        if (productStock.productStock <= 0) {
                            // 若当前入库单产品库存已被清空, 则跳过该入库单
                            continue;
                        }
                        if (productStock.productStock >= outboundProductCount) {
                            // 如果当前入库单产品库存满足需要出库产品库存
                            productStock.productStock -= outboundProductCount;
                            sumStoreOutbound(sortedStoreStorageDetail, storeOutboundDetail, outboundProductCount, cost);
                            outboundProductCount = 0;
                        } else {
                            // 如果当前入库单产品库存不能完全满足出库产品库存, 则将当前入库单剩余的产品全部出库, 剩余的出库需求进入下一个入库单
                            outboundProductCount -= productStock.productStock;
                            sumStoreOutbound(sortedStoreStorageDetail, storeOutboundDetail, productStock.productStock, cost);
                            productStock.productStock = 0L;
                        }
                    }
                });
        cost.total += cost.storeOver;
        cost.total += cost.storeRent;
        cost.total += cost.storePackage;
        cost.total += cost.storeWeight;
        cost.total += cost.storeTrail;
    }

    /**
     * 计算出库费用
     *
     * @param storageDetail  入库详情
     * @param outboundDetail 出库详情
     * @param outBoundCount  出库数量
     * @param cost           成本数据模板
     */
    public void sumStoreOutbound(StoreStorageDetail storageDetail, StoreOutboundDetail outboundDetail, Long outBoundCount, PurchaseOrderCost cost) {
        // 获取对应仓库仓储协议
        StoreOutbound storeOutbound = storeOutboundService.selectStoreOutboundById(outboundDetail.getStoreOutboundId());
        StoreAgreement agreementQuery = new StoreAgreement();
        agreementQuery.setStoreId(storeOutbound.getStoreUnitId());
        agreementQuery.setAgreementStartDate(storeOutbound.getOutboundDate());
        agreementQuery.setAgreementEndDate(storeOutbound.getOutboundDate());
        Optional<StoreAgreement> agreementOpt = StreamUtil.listStream(storeAgreementService.selectStoreAgreementList(agreementQuery)).findFirst();
        if (!agreementOpt.isPresent()) {
            // 当前没有可用的协议, 跳过计费
            return;
        }
        StoreAgreement agreement = agreementOpt.get();
        // 获取入库日期
        Date storageDate = storageDetail.getStorageDate();
        // 获取出库日期
        Date outboundDate = outboundDetail.getOutboundDate();
        // 计算仓储时间
        long storageDay = (outboundDate.getTime() - storageDate.getTime()) / 24 / 60 / 60 / 1000;
        long freeDays = Long.parseLong(agreement.getFreeDay());
        if (storageDay > freeDays) {
            // 计算超期费用
            cost.storeOver += calculateTypeFee(agreement.getOverFeeType(), Double.parseDouble(agreement.getOverFee()), outBoundCount);
        }
        cost.storeRent += Double.parseDouble(agreement.getRent()) * outBoundCount;
        cost.storePackage += calculateTypeFee(agreement.getPackageFeeType(), Double.parseDouble(agreement.getPackageFee()), outBoundCount);
        cost.storeWeight += calculateTypeFee(agreement.getWeighingFeeType(), Double.parseDouble(agreement.getWeighingFee()), outBoundCount);
        cost.storeTrail += Double.parseDouble(agreement.getTrailerFee());
    }


    /**
     * 入库单产品库存信息
     */
    public static class StoreStorageDetailProductStock {
        public Long productId;
        public Long productStock;

        public StoreStorageDetailProductStock(Long productId, Long productStock) {
            this.productId = productId;
            this.productStock = productStock;
        }
    }

    /**
     * 计算融资成本
     *
     * @param purchaseOrder 采购单
     * @param cost          成本数据模板
     */
    private void sumFinanceAgreement(PurchaseOrder purchaseOrder, PurchaseOrderCost cost) {
        FinanceAgreement agreementQuery = new FinanceAgreement();
        agreementQuery.setAgreementNum(purchaseOrder.getOrderNum());
        List<FinanceAgreement> financeAgreements = financeAgreementService.selectFinanceAgreementList(agreementQuery);
        StreamUtil.listStream(financeAgreements)
                .map(FinanceAgreement::getId)
                .map(financeAgreementService::selectFinanceAgreementById)
                .forEach(agreement -> {
                    cost.financeInterest += calculateTypeFee(agreement.getInterestType(), Double.parseDouble(agreement.getInterest()), cost.purchaseProductCount);
                    cost.financeProfit += calculateTypeFee(agreement.getProfitType(), Double.parseDouble(agreement.getProfit()), cost.purchaseProductCount);
                    cost.financeRent += calculateTypeFee(agreement.getRentType(), Double.parseDouble(agreement.getRent()), cost.purchaseProductCount);
                    cost.financeStorage += calculateTypeFee(agreement.getStoreType(), Double.parseDouble(agreement.getStore()), cost.purchaseProductCount);
                    StreamUtil.listStream(agreement.getFinanceAgreementExtList()).forEach(ext -> cost.financeExt += calculateTypeFee(ext.getType(), Double.parseDouble(ext.getValue()), cost.purchaseProductCount));
                });
        cost.total += cost.financeInterest;
        cost.total += cost.financeProfit;
        cost.total += cost.financeRent;
        cost.total += cost.financeStorage;
        cost.total += cost.financeExt;
    }

    /**
     * 计算类型费用
     *
     * @param type 费用类型
     * @param fee  费用值
     * @param unit 单位数量
     * @return 总费用
     */
    private double calculateTypeFee(String type, double fee, double unit) {
        switch (type) {
            case "固定值":
                return fee;
            case "每单位":
            case "每箱":
            case "每吨":
                return fee * unit;
            default:
                return 0.0;
        }
    }

    /**
     * 计算采购商品成本
     *
     * @param purchaseOrder 采购单
     * @param cost          成本数据模版
     */
    private void sumOrderDetail(PurchaseOrder purchaseOrder, PurchaseOrderCost cost) {
        PurchaseOrderDetail detailQuery = new PurchaseOrderDetail();
        detailQuery.setOrderId(purchaseOrder.getId());
        List<PurchaseOrderDetail> orderDetails = purchaseOrderDetailService.selectPurchaseOrderDetailList(detailQuery);
        StreamUtil.listStream(orderDetails).forEach(detail -> {
            cost.purchaseProduct += Double.parseDouble(detail.getUnitPrice()) * Double.parseDouble(detail.getCount());
            cost.purchaseProductCount += Double.parseDouble(detail.getCount());
        });
        cost.total += cost.purchaseProduct;
    }

}
