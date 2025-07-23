package com.ruoyi.storage.mapper;

import com.ruoyi.storage.domain.Storehouse;
import com.ruoyi.storage.domain.StorehouseStock;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 仓库Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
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

    /**
     * 批量删除库存
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorehouseStockByStorehouseIds(Long[] ids);

    /**
     * 批量新增库存
     *
     * @param storehouseStockList 库存列表
     * @return 结果
     */
    int batchStorehouseStock(List<StorehouseStock> storehouseStockList);


    /**
     * 通过仓库主键删除库存信息
     *
     * @param id 仓库ID
     * @return 结果
     */
    int deleteStorehouseStockByStorehouseId(Long id);

    int updateStock(@Param("storeHouseId") Long storeHouseId, @Param("productId") Long productId);

    /**
     * 批量更新库存
     *
     * @param storeHouseId 仓库ID
     * @param productIds   产品ID列表
     * @return 结果
     */
    int batchUpdateStock(@Param("storeHouseId") Long storeHouseId, @Param("productIds") List<Long> productIds);

    /**
     * 批量插入库存
     *
     * @param storeHouseId 仓库ID
     * @param productIds   产品ID列表
     * @return 结果
     */
    int batchInsertStock(@Param("storeHouseId") Long storeHouseId, @Param("productIds") List<Long> productIds);

    /**
     * 分页查询仓库库存列表
     *
     * @param storehouseId 仓库ID
     * @param sku          SKU搜索条件
     * @return 库存列表
     */
    List<StorehouseStock> selectStorehouseStockList(@Param("storehouseId") Long storehouseId, @Param("sku") String sku);

    /**
     * 分页查询仓库表单库存列表（用于表单编辑）
     *
     * @param storehouseId 仓库ID
     * @param sku          SKU搜索条件
     * @return 库存列表
     */
    List<StorehouseStock> selectStorehouseFormStockList(@Param("storehouseId") Long storehouseId, @Param("sku") String sku);

    /**
     * 批量更新库存记录
     *
     * @param list 库存记录列表
     * @return 结果
     */
    int batchUpdateStorehouseStock(List<StorehouseStock> list);

    /**
     * 批量删除库存记录
     *
     * @param ids 库存记录ID列表
     * @return 结果
     */
    int batchDeleteStorehouseStock(@Param("ids") List<Long> ids);

    /**
     * 查找可合并的库存记录
     *
     * @param stock 库存记录
     * @return 可合并的库存记录
     */
    StorehouseStock findMergeableStock(StorehouseStock stock);

    /**
     * 批量新增库存（带自动合并逻辑）
     *
     * @param storehouseStockList 库存列表
     * @return 结果
     */
    int batchStorehouseStockWithAutoMerge(List<StorehouseStock> storehouseStockList);

    /**
     * 更新库存记录的数量（用于合并）
     *
     * @param id         库存记录ID
     * @param addCount   要增加的数量
     * @param remark     备注
     * @param updateBy   更新人
     * @param updateTime 更新时间
     * @return 结果
     */
    int updateStorehouseStockCount(@Param("id") Long id, @Param("addCount") Double addCount,
                                   @Param("remark") String remark, @Param("updateBy") String updateBy,
                                   @Param("updateTime") java.util.Date updateTime);
}
