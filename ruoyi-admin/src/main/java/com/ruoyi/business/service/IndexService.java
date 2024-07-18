package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.*;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.doc.mapper.ProductMapper;
import com.ruoyi.doc.mapper.StoreMapper;
import com.ruoyi.doc.mapper.SupplierMapper;
import com.ruoyi.order.domain.OrderDetail;
import com.ruoyi.order.domain.PurchaseDetail;
import com.ruoyi.order.mapper.OrderMapper;
import com.ruoyi.order.mapper.PurchaseMapper;
import com.ruoyi.storage.domain.Storage;
import com.ruoyi.storage.mapper.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class IndexService {
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private PurchaseMapper purchaseMapper;
    @Resource
    private OutboundMapper outboundMapper;
    @Resource
    private StorageMapper storageMapper;
    @Resource
    private PackingMapper packingMapper;
    @Resource
    private ReturnedMapper returnedMapper;
    @Resource
    private StorehouseMapper storehouseMapper;
    @Resource
    private SupplierMapper supplierMapper;
    @Resource
    private StoreMapper storeMapper;
    @Resource
    private ProductMapper productMapper;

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

    public List<BusinessStatisticsRes> businessStatistics(BusinessStatisticsQuery query) {
        return new ArrayList<>();
    }
}
