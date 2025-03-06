package com.ruoyi.storage.mapper;

import java.util.List;
import com.ruoyi.storage.domain.StorageOrderProduct;

/**
 * 入库单商品Mapper接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface StorageOrderProductMapper {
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
     * 修改入库单商品
     * 
     * @param storageOrderProduct 入库单商品
     * @return 结果
     */
    int updateStorageOrderProduct(StorageOrderProduct storageOrderProduct);

    /**
     * 删除入库单商品
     * 
     * @param id 入库单商品主键
     * @return 结果
     */
    int deleteStorageOrderProductById(Long id);

    /**
     * 批量删除入库单商品
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorageOrderProductByIds(Long[] ids);
}
