package com.ruoyi.storage.mapper;

import java.util.List;
import com.ruoyi.storage.domain.Storehouse;
import com.ruoyi.storage.domain.StorehouseContract;

/**
 * 仓库管理Mapper接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface StorehouseMapper {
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
     * 修改仓库管理
     * 
     * @param storehouse 仓库管理
     * @return 结果
     */
    int updateStorehouse(Storehouse storehouse);

    /**
     * 删除仓库管理
     * 
     * @param id 仓库管理主键
     * @return 结果
     */
    int deleteStorehouseById(Long id);

    /**
     * 批量删除仓库管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorehouseByIds(Long[] ids);

    /**
     * 批量删除仓储协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorehouseContractByStorehouseIds(Long[] ids);
    
    /**
     * 批量新增仓储协议
     * 
     * @param storehouseContractList 仓储协议列表
     * @return 结果
     */
    int batchStorehouseContract(List<StorehouseContract> storehouseContractList);
    

    /**
     * 通过仓库管理主键删除仓储协议信息
     * 
     * @param id 仓库管理ID
     * @return 结果
     */
    int deleteStorehouseContractByStorehouseId(Long id);
}
