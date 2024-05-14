package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.*;
import com.ruoyi.business.domain.request.body.ContainerQuery;
import com.ruoyi.business.domain.request.body.PurchaseOrderWrapper;
import com.ruoyi.business.domain.request.body.SalesOrderWrapper;
import com.ruoyi.business.mapper.*;
import com.ruoyi.business.service.ISalesOrderService;
import com.ruoyi.business.utils.CalculateService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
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

    @Resource
    private ContainerMapper containerMapper;

    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;

    @Resource
    private TransportMapper transportMapper;

    @Resource
    private StorageOrderMapper storageOrderMapper;

    @Resource
    private OutboundOrderMapper outboundOrderMapper;

    @Resource
    private CalculateService calculateService;

    @Resource
    private PoundMapper poundMapper;

    /**
     * 查询销售订单
     *
     * @param salesOrderId 销售订单主键
     * @return 销售订单
     */
    @Override
    public SalesOrderWrapper selectSalesOrderBySalesOrderId(Long salesOrderId) {
        SalesOrder salesOrder = salesOrderMapper.selectSalesOrderBySalesOrderId(salesOrderId);
        SalesOrderWrapper salesOrderWrapper = new SalesOrderWrapper();
        salesOrderWrapper.copySource(salesOrder);
        ContainerQuery containerQuery = new ContainerQuery();
        containerQuery.setSalesOrderId(salesOrderWrapper.getSalesOrderId());
        salesOrderWrapper.setContainers(containerMapper.selectContainerList(containerQuery));
        salesOrderWrapper.setPurchaseOrders(purchaseOrderMapper.selectPurchaseBySalesOrderId(salesOrderWrapper.getSalesOrderId()));
        salesOrderWrapper.setTransports(transportMapper.selectTransportBySalesOrderId(salesOrderWrapper.getSalesOrderId()));
        salesOrderWrapper.setStorageOrders(storageOrderMapper.selectStorageOrderBySalesId(salesOrderWrapper.getSalesOrderId()));
        salesOrderWrapper.setOutboundOrders(outboundOrderMapper.selectOutboundOrderBySalesId(salesOrderWrapper.getSalesOrderId()));
        calculateService.statisticsSalesOrder(salesOrderWrapper);
        List<Container> containers = Optional.of(salesOrderWrapper)
                .map(SalesOrderWrapper::getContainers)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .collect(Collectors.toList());
        if (containers.isEmpty()) {
            return salesOrderWrapper;
        }
        double totalPortPound= 0.0,totalStoragePound= 0.0,totalSalesPound = 0.0;
        for (Container container : containers) {
            List<Pound> pounds = poundMapper.selectPoundByContainerId(container.getContainerId());
            if (pounds == null || pounds.isEmpty()) {
                continue;
            }
            totalStoragePound += pounds.stream()
                    .filter(pound -> "0".equals(pound.getPoundType()))
                    .max(Comparator.comparing(Pound::getPoundDate))
                    .map(Pound::getPoundWeight)
                    .orElse(0.0);
            totalPortPound += pounds.stream()
                    .filter(pound -> "1".equals(pound.getPoundType()))
                    .max(Comparator.comparing(Pound::getPoundDate))
                    .map(Pound::getPoundWeight)
                    .orElse(0.0);
            totalSalesPound += pounds.stream()
                    .filter(pound -> "2".equals(pound.getPoundType()))
                    .max(Comparator.comparing(Pound::getPoundDate))
                    .map(Pound::getPoundWeight)
                    .orElse(0.0);
        }
        salesOrderWrapper.setPortPoundTotal(totalPortPound);
        salesOrderWrapper.setStoragePoundTotal(totalStoragePound);
        salesOrderWrapper.setSalesPoundTotal(totalSalesPound);
        return salesOrderWrapper;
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
    @Transactional
    @Override
    public int insertSalesOrder(SalesOrderWrapper salesOrder) {
        int result = salesOrderMapper.insertSalesOrder(salesOrder);
        addRel(salesOrder);
        return result;
    }

    private void addRel(SalesOrderWrapper salesOrderWrapper) {
        if (Objects.isNull(salesOrderWrapper)) {
            return;
        }
        List<Long> containerIds = Optional.of(salesOrderWrapper)
                .map(SalesOrderWrapper::getContainers)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(Container::getContainerId)
                .collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(containerIds)) {
            Optional.of(salesOrderWrapper)
                    .map(SalesOrder::getSalesOrderId)
                    .ifPresent(salesOrderId -> salesOrderMapper.addContainer(salesOrderId, containerIds));
        }
        Optional.of(salesOrderWrapper)
                .map(SalesOrderWrapper::getStorageOrders)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(StorageOrder::getStorageOrderId)
                .forEach(storageOrderId -> {
                    salesOrderMapper.addStorage(salesOrderWrapper.getSalesOrderId(), storageOrderId);
                });
        Optional.of(salesOrderWrapper)
                .map(SalesOrderWrapper::getOutboundOrders)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(OutboundOrder::getOutboundOrderId)
                .forEach(outboundOrderId -> {
                    salesOrderMapper.addOutBound(salesOrderWrapper.getSalesOrderId(), outboundOrderId);
                });

    }

    private void deleteRel(Long salesOrderId) {
        deleteContainer(salesOrderId, null);
        salesOrderMapper.deleteStorage(salesOrderId);
        salesOrderMapper.deleteOutbound(salesOrderId);
    }

    @Transactional
    @Override
    public int insertSalesOrderBatch(List<SalesOrderWrapper> salesOrderList) {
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
    @Transactional
    @Override
    public int updateSalesOrder(SalesOrderWrapper salesOrder) {
        deleteRel(salesOrder.getSalesOrderId());
        int result = salesOrderMapper.updateSalesOrder(salesOrder);
        addRel(salesOrder);
        return result;
    }

    @Transactional
    @Override
    public int updateSalesOrderBatch(List<SalesOrderWrapper> salesOrderList) {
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
        for (Long salesOrderId : salesOrderIds) {
            deleteRel(salesOrderId);
        }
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
        deleteRel(salesOrderId);
        return salesOrderMapper.deleteSalesOrderBySalesOrderId(salesOrderId);
    }

    @Override
    public int deleteContainer(Long salesOrderId, String containerIds) {
        if (containerIds == null) {
            return salesOrderMapper.deleteContainer(salesOrderId, null);
        }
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
