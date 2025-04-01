package com.ruoyi.production.mapper;

import java.util.List;

import com.ruoyi.production.domain.ProductionRecord;

/**
 * 生产记录Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface ProductionRecordMapper {
    /**
     * 查询生产记录
     *
     * @param id 生产记录主键
     * @return 生产记录
     */
    ProductionRecord selectProductionRecordById(Long id);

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
    int insertProductionRecord(ProductionRecord productionRecord);

    /**
     * 修改生产记录
     *
     * @param productionRecord 生产记录
     * @return 结果
     */
    int updateProductionRecord(ProductionRecord productionRecord);

    /**
     * 删除生产记录 - (逻辑删除)
     *
     * @param id 生产记录主键
     * @return 结果
     */
    int deleteProductionRecordById(Long id);

    /**
     * 删除生产记录 - (物理删除)
     *
     * @param id 生产记录主键
     * @return 结果
     */
    int deleteProductionRecordByIdReal(Long id);

    /**
     * 批量删除生产记录 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductionRecordByIds(Long[] ids);

    /**
     * 批量删除生产记录 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProductionRecordByIdsReal(Long[] ids);
}
