package com.ruoyi.business.doc.mapper;

import java.util.List;

import com.ruoyi.business.doc.domain.Product;
import com.ruoyi.business.doc.domain.ProductSpec;

/**
 * 产品Mapper接口
 *
 * @author hongru
 * @date 2024-09-06
 */
public interface ProductMapper {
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
     * 修改产品
     *
     * @param product 产品
     * @return 结果
     */
    int updateProduct(Product product);

    /**
     * 删除产品
     *
     * @param id 产品主键
     * @return 结果
     */
    int deleteProductById(Long id);

    /**
     * 批量删除产品
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductByIds(Long[] ids);

    /**
     * 批量删除产品规格
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductSpecByProductIds(Long[] ids);

    /**
     * 批量新增产品规格
     *
     * @param productSpecList 产品规格列表
     * @return 结果
     */
    int batchProductSpec(List<ProductSpec> productSpecList);


    /**
     * 通过产品主键删除产品规格信息
     *
     * @param id 产品ID
     * @return 结果
     */
    int deleteProductSpecByProductId(Long id);
}
