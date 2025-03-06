package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.StorageOrderProductMapper;
import com.ruoyi.storage.domain.StorageOrderProduct;
import com.ruoyi.storage.service.IStorageOrderProductService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 入库单商品Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class StorageOrderProductServiceImpl implements IStorageOrderProductService {
    @Resource
    private StorageOrderProductMapper storageOrderProductMapper;

    /**
     * 查询入库单商品
     *
     * @param id 入库单商品主键
     * @return 入库单商品
     */
    @Override
    public StorageOrderProduct selectStorageOrderProductById(Long id) {
        return storageOrderProductMapper.selectStorageOrderProductById(id);
    }

    /**
     * 查询入库单商品列表
     *
     * @param storageOrderProduct 入库单商品
     * @return 入库单商品
     */
    @Override
    public List<StorageOrderProduct> selectStorageOrderProductList(StorageOrderProduct storageOrderProduct) {
        return storageOrderProductMapper.selectStorageOrderProductList(storageOrderProduct);
    }

    /**
     * 新增入库单商品
     *
     * @param storageOrderProduct 入库单商品
     * @return 结果
     */
    @Override
    public int insertStorageOrderProduct(StorageOrderProduct storageOrderProduct) {
        return storageOrderProductMapper.insertStorageOrderProduct(storageOrderProduct);
    }

    @Transactional
    @Override
    public int insertStorageOrderProductBatch(List<StorageOrderProduct> storageOrderProductList) {
        return StreamUtil.of(storageOrderProductList)
                .mapToInt(this::insertStorageOrderProduct)
                .sum();
    }

    /**
     * 修改入库单商品
     *
     * @param storageOrderProduct 入库单商品
     * @return 结果
     */
    @Override
    public int updateStorageOrderProduct(StorageOrderProduct storageOrderProduct) {
        return storageOrderProductMapper.updateStorageOrderProduct(storageOrderProduct);
    }

    @Transactional
    @Override
    public int updateStorageOrderProductBatch(List<StorageOrderProduct> storageOrderProductList) {
        return StreamUtil.of(storageOrderProductList)
                .mapToInt(this::updateStorageOrderProduct)
                .sum();
    }

    /**
     * 批量删除入库单商品
     *
     * @param ids 需要删除的入库单商品主键
     * @return 结果
     */
    @Override
    public int deleteStorageOrderProductByIds(Long[] ids) {
        return storageOrderProductMapper.deleteStorageOrderProductByIds(ids);
    }

    /**
     * 删除入库单商品信息
     *
     * @param id 入库单商品主键
     * @return 结果
     */
    @Override
    public int deleteStorageOrderProductById(Long id) {
        return storageOrderProductMapper.deleteStorageOrderProductById(id);
    }
}
