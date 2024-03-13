package com.ruoyi.business.service;

import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.StorageOrder;

import java.util.List;

/**
 * 入库单Service接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface IStorageOrderService {
    /**
     * 查询入库单
     *
     * @param storageOrderId 入库单主键
     * @return 入库单
     */
    StorageOrder selectStorageOrderByStorageOrderId(Long storageOrderId);

    /**
     * 查询入库单列表
     *
     * @param storageOrder 入库单
     * @return 入库单集合
     */
    List<StorageOrder> selectStorageOrderList(StorageOrder storageOrder);

    /**
     * 新增入库单
     *
     * @param storageOrder 入库单
     * @return 结果
     */
    int insertStorageOrder(StorageOrder storageOrder);

    /**
     * 批量新增入库单
     *
     * @param storageOrderList 入库单集合
     * @return 结果
     */
    int insertStorageOrderBatch(List<StorageOrder> storageOrderList);

    /**
     * 修改入库单
     *
     * @param storageOrder 入库单
     * @return 结果
     */
    int updateStorageOrder(StorageOrder storageOrder);

    /**
     * 批量修改入库单
     *
     * @param storageOrderList 入库单集合
     * @return 结果
     */
    int updateStorageOrderBatch(List<StorageOrder> storageOrderList);

    /**
     * 批量删除入库单
     *
     * @param storageOrderIds 需要删除的入库单主键集合
     * @return 结果
     */
    int deleteStorageOrderByStorageOrderIds(Long[] storageOrderIds);

    /**
     * 删除入库单信息
     *
     * @param storageOrderId 入库单主键
     * @return 结果
     */
    int deleteStorageOrderByStorageOrderId(Long storageOrderId);

    int addContainer(Long storageOrderId, String containerIds);

    int deleteContainer(Long storageOrderId, String containerIds);

    List<PurchaseOrder> selectPurchaseOrderByStorageOrderId(Long storageOrderId);
}
