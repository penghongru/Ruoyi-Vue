package com.ruoyi.storage.mapper;

import java.util.List;
import com.ruoyi.storage.domain.StorehouseProduct;

/**
 * 库存管理Mapper接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface StorehouseProductMapper {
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
     * 修改库存管理
     * 
     * @param storehouseProduct 库存管理
     * @return 结果
     */
    int updateStorehouseProduct(StorehouseProduct storehouseProduct);

    /**
     * 删除库存管理
     * 
     * @param id 库存管理主键
     * @return 结果
     */
    int deleteStorehouseProductById(Long id);

    /**
     * 批量删除库存管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorehouseProductByIds(Long[] ids);
}
