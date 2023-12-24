package com.ruoyi.basic.service.impl;

import com.ruoyi.basic.service.IConsoleService;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.finance.domain.ReceiveAccountDetail;
import com.ruoyi.finance.service.IReceiveAccountDetailService;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.sell.service.ISalesOrderService;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.transport.service.IContainerService;
import com.ruoyi.transport.service.ILandTransportService;
import com.ruoyi.transport.service.ISeaTransportService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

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
    private IReceiveAccountDetailService accountDetailService;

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

    @Override
    public Object profit(String year) {
        Map<String, Object> result = new HashMap<>();
        List<Double> payment = new ArrayList<>();
        List<Double> receive = new ArrayList<>();
        List<Double> profit = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            Date startDate = DateUtils.parseDate(year + "-" + i + "-01 00:00:00");
            Date endDate;
            if (i == 12) {
                endDate = DateUtils.parseDate((Long.parseLong(year) + 1) + "-01-01 00:00:00");
            } else {
                endDate = DateUtils.parseDate(year + "-" + (i + 1) + "-01 00:00:00");
            }
            List<ReceiveAccountDetail> details = accountDetailService.selectReceiveAccountDetailBetween(startDate, endDate);
            double paymentTemp = 0;
            double receiveTemp = 0;
            double profitTemp = 0;
            for (ReceiveAccountDetail detail : details) {
                paymentTemp += Optional.ofNullable(detail).map(ReceiveAccountDetail::getPayment).map(Double::parseDouble).orElse(0.0);
                receiveTemp += Optional.ofNullable(detail).map(ReceiveAccountDetail::getReceive).map(Double::parseDouble).orElse(0.0);
            }
            payment.add(paymentTemp);
            receive.add(receiveTemp);
            profit.add(receiveTemp - paymentTemp);
        }
        result.put("payment", payment);
        result.put("receive", receive);
        result.put("profit", profit);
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
