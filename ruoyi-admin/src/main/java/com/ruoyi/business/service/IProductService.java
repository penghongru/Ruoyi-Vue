package com.ruoyi.business.service;

import com.ruoyi.business.domain.Product;

import java.util.List;

/**
 * 商品Service接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface IProductService {
    /**
     * 查询商品
     * 
     * @param productId 商品主键
     * @return 商品
     */
    Product selectProductByProductId(Long productId);

    /**
     * 查询商品列表
     * 
     * @param product 商品
     * @return 商品集合
     */
    List<Product> selectProductList(Product product);

    /**
     * 新增商品
     * 
     * @param product 商品
     * @return 结果
     */
    int insertProduct(Product product);

    /**
     * 批量新增商品
     *
     * @param productList 商品集合
     * @return 结果
     */
    int insertProductBatch(List<Product> productList);

    /**
     * 修改商品
     * 
     * @param product 商品
     * @return 结果
     */
    int updateProduct(Product product);

    /**
     * 批量修改商品
     * 
     * @param productList 商品集合
     * @return 结果
     */
    int updateProductBatch(List<Product> productList);

    /**
     * 批量删除商品
     * 
     * @param productIds 需要删除的商品主键集合
     * @return 结果
     */
    int deleteProductByProductIds(Long[] productIds);

    /**
     * 删除商品信息
     * 
     * @param productId 商品主键
     * @return 结果
     */
    int deleteProductByProductId(Long productId);
}
