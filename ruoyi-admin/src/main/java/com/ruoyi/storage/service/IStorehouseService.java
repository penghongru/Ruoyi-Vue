package com.ruoyi.storage.service;

import com.ruoyi.storage.domain.Storehouse;
import com.ruoyi.storage.domain.StorehouseStock;

import java.util.List;

/**
 * 仓库Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IStorehouseService {

    void updateStock(Long storeHouseId, List<Long> productId);

    /**
     * 查询仓库
     *
     * @param id 仓库主键
     * @return 仓库
     */
    Storehouse selectStorehouseById(Long id);

    /**
     * 查询仓库基本信息（不包含产品列表）
     *
     * @param id 仓库主键
     * @return 仓库基本信息
     */
    Storehouse selectStorehouseBasicInfoById(Long id);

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
     * 批量新增仓库
     *
     * @param storehouseList 仓库集合
     * @return 结果
     */
    int insertStorehouseBatch(List<Storehouse> storehouseList);

    /**
     * 修改仓库
     *
     * @param storehouse 仓库
     * @return 结果
     */
    int updateStorehouse(Storehouse storehouse);

    /**
     * 批量修改仓库
     *
     * @param storehouseList 仓库集合
     * @return 结果
     */
    int updateStorehouseBatch(List<Storehouse> storehouseList);

    /**
     * 批量删除仓库
     *
     * @param ids 需要删除的仓库主键集合
     * @return 结果
     */
    int deleteStorehouseByIds(Long[] ids);

    /**
     * 删除仓库信息
     *
     * @param id 仓库主键
     * @return 结果
     */
    int deleteStorehouseById(Long id);

    /**
     * 分页查询仓库库存列表
     *
     * @param storehouseId 仓库ID
     * @param sku          SKU搜索条件
     * @return 库存列表
     */
    List<StorehouseStock> selectStorehouseStockList(Long storehouseId, String sku);

    /**
     * 分页查询仓库表单库存列表（用于表单编辑）
     *
     * @param storehouseId 仓库ID
     * @param sku          SKU搜索条件
     * @return 库存列表
     */
    List<StorehouseStock> selectStorehouseFormStockList(Long storehouseId, String sku);

    /**
     * 智能更新仓库库存（增删改查）
     *
     * @param storehouseId 仓库ID
     * @param addList      新增记录列表
     * @param updateList   修改记录列表
     * @param deleteIds    删除记录ID列表
     * @return 结果
     */
    int smartUpdateStorehouseStock(Long storehouseId, List<StorehouseStock> addList,
                                   List<StorehouseStock> updateList, List<Long> deleteIds);

    /**
     * 批量新增库存（带自动合并逻辑）
     *
     * @param storehouseStockList 库存列表
     * @return 结果
     */
    int batchStorehouseStockWithAutoMerge(List<StorehouseStock> storehouseStockList);
}
