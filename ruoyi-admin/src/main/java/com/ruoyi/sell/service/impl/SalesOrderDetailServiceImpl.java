package com.ruoyi.sell.service.impl;

import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.purchase.domain.PurchaseOrder;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.sell.domain.SalesOrderDetail;
import com.ruoyi.sell.domain.SalesOrderDetailLedger;
import com.ruoyi.sell.domain.SalesOrderDetailWrapper;
import com.ruoyi.sell.mapper.SalesOrderDetailMapper;
import com.ruoyi.sell.service.ISalesOrderDetailService;
import com.ruoyi.sell.service.ISalesOrderService;
import com.ruoyi.store.domain.*;
import com.ruoyi.store.service.IRelOutboundStorageService;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.transport.domain.*;
import com.ruoyi.transport.service.IContainerService;
import com.ruoyi.transport.service.ILandTransportService;
import com.ruoyi.transport.service.ISeaTransportService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * 销售订单详情Service业务层处理
 *
 * @author hongru
 * @date 2023-12-22
 */
@Service
public class SalesOrderDetailServiceImpl implements ISalesOrderDetailService {
    @Resource
    private SalesOrderDetailMapper salesOrderDetailMapper;

    @Resource
    private ISalesOrderService salesOrderService;

    @Resource
    private IContainerService containerService;

    @Resource
    private IStoreOutboundService outboundService;

    @Resource
    private IStoreStorageService storageService;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private IRelOutboundStorageService relOutboundStorageService;

    @Resource
    private ISeaTransportService seaTransportService;

    @Resource
    private ILandTransportService landTransportService;

    @Resource
    private RedisCache redisCache;

    @Override
    public SalesOrderDetailWrapper wrapper(SalesOrderDetail salesOrder) {
        SalesOrderDetailWrapper wrapper = new SalesOrderDetailWrapper();
        wrapper.copySource(salesOrder);
        if (Objects.nonNull(wrapper.getSalesOrderId())) {
            wrapper.setSalesOrderInfo(salesOrderService.wrapper(salesOrderService.selectSalesOrderById(wrapper.getSalesOrderId())));
        }
        if (Objects.nonNull(wrapper.getShipPackageId())) {
            wrapper.setShipPackageInfo(containerService.wrapper(containerService.selectContainerById(wrapper.getShipPackageId())));
        }
        return wrapper;
    }


