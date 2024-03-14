package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.StorageOrder;
import com.ruoyi.business.mapper.PurchaseOrderMapper;
import com.ruoyi.business.mapper.StorageOrderMapper;
import com.ruoyi.business.service.IStorageOrderService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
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

    /**
     * 查询入库单
     *
     * @param storageOrderId 入库单主键
     * @return 入库单
     */
    @Override
    public StorageOrder selectStorageOrderByStorageOrderId(Long storageOrderId) {
        return storageOrderMapper.selectStorageOrderByStorageOrderId(storageOrderId);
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
    @Override
    public int insertStorageOrder(StorageOrder storageOrder) {
        return storageOrderMapper.insertStorageOrder(storageOrder);
    }

    @Transactional
    @Override
    public int insertStorageOrderBatch(List<StorageOrder> storageOrderList) {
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
    @Override
    public int updateStorageOrder(StorageOrder storageOrder) {
        return storageOrderMapper.updateStorageOrder(storageOrder);
    }

    @Transactional
    @Override
    public int updateStorageOrderBatch(List<StorageOrder> storageOrderList) {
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
        return storageOrderMapper.deleteStorageOrderByStorageOrderId(storageOrderId);
    }

    @Override
    public int addContainer(Long storageOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(ids -> Stream.of(ids))
                .orElse(Stream.empty())
                .map(Long::parseLong)
                .collect(Collectors.toList());
        return storageOrderMapper.addContainer(storageOrderId, containerIdList);
    }

    @Override
    public int deleteContainer(Long storageOrderId, String containerIds) {
        List<Long> containerIdList = Optional.of(containerIds)
                .map(ids -> ids.split(","))
                .map(ids -> Stream.of(ids))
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
