package com.ruoyi.production.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.production.domain.ProductionProcess;
import com.ruoyi.production.domain.wrapper.ProductionProcessWrapper;

/**
 * 生产工序Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IProductionProcessService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取生产工序包装数据
     *
     * @return
     */
    ProductionProcessWrapper wrapper(ProductionProcess productionProcess);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(ProductionProcessWrapper wrapper, ServiceFunction<ProductionProcessWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询生产工序
     *
     * @param id 生产工序主键
     * @return 生产工序
     */
    ProductionProcessWrapper selectProductionProcessById(Long id);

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
    int insertProductionProcess(ProductionProcessWrapper productionProcess);

    /**
     * 批量新增生产工序
     *
     * @param productionProcessList 生产工序集合
     * @return 结果
     */
    int insertProductionProcessBatch(List<ProductionProcessWrapper> productionProcessList);

    /**
     * 修改生产工序
     *
     * @param productionProcess 生产工序
     * @return 结果
     */
    int updateProductionProcess(ProductionProcessWrapper productionProcess);

    /**
     * 修改生产工序 不包含子表数据
     *
     * @param productionProcess 生产工序
     * @return 结果
     */
    int updateProductionProcessOrigin(ProductionProcessWrapper productionProcess);

    /**
     * 批量修改生产工序
     *
     * @param productionProcessList 生产工序集合
     * @return 结果
     */
    int updateProductionProcessBatch(List<ProductionProcessWrapper> productionProcessList);

    /**
     * 批量删除生产工序 - (逻辑删除)
     *
     * @param ids 需要删除的生产工序主键集合
     * @return 结果
     */
    int deleteProductionProcessByIds(Long[] ids);

    /**
     * 批量删除生产工序 - (物理删除)
     *
     * @param ids 需要删除的生产工序主键集合
     * @return 结果
     */
    int deleteProductionProcessByIdsReal(Long[] ids);

    /**
     * 删除生产工序信息 - (逻辑删除)
     *
     * @param id 生产工序主键
     * @return 结果
     */
    int deleteProductionProcessById(Long id);

    /**
     * 删除生产工序信息 - (物理删除)
     *
     * @param id 生产工序主键
     * @return 结果
     */
    int deleteProductionProcessByIdReal(Long id);
}
