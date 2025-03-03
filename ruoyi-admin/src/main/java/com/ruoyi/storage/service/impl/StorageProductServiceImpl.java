package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.StorageProductMapper;
import com.ruoyi.storage.domain.StorageProduct;
import com.ruoyi.storage.service.IStorageProductService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 入库商品Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class StorageProductServiceImpl implements IStorageProductService {
    @Resource
    private StorageProductMapper storageProductMapper;

    /**
     * 查询入库商品
     *
     * @param id 入库商品主键
     * @return 入库商品
     */
    @Override
    public StorageProduct selectStorageProductById(Long id) {
        return storageProductMapper.selectStorageProductById(id);
    }

    /**
     * 查询入库商品列表
     *
     * @param storageProduct 入库商品
     * @return 入库商品
     */
    @Override
    public List<StorageProduct> selectStorageProductList(StorageProduct storageProduct) {
        return storageProductMapper.selectStorageProductList(storageProduct);
    }

    /**
     * 新增入库商品
     *
     * @param storageProduct 入库商品
     * @return 结果
     */
    @Override
    public int insertStorageProduct(StorageProduct storageProduct) {
        return storageProductMapper.insertStorageProduct(storageProduct);
    }

    @Transactional
    @Override
    public int insertStorageProductBatch(List<StorageProduct> storageProductList) {
        return StreamUtil.of(storageProductList)
                .mapToInt(this::insertStorageProduct)
                .sum();
    }

    /**
     * 修改入库商品
     *
     * @param storageProduct 入库商品
     * @return 结果
     */
    @Override
    public int updateStorageProduct(StorageProduct storageProduct) {
        return storageProductMapper.updateStorageProduct(storageProduct);
    }

    @Transactional
    @Override
    public int updateStorageProductBatch(List<StorageProduct> storageProductList) {
        return StreamUtil.of(storageProductList)
                .mapToInt(this::updateStorageProduct)
                .sum();
    }

    /**
     * 批量删除入库商品
     *
     * @param ids 需要删除的入库商品主键
     * @return 结果
     */
    @Override
    public int deleteStorageProductByIds(Long[] ids) {
        return storageProductMapper.deleteStorageProductByIds(ids);
    }

    /**
     * 删除入库商品信息
     *
     * @param id 入库商品主键
     * @return 结果
     */
    @Override
    public int deleteStorageProductById(Long id) {
        return storageProductMapper.deleteStorageProductById(id);
    }
}
