package com.ruoyi.production.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.production.domain.ProductionProduct;
import com.ruoyi.production.domain.wrapper.ProductionProductWrapper;

/**
 * 生产单产品Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IProductionProductService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取生产单产品包装数据
     *
     * @return
     */
    ProductionProductWrapper wrapper(ProductionProduct productionProduct);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(ProductionProductWrapper wrapper, ServiceFunction<ProductionProductWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询生产单产品
     *
     * @param id 生产单产品主键
     * @return 生产单产品
     */
    ProductionProductWrapper selectProductionProductById(Long id);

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
    int insertProductionProduct(ProductionProductWrapper productionProduct);

    /**
     * 批量新增生产单产品
     *
     * @param productionProductList 生产单产品集合
     * @return 结果
     */
    int insertProductionProductBatch(List<ProductionProductWrapper> productionProductList);

    /**
     * 修改生产单产品
     *
     * @param productionProduct 生产单产品
     * @return 结果
     */
    int updateProductionProduct(ProductionProductWrapper productionProduct);

    /**
     * 修改生产单产品 不包含子表数据
     *
     * @param productionProduct 生产单产品
     * @return 结果
     */
    int updateProductionProductOrigin(ProductionProductWrapper productionProduct);

    /**
     * 批量修改生产单产品
     *
     * @param productionProductList 生产单产品集合
     * @return 结果
     */
    int updateProductionProductBatch(List<ProductionProductWrapper> productionProductList);

    /**
     * 批量删除生产单产品 - (逻辑删除)
     *
     * @param ids 需要删除的生产单产品主键集合
     * @return 结果
     */
    int deleteProductionProductByIds(Long[] ids);

    /**
     * 批量删除生产单产品 - (物理删除)
     *
     * @param ids 需要删除的生产单产品主键集合
     * @return 结果
     */
    int deleteProductionProductByIdsReal(Long[] ids);

    /**
     * 删除生产单产品信息 - (逻辑删除)
     *
     * @param id 生产单产品主键
     * @return 结果
     */
    int deleteProductionProductById(Long id);

    /**
     * 删除生产单产品信息 - (物理删除)
     *
     * @param id 生产单产品主键
     * @return 结果
     */
    int deleteProductionProductByIdReal(Long id);
}
