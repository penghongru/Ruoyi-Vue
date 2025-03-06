package com.ruoyi.storage.service;

import java.util.List;
import com.ruoyi.storage.domain.StorageOrderProduct;

/**
 * 入库单商品Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface IStorageOrderProductService {
    /**
     * 查询入库单商品
     * 
     * @param id 入库单商品主键
     * @return 入库单商品
     */
    StorageOrderProduct selectStorageOrderProductById(Long id);

    /**
     * 查询入库单商品列表
     * 
     * @param storageOrderProduct 入库单商品
     * @return 入库单商品集合
     */
    List<StorageOrderProduct> selectStorageOrderProductList(StorageOrderProduct storageOrderProduct);

    /**
     * 新增入库单商品
     * 
     * @param storageOrderProduct 入库单商品
     * @return 结果
     */
    int insertStorageOrderProduct(StorageOrderProduct storageOrderProduct);

    /**
     * 批量新增入库单商品
     *
     * @param storageOrderProductList 入库单商品集合
     * @return 结果
     */
    int insertStorageOrderProductBatch(List<StorageOrderProduct> storageOrderProductList);

    /**
     * 修改入库单商品
     * 
     * @param storageOrderProduct 入库单商品
     * @return 结果
     */
    int updateStorageOrderProduct(StorageOrderProduct storageOrderProduct);

    /**
     * 批量修改入库单商品
     * 
     * @param storageOrderProductList 入库单商品集合
     * @return 结果
     */
    int updateStorageOrderProductBatch(List<StorageOrderProduct> storageOrderProductList);

    /**
     * 批量删除入库单商品
     * 
     * @param ids 需要删除的入库单商品主键集合
     * @return 结果
     */
    int deleteStorageOrderProductByIds(Long[] ids);

    /**
     * 删除入库单商品信息
     * 
     * @param id 入库单商品主键
     * @return 结果
     */
    int deleteStorageOrderProductById(Long id);
}
