package com.ruoyi.storage.service;

import java.util.List;
import com.ruoyi.storage.domain.StorageProduct;

/**
 * 入库商品Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IStorageProductService {
    /**
     * 查询入库商品
     * 
     * @param id 入库商品主键
     * @return 入库商品
     */
    StorageProduct selectStorageProductById(Long id);

    /**
     * 查询入库商品列表
     * 
     * @param storageProduct 入库商品
     * @return 入库商品集合
     */
    List<StorageProduct> selectStorageProductList(StorageProduct storageProduct);

    /**
     * 新增入库商品
     * 
     * @param storageProduct 入库商品
     * @return 结果
     */
    int insertStorageProduct(StorageProduct storageProduct);

    /**
     * 批量新增入库商品
     *
     * @param storageProductList 入库商品集合
     * @return 结果
     */
    int insertStorageProductBatch(List<StorageProduct> storageProductList);

    /**
     * 修改入库商品
     * 
     * @param storageProduct 入库商品
     * @return 结果
     */
    int updateStorageProduct(StorageProduct storageProduct);

    /**
     * 批量修改入库商品
     * 
     * @param storageProductList 入库商品集合
     * @return 结果
     */
    int updateStorageProductBatch(List<StorageProduct> storageProductList);

    /**
     * 批量删除入库商品
     * 
     * @param ids 需要删除的入库商品主键集合
     * @return 结果
     */
    int deleteStorageProductByIds(Long[] ids);

    /**
     * 删除入库商品信息
     * 
     * @param id 入库商品主键
     * @return 结果
     */
    int deleteStorageProductById(Long id);
}
