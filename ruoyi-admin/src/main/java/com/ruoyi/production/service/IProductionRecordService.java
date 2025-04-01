package com.ruoyi.production.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.production.domain.ProductionRecord;
import com.ruoyi.production.domain.wrapper.ProductionRecordWrapper;

/**
 * 生产记录Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IProductionRecordService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取生产记录包装数据
     *
     * @return
     */
    ProductionRecordWrapper wrapper(ProductionRecord productionRecord);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(ProductionRecordWrapper wrapper, ServiceFunction<ProductionRecordWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询生产记录
     *
     * @param id 生产记录主键
     * @return 生产记录
     */
    ProductionRecordWrapper selectProductionRecordById(Long id);

    /**
     * 查询生产记录列表
     *
     * @param productionRecord 生产记录
     * @return 生产记录集合
     */
    List<ProductionRecord> selectProductionRecordList(ProductionRecord productionRecord);

    /**
     * 新增生产记录
     *
     * @param productionRecord 生产记录
     * @return 结果
     */
    int insertProductionRecord(ProductionRecordWrapper productionRecord);

    /**
     * 批量新增生产记录
     *
     * @param productionRecordList 生产记录集合
     * @return 结果
     */
    int insertProductionRecordBatch(List<ProductionRecordWrapper> productionRecordList);

    /**
     * 修改生产记录
     *
     * @param productionRecord 生产记录
     * @return 结果
     */
    int updateProductionRecord(ProductionRecordWrapper productionRecord);

    /**
     * 修改生产记录 不包含子表数据
     *
     * @param productionRecord 生产记录
     * @return 结果
     */
    int updateProductionRecordOrigin(ProductionRecordWrapper productionRecord);

    /**
     * 批量修改生产记录
     *
     * @param productionRecordList 生产记录集合
     * @return 结果
     */
    int updateProductionRecordBatch(List<ProductionRecordWrapper> productionRecordList);

    /**
     * 批量删除生产记录 - (逻辑删除)
     *
     * @param ids 需要删除的生产记录主键集合
     * @return 结果
     */
    int deleteProductionRecordByIds(Long[] ids);

    /**
     * 批量删除生产记录 - (物理删除)
     *
     * @param ids 需要删除的生产记录主键集合
     * @return 结果
     */
    int deleteProductionRecordByIdsReal(Long[] ids);

    /**
     * 删除生产记录信息 - (逻辑删除)
     *
     * @param id 生产记录主键
     * @return 结果
     */
    int deleteProductionRecordById(Long id);

    /**
     * 删除生产记录信息 - (物理删除)
     *
     * @param id 生产记录主键
     * @return 结果
     */
    int deleteProductionRecordByIdReal(Long id);
}
