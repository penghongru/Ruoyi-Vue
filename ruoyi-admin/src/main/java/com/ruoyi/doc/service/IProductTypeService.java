package com.ruoyi.doc.service;

import com.ruoyi.doc.domain.ProductType;

import java.util.List;

/**
 * 商品类别Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IProductTypeService {
    /**
     * 查询商品类别
     *
     * @param id 商品类别主键
     * @return 商品类别
     */
    ProductType selectProductTypeById(Long id);

    /**
     * 查询商品类别列表
     *
     * @param productType 商品类别
     * @return 商品类别集合
     */
    List<ProductType> selectProductTypeList(ProductType productType);

    /**
     * 新增商品类别
     *
     * @param productType 商品类别
     * @return 结果
     */
    int insertProductType(ProductType productType);

    /**
     * 批量新增商品类别
     *
     * @param productTypeList 商品类别集合
     * @return 结果
     */
    int insertProductTypeBatch(List<ProductType> productTypeList);

    /**
     * 修改商品类别
     *
     * @param productType 商品类别
     * @return 结果
     */
    int updateProductType(ProductType productType);

    /**
     * 批量修改商品类别
     *
     * @param productTypeList 商品类别集合
     * @return 结果
     */
    int updateProductTypeBatch(List<ProductType> productTypeList);

    /**
     * 批量删除商品类别
     *
     * @param ids 需要删除的商品类别主键集合
     * @return 结果
     */
    int deleteProductTypeByIds(Long[] ids);

    /**
     * 删除商品类别信息
     *
     * @param id 商品类别主键
     * @return 结果
     */
    int deleteProductTypeById(Long id);
}
