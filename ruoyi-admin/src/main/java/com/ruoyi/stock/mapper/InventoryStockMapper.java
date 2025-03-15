package com.ruoyi.stock.mapper;

import java.util.List;

import com.ruoyi.stock.domain.InventoryStock;

/**
 * 现货库存Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface InventoryStockMapper {
    /**
     * 查询现货库存
     *
     * @param id 现货库存主键
     * @return 现货库存
     */
    InventoryStock selectInventoryStockById(Long id);

    /**
     * 查询现货库存列表
     *
     * @param inventoryStock 现货库存
     * @return 现货库存集合
     */
    List<InventoryStock> selectInventoryStockList(InventoryStock inventoryStock);

    /**
     * 新增现货库存
     *
     * @param inventoryStock 现货库存
     * @return 结果
     */
    int insertInventoryStock(InventoryStock inventoryStock);

    /**
     * 修改现货库存
     *
     * @param inventoryStock 现货库存
     * @return 结果
     */
    int updateInventoryStock(InventoryStock inventoryStock);

    /**
     * 删除现货库存 - (逻辑删除)
     *
     * @param id 现货库存主键
     * @return 结果
     */
    int deleteInventoryStockById(Long id);

    /**
     * 删除现货库存 - (物理删除)
     *
     * @param id 现货库存主键
     * @return 结果
     */
    int deleteInventoryStockByIdReal(Long id);

    /**
     * 批量删除现货库存 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteInventoryStockByIds(Long[] ids);

    /**
     * 批量删除现货库存 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteInventoryStockByIdsReal(Long[] ids);
}
