package com.ruoyi.storage.service;

import java.util.List;
import com.ruoyi.storage.domain.Storehouse;

/**
 * 仓库管理Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IStorehouseService {
    /**
     * 查询仓库管理
     * 
     * @param id 仓库管理主键
     * @return 仓库管理
     */
    Storehouse selectStorehouseById(Long id);

    /**
     * 查询仓库管理列表
     * 
     * @param storehouse 仓库管理
     * @return 仓库管理集合
     */
    List<Storehouse> selectStorehouseList(Storehouse storehouse);

    /**
     * 新增仓库管理
     * 
     * @param storehouse 仓库管理
     * @return 结果
     */
    int insertStorehouse(Storehouse storehouse);

    /**
     * 批量新增仓库管理
     *
     * @param storehouseList 仓库管理集合
     * @return 结果
     */
    int insertStorehouseBatch(List<Storehouse> storehouseList);

    /**
     * 修改仓库管理
     * 
     * @param storehouse 仓库管理
     * @return 结果
     */
    int updateStorehouse(Storehouse storehouse);

    /**
     * 批量修改仓库管理
     * 
     * @param storehouseList 仓库管理集合
     * @return 结果
     */
    int updateStorehouseBatch(List<Storehouse> storehouseList);

    /**
     * 批量删除仓库管理
     * 
     * @param ids 需要删除的仓库管理主键集合
     * @return 结果
     */
    int deleteStorehouseByIds(Long[] ids);

    /**
     * 删除仓库管理信息
     * 
     * @param id 仓库管理主键
     * @return 结果
     */
    int deleteStorehouseById(Long id);
}
