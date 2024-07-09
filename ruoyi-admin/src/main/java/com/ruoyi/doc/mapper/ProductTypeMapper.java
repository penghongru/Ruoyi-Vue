package com.ruoyi.doc.mapper;

import java.util.List;

import com.ruoyi.doc.domain.ProductType;

/**
 * 商品类别Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface ProductTypeMapper {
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
     * 修改商品类别
     *
     * @param productType 商品类别
     * @return 结果
     */
    int updateProductType(ProductType productType);

    /**
     * 删除商品类别
     *
     * @param id 商品类别主键
     * @return 结果
     */
    int deleteProductTypeById(Long id);

    /**
     * 批量删除商品类别
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductTypeByIds(Long[] ids);
}
