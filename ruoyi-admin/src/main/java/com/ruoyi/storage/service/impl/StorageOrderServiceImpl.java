package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.StorageOrderMapper;
import com.ruoyi.storage.domain.StorageOrder;
import com.ruoyi.storage.service.IStorageOrderService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 入库单Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class StorageOrderServiceImpl implements IStorageOrderService {
    @Resource
    private StorageOrderMapper storageOrderMapper;

    /**
     * 查询入库单
     *
     * @param id 入库单主键
     * @return 入库单
     */
    @Override
    public StorageOrder selectStorageOrderById(Long id) {
        return storageOrderMapper.selectStorageOrderById(id);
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
     * @param ids 需要删除的入库单主键
     * @return 结果
     */
    @Override
    public int deleteStorageOrderByIds(Long[] ids) {
        return storageOrderMapper.deleteStorageOrderByIds(ids);
    }

    /**
     * 删除入库单信息
     *
     * @param id 入库单主键
     * @return 结果
     */
    @Override
    public int deleteStorageOrderById(Long id) {
        return storageOrderMapper.deleteStorageOrderById(id);
    }
}
