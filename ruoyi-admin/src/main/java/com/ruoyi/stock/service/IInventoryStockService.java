package com.ruoyi.stock.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.stock.domain.InventoryStock;
import com.ruoyi.stock.domain.wrapper.InventoryStockWrapper;

/**
 * 现货库存Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface IInventoryStockService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取现货库存包装数据
     *
     * @return
     */
    InventoryStockWrapper wrapper(InventoryStock inventoryStock);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(InventoryStockWrapper wrapper, ServiceFunction<InventoryStockWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询现货库存
     *
     * @param id 现货库存主键
     * @return 现货库存
     */
    InventoryStockWrapper selectInventoryStockById(Long id);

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
    int insertInventoryStock(InventoryStockWrapper inventoryStock);

    /**
     * 批量新增现货库存
     *
     * @param inventoryStockList 现货库存集合
     * @return 结果
     */
    int insertInventoryStockBatch(List<InventoryStockWrapper> inventoryStockList);

    /**
     * 修改现货库存
     *
     * @param inventoryStock 现货库存
     * @return 结果
     */
    int updateInventoryStock(InventoryStockWrapper inventoryStock);

    /**
     * 修改现货库存 不包含子表数据
     *
     * @param inventoryStock 现货库存
     * @return 结果
     */
    int updateInventoryStockOrigin(InventoryStockWrapper inventoryStock);

    /**
     * 批量修改现货库存
     *
     * @param inventoryStockList 现货库存集合
     * @return 结果
     */
    int updateInventoryStockBatch(List<InventoryStockWrapper> inventoryStockList);

    /**
     * 批量删除现货库存 - (逻辑删除)
     *
     * @param ids 需要删除的现货库存主键集合
     * @return 结果
     */
    int deleteInventoryStockByIds(Long[] ids);

    /**
     * 批量删除现货库存 - (物理删除)
     *
     * @param ids 需要删除的现货库存主键集合
     * @return 结果
     */
    int deleteInventoryStockByIdsReal(Long[] ids);

    /**
     * 删除现货库存信息 - (逻辑删除)
     *
     * @param id 现货库存主键
     * @return 结果
     */
    int deleteInventoryStockById(Long id);

    /**
     * 删除现货库存信息 - (物理删除)
     *
     * @param id 现货库存主键
     * @return 结果
     */
    int deleteInventoryStockByIdReal(Long id);
}
