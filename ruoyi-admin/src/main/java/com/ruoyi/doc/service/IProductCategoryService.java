package com.ruoyi.doc.service;

import java.util.List;

import com.ruoyi.doc.domain.ProductCategory;

/**
 * 商品分类Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IProductCategoryService {
    /**
     * 查询商品分类
     *
     * @param id 商品分类主键
     * @return 商品分类
     */
    ProductCategory selectProductCategoryById(Long id);

    /**
     * 查询商品分类列表
     *
     * @param productCategory 商品分类
     * @return 商品分类集合
     */
    List<ProductCategory> selectProductCategoryList(ProductCategory productCategory);

    /**
     * 新增商品分类
     *
     * @param productCategory 商品分类
     * @return 结果
     */
    int insertProductCategory(ProductCategory productCategory);

    /**
     * 批量新增商品分类
     *
     * @param productCategoryList 商品分类集合
     * @return 结果
     */
    int insertProductCategoryBatch(List<ProductCategory> productCategoryList);

    /**
     * 修改商品分类
     *
     * @param productCategory 商品分类
     * @return 结果
     */
    int updateProductCategory(ProductCategory productCategory);

    /**
     * 批量修改商品分类
     *
     * @param productCategoryList 商品分类集合
     * @return 结果
     */
    int updateProductCategoryBatch(List<ProductCategory> productCategoryList);

    /**
     * 批量删除商品分类
     *
     * @param ids 需要删除的商品分类主键集合
     * @return 结果
     */
    int deleteProductCategoryByIds(Long[] ids);

    /**
     * 删除商品分类信息
     *
     * @param id 商品分类主键
     * @return 结果
     */
    int deleteProductCategoryById(Long id);
}
