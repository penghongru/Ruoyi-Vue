package com.ruoyi.basic.service;

import com.ruoyi.basic.domain.Product;

import java.util.List;

/**
 * 商品Service接口
 * 
 * @author hongru
 * @date 2023-12-11
 */
public interface IProductService {
    /**
     * 查询商品
     * 
     * @param id 商品主键
     * @return 商品
     */
     Product selectProductById(Long id);

    /**
     * 查询商品列表
     *
     * @param  ids
     * @return 商品集合
     */
    List<Product> selectProductListByIds(Long[] ids);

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
     Product insertProduct(Product product);

    /**
     * 修改商品
     * 
     * @param product 商品
     * @return 结果
     */
     Product updateProduct(Product product);

    /**
     * 批量删除商品
     * 
     * @param ids 需要删除的商品主键集合
     * @return 结果
     */
     int deleteProductByIds(Long[] ids);

    /**
     * 删除商品信息
     * 
     * @param id 商品主键
     * @return 结果
     */
     int deleteProductById(Long id);

    Long selectProductByName(String name);
}
