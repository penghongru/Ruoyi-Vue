package com.ruoyi.business.storage.mapper;

import java.util.List;
import com.ruoyi.business.storage.domain.Storehouse;

/**
 * 仓库Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface StorehouseMapper {
    /**
     * 查询仓库
     * 
     * @param id 仓库主键
     * @return 仓库
     */
    Storehouse selectStorehouseById(Long id);

    /**
     * 查询仓库列表
     * 
     * @param storehouse 仓库
     * @return 仓库集合
     */
    List<Storehouse> selectStorehouseList(Storehouse storehouse);

    /**
     * 新增仓库
     * 
     * @param storehouse 仓库
     * @return 结果
     */
    int insertStorehouse(Storehouse storehouse);

    /**
     * 修改仓库
     * 
     * @param storehouse 仓库
     * @return 结果
     */
    int updateStorehouse(Storehouse storehouse);

    /**
     * 删除仓库
     * 
     * @param id 仓库主键
     * @return 结果
     */
    int deleteStorehouseById(Long id);

    /**
     * 批量删除仓库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorehouseByIds(Long[] ids);
}
