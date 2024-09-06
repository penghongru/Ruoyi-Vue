package com.ruoyi.business.doc.service;

import java.util.List;

import com.ruoyi.business.doc.domain.ProductSpec;

/**
 * 产品规格Service接口
 *
 * @author hongru
 * @date 2024-09-06
 */
public interface IProductSpecService {
    /**
     * 查询产品规格
     *
     * @param id 产品规格主键
     * @return 产品规格
     */
    ProductSpec selectProductSpecById(Long id);

    /**
     * 查询产品规格列表
     *
     * @param productSpec 产品规格
     * @return 产品规格集合
     */
    List<ProductSpec> selectProductSpecList(ProductSpec productSpec);

    /**
     * 新增产品规格
     *
     * @param productSpec 产品规格
     * @return 结果
     */
    int insertProductSpec(ProductSpec productSpec);

    /**
     * 批量新增产品规格
     *
     * @param productSpecList 产品规格集合
     * @return 结果
     */
    int insertProductSpecBatch(List<ProductSpec> productSpecList);

    /**
     * 修改产品规格
     *
     * @param productSpec 产品规格
     * @return 结果
     */
    int updateProductSpec(ProductSpec productSpec);

    /**
     * 批量修改产品规格
     *
     * @param productSpecList 产品规格集合
     * @return 结果
     */
    int updateProductSpecBatch(List<ProductSpec> productSpecList);

    /**
     * 批量删除产品规格
     *
     * @param ids 需要删除的产品规格主键集合
     * @return 结果
     */
    int deleteProductSpecByIds(Long[] ids);

    /**
     * 删除产品规格信息
     *
     * @param id 产品规格主键
     * @return 结果
     */
    int deleteProductSpecById(Long id);
}
