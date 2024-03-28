package com.ruoyi.business.service.impl;

import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.StorageOrder;
import com.ruoyi.business.domain.request.body.ContainerQuery;
import com.ruoyi.business.domain.request.body.RelOutboundWrapper;
import com.ruoyi.business.domain.request.body.StorageOrderWrapper;
import com.ruoyi.business.mapper.ContainerMapper;
import com.ruoyi.business.mapper.OutboundOrderMapper;
import com.ruoyi.business.mapper.PurchaseOrderMapper;
import com.ruoyi.business.mapper.StorageOrderMapper;
import com.ruoyi.business.service.IStorageOrderService;
import com.ruoyi.business.utils.CalculateService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 入库单Service业务层处理
 *
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class StorageOrderServiceImpl implements IStorageOrderService {
    @Resource
    private StorageOrderMapper storageOrderMapper;

    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;

    @Resource
    private ContainerMapper containerMapper;

    @Resource
    private OutboundOrderMapper outboundOrderMapper;
    @Resource
    private CalculateService calculateService;

    /**
     * 查询入库单
     *
     * @param storageOrderId 入库单主键
     * @return 入库单
     */
    @Override
    public StorageOrderWrapper selectStorageOrderByStorageOrderId(Long storageOrderId) {
        StorageOrder storageOrder = storageOrderMapper.selectStorageOrderByStorageOrderId(storageOrderId);
        StorageOrderWrapper storageOrderWrapper = new StorageOrderWrapper(storageOrder);
        ContainerQuery containerQuery = new ContainerQuery();
        containerQuery.setStorageOrderId(storageOrderId);
        storageOrderWrapper.setContainers(containerMapper.selectContainerList(containerQuery));
        storageOrderWrapper.setPurchaseOrders(selectPurchaseOrderByStorageOrderId(storageOrderId));
        storageOrderWrapper.setOutboundOrders(outboundOrderMapper.selectRelOutboundOrderByStorageOrderId(storageOrderId));
        calculateService.statisticsStorageOrder(storageOrderWrapper);
        return storageOrderWrapper;
    }

    /**
     * 查询入库单列表
     *
     * @param storageOrder 入库单
     * @return 入库单
     */
    @Override
    public List<StorageOrder> selectStorageOrderList(StorageOrder storageOrder) {
        return storageOrderMapper.selectStorageOrderList(storageOrder);
    }

    /**
     * 新增入库单
     *
     * @param storageOrder 入库单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertStorageOrder(StorageOrderWrapper storageOrder) {
        int result = storageOrderMapper.insertStorageOrder(storageOrder);
        addRel(storageOrder);
        return result;
    }

    private void addRel(StorageOrderWrapper storageOrderWrapper) {
        List<Long> containerIds = Optional.of(storageOrderWrapper).map(StorageOrderWrapper::getContainers)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(Container::getContainerId).collect(Collectors.toList());
        if (!containerIds.isEmpty()) {
            storageOrderMapper.addContainer(storageOrderWrapper.getStorageOrderId(), containerIds);
        }
        List<RelOutboundWrapper> relOutboundWrappers = Optional.of(storageOrderWrapper)
                .map(StorageOrderWrapper::getOutboundOrders)
                .orElse(Collections.emptyList());
        if (!relOutboundWrappers.isEmpty()) {
            storageOrderMapper.addOutbound(storageOrderWrapper.getStorageOrderId(), relOutboundWrappers);
        }
    }

    private void deleteRel(Long storageOrderId) {
        storageOrderMapper.deleteContainer(storageOrderId, null);
        storageOrderMapper.deleteOutbound(storageOrderId);
    }

    @Transactional
    @Override
    public int insertStorageOrderBatch(List<StorageOrderWrapper> storageOrderList) {
        return StreamUtil.of(storageOrderList)
                .mapToInt(this::insertStorageOrder)
                .sum();
    }

    /**
     * 修改入库单
     *
     * @param storageOrder 入库单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateStorageOrder(StorageOrderWrapper storageOrder) {
        deleteRel(storageOrder.getStorageOrderId());
        int result = storageOrderMapper.updateStorageOrder(storageOrder);
        addRel(storageOrder);
        return result;
    }

    @Transactional
    @Override
    public int updateStorageOrderBatch(List<StorageOrderWrapper> storageOrderList) {
        return StreamUtil.of(storageOrderList)
                .mapToInt(this::updateStorageOrder)
                .sum();
    }

    /**
     * 批量删除入库单
     *
     * @param storageOrderIds 需要删除的入库单主键
     * @return 结果
     */
    @Override
    public int deleteStorageOrderByStorageOrderIds(Long[] storageOrderIds) {
        for (Long storageOrderId : storageOrderIds) {
            deleteRel(storageOrderId);
        }
        return storageOrderMapper.deleteStorageOrderByStorageOrderIds(storageOrderIds);
    }

    /**
     * 删除入库单信息
     *
     * @param storageOrderId 入库单主键
     * @return 结果
     */
    @Override
    public int deleteStorageOrderByStorageOrderId(Long storageOrderId) {
        deleteRel(storageOrderId);
        return storageOrderMapper.deleteStorageOrderByStorageOrderId(storageOrderId);
    }

    @Override
    public int addContainer(Long storageOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return storageOrderMapper.addContainer(storageOrderId, containerIdList);
    }

    @Override
    public int deleteContainer(Long storageOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return storageOrderMapper.deleteContainer(storageOrderId, containerIdList);
    }

    @Override
    public List<PurchaseOrder> selectPurchaseOrderByStorageOrderId(Long storageOrderId) {
        return purchaseOrderMapper.selectPurchaseByStorageOrderId(storageOrderId);
    }
}