    @Override
    public SalesOrderDetailLedger ledger(SalesOrderDetail salesOrderDetail) {
        SalesOrderDetailLedger ledger = new SalesOrderDetailLedger();
        // ------- 计算采购成本 -------------------------------------------------------------------------------------------
        Container container = containerService.selectContainerById(salesOrderDetail.getShipPackageId());
        StoreOutbound storeOutbound = outboundService.selectStoreOutboundById(container.getOutboundId());
        PurchaseOrder purchaseOrder = purchaseOrderService.selectPurchaseOrderById(storeOutbound.getPurchaseOrderId());
        PurchaseOrderWrapper purchaseOrderWrapper = purchaseOrderService.wrapper(purchaseOrder);
        // 获取采购商品数量
        String purchaseCount = purchaseOrderWrapper.getCount();
        StoreOutbound purchaseOutboundQuery = new StoreOutbound();
        purchaseOutboundQuery.setPurchaseOrderId(purchaseOrder.getId());
        purchaseOutboundQuery.setProductId(container.getProductId());
        // 获取出库损失商品数量
        List<StoreOutbound> outboundList = outboundService.selectStoreOutboundList(purchaseOutboundQuery);
        long dropCount = StreamUtil.listStream(outboundList)
                .map(StoreOutbound::getDropCount)
                .mapToLong(Long::parseLong)
                .sum();
        // 获取实际发货商品数量
        long realCount = Optional.of(purchaseCount).map(Long::parseLong).orElse(0L) - dropCount;
        // 计算集装箱商品采购成本
        ledger.setPurchaseCost((purchaseOrderWrapper.getCost() / realCount) * Optional.of(salesOrderDetail).map(SalesOrderDetail::getSalesCount).map(Double::parseDouble).orElse(0.0));
        // ------- 计算出库成本 -------------------------------------------------------------------------------------------
        double outboundCountTotal = StreamUtil.listStream(outboundList)
                .map(outboundService::wrapper)
                .map(StoreOutbound::getProductCount)
                .mapToDouble(Double::parseDouble)
                .sum();
        double outboundCostTotal = StreamUtil.listStream(outboundList)
                .map(outboundService::wrapper)
                .mapToDouble(StoreOutboundWrapper::getCost)
                .sum();
        // 计算集装箱商品出库成本
        double containerOutboundCost = outboundCostTotal * (Optional.of(salesOrderDetail).map(SalesOrderDetail::getSalesCount).map(Double::parseDouble).orElse(0.0) / outboundCountTotal);
        ledger.setOutboundCost(containerOutboundCost);
        // ------- 计算入库成本 -------------------------------------------------------------------------------------------
        RelOutboundStorage relOutboundStorageQuery = new RelOutboundStorage();
        List<RelOutboundStorage> relOutboundStorages = relOutboundStorageService.selectRelOutboundStorageList(relOutboundStorageQuery);
        double storageCost = 0.0;
        for (int i = 0; i < relOutboundStorages.size(); i++) {
            RelOutboundStorage rel = relOutboundStorages.get(i);
            StoreStorage storeStorage = storageService.selectStoreStorageById(rel.getStorageId());
            StoreStorageWrapper storageWrapper = storageService.wrapper(storeStorage);
            storageCost += storageWrapper.getCost() *
                    (Optional.of(rel).map(RelOutboundStorage::getCount).map(Double::parseDouble).orElse(0.0)
                            /
                            Optional.of(storageWrapper).map(StoreStorage::getProductCount).map(Double::parseDouble).orElse(0.0));
        }
        ledger.setStorageCost(storageCost);
        // ------- 计算运输成本 -------------------------------------------------------------------------------------------
        ContainerWrapper.ContainerFeeCost containerFeeCost = containerService.calculateCost(containerService.wrapper(container));
        SeaTransport seaTransport = seaTransportService.selectSeaTransportById(container.getSeaTransportId());
        double seaTransportCost = 0.0;
        seaTransportCost += Optional.of(seaTransport).map(SeaTransport::getFreightFee).map(Double::parseDouble).orElse(0.0);
        seaTransportCost += Optional.of(seaTransport).map(SeaTransport::getInsuranceFee).map(Double::parseDouble).orElse(0.0);
        seaTransportCost += Optional.of(seaTransport).map(SeaTransport::getProxyFee).map(Double::parseDouble).orElse(0.0);
        seaTransportCost += Optional.of(seaTransport).map(SeaTransport::getExtFee).map(Double::parseDouble).orElse(0.0);
        Container containerCountQuery = new Container();
        containerCountQuery.setSeaTransportId(seaTransport.getId());
        long packageCount = StreamUtil.listStream(containerService.selectContainerList(containerCountQuery))
                .count();
        seaTransportCost = seaTransportCost / packageCount;
        LandTransport landTransportQuery = new LandTransport();
        landTransportQuery.setContainerId(container.getId());
        double landTransportCost = StreamUtil.listStream(landTransportService.selectLandTransportList(landTransportQuery))
                .map(landTransportService::wrapper)
                .map(LandTransportWrapper::getFeeCost)
                .mapToDouble(LandTransportWrapper.LandTransportFeeCost::getCost)
                .sum();
        ledger.setTransportCost(containerFeeCost.getNorthCost() + seaTransportCost + landTransportCost);
        // ------- 计算销售成本 -------------------------------------------------------------------------------------------
        ledger.setSalesCost(containerFeeCost.getSouthCost());
        // ------- 计算销售货款 -------------------------------------------------------------------------------------------
        ledger.setSales(
                Optional.of(salesOrderDetail).map(SalesOrderDetail::getSalesCount).map(Double::parseDouble).orElse(0.0)
                        *
                        Optional.of(salesOrderDetail).map(SalesOrderDetail::getSalesUnitPrice).map(Double::parseDouble).orElse(0.0));
        ledger.setCost(
                ledger.getPurchaseCost()
                        + ledger.getOutboundCost()
                        + ledger.getStorageCost()
                        + ledger.getTransportCost()
                        + ledger.getSalesCost()
        );
        ledger.setProfit(ledger.getSales() - ledger.getCost());
        return ledger;
    }


