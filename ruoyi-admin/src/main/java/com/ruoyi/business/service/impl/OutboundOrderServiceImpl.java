package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.OutboundOrder;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.StorageOrder;
import com.ruoyi.business.domain.StorageOrderWrapper;
import com.ruoyi.business.domain.request.body.RelOutboundStorage;
import com.ruoyi.business.mapper.OutboundOrderMapper;
import com.ruoyi.business.mapper.PurchaseOrderMapper;
import com.ruoyi.business.mapper.StorageOrderMapper;
import com.ruoyi.business.service.IOutboundOrderService;
import com.ruoyi.common.utils.StreamUtil;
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

    /**
     * 查询出库单
     *
     * @param outboundOrderId 出库单主键
     * @return 出库单
     */
    @Override
    public OutboundOrder selectOutboundOrderByOutboundOrderId(Long outboundOrderId) {
        return outboundOrderMapper.selectOutboundOrderByOutboundOrderId(outboundOrderId);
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
    @Override
    public int insertOutboundOrder(OutboundOrder outboundOrder) {
        return outboundOrderMapper.insertOutboundOrder(outboundOrder);
    }

    @Transactional
    @Override
    public int insertOutboundOrderBatch(List<OutboundOrder> outboundOrderList) {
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
    @Override
    public int updateOutboundOrder(OutboundOrder outboundOrder) {
        return outboundOrderMapper.updateOutboundOrder(outboundOrder);
    }

    @Transactional
    @Override
    public int updateOutboundOrderBatch(List<OutboundOrder> outboundOrderList) {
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
        return outboundOrderMapper.deleteOutboundOrderByOutboundOrderId(outboundOrderId);
    }

    @Override
    public int addContainer(Long outboundOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(ids -> Stream.of(ids))
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return outboundOrderMapper.addContainer(outboundOrderId, containerIdList);
    }

    @Override
    public int deleteContainer(Long outboundOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(ids -> Stream.of(ids))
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
    public List<StorageOrderWrapper> selectSuggestStorageOrderByProductId(Long companyId,String suggestType, Long productId, Double productCount) {
        List<StorageOrderWrapper> storageOrders = Optional.ofNullable(storageOrderMapper.selectUseableStorageOrderByProductId(companyId, productId))
                .orElse(Collections.emptyList()).stream()
                .map(StorageOrderWrapper::new)
                .peek(storageOrder -> {
                    storageOrder.setStack(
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
        float stack = productCount.floatValue();
        List<StorageOrderWrapper> result = new ArrayList<>();
        while (stack > 0 && !storageOrders.isEmpty()) {
            StorageOrderWrapper storageOrder = storageOrders.get(0);
            if (storageOrder.getStack() >= stack) {
                storageOrder.setStack(stack);
                result.add(storageOrder);
                stack = 0;
            } else {
                result.add(storageOrder);
                stack -= storageOrder.getStack();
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
