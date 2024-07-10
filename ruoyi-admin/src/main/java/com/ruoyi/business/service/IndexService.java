package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.BusinessStatisticsQuery;
import com.ruoyi.business.domain.BusinessStatisticsRes;
import com.ruoyi.common.utils.StreamUtil;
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

    public Map<String, Object> statistics() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH), 0, 0, 0);
        Date startDate = cal.getTime();
        cal.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH), 23, 59, 59);
        Date endDate = cal.getTime();
        return ImmutableMap.<String, Object>builder()
                .put("orderIncrease", orderMapper.countIncrease(startDate, endDate))
                .put("purchaseIncrease", purchaseMapper.countIncrease(startDate, endDate))
                .put("storageIncrease", storageMapper.countIncrease(startDate, endDate))
                .put("outboundIncrease", outboundMapper.countIncrease(startDate, endDate))
                .put("packageIncrease", packingMapper.countIncrease(startDate, endDate))
                .put("returnedIncrease", returnedMapper.countIncrease(startDate, endDate))
                .build();
    }

    public List<BusinessStatisticsRes> businessStatistics(BusinessStatisticsQuery query) {
        List<BusinessStatisticsRes> resList = StreamUtil.of(orderMapper.selectOrderDetailByProductIdBetweenDate(query))
                .filter(Objects::nonNull)
                .map(BusinessStatisticsRes::new)
                .collect(Collectors.toList());
        return resList.stream()
                .peek(res -> {
                    res.setOrderCount(
                            resList.stream()
                                    .filter(detail -> Objects.equals(detail.getProductId(), res.getProductId()))
                                    .map(OrderDetail::getOrderId).distinct()
                                    .count()
                    );
                    List<PurchaseDetail> purchaseDetails = purchaseMapper.selectPurchaseDetailByProductIdBetweenDate(query);
                    res.setPurchaseCount(
                            purchaseDetails.stream()
                                    .filter(detail -> Objects.equals(detail.getProductId(), res.getProductId()))
                                    .map(PurchaseDetail::getPurchaseId).distinct()
                                    .count()
                    );
                    res.setStockCount(
                            storageMapper.sumProductStorage(res.getProductId())
                                    -
                                    outboundMapper.sumProductOutbound(res.getProductId())
                    );
                }).collect(Collectors.toList());
    }
}
