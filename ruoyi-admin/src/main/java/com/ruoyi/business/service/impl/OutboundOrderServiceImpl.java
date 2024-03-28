package com.ruoyi.business.service.impl;

import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.OutboundOrder;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.request.body.*;
import com.ruoyi.business.mapper.ContainerMapper;
import com.ruoyi.business.mapper.OutboundOrderMapper;
import com.ruoyi.business.mapper.PurchaseOrderMapper;
import com.ruoyi.business.mapper.StorageOrderMapper;
import com.ruoyi.business.service.IOutboundOrderService;
import com.ruoyi.business.utils.CalculateService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 出库单Service业务层处理
 *
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class OutboundOrderServiceImpl implements IOutboundOrderService {
    @Resource
    private OutboundOrderMapper outboundOrderMapper;

    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;

    @Resource
    private StorageOrderMapper storageOrderMapper;

    @Resource
    private ContainerMapper containerMapper;
    @Resource
    private CalculateService calculateService;

    /**
     * 查询出库单
     *
     * @param outboundOrderId 出库单主键
     * @return 出库单
     */
    @Override
    public OutboundOrderWrapper selectOutboundOrderByOutboundOrderId(Long outboundOrderId) {
        OutboundOrder outboundOrder = outboundOrderMapper.selectOutboundOrderByOutboundOrderId(outboundOrderId);
        OutboundOrderWrapper outboundOrderWrapper = new OutboundOrderWrapper();
        outboundOrderWrapper.copySource(outboundOrder);
        ContainerQuery containerQuery = new ContainerQuery();
        containerQuery.setOutboundOrderId(outboundOrderId);
        outboundOrderWrapper.setContainers(containerMapper.selectContainerList(containerQuery));
        outboundOrderWrapper.setPurchaseOrders(selectPurchaseOrderByOutboundOrderId(outboundOrderId));
        outboundOrderWrapper.setStorageWrappers(storageOrderMapper.selectRelStorageOrderByOutBoundOrderId(outboundOrderId));
        calculateService.statisticsOutboundOrder(outboundOrderWrapper);
        return outboundOrderWrapper;
    }

    /**
     * 查询出库单列表
     *
     * @param outboundOrder 出库单
     * @return 出库单
     */
    @Override
    public List<OutboundOrder> selectOutboundOrderList(OutboundOrder outboundOrder) {
        return outboundOrderMapper.selectOutboundOrderList(outboundOrder);
    }

    /**
     * 新增出库单
     *
     * @param outboundOrder 出库单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertOutboundOrder(OutboundOrderWrapper outboundOrder) {
        int result = outboundOrderMapper.insertOutboundOrder(outboundOrder);
        addRel(outboundOrder);
        return result;
    }

    private void addRel(OutboundOrderWrapper outboundOrderWrapper) {
        List<Long> containerIds = Optional.of(outboundOrderWrapper)
                .map(OutboundOrderWrapper::getContainers)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(Container::getContainerId)
                .collect(Collectors.toList());
        if (!containerIds.isEmpty()) {
            outboundOrderMapper.addContainer(outboundOrderWrapper.getOutboundOrderId(),containerIds);
        }
        List<RelOutboundStorage> relBatch = Optional.of(outboundOrderWrapper)
                .map(OutboundOrderWrapper::getStorageWrappers)
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(storageWrapper -> new RelOutboundStorage(storageWrapper.getStorageOrderId(), outboundOrderWrapper.getOutboundOrderId(), storageWrapper.getProductCount()))
                .collect(Collectors.toList());
        if (!relBatch.isEmpty()) {
            outboundOrderMapper.addStorageBatch(relBatch);
        }
    }

    private void deleteRel(Long outboundOrderId) {
        outboundOrderMapper.deleteContainer(outboundOrderId, null);
        outboundOrderMapper.deleteStorage(outboundOrderId);
    }

    @Transactional
    @Override
    public int insertOutboundOrderBatch(List<OutboundOrderWrapper> outboundOrderList) {
        return StreamUtil.of(outboundOrderList)
                .mapToInt(this::insertOutboundOrder)
                .sum();
    }

    /**
     * 修改出库单
     *
     * @param outboundOrder 出库单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOutboundOrder(OutboundOrderWrapper outboundOrder) {
        deleteRel(outboundOrder.getOutboundOrderId());
        int result = outboundOrderMapper.updateOutboundOrder(outboundOrder);
        addRel(outboundOrder);
        return result;
    }

    @Transactional
    @Override
    public int updateOutboundOrderBatch(List<OutboundOrderWrapper> outboundOrderList) {
        return StreamUtil.of(outboundOrderList)
                .mapToInt(this::updateOutboundOrder)
                .sum();
    }

    /**
     * 批量删除出库单
     *
     * @param outboundOrderIds 需要删除的出库单主键
     * @return 结果
     */
    @Override
    public int deleteOutboundOrderByOutboundOrderIds(Long[] outboundOrderIds) {
        for (Long outboundOrderId : outboundOrderIds) {
            deleteRel(outboundOrderId);
        }
        return outboundOrderMapper.deleteOutboundOrderByOutboundOrderIds(outboundOrderIds);
    }

    /**
     * 删除出库单信息
     *
     * @param outboundOrderId 出库单主键
     * @return 结果
     */
    @Override
    public int deleteOutboundOrderByOutboundOrderId(Long outboundOrderId) {
        deleteRel(outboundOrderId);
        return outboundOrderMapper.deleteOutboundOrderByOutboundOrderId(outboundOrderId);
    }

    @Override
    public int addContainer(Long outboundOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return outboundOrderMapper.addContainer(outboundOrderId, containerIdList);
    }

    @Override
    public int deleteContainer(Long outboundOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(Stream::of)
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return outboundOrderMapper.deleteContainer(outboundOrderId, containerIdList);
    }

    @Override
    public List<PurchaseOrder> selectPurchaseOrderByOutboundOrderId(Long outboundOrderId) {
        return purchaseOrderMapper.selectPurchaseByOutboundOrderId(outboundOrderId);
    }

    @Override
    public List<StorageOrderWrapper> selectSuggestStorageOrderByProductId(Long companyId, String suggestType, Long productId, Double productCount) {
        List<StorageOrderWrapper> storageOrders = Optional.ofNullable(storageOrderMapper.selectUseableStorageOrderByProductId(companyId, productId))
                .orElse(Collections.emptyList()).stream()
                .map(StorageOrderWrapper::new)
                .peek(storageOrder -> {
                    storageOrder.setProductCount(
                            storageOrderMapper.sumStorageOrderStack(storageOrder.getStorageOrderId())
                                    - storageOrderMapper.sumStorageOrderOutbound(storageOrder.getStorageOrderId())
                    );
                    storageOrder.setProductPrice(storageOrderMapper.selectStorageOrderProductPrice(storageOrder.getStorageOrderId()));
                })
                .collect(Collectors.toList());
        switch (suggestType) {
            case "0":
                storageOrders.sort(Comparator.comparing(StorageOrderWrapper::getStorageDate));
                break;
            case "1":
                storageOrders.sort(Comparator.comparing(StorageOrderWrapper::getProductPrice));
                break;
            default:
                break;
        }
        Double stack = productCount;
        List<StorageOrderWrapper> result = new ArrayList<>();
        while (stack > 0 && !storageOrders.isEmpty()) {
            StorageOrderWrapper storageOrder = storageOrders.get(0);
            if (storageOrder.getProductCount() >= stack) {
                storageOrder.setProductCount(stack);
                result.add(storageOrder);
                stack = 0.0;
            } else {
                result.add(storageOrder);
                stack -= storageOrder.getProductCount();
            }
            storageOrders.remove(0);
        }
        return result;
    }

    @Override
    public int addStorage(Long outboundOrderId, Long storageOrderId, Double productCount) {
        return outboundOrderMapper.addStorage(outboundOrderId, storageOrderId, productCount);
    }

    @Override
    public int deleteStorage(Long outboundOrderId) {
        return outboundOrderMapper.deleteStorage(outboundOrderId);
    }

    @Override
    public int addStorageBatch(List<RelOutboundStorage> relOutboundStorages) {
        return outboundOrderMapper.addStorageBatch(relOutboundStorages);
    }
}
