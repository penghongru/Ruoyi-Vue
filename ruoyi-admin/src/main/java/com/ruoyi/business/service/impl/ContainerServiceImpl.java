package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.*;
import com.ruoyi.business.domain.request.body.ContainerQuery;
import com.ruoyi.business.domain.request.body.ContainerStatusBatch;
import com.ruoyi.business.domain.request.body.ContainerWrapper;
import com.ruoyi.business.mapper.*;
import com.ruoyi.business.service.IContainerService;
import com.ruoyi.business.utils.CalculateService;
import com.ruoyi.common.utils.StreamUtil;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 集装箱Service业务层处理
 *
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class ContainerServiceImpl implements IContainerService {
    @Resource
    private ContainerMapper containerMapper;

    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;

    @Resource
    private TransportMapper transportMapper;

    @Resource
    private QualityMapper qualityMapper;

    @Resource
    private PoundMapper poundMapper;

    @Resource
    private StorageOrderMapper storageOrderMapper;

    @Resource
    private OutboundOrderMapper outboundOrderMapper;

    @Resource
    private SalesOrderMapper salesOrderMapper;

    @Resource
    private CalculateService calculateService;

    @Override
    public List<PurchaseOrder> selectPurchaseOrderByContainerId(Long containerId) {
        return purchaseOrderMapper.selectPurchaseByContainerId(containerId);
    }

    @Override
    public List<Transport> selectTransportByContainerId(Long containerId) {
        return transportMapper.selectTransportByContainerId(containerId);
    }

    @Override
    public List<Quality> selectQualityByContainerId(Long containerId) {
        return qualityMapper.selectQualityByContainerId(containerId);
    }

    @Override
    public List<Pound> selectPoundByContainerId(Long containerId) {
        return poundMapper.selectPoundByContainerId(containerId);
    }

    @Override
    public List<StorageOrder> selectStorageOrderByContainerId(Long containerId) {
        return storageOrderMapper.selectStorageOrderByContainerId(containerId);
    }

    @Override
    public List<OutboundOrder> selectOutboundOrderByContainerId(Long containerId) {
        return outboundOrderMapper.selectOutboundOrderByContainerId(containerId);
    }

    @Override
    public List<SalesOrder> selectSalesOrderByContainerId(Long containerId) {
        return salesOrderMapper.selectSalesOrderByContainerId(containerId);
    }

    /**
     * 查询集装箱
     *
     * @param containerId 集装箱主键
     * @return 集装箱
     */
    @Override
    public ContainerWrapper selectContainerByContainerId(Long containerId) {
        Container container = containerMapper.selectContainerByContainerId(containerId);
        ContainerWrapper containerWrapper = new ContainerWrapper();
        containerWrapper.copySource(container);
        containerWrapper.setPurchaseOrders(selectPurchaseOrderByContainerId(containerId));
        containerWrapper.setStorageOrders(selectStorageOrderByContainerId(containerId));
        containerWrapper.setOutboundOrders(selectOutboundOrderByContainerId(containerId));
        containerWrapper.setTransports(selectTransportByContainerId(containerId));
        containerWrapper.setSalesOrders(selectSalesOrderByContainerId(containerId));
        calculateService.statisticsContainer(containerWrapper);
        return containerWrapper;
    }

    /**
     * 查询集装箱列表
     *
     * @param container 集装箱
     * @return 集装箱
     */
    @Override
    public List<Container> selectContainerList(ContainerQuery container) {
        return containerMapper.selectContainerList(container);
    }

    /**
     * 新增集装箱
     *
     * @param container 集装箱
     * @return 结果
     */
    @Transactional
    @Override
    public int insertContainer(ContainerWrapper container) {
        if (notExits(container)) {
            int result = containerMapper.insertContainer(container);
            addContainerRel(container);
            return result;
        } else {
            ContainerQuery containerQuery = new ContainerQuery();
            containerQuery.setContainerNo(container.getContainerNo());
            Optional.ofNullable(containerMapper.selectContainerList(containerQuery))
                    .map(Collection::stream)
                    .orElse(Stream.empty())
                    .filter(container1 -> !"4".equals(container1.getContainerType()))
                    .findFirst()
                    .ifPresent(container1 -> {
                        container.setContainerId(container1.getContainerId());
                        containerMapper.updateContainer(container);
                    });
            return 1;
        }
    }

    private boolean notExits(Container container) {
        ContainerQuery containerQuery = new ContainerQuery();
        containerQuery.setContainerNo(container.getContainerNo());
        List<Container> containers = Optional.ofNullable(containerMapper.selectContainerList(containerQuery))
                .map(Collection::stream)
                .orElse(Stream.empty())
                .filter(container1 -> !"4".equals(container1.getContainerType()))
                .collect(Collectors.toList());
        return containers.isEmpty();
    }

    private void addContainerRel(ContainerWrapper container) {
        Long containerId = container.getContainerId();
        if (CollectionUtils.isNotEmpty(container.getPurchaseOrders())) {
            containerMapper.addPurchase(containerId, container.getPurchaseOrders().stream().map(PurchaseOrder::getPurchaseOrderId).collect(Collectors.toList()));
        }
        if (CollectionUtils.isNotEmpty(container.getStorageOrders())) {
            containerMapper.addStorage(containerId, container.getStorageOrders().stream().map(StorageOrder::getStorageOrderId).collect(Collectors.toList()));
        }
        if (CollectionUtils.isNotEmpty(container.getOutboundOrders())) {
            containerMapper.addOutbound(containerId, container.getOutboundOrders().stream().map(OutboundOrder::getOutboundOrderId).collect(Collectors.toList()));
        }
        if (CollectionUtils.isNotEmpty(container.getTransports())) {
            containerMapper.addTransport(containerId, container.getTransports().stream().map(Transport::getTransportId).collect(Collectors.toList()));
        }
        if (CollectionUtils.isNotEmpty(container.getSalesOrders())) {
            containerMapper.addSales(containerId, container.getSalesOrders().stream().map(SalesOrder::getSalesOrderId).collect(Collectors.toList()));
        }
    }

    private void deleteContainerRel(Long containerId) {
        containerMapper.deletePurchase(containerId);
        containerMapper.deleteStorage(containerId);
        containerMapper.deleteOutbound(containerId);
        containerMapper.deleteTransport(containerId);
        containerMapper.deleteSales(containerId);
    }

    @Transactional
    @Override
    public int insertContainerBatch(List<ContainerWrapper> containerList) {
        return StreamUtil.of(containerList)
                .mapToInt(this::insertContainer)
                .sum();
    }

    /**
     * 修改集装箱
     *
     * @param container 集装箱
     * @return 结果
     */
    @Override
    public int updateContainer(ContainerWrapper container) {
        int result = containerMapper.updateContainer(container);
        deleteContainerRel(container.getContainerId());
        addContainerRel(container);
        return result;
    }

    @Transactional
    @Override
    public int updateContainerBatch(List<ContainerWrapper> containerList) {
        return StreamUtil.of(containerList)
                .mapToInt(this::updateContainer)
                .sum();
    }

    /**
     * 批量删除集装箱
     *
     * @param containerIds 需要删除的集装箱主键
     * @return 结果
     */
    @Override
    public int deleteContainerByContainerIds(Long[] containerIds) {
        Arrays.stream(containerIds).forEach(this::deleteContainerRel);
        return containerMapper.deleteContainerByContainerIds(containerIds);
    }

    /**
     * 删除集装箱信息
     *
     * @param containerId 集装箱主键
     * @return 结果
     */
    @Override
    public int deleteContainerByContainerId(Long containerId) {
        deleteContainerRel(containerId);
        return containerMapper.deleteContainerByContainerId(containerId);
    }

    @Override
    public int updateContainerStatusBatch(ContainerStatusBatch status) {
        return containerMapper.updateContainerStatusBatch(
                status.getStatus(),
                Optional.of(status)
                        .map(ContainerStatusBatch::getIds)
                        .map(Collection::stream)
                        .orElse(Stream.empty())
                        .map(Long::parseLong)
                        .collect(Collectors.toList())
        );
    }
}
