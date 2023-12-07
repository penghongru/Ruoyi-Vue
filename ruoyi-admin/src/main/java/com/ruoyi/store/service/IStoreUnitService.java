package com.ruoyi.store.service;

import java.util.List;
import com.ruoyi.store.domain.StoreUnit;

/**
 * 仓储单位Service接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface IStoreUnitService {
    /**
     * 查询仓储单位
     * 
     * @param id 仓储单位主键
     * @return 仓储单位
     */
     StoreUnit selectStoreUnitById(Long id);

    /**
     * 查询仓储单位列表
     * 
     * @param storeUnit 仓储单位
     * @return 仓储单位集合
     */
     List<StoreUnit> selectStoreUnitList(StoreUnit storeUnit);

    /**
     * 新增仓储单位
     * 
     * @param storeUnit 仓储单位
     * @return 结果
     */
     StoreUnit insertStoreUnit(StoreUnit storeUnit);

    /**
     * 修改仓储单位
     * 
     * @param storeUnit 仓储单位
     * @return 结果
     */
     StoreUnit updateStoreUnit(StoreUnit storeUnit);

    /**
     * 批量删除仓储单位
     * 
     * @param ids 需要删除的仓储单位主键集合
     * @return 结果
     */
     int deleteStoreUnitByIds(Long[] ids);

    /**
     * 删除仓储单位信息
     * 
     * @param id 仓储单位主键
     * @return 结果
     */
     int deleteStoreUnitById(Long id);
}
