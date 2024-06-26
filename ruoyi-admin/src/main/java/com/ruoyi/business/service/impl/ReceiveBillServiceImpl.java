package com.ruoyi.business.service.impl;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.ReceiveBill;
import com.ruoyi.business.domain.SalesOrder;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.domain.request.body.SalesOrderWrapper;
import com.ruoyi.business.mapper.ReceiveBillMapper;
import com.ruoyi.business.service.IReceiveBillService;
import com.ruoyi.business.service.ISalesOrderService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 收款单Service业务层处理
 *
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class ReceiveBillServiceImpl implements IReceiveBillService {
    @Resource
    private ReceiveBillMapper receiveBillMapper;
    @Resource
    private ISalesOrderService salesOrderService;


    @Override
    @Transactional
    public AjaxResult createReceiveBillByOrder(Long orderId) {
        SalesOrderWrapper salesOrderWrapper = salesOrderService.selectSalesOrderBySalesOrderId(orderId);
        String originName = Optional.ofNullable(salesOrderWrapper).map(SalesOrder::getSalesOrderNo).orElse(StringUtils.EMPTY);
        List<SumFeeInfo> sumSalesFeeInfos = Optional.ofNullable(salesOrderWrapper).map(SalesOrderWrapper::getSumSalesFeeInfos).orElse(Collections.emptyList());
        Map<Long, List<SumFeeInfo>> sumFeeInfoMap = sumSalesFeeInfos.stream()
                .filter(feeInfo -> !"总计".equals(feeInfo.getFeeName()))
                .collect(Collectors.groupingBy(SumFeeInfo::getOriginId));
        int createCount = 0;
        int refreshCount = 0;
        for (List<SumFeeInfo> sumFeeInfos : sumFeeInfoMap.values()) {
            ReceiveBill receiveBill = new ReceiveBill();
            receiveBill.setOriginId(orderId);
            receiveBill.setOriginName(originName);
            receiveBill.setCompanyId(sumFeeInfos.stream().findFirst().map(SumFeeInfo::getOriginId).orElse(0L));
            receiveBill.setCompanyName(sumFeeInfos.stream().findFirst().map(SumFeeInfo::getOriginName).orElse(StringUtils.EMPTY));
            if (CollectionUtils.isEmpty(receiveBillMapper.selectReceiveBillList(receiveBill))) {
                receiveBill.setTotalAmount(sumFeeInfos.stream().mapToDouble(SumFeeInfo::getValue).sum());
                receiveBill.setRemark("销售订单:" + originName);
                insertReceiveBill(receiveBill);
                createCount++;
            } else {
                refreshFeeInfo(receiveBill);
                refreshCount++;
            }
        }
        return AjaxResult.success(ImmutableMap.of("createCount", createCount, "refreshCount", refreshCount));
    }

    /**
     * 刷新收款款单费用信息
     *
     * @param receiveBill
     */
    public void refreshFeeInfo(ReceiveBill receiveBill) {
        receiveBill.setTotalAmount(Optional.of(receiveBill)
                .map(ReceiveBill::getOriginId)
                .map(salesOrderService::selectSalesOrderBySalesOrderId)
                .map(SalesOrderWrapper::getSumSalesFeeInfos)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .mapToDouble(SumFeeInfo::getValue)
                .sum());
    }

    /**
     * 查询收款单
     *
     * @param receiveBillId 收款单主键
     * @return 收款单
     */
    @Override
    public ReceiveBill selectReceiveBillByReceiveBillId(Long receiveBillId) {
        return receiveBillMapper.selectReceiveBillByReceiveBillId(receiveBillId);
    }

    /**
     * 查询收款单列表
     *
     * @param receiveBill 收款单
     * @return 收款单
     */
    @Override
    public List<ReceiveBill> selectReceiveBillList(ReceiveBill receiveBill) {
        return receiveBillMapper.selectReceiveBillList(receiveBill);
    }

    /**
     * 新增收款单
     *
     * @param receiveBill 收款单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertReceiveBill(ReceiveBill receiveBill) {
        int result = receiveBillMapper.insertReceiveBill(receiveBill);
        refreshFeeInfo(receiveBill);
        return result;
    }

    @Transactional
    @Override
    public int insertReceiveBillBatch(List<ReceiveBill> receiveBillList) {
        return StreamUtil.of(receiveBillList)
                .mapToInt(this::insertReceiveBill)
                .sum();
    }

    /**
     * 修改收款单
     *
     * @param receiveBill 收款单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateReceiveBill(ReceiveBill receiveBill) {
        int result = receiveBillMapper.updateReceiveBill(receiveBill);
        refreshFeeInfo(receiveBill);
        return result;
    }

    @Transactional
    @Override
    public int updateReceiveBillBatch(List<ReceiveBill> receiveBillList) {
        return StreamUtil.of(receiveBillList)
                .mapToInt(this::updateReceiveBill)
                .sum();
    }

    /**
     * 批量删除收款单
     *
     * @param receiveBillIds 需要删除的收款单主键
     * @return 结果
     */
    @Override
    public int deleteReceiveBillByReceiveBillIds(Long[] receiveBillIds) {
        return receiveBillMapper.deleteReceiveBillByReceiveBillIds(receiveBillIds);
    }

    /**
     * 删除收款单信息
     *
     * @param receiveBillId 收款单主键
     * @return 结果
     */
    @Override
    public int deleteReceiveBillByReceiveBillId(Long receiveBillId) {
        return receiveBillMapper.deleteReceiveBillByReceiveBillId(receiveBillId);
    }

    @Transactional
    @Override
    public int refreshReceiveBillFee(Long receiveBillId) {
        ReceiveBill receiveBill = selectReceiveBillByReceiveBillId(receiveBillId);
        refreshFeeInfo(receiveBill);
        return updateReceiveBill(receiveBill);
    }
}
