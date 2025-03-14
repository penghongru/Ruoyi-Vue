package com.ruoyi.doc.mapper;

import java.util.List;

import com.ruoyi.doc.domain.ProductSpec;

/**
 * 产品规格管理Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
public interface ProductSpecMapper {
    /**
     * 查询产品规格管理
     *
     * @param id 产品规格管理主键
     * @return 产品规格管理
     */
    ProductSpec selectProductSpecById(Long id);

    /**
     * 查询产品规格管理列表
     *
     * @param productSpec 产品规格管理
     * @return 产品规格管理集合
     */
    List<ProductSpec> selectProductSpecList(ProductSpec productSpec);

    /**
     * 新增产品规格管理
     *
     * @param productSpec 产品规格管理
     * @return 结果
     */
    int insertProductSpec(ProductSpec productSpec);

    /**
     * 修改产品规格管理
     *
     * @param productSpec 产品规格管理
     * @return 结果
     */
    int updateProductSpec(ProductSpec productSpec);

    /**
     * 删除产品规格管理 - (逻辑删除)
     *
     * @param id 产品规格管理主键
     * @return 结果
     */
    int deleteProductSpecById(Long id);

    /**
     * 删除产品规格管理 - (物理删除)
     *
     * @param id 产品规格管理主键
     * @return 结果
     */
    int deleteProductSpecByIdReal(Long id);

    /**
     * 批量删除产品规格管理 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductSpecByIds(Long[] ids);

    /**
     * 批量删除产品规格管理 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductSpecByIdsReal(Long[] ids);
}
