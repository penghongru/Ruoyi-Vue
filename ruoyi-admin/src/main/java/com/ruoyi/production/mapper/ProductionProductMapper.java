package com.ruoyi.production.mapper;

import java.util.List;

import com.ruoyi.production.domain.ProductionProduct;

/**
 * 生产单产品Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface ProductionProductMapper {
    /**
     * 查询生产单产品
     *
     * @param id 生产单产品主键
     * @return 生产单产品
     */
    ProductionProduct selectProductionProductById(Long id);

    /**
     * 查询生产单产品列表
     *
     * @param productionProduct 生产单产品
     * @return 生产单产品集合
     */
    List<ProductionProduct> selectProductionProductList(ProductionProduct productionProduct);

    /**
     * 新增生产单产品
     *
     * @param productionProduct 生产单产品
     * @return 结果
     */
    int insertProductionProduct(ProductionProduct productionProduct);

    /**
     * 修改生产单产品
     *
     * @param productionProduct 生产单产品
     * @return 结果
     */
    int updateProductionProduct(ProductionProduct productionProduct);

    /**
     * 删除生产单产品 - (逻辑删除)
     *
     * @param id 生产单产品主键
     * @return 结果
     */
    int deleteProductionProductById(Long id);

    /**
     * 删除生产单产品 - (物理删除)
     *
     * @param id 生产单产品主键
     * @return 结果
     */
    int deleteProductionProductByIdReal(Long id);

    /**
     * 批量删除生产单产品 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductionProductByIds(Long[] ids);

    /**
     * 批量删除生产单产品 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductionProductByIdsReal(Long[] ids);
}
