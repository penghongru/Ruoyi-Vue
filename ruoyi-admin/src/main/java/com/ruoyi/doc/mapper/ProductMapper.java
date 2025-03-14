package com.ruoyi.doc.mapper;

import java.util.List;

import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.ProductSpec;

/**
 * 产品管理Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface ProductMapper {
    /**
     * 查询产品管理
     *
     * @param id 产品管理主键
     * @return 产品管理
     */
    Product selectProductById(Long id);

    /**
     * 查询产品管理列表
     *
     * @param product 产品管理
     * @return 产品管理集合
     */
    List<Product> selectProductList(Product product);

    /**
     * 新增产品管理
     *
     * @param product 产品管理
     * @return 结果
     */
    int insertProduct(Product product);

    /**
     * 修改产品管理
     *
     * @param product 产品管理
     * @return 结果
     */
    int updateProduct(Product product);

    /**
     * 删除产品管理 - (逻辑删除)
     *
     * @param id 产品管理主键
     * @return 结果
     */
    int deleteProductById(Long id);

    /**
     * 删除产品管理 - (物理删除)
     *
     * @param id 产品管理主键
     * @return 结果
     */
    int deleteProductByIdReal(Long id);

    /**
     * 批量删除产品管理 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductByIds(Long[] ids);

    /**
     * 批量删除产品管理 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductByIdsReal(Long[] ids);

    /**
     * 批量删除产品规格管理
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductSpecByProductIds(Long[] ids);

    /**
     * 批量新增产品规格管理
     *
     * @param productSpecList 产品规格管理列表
     * @return 结果
     */
    int batchProductSpec(List<ProductSpec> productSpecList);


    /**
     * 通过产品管理主键删除产品规格管理信息
     *
     * @param id 产品管理ID
     * @return 结果
     */
    int deleteProductSpecByProductId(Long id);
}