    /**
     * 查询销售订单详情
     *
     * @param id 销售订单详情主键
     * @return 销售订单详情
     */
    @Override
    public SalesOrderDetail selectSalesOrderDetailById(Long id) {
        return salesOrderDetailMapper.selectSalesOrderDetailById(id);
    }

    /**
     * 查询销售订单详情列表
     *
     * @param salesOrderDetail 销售订单详情
     * @return 销售订单详情
     */
    @Override
    public List<SalesOrderDetail> selectSalesOrderDetailList(SalesOrderDetail salesOrderDetail) {
        return salesOrderDetailMapper.selectSalesOrderDetailList(salesOrderDetail);
    }


    /**
     * 查询销售订单详情列表
     *
     * @param ids
     * @return 销售订单详情集合
     */
    @Override
    public List<SalesOrderDetail> selectSalesOrderDetailListByIds(Long[] ids) {
        return salesOrderDetailMapper.selectSalesOrderDetailListByIds(ids);
    }

    /**
     * 新增销售订单详情
     *
     * @param salesOrderDetail 销售订单详情
     * @return 结果
     */
    @Override
    public SalesOrderDetail insertSalesOrderDetail(SalesOrderDetail salesOrderDetail) {
        salesOrderDetail.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesOrderDetail.setCreateTime(DateUtils.getNowDate());
        salesOrderDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesOrderDetail.setUpdateTime(DateUtils.getNowDate());
        salesOrderDetailMapper.insertSalesOrderDetail(salesOrderDetail);
        return salesOrderDetail;
    }

    /**
     * 修改销售订单详情
     *
     * @param salesOrderDetail 销售订单详情
     * @return 结果
     */
    @Override
    public SalesOrderDetail updateSalesOrderDetail(SalesOrderDetail salesOrderDetail) {
        salesOrderDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesOrderDetail.setUpdateTime(DateUtils.getNowDate());
        salesOrderDetailMapper.updateSalesOrderDetail(salesOrderDetail);
        return salesOrderDetail;
    }

    /**
     * 批量删除销售订单详情
     *
     * @param ids 需要删除的销售订单详情主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderDetailByIds(Long[] ids) {
        return salesOrderDetailMapper.deleteSalesOrderDetailByIds(ids);
    }

    /**
     * 删除销售订单详情信息
     *
     * @param id 销售订单详情主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderDetailById(Long id) {
        return salesOrderDetailMapper.deleteSalesOrderDetailById(id);
    }

    @Override
    public int importSalesOrderDetail(List<Map<String, String>> importInfo) {
        importInfo.forEach(item -> {
            SalesOrderDetail salesOrderDetail = new SalesOrderDetail();
            if (StringUtils.isNotBlank(item.get("shipPackageId"))) {
                Long containerId = containerService.selectContainerByNum(item.get("shipPackageId").trim());
                Long id = selectSalesOrderDetailByContainerId(containerId);
                if (id != null) {
                    salesOrderDetail.setId(id);
                }
            }
            salesOrderDetail.setShipPackageId(containerService.selectContainerByNum(item.getOrDefault("shipPackageId", "").trim()));
            salesOrderDetail.setSalesCount(item.getOrDefault("salesCount", "").trim());
            salesOrderDetail.setSalesUnitPrice(item.getOrDefault("salesUnitPrice", "").trim());
            salesOrderDetail.setSalesOrderId(salesOrderService.selectSalesOrderListByOrderNum(item.getOrDefault("salesOrderId", "").trim()));
            if (StringUtils.isNotBlank(item.get("pickDate"))) {
                salesOrderDetail.setPickDate(DateUtils.parseDate(item.get("pickDate").trim()));
            }
            if (salesOrderDetail.getId() == null) {
                insertSalesOrderDetail(salesOrderDetail);
            } else {
                updateSalesOrderDetail(salesOrderDetail);
                String cacheKey = CacheConstants.CACHE_DIR + String.format("%s_%s", "SalesOrderDetail", salesOrderDetail.getId());
                redisCache.deleteObject(cacheKey);
            }
        });
        StreamUtil.listStream(redisCache.keys(CacheConstants.CACHE_LIST_DIR + String.format("list_%s_*", "SalesOrderDetail")))
                .forEach(redisCache::deleteObject);
        return importInfo.size();
    }

    private Long selectSalesOrderDetailByContainerId(Long containerId) {
        return salesOrderDetailMapper.selectSalesOrderDetailByContainerId(containerId);
    }
}
