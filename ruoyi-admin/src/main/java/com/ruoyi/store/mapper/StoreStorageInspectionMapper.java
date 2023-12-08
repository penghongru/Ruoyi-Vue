package com.ruoyi.store.mapper;

import java.util.List;
import com.ruoyi.store.domain.StoreStorageInspection;

/**
 * 入库质检Mapper接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface StoreStorageInspectionMapper {
    /**
     * 查询入库质检
     * 
     * @param id 入库质检主键
     * @return 入库质检
     */
     StoreStorageInspection selectStoreStorageInspectionById(Long id);

    /**
     * 查询入库质检列表
     * 
     * @param storeStorageInspection 入库质检
     * @return 入库质检集合
     */
     List<StoreStorageInspection> selectStoreStorageInspectionList(StoreStorageInspection storeStorageInspection);

    /**
     * 新增入库质检
     * 
     * @param storeStorageInspection 入库质检
     * @return 结果
     */
     int insertStoreStorageInspection(StoreStorageInspection storeStorageInspection);

    /**
     * 修改入库质检
     * 
     * @param storeStorageInspection 入库质检
     * @return 结果
     */
     int updateStoreStorageInspection(StoreStorageInspection storeStorageInspection);

    /**
     * 删除入库质检
     * 
     * @param id 入库质检主键
     * @return 结果
     */
     int deleteStoreStorageInspectionById(Long id);

    /**
     * 批量删除入库质检
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteStoreStorageInspectionByIds(Long[] ids);
}
