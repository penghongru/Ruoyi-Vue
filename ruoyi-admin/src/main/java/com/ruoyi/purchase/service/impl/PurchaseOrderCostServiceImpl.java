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
    private IStoreOutboundService storeOutboundService;


    @Resource
    private ITransportPanelService transportPanelService;

    @Resource
    private IShipOrderService shipOrderService;

    @Resource
    private IShipPackageService shipPackageService;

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
        StreamUtil.listStream(shipPackageList).forEach(shipPackage -> {
            cost.transportSea += Double.parseDouble(shipPackage.getSeaTransportFee());
            cost.transportTruck += Double.parseDouble(shipPackage.getTruckTransportFee());
            cost.transportPortCharge += Double.parseDouble(shipPackage.getPortChargeFee());
            cost.transportBill += Double.parseDouble(shipPackage.getBillFee());
            cost.transportOrder += Double.parseDouble(shipPackage.getOrderFee());
            cost.transportInsurance += Double.parseDouble(shipPackage.getInsuranceFee());
            cost.transportRent += Double.parseDouble(shipPackage.getRent());
            cost.transportOutPoundFee += Double.parseDouble(shipPackage.getOutPoundFee());
            cost.transportStore += Double.parseDouble(shipPackage.getStoreFee());
            cost.transportRail += Double.parseDouble(shipPackage.getRailTransportFee());
            cost.transportInterest += Double.parseDouble(shipPackage.getInterest());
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
