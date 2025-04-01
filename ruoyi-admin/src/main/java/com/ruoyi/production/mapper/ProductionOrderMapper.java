package com.ruoyi.production.mapper;

import java.util.List;

import com.ruoyi.production.domain.ProductionOrder;

/**
 * 生产单Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface ProductionOrderMapper {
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
     * 修改生产单
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    int updateProductionOrder(ProductionOrder productionOrder);

    /**
     * 删除生产单 - (逻辑删除)
     *
     * @param id 生产单主键
     * @return 结果
     */
    int deleteProductionOrderById(Long id);

    /**
     * 删除生产单 - (物理删除)
     *
     * @param id 生产单主键
     * @return 结果
     */
    int deleteProductionOrderByIdReal(Long id);

    /**
     * 批量删除生产单 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductionOrderByIds(Long[] ids);

    /**
     * 批量删除生产单 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductionOrderByIdsReal(Long[] ids);
}
