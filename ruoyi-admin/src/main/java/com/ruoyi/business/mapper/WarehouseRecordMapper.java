package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.WarehouseRecord;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 入库记录Mapper接口
 *
 * @author hongru
 * @date 2024-10-01
 */
public interface WarehouseRecordMapper {
    /**
     * 查询入库记录
     *
     * @param id 入库记录主键
     * @return 入库记录
     */
    WarehouseRecord selectWarehouseRecordById(Long id);

    /**
     * 查询入库记录列表
     *
     * @param warehouseRecord 入库记录
     * @return 入库记录集合
     */
    List<WarehouseRecord> selectWarehouseRecordList(WarehouseRecord warehouseRecord);

    /**
     * 新增入库记录
     *
     * @param warehouseRecord 入库记录
     * @return 结果
     */
    int insertWarehouseRecord(WarehouseRecord warehouseRecord);

    /**
     * 修改入库记录
     *
     * @param warehouseRecord 入库记录
     * @return 结果
     */
    int updateWarehouseRecord(WarehouseRecord warehouseRecord);

    /**
     * 删除入库记录
     *
     * @param id 入库记录主键
     * @return 结果
     */
    int deleteWarehouseRecordById(Long id);

    /**
     * 批量删除入库记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteWarehouseRecordByIds(Long[] ids);

    @MapKey("waste_id")
    List<Map<String, Object>> realTimeStorage(@Param("currentPlatformId") Long currentPlatformId);

    @MapKey("waste_id")
    List<Map<String, Object>> sumGenerate(@Param("start") Date start, @Param("end") Date end,@Param("platformConfigId") long platformConfigId);

    @MapKey("waste_id")
    List<Map<String, Object>> sumWarehouse(@Param("start") Date start, @Param("end") Date end,@Param("platformConfigId") long platformConfigId);

    @MapKey("waste_id")
    List<Map<String, Object>> sumStorage(@Param("start") Date start, @Param("end") Date end,@Param("platformConfigId") long platformConfigId);
}
