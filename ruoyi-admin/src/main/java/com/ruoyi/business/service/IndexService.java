package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.GwCustomerIncrease;
import com.ruoyi.business.domain.GwDeposit;
import com.ruoyi.business.domain.GwIoDetail;
import com.ruoyi.business.domain.query.IndexQuery;
import com.ruoyi.business.mapper.GwCustomerIncreaseMapper;
import com.ruoyi.business.mapper.GwDepositMapper;
import com.ruoyi.business.mapper.GwIoDetailMapper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

@Service
public class IndexService {

    @Resource
    private GwIoDetailMapper gwIoDetailMapper;
    @Resource
    private GwDepositMapper gwDepositMapper;
    @Resource
    private GwCustomerIncreaseMapper gwCustomerIncreaseMapper;

    public Map<String, Object> info(IndexQuery query) {
        LocalDate today = LocalDate.now();
        //本月的第一天
        LocalDate firstDay = LocalDate.of(today.getYear(), today.getMonth(), 1);
        //本月的最后一天
        LocalDate lastDay = today.with(TemporalAdjusters.lastDayOfMonth());
        Date firstDate = DateUtils.parseDate(firstDay + " 00:00:00");
        Date lastDate = DateUtils.parseDate(lastDay + " 23:59:59");
        GwIoDetail detailQuery = new GwIoDetail();
        detailQuery.setProvinceName(query.getProvinceName());
        detailQuery.setAreaName(query.getAreaName());
        detailQuery.setStoreName(query.getStoreName());
        detailQuery.setAudit("2");
        detailQuery.getParams().put("beginCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", firstDate));
        detailQuery.getParams().put("endCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", lastDate));
        List<GwIoDetail> details = gwIoDetailMapper.selectGwIoDetailList(detailQuery);
        GwDeposit depositQuery = new GwDeposit();
        depositQuery.setProvinceName(query.getProvinceName());
        depositQuery.setAreaName(query.getAreaName());
        depositQuery.setStoreName(query.getStoreName());
        depositQuery.setAudit("2");
        depositQuery.getParams().put("beginCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", firstDate));
        depositQuery.getParams().put("endCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", lastDate));
        List<GwDeposit> deposits = gwDepositMapper.selectGwDepositList(depositQuery);
        Map<String, Object> result = new HashMap<>();
        result.putAll(staticsHead(deposits, details));
        result.putAll(staticsChartData(query));
        return result;
    }

    private Map<String, Object> staticsChartData(IndexQuery query) {
        Map<String, Object> result = new HashMap<>();
        List<Object> salesList = new ArrayList<>();
        List<Object> increaseList = new ArrayList<>();
        result.put("sales", salesList);
        result.put("increase", increaseList);
        Calendar cal = Calendar.getInstance();
        for (int i = 0; i < 12; i++) {
            cal.setTime(DateUtils.getNowDate());
            cal.add(Calendar.MONTH, -i);
            cal.set(Calendar.DAY_OF_MONTH, 1);
            Date start = cal.getTime();
            cal.add(Calendar.MONTH, 1);
            cal.set(Calendar.HOUR_OF_DAY, 0);
            Date end = cal.getTime();
            salesList.add(ImmutableMap.of(
                    "date", DateUtils.parseDateToStr("yyyy-MM", start),
                    "value", staticsMonthSalesData(query, start, end))
            );
            increaseList.add(ImmutableMap.of(
                    "date", DateUtils.parseDateToStr("yyyy-MM", start),
                    "value", staticsMonthIncreaseData(query, start, end))
            );
        }
        Collections.reverse(salesList);
        Collections.reverse(increaseList);
        return result;
    }

    private double staticsMonthIncreaseData(IndexQuery query, Date start, Date end) {
        GwCustomerIncrease increaseQuery = new GwCustomerIncrease();
        increaseQuery.setProvinceName(query.getProvinceName());
        increaseQuery.setAreaName(query.getAreaName());
        increaseQuery.setStoreName(query.getStoreName());
        increaseQuery.setAudit("2");
        increaseQuery.getParams().put("beginCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", start));
        increaseQuery.getParams().put("endCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", end));
        return StreamUtil.of(gwCustomerIncreaseMapper.selectGwCustomerIncreaseList(increaseQuery))
                .mapToDouble(GwCustomerIncrease::getIncreaseCount)
                .sum();
    }

    public double staticsMonthSalesData(IndexQuery query, Date start, Date end) {
        GwDeposit depositQuery = new GwDeposit();
        depositQuery.setProvinceName(query.getProvinceName());
        depositQuery.setAreaName(query.getAreaName());
        depositQuery.setStoreName(query.getStoreName());
        depositQuery.setType("0");
        depositQuery.setAudit("2");
        depositQuery.getParams().put("beginCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", start));
        depositQuery.getParams().put("endCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", end));
        List<GwDeposit> deposits = gwDepositMapper.selectGwDepositList(depositQuery);
        GwIoDetail detailQuery = new GwIoDetail();
        detailQuery.setProvinceName(query.getProvinceName());
        detailQuery.setAreaName(query.getAreaName());
        detailQuery.setStoreName(query.getStoreName());
        detailQuery.getParams().put("beginCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", start));
        detailQuery.getParams().put("endCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", end));
        detailQuery.setType("0");
        detailQuery.setAudit("2");
        return StreamUtil.of(gwIoDetailMapper.selectGwIoDetailList(detailQuery))
                .mapToDouble(GwIoDetail::getAmount)
                .sum()
                +
                StreamUtil.of(deposits)
                        .mapToDouble(GwDeposit::getAmount)
                        .sum();
    }


    public Map<String, Object> staticsHead(List<GwDeposit> deposits, List<GwIoDetail> details) {
        double depositReceiveSum = StreamUtil.of(deposits).filter(deposit -> "0".equals(deposit.getType())).mapToDouble(GwDeposit::getAmount).sum();
        double detailReceiveSum = StreamUtil.of(details).filter(detail -> "0".equals(detail.getType())).mapToDouble(GwIoDetail::getAmount).sum();
        double deliveryReceiveSum = StreamUtil.of(deposits)
                .filter(deposit -> "0".equals(deposit.getType()))
                .mapToDouble(GwDeposit::getAmount)
                .sum()
                +
                StreamUtil.of(details)
                        .filter(detail -> "1".equals(detail.getDept()))
                        .filter(detail -> "0".equals(detail.getType()))
                        .mapToDouble(GwIoDetail::getAmount)
                        .sum();
        double deliveryPaySum = StreamUtil.of(deposits)
                .filter(deposit -> "1".equals(deposit.getType()))
                .mapToDouble(GwDeposit::getAmount)
                .sum()
                +
                StreamUtil.of(details)
                        .filter(detail -> "1".equals(detail.getDept()))
                        .filter(detail -> "1".equals(detail.getType()))
                        .mapToDouble(GwIoDetail::getAmount)
                        .sum();
        double customerReceiveSum = StreamUtil.of(details)
                .filter(detail -> "0".equals(detail.getDept()))
                .filter(detail -> "0".equals(detail.getType()))
                .mapToDouble(GwIoDetail::getAmount)
                .sum();
        double customerPaySum = StreamUtil.of(details)
                .filter(detail -> "0".equals(detail.getDept()))
                .filter(detail -> "1".equals(detail.getType()))
                .mapToDouble(GwIoDetail::getAmount)
                .sum();
        return ImmutableMap.of(
                "statistics", ImmutableMap.of(
                        "sales", depositReceiveSum + detailReceiveSum,
                        "deposit", depositReceiveSum,
                        "customer", ImmutableMap.of(
                                "pay", customerPaySum,
                                "receive", customerReceiveSum
                        ),
                        "delivery", ImmutableMap.of(
                                "pay", deliveryPaySum,
                                "receive", deliveryReceiveSum
                        )
                ));
    }

}
