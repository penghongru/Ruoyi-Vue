package com.ruoyi.business.service.impl;

import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.SalesOrder;
import com.ruoyi.business.mapper.SalesOrderMapper;
import com.ruoyi.business.service.ISalesOrderService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 销售订单Service业务层处理
 *
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class SalesOrderServiceImpl implements ISalesOrderService {
    @Resource
    private SalesOrderMapper salesOrderMapper;

    /**
     * 查询销售订单
     *
     * @param salesOrderId 销售订单主键
     * @return 销售订单
     */
    @Override
    public SalesOrder selectSalesOrderBySalesOrderId(Long salesOrderId) {
        SalesOrder salesOrder = salesOrderMapper.selectSalesOrderBySalesOrderId(salesOrderId);
        if (StringUtils.isBlank(salesOrder.getFeeInfo())) {
            salesOrder.setFeeInfo(FeeTemplateConfig.salesOrderTemplate());
        }
        return salesOrder;
    }

    /**
     * 查询销售订单列表
     *
     * @param salesOrder 销售订单
     * @return 销售订单
     */
    @Override
    public List<SalesOrder> selectSalesOrderList(SalesOrder salesOrder) {
        return salesOrderMapper.selectSalesOrderList(salesOrder);
    }

    /**
     * 新增销售订单
     *
     * @param salesOrder 销售订单
     * @return 结果
     */
    @Override
    public int insertSalesOrder(SalesOrder salesOrder) {
        return salesOrderMapper.insertSalesOrder(salesOrder);
    }

    @Transactional
    @Override
    public int insertSalesOrderBatch(List<SalesOrder> salesOrderList) {
        return StreamUtil.of(salesOrderList)
                .mapToInt(this::insertSalesOrder)
                .sum();
    }

    /**
     * 修改销售订单
     *
     * @param salesOrder 销售订单
     * @return 结果
     */
    @Override
    public int updateSalesOrder(SalesOrder salesOrder) {
        return salesOrderMapper.updateSalesOrder(salesOrder);
    }

    @Transactional
    @Override
    public int updateSalesOrderBatch(List<SalesOrder> salesOrderList) {
        return StreamUtil.of(salesOrderList)
                .mapToInt(this::updateSalesOrder)
                .sum();
    }

    /**
     * 批量删除销售订单
     *
     * @param salesOrderIds 需要删除的销售订单主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderBySalesOrderIds(Long[] salesOrderIds) {
        return salesOrderMapper.deleteSalesOrderBySalesOrderIds(salesOrderIds);
    }

    /**
     * 删除销售订单信息
     *
     * @param salesOrderId 销售订单主键
     * @return 结果
     */
    @Override
    public int deleteSalesOrderBySalesOrderId(Long salesOrderId) {
        return salesOrderMapper.deleteSalesOrderBySalesOrderId(salesOrderId);
    }

    @Override
    public int deleteContainer(Long salesOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return salesOrderMapper.deleteContainer(salesOrderId, containerIdList);
    }

    @Override
    public int addContainer(Long salesOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return salesOrderMapper.addContainer(salesOrderId, containerIdList);
    }
}
