package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.*;
import com.ruoyi.common.utils.StringUtils;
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
import java.util.Comparator;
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

    /**
     * 分页查询库存
     *
     * @param query 查询条件
     * @return 查询结果
     */
    public StockResult pageProductStock(StockQuery query) {
        // 使用PageHelper进行分页
        com.github.pagehelper.Page<StockSum> page = com.github.pagehelper.PageHelper.startPage(query.getPageNum(), query.getPageSize());

        // 执行查询
        List<StockSum> list = productMapper.pageProductStock(query);

        // 组装结果
        StockResult result = new StockResult();
        result.setPageNum(query.getPageNum());
        result.setPageSize(query.getPageSize());
        result.setTotal(page.getTotal());
        result.setRows(list);
        return result;
    }

    public List<ProductBusinessStatistic> businessStatistics(ProductBusinessQuery query) {
        List<ProductBusinessStatistic> list = productMapper.statisticBusiness(query);
        if (StringUtils.isBlank(query.getSort())) {
            return list;
        }
        for (ProductBusinessStatistic record : list) {
            if (record.getOrderCount() == null) {
                record.setOrderCount(0);
            }
            if (record.getPreOutCount() == null) {
                record.setPreOutCount(0);
            }
            if (record.getPurchaseCount() == null) {
                record.setPurchaseCount(0);
            }
            if (record.getPreInCount() == null) {
                record.setPreInCount(0);
            }
            if (record.getStockCount() == null) {
                record.setStockCount(0);
            }
        }
        switch (query.getSort()) {
            case "0":
                list.sort((o1, o2) -> o2.getOrderCount() - o1.getOrderCount());
                break;
            case "1":
                list.sort((o1, o2) -> o2.getPreOutCount() - o1.getPreOutCount());
                break;
            case "2":
                list.sort((o1, o2) -> o2.getPurchaseCount() - o1.getPurchaseCount());
                break;
            case "3":
                list.sort((o1, o2) -> o2.getPreInCount() - o1.getPreInCount());
                break;
            case "4":
                list.sort((o1, o2) -> o2.getStockCount() - o1.getStockCount());
                break;
            default:
                break;
        }
        return list;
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
