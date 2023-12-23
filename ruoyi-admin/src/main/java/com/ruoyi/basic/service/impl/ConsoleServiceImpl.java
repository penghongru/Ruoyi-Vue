package com.ruoyi.basic.service.impl;

import com.ruoyi.basic.service.IConsoleService;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.sell.service.ISalesOrderService;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.transport.service.IContainerService;
import com.ruoyi.transport.service.ILandTransportService;
import com.ruoyi.transport.service.ISeaTransportService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class ConsoleServiceImpl implements IConsoleService {

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private IStoreStorageService storageService;

    @Resource
    private IStoreOutboundService outboundService;

    @Resource
    private ILandTransportService landTransportService;

    @Resource
    private ISeaTransportService seaTransportService;

    @Resource
    private IContainerService containerService;

    @Resource
    private ISalesOrderService salesOrderService;

    @Resource
    private RedisCache redisCache;

    @Override
    public Object info() {
        Map<String, Object> result = new HashMap<>();
        calculatePurchaseOrder(result);
        calculateStorage(result);
        calculateOutbound(result);
        calculateLandTransport(result);
        calculateContainer(result);
        calculateSeaTransport(result);
        calculateSalesOrder(result);
        return result;
    }

    private void calculatePurchaseOrder(Map<String, Object> result) {
        result.put("purchaseOrderCountTotal", purchaseOrderService.countTotal(null));
        String dateStr = DateUtils.parseDateToStr("yyyy-MM", new Date());
        Date date = DateUtils.parseDate(dateStr + "-01 00:00:00");
        result.put("purchaseOrderMonthCreate", purchaseOrderService.countTotal(date));
        dateStr = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        date = DateUtils.parseDate(dateStr + " 00:00:00");
        result.put("purchaseOrderDayCreate", purchaseOrderService.countTotal(date));

    }

    private void calculateStorage(Map<String, Object> result) {
        result.put("StorageCountTotal", storageService.countTotal(null));
        String dateStr = DateUtils.parseDateToStr("yyyy-MM", new Date());
        Date date = DateUtils.parseDate(dateStr + "-01 00:00:00");
        result.put("StorageMonthCreate", storageService.countTotal(date));
        dateStr = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        date = DateUtils.parseDate(dateStr + " 00:00:00");
        result.put("StorageDayCreate", storageService.countTotal(date));

    }

    private void calculateOutbound(Map<String, Object> result) {
        result.put("OutboundCountTotal", outboundService.countTotal(null));
        String dateStr = DateUtils.parseDateToStr("yyyy-MM", new Date());
        Date date = DateUtils.parseDate(dateStr + "-01 00:00:00");
        result.put("OutboundMonthCreate", outboundService.countTotal(date));
        dateStr = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        date = DateUtils.parseDate(dateStr + " 00:00:00");
        result.put("OutboundDayCreate", outboundService.countTotal(date));

    }

    private void calculateLandTransport(Map<String, Object> result) {
        result.put("LandTransportCountTotal", landTransportService.countTotal(null));
        String dateStr = DateUtils.parseDateToStr("yyyy-MM", new Date());
        Date date = DateUtils.parseDate(dateStr + "-01 00:00:00");
        result.put("LandTransportMonthCreate", landTransportService.countTotal(date));
        dateStr = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        date = DateUtils.parseDate(dateStr + " 00:00:00");
        result.put("LandTransportDayCreate", landTransportService.countTotal(date));

    }

    private void calculateContainer(Map<String, Object> result) {
        result.put("ContainerCountTotal", containerService.countTotal(null));
        String dateStr = DateUtils.parseDateToStr("yyyy-MM", new Date());
        Date date = DateUtils.parseDate(dateStr + "-01 00:00:00");
        result.put("ContainerMonthCreate", containerService.countTotal(date));
        dateStr = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        date = DateUtils.parseDate(dateStr + " 00:00:00");
        result.put("ContainerDayCreate", containerService.countTotal(date));

    }

    private void calculateSeaTransport(Map<String, Object> result) {
        result.put("SeaTransportCountTotal", seaTransportService.countTotal(null));
        String dateStr = DateUtils.parseDateToStr("yyyy-MM", new Date());
        Date date = DateUtils.parseDate(dateStr + "-01 00:00:00");
        result.put("SeaTransportMonthCreate", seaTransportService.countTotal(date));
        dateStr = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        date = DateUtils.parseDate(dateStr + " 00:00:00");
        result.put("SeaTransportDayCreate", seaTransportService.countTotal(date));

    }

    private void calculateSalesOrder(Map<String, Object> result) {
        result.put("SalesOrderCountTotal", salesOrderService.countTotal(null));
        String dateStr = DateUtils.parseDateToStr("yyyy-MM", new Date());
        Date date = DateUtils.parseDate(dateStr + "-01 00:00:00");
        result.put("SalesOrderMonthCreate", salesOrderService.countTotal(date));
        dateStr = DateUtils.parseDateToStr("yyyy-MM-dd", new Date());
        date = DateUtils.parseDate(dateStr + " 00:00:00");
        result.put("SalesOrderDayCreate", salesOrderService.countTotal(date));

    }

}
