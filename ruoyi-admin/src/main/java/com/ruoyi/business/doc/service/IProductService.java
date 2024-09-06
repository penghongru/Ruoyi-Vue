package com.ruoyi.business.doc.service;

import java.util.List;

import com.ruoyi.business.doc.domain.Product;

/**
 * 产品Service接口
 *
 * @author hongru
 * @date 2024-09-06
 */
public interface IProductService {
    /**
     * 查询产品
     *
     * @param id 产品主键
     * @return 产品
     */
    Product selectProductById(Long id);

    /**
     * 查询产品列表
     *
     * @param product 产品
     * @return 产品集合
     */
    List<Product> selectProductList(Product product);

    /**
     * 新增产品
     *
     * @param product 产品
     * @return 结果
     */
    int insertProduct(Product product);

    /**
     * 批量新增产品
     *
     * @param productList 产品集合
     * @return 结果
     */
    int insertProductBatch(List<Product> productList);

    /**
     * 修改产品
     *
     * @param product 产品
     * @return 结果
     */
    int updateProduct(Product product);

    /**
     * 批量修改产品
     *
     * @param productList 产品集合
     * @return 结果
     */
    int updateProductBatch(List<Product> productList);

    /**
     * 批量删除产品
     *
     * @param ids 需要删除的产品主键集合
     * @return 结果
     */
    int deleteProductByIds(Long[] ids);

    /**
     * 删除产品信息
     *
     * @param id 产品主键
     * @return 结果
     */
    int deleteProductById(Long id);
}
