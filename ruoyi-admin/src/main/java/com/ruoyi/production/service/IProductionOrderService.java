package com.ruoyi.production.service;

import java.util.List;

import com.ruoyi.production.domain.ProductionOrder;

/**
 * 生产单Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-11
 */
public interface IProductionOrderService {

    /**
     * 检查编码是否重复
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 查询生产单
     *
     * @param id 生产单主键
     * @return 生产单
     */
    ProductionOrder selectProductionOrderById(Long id);

    /**
     * 查询生产单列表
     *
     * @param productionOrder 生产单
     * @return 生产单集合
     */
    List<ProductionOrder> selectProductionOrderList(ProductionOrder productionOrder);

    /**
     * 新增生产单
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    int insertProductionOrder(ProductionOrder productionOrder);

    /**
     * 批量新增生产单
     *
     * @param productionOrderList 生产单集合
     * @return 结果
     */
    int insertProductionOrderBatch(List<ProductionOrder> productionOrderList);

    /**
     * 修改生产单
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    int updateProductionOrder(ProductionOrder productionOrder);

    /**
     * 修改生产单 不包含子表数据
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    int updateProductionOrderOrigin(ProductionOrder productionOrder);

    /**
     * 批量修改生产单
     *
     * @param productionOrderList 生产单集合
     * @return 结果
     */
    int updateProductionOrderBatch(List<ProductionOrder> productionOrderList);

    /**
     * 批量删除生产单 - (逻辑删除)
     *
     * @param ids 需要删除的生产单主键集合
     * @return 结果
     */
    int deleteProductionOrderByIds(Long[] ids);

    /**
     * 批量删除生产单 - (物理删除)
     *
     * @param ids 需要删除的生产单主键集合
     * @return 结果
     */
    int deleteProductionOrderByIdsReal(Long[] ids);

    /**
     * 删除生产单信息 - (逻辑删除)
     *
     * @param id 生产单主键
     * @return 结果
     */
    int deleteProductionOrderById(Long id);

    /**
     * 删除生产单信息 - (物理删除)
     *
     * @param id 生产单主键
     * @return 结果
     */
    int deleteProductionOrderByIdReal(Long id);
}
