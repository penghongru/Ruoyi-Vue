package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.*;
import com.ruoyi.doc.mapper.ProductMapper;
import com.ruoyi.doc.mapper.StoreMapper;
import com.ruoyi.doc.mapper.SupplierMapper;
import com.ruoyi.order.mapper.OrderMapper;
import com.ruoyi.order.mapper.PurchaseMapper;
import com.ruoyi.storage.mapper.OutboundMapper;
import com.ruoyi.storage.mapper.PackingMapper;
import com.ruoyi.storage.mapper.ReturnedMapper;
import com.ruoyi.storage.mapper.StorageMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Service
public class IndexService {
    @Resource
    private SupplierMapper supplierMapper;
    @Resource
    private StoreMapper storeMapper;
    @Resource
    private ProductMapper productMapper;
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private PurchaseMapper purchaseMapper;
    @Resource
    private StorageMapper storageMapper;
    @Resource
    private OutboundMapper outboundMapper;
    @Resource
    private ReturnedMapper returnedMapper;
    @Resource
    private PackingMapper packingMapper;

    public Map<String, Object> statistics() {
        List<StoreSum> storeSums = storeMapper.sumStoreOrder();
        List<SupplierSum> supplierSums = supplierMapper.sumSupplierPurchase();
        List<StockSum> stockSums = productMapper.sumProductStock();
        return ImmutableMap.of(
                "store", storeSums,
                "supplier", supplierSums,
                "stock", stockSums
        );
    }

    public List<StockSum> sumProductStock() {
        return productMapper.sumProductStock();
    }

    public List<ProductBusinessStatistic> businessStatistics(ProductBusinessQuery query) {
        return productMapper.statisticBusiness(query);
    }

    public List<OrderStatisticsRes> orderStatistics(OrderStatisticsQuery query) {
        return orderMapper.orderStatistics(query);
    }

    public List<PurchaseStatisticsRes> purchaseStatistics(PurchaseStatisticsQuery query) {
        return purchaseMapper.purchaseStatistics(query);
    }

    public List<StorageStatisticsRes> storageStatistics(StorageStatisticsQuery query) {
        return storageMapper.storageStatistics(query);
    }

    public List<OutboundStatisticsRes> outboundStatistics(OutboundStatisticsQuery query) {
        return outboundMapper.outboundStatistics(query);
    }

    public List<ReturnedStatisticsRes> returnedStatistics(ReturnedStatisticsQuery query) {
        return returnedMapper.returnedStatistics(query);
    }

    public List<OrderAnalyzeRes> orderAnalyze(OrderAnalyzeQuery query) {
        return orderMapper.orderAnalyze(query);
    }

    public List<PurchaseAnalyzeRes> purchaseAnalyze(PurchaseAnalyzeQuery query) {
        return purchaseMapper.purchaseAnalyze(query);
    }

    public List<DistributionStatisticsRes> distributionStatistics(OrderStatisticsQuery query) {
        return orderMapper.distributionStatistics(query);
    }

    public List<OutboundStatisticsRes> packingStatistics(OutboundStatisticsQuery query) {
        return packingMapper.packingStatistic(query);
    }
}
