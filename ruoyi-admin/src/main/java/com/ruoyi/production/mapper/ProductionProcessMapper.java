package com.ruoyi.production.mapper;

import java.util.List;

import com.ruoyi.production.domain.ProductionProcess;

/**
 * 生产工序Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface ProductionProcessMapper {
    /**
     * 查询生产工序
     *
     * @param id 生产工序主键
     * @return 生产工序
     */
    ProductionProcess selectProductionProcessById(Long id);

    /**
     * 查询生产工序列表
     *
     * @param productionProcess 生产工序
     * @return 生产工序集合
     */
    List<ProductionProcess> selectProductionProcessList(ProductionProcess productionProcess);

    /**
     * 新增生产工序
     *
     * @param productionProcess 生产工序
     * @return 结果
     */
    int insertProductionProcess(ProductionProcess productionProcess);

    /**
     * 修改生产工序
     *
     * @param productionProcess 生产工序
     * @return 结果
     */
    int updateProductionProcess(ProductionProcess productionProcess);

    /**
     * 删除生产工序 - (逻辑删除)
     *
     * @param id 生产工序主键
     * @return 结果
     */
    int deleteProductionProcessById(Long id);

    /**
     * 删除生产工序 - (物理删除)
     *
     * @param id 生产工序主键
     * @return 结果
     */
    int deleteProductionProcessByIdReal(Long id);

    /**
     * 批量删除生产工序 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductionProcessByIds(Long[] ids);

    /**
     * 批量删除生产工序 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductionProcessByIdsReal(Long[] ids);
}
