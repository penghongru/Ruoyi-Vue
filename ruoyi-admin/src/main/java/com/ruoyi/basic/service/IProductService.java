package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.Product;

/**
 * 商品管理Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IProductService {
    /**
     * 查询商品管理
     * 
     * @param id 商品管理主键
     * @return 商品管理
     */
    Product selectProductById(Long id);

    /**
     * 查询商品管理列表
     * 
     * @param product 商品管理
     * @return 商品管理集合
     */
    List<Product> selectProductList(Product product);

    /**
     * 新增商品管理
     * 
     * @param product 商品管理
     * @return 结果
     */
    int insertProduct(Product product);

    /**
     * 批量新增商品管理
     *
     * @param productList 商品管理集合
     * @return 结果
     */
    int insertProductBatch(List<Product> productList);

    /**
     * 修改商品管理
     * 
     * @param product 商品管理
     * @return 结果
     */
    int updateProduct(Product product);

    /**
     * 批量修改商品管理
     * 
     * @param productList 商品管理集合
     * @return 结果
     */
    int updateProductBatch(List<Product> productList);

    /**
     * 批量删除商品管理
     * 
     * @param ids 需要删除的商品管理主键集合
     * @return 结果
     */
    int deleteProductByIds(Long[] ids);

    /**
     * 删除商品管理信息
     * 
     * @param id 商品管理主键
     * @return 结果
     */
    int deleteProductById(Long id);
}
