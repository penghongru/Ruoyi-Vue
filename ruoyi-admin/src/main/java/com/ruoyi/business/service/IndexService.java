package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.GwCustomerIncrease;
import com.ruoyi.business.domain.GwDeposit;
import com.ruoyi.business.domain.GwIoDetail;
import com.ruoyi.business.domain.query.IndexQuery;
import com.ruoyi.business.mapper.GwCustomerIncreaseMapper;
import com.ruoyi.business.mapper.GwDepositMapper;
import com.ruoyi.business.mapper.GwIoDetailMapper;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.system.mapper.SysUserMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.DoubleStream;

@Service
public class IndexService {

    @Resource
    private GwIoDetailMapper gwIoDetailMapper;
    @Resource
    private GwDepositMapper gwDepositMapper;
    @Resource
    private GwCustomerIncreaseMapper gwCustomerIncreaseMapper;
    @Resource
    private SysUserMapper sysUserMapper;

    public Map<String, Object> info(IndexQuery query) {
        LocalDate today = LocalDate.now();
        GwIoDetail detailQuery = new GwIoDetail();
        detailQuery.setProvinceName(query.getProvinceName());
        detailQuery.setAreaName(query.getAreaName());
        detailQuery.setStoreName(query.getStoreName());
        detailQuery.setAudit("2");
        detailQuery.getParams().put("beginCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", query.getStart()));
        detailQuery.getParams().put("endCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", query.getEnd()));
        List<GwIoDetail> details = gwIoDetailMapper.selectGwIoDetailList(detailQuery);
        GwDeposit depositQuery = new GwDeposit();
        depositQuery.setProvinceName(query.getProvinceName());
        depositQuery.setAreaName(query.getAreaName());
        depositQuery.setStoreName(query.getStoreName());
        depositQuery.setAudit("2");
        depositQuery.getParams().put("beginCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", query.getStart()));
        depositQuery.getParams().put("endCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", query.getEnd()));
        List<GwDeposit> deposits = gwDepositMapper.selectGwDepositList(depositQuery);
        Map<String, Object> result = new HashMap<>();
        result.putAll(staticsHead(deposits, details));
        result.putAll(staticsChartData(query));
        result.putAll(auditStatistics(query));
        return result;
    }

    private Map<String, Object> auditStatistics(IndexQuery query) {
        List<SysRole> sysRoles = Optional.ofNullable(sysUserMapper.selectUserById(SecurityUtils.getUserId()))
                .map(SysUser::getRoles)
                .orElse(Collections.emptyList());
        GwIoDetail detailQuery = new GwIoDetail();
        detailQuery.setProvinceName(query.getProvinceName());
        detailQuery.setAreaName(query.getAreaName());
        detailQuery.setStoreName(query.getStoreName());
        GwDeposit depositQuery = new GwDeposit();
        depositQuery.setProvinceName(query.getProvinceName());
        depositQuery.setAreaName(query.getAreaName());
        depositQuery.setStoreName(query.getStoreName());
        GwCustomerIncrease customerIncreaseQuery = new GwCustomerIncrease();
        customerIncreaseQuery.setProvinceName(query.getProvinceName());
        customerIncreaseQuery.setAreaName(query.getAreaName());
        customerIncreaseQuery.setStoreName(query.getStoreName());
        if (StreamUtil.of(sysRoles).map(SysRole::getRoleName).anyMatch("省总经理"::equals)) {
            detailQuery.setAudit("0");
            depositQuery.setAudit("0");
            customerIncreaseQuery.setAudit("0");
        } else if (StreamUtil.of(sysRoles).map(SysRole::getRoleName).anyMatch("超级管理员"::equals)) {
            detailQuery.setAudit("1");
            depositQuery.setAudit("1");
            customerIncreaseQuery.setAudit("1");
        } else {
            return ImmutableMap.of(
                    "auditInfo", ImmutableMap.of(
                            "detail", 0,
                            "deposit", 0,
                            "increase", 0
                    )
            );
        }
        return ImmutableMap.of(
                "auditInfo", ImmutableMap.of(
                        "detail", Optional.ofNullable(gwIoDetailMapper.selectGwIoDetailList(detailQuery)).map(List::size).orElse(0),
                        "deposit", Optional.ofNullable(gwDepositMapper.selectGwDepositList(depositQuery)).map(List::size).orElse(0),
                        "increase", Optional.ofNullable(gwCustomerIncreaseMapper.selectGwCustomerIncreaseList(customerIncreaseQuery)).map(List::size).orElse(0)
                )
        );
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
        GwIoDetail detailQuery = new GwIoDetail();
        detailQuery.setProvinceName(query.getProvinceName());
        detailQuery.setAreaName(query.getAreaName());
        detailQuery.setStoreName(query.getStoreName());
        detailQuery.getParams().put("beginCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", start));
        detailQuery.getParams().put("endCreateTime", DateUtils.parseDateToStr("yyyy-MM-dd hh:mm:ss", end));
        detailQuery.setAudit("2");
        detailQuery.setType("0");
        return StreamUtil.of(gwIoDetailMapper.selectGwIoDetailList(detailQuery))
                .mapToDouble(GwIoDetail::getAmount)
                .sum();
    }


    public Map<String, Object> staticsHead(List<GwDeposit> deposits, List<GwIoDetail> details) {
        double detailReceive = StreamUtil.of(details)
                .filter(detail -> "0".equals(detail.getType()))
                .mapToDouble(GwIoDetail::getAmount)
                .sum();
        double detailPay = StreamUtil.of(details)
                .filter(detail -> "1".equals(detail.getType()))
                .mapToDouble(GwIoDetail::getAmount)
                .sum();
        double depositReceive = StreamUtil.of(deposits)
                .filter(deposit -> "0".equals(deposit.getType()))
                .mapToDouble(GwDeposit::getAmount)
                .sum();
        double depositPay = StreamUtil.of(deposits)
                .filter(deposit -> "1".equals(deposit.getType()))
                .mapToDouble(GwDeposit::getAmount)
                .sum();
        double customerReceive = StreamUtil.of(details)
                .filter(detail -> "0".equals(detail.getType()))
                .filter(detail -> "0".equals(detail.getDept()))
                .mapToDouble(GwIoDetail::getAmount)
                .sum();
        double customerPay = StreamUtil.of(details)
                .filter(detail -> "1".equals(detail.getType()))
                .filter(detail -> "0".equals(detail.getDept()))
                .mapToDouble(GwIoDetail::getAmount)
                .sum();
        double deliveryReceive = StreamUtil.of(details)
                .filter(detail -> "0".equals(detail.getType()))
                .filter(detail -> "1".equals(detail.getDept()))
                .mapToDouble(GwIoDetail::getAmount)
                .sum();
        double deliveryPay = StreamUtil.of(details)
                .filter(detail -> "1".equals(detail.getType()))
                .filter(detail -> "1".equals(detail.getDept()))
                .mapToDouble(GwIoDetail::getAmount)
                .sum();
        return ImmutableMap.of(
                "statistics", ImmutableMap.of(
                        "sales", detailReceive - detailPay,
                        "deposit", depositReceive - depositPay,
                        "customer", ImmutableMap.of(
                                "pay", customerPay,
                                "receive", customerReceive
                        ),
                        "delivery", ImmutableMap.of(
                                "pay", deliveryPay,
                                "receive", deliveryReceive
                        )
                ));
    }

}
