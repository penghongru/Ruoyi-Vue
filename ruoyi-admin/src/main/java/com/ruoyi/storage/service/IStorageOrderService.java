package com.ruoyi.storage.service;

import java.util.List;
import com.ruoyi.storage.domain.StorageOrder;

/**
 * 入库单Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IStorageOrderService {
    /**
     * 查询入库单
     * 
     * @param id 入库单主键
     * @return 入库单
     */
    StorageOrder selectStorageOrderById(Long id);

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
     * @param ids 需要删除的入库单主键集合
     * @return 结果
     */
    int deleteStorageOrderByIds(Long[] ids);

    /**
     * 删除入库单信息
     * 
     * @param id 入库单主键
     * @return 结果
     */
    int deleteStorageOrderById(Long id);
}
