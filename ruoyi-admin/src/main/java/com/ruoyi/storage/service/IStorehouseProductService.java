package com.ruoyi.storage.service;

import java.util.List;
import com.ruoyi.storage.domain.StorehouseProduct;

/**
 * 库存管理Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IStorehouseProductService {
    /**
     * 查询库存管理
     * 
     * @param id 库存管理主键
     * @return 库存管理
     */
    StorehouseProduct selectStorehouseProductById(Long id);

    /**
     * 查询库存管理列表
     * 
     * @param storehouseProduct 库存管理
     * @return 库存管理集合
     */
    List<StorehouseProduct> selectStorehouseProductList(StorehouseProduct storehouseProduct);

    /**
     * 新增库存管理
     * 
     * @param storehouseProduct 库存管理
     * @return 结果
     */
    int insertStorehouseProduct(StorehouseProduct storehouseProduct);

    /**
     * 批量新增库存管理
     *
     * @param storehouseProductList 库存管理集合
     * @return 结果
     */
    int insertStorehouseProductBatch(List<StorehouseProduct> storehouseProductList);

    /**
     * 修改库存管理
     * 
     * @param storehouseProduct 库存管理
     * @return 结果
     */
    int updateStorehouseProduct(StorehouseProduct storehouseProduct);

    /**
     * 批量修改库存管理
     * 
     * @param storehouseProductList 库存管理集合
     * @return 结果
     */
    int updateStorehouseProductBatch(List<StorehouseProduct> storehouseProductList);

    /**
     * 批量删除库存管理
     * 
     * @param ids 需要删除的库存管理主键集合
     * @return 结果
     */
    int deleteStorehouseProductByIds(Long[] ids);

    /**
     * 删除库存管理信息
     * 
     * @param id 库存管理主键
     * @return 结果
     */
    int deleteStorehouseProductById(Long id);
}
