package com.ruoyi.relation.service;

import java.util.List;
import com.ruoyi.relation.domain.StorageUnit;

/**
 * 仓储单位Service接口
 * 
 * @author hongru
 * @date 2023-12-01
 */
public interface IStorageUnitService {
    /**
     * 查询仓储单位
     * 
     * @param id 仓储单位主键
     * @return 仓储单位
     */
     StorageUnit selectStorageUnitById(Long id);

    /**
     * 查询仓储单位列表
     * 
     * @param storageUnit 仓储单位
     * @return 仓储单位集合
     */
     List<StorageUnit> selectStorageUnitList(StorageUnit storageUnit);

    /**
     * 新增仓储单位
     * 
     * @param storageUnit 仓储单位
     * @return 结果
     */
     int insertStorageUnit(StorageUnit storageUnit);

    /**
     * 修改仓储单位
     * 
     * @param storageUnit 仓储单位
     * @return 结果
     */
     int updateStorageUnit(StorageUnit storageUnit);

    /**
     * 批量删除仓储单位
     * 
     * @param ids 需要删除的仓储单位主键集合
     * @return 结果
     */
     int deleteStorageUnitByIds(Long[] ids);

    /**
     * 删除仓储单位信息
     * 
     * @param id 仓储单位主键
     * @return 结果
     */
     int deleteStorageUnitById(Long id);
}
