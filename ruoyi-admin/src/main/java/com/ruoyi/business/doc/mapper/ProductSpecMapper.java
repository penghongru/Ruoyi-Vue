package com.ruoyi.business.doc.mapper;

import java.util.List;

import com.ruoyi.business.doc.domain.ProductSpec;

/**
 * 产品规格Mapper接口
 *
 * @author hongru
 * @date 2024-09-06
 */
public interface ProductSpecMapper {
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
     * 修改产品规格
     *
     * @param productSpec 产品规格
     * @return 结果
     */
    int updateProductSpec(ProductSpec productSpec);

    /**
     * 删除产品规格
     *
     * @param id 产品规格主键
     * @return 结果
     */
    int deleteProductSpecById(Long id);

    /**
     * 批量删除产品规格
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductSpecByIds(Long[] ids);
}
