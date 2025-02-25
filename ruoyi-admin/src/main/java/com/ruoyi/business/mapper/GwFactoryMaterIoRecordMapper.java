package com.ruoyi.business.mapper;

import java.util.List;

import com.ruoyi.business.domain.GwFactoryMaterIoRecord;

/**
 * 工厂生产物料出入库记录Mapper接口
 *
 * @author hongru
 * @date 2025-02-15
 */
public interface GwFactoryMaterIoRecordMapper {
    /**
     * 查询工厂生产物料出入库记录
     *
     * @param id 工厂生产物料出入库记录主键
     * @return 工厂生产物料出入库记录
     */
    GwFactoryMaterIoRecord selectGwFactoryMaterIoRecordById(Long id);

    /**
     * 查询工厂生产物料出入库记录列表
     *
     * @param gwFactoryMaterIoRecord 工厂生产物料出入库记录
     * @return 工厂生产物料出入库记录集合
     */
    List<GwFactoryMaterIoRecord> selectGwFactoryMaterIoRecordList(GwFactoryMaterIoRecord gwFactoryMaterIoRecord);

    /**
     * 新增工厂生产物料出入库记录
     *
     * @param gwFactoryMaterIoRecord 工厂生产物料出入库记录
     * @return 结果
     */
    int insertGwFactoryMaterIoRecord(GwFactoryMaterIoRecord gwFactoryMaterIoRecord);

    /**
     * 修改工厂生产物料出入库记录
     *
     * @param gwFactoryMaterIoRecord 工厂生产物料出入库记录
     * @return 结果
     */
    int updateGwFactoryMaterIoRecord(GwFactoryMaterIoRecord gwFactoryMaterIoRecord);

    /**
     * 删除工厂生产物料出入库记录
     *
     * @param id 工厂生产物料出入库记录主键
     * @return 结果
     */
    int deleteGwFactoryMaterIoRecordById(Long id);

    /**
     * 批量删除工厂生产物料出入库记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteGwFactoryMaterIoRecordByIds(Long[] ids);

    Double sumIncome(GwFactoryMaterIoRecord gwFactoryMaterIoRecord);

    Double sumOutgo(GwFactoryMaterIoRecord gwFactoryMaterIoRecord);

    Double sumReturned(GwFactoryMaterIoRecord gwFactoryMaterIoRecord);

    Double sumStock(GwFactoryMaterIoRecord gwFactoryMaterIoRecord);

    Double sumValue(GwFactoryMaterIoRecord gwFactoryMaterIoRecord);
}
