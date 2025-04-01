package com.ruoyi.stock.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.stock.mapper.InventoryStockMapper;
import com.ruoyi.stock.domain.InventoryStock;
import com.ruoyi.stock.domain.wrapper.InventoryStockWrapper;
import com.ruoyi.stock.service.IInventoryStockService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 现货库存Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class InventoryStockServiceImpl extends BaseService<InventoryStockWrapper> implements IInventoryStockService {
    @Resource
    private InventoryStockMapper inventoryStockMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        InventoryStock query = new InventoryStock();
        query.setCode(code);
        return Optional.of(query)
                .map(inventoryStockMapper::selectInventoryStockList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public InventoryStockWrapper wrapper(InventoryStock inventoryStock) {
        InventoryStockWrapper wrapper = new InventoryStockWrapper(inventoryStock);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(InventoryStockWrapper wrapper, ServiceFunction<InventoryStockWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
    }

    /**
     * 查询现货库存
     *
     * @param id 现货库存主键
     * @return 现货库存
     */
    @Override
    public InventoryStockWrapper selectInventoryStockById(Long id) {
        return this.wrapper(inventoryStockMapper.selectInventoryStockById(id));
    }

    /**
     * 查询现货库存列表
     *
     * @param inventoryStock 现货库存
     * @return 现货库存
     */
    @Override
    public List<InventoryStock> selectInventoryStockList(InventoryStock inventoryStock) {
        return inventoryStockMapper.selectInventoryStockList(inventoryStock);
    }

    /**
     * 新增现货库存
     *
     * @param inventoryStock 现货库存
     * @return 结果
     */
    @Transactional
    @Override
    public int insertInventoryStock(InventoryStockWrapper inventoryStock) {
        inventoryStock.setTenantId(getTenantId());
        return this.addRel(inventoryStock, inventoryStockMapper::insertInventoryStock);
    }

    @Transactional
    @Override
    public int insertInventoryStockBatch(List<InventoryStockWrapper> inventoryStockList) {
        return StreamUtil.of(inventoryStockList)
                .mapToInt(this::insertInventoryStock)
                .sum();
    }

    /**
     * 修改现货库存
     *
     * @param inventoryStock 现货库存
     * @return 结果
     */
    @Transactional
    @Override
    public int updateInventoryStock(InventoryStockWrapper inventoryStock) {
        this.deleteRel(inventoryStock.getId());
        inventoryStock.setVersion(inventoryStock.getVersion() + 1);
        return checkVersion(this.addRel(inventoryStock, inventoryStockMapper::updateInventoryStock));
    }

    /**
     * 修改现货库存 不包含子表数据
     *
     * @param inventoryStock 现货库存
     * @return 结果
     */
    @Transactional
    @Override
    public int updateInventoryStockOrigin(InventoryStockWrapper inventoryStock) {
        inventoryStock.setVersion(inventoryStock.getVersion() + 1);
        return checkVersion(inventoryStockMapper.updateInventoryStock(inventoryStock));
    }

    @Transactional
    @Override
    public int updateInventoryStockBatch(List<InventoryStockWrapper> inventoryStockList) {
        return StreamUtil.of(inventoryStockList)
                .mapToInt(this::updateInventoryStock)
                .sum();
    }

    /**
     * 批量删除现货库存 - (逻辑删除)
     *
     * @param ids 需要删除的现货库存主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteInventoryStockByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return inventoryStockMapper.deleteInventoryStockByIds(ids);
    }

    /**
     * 批量删除现货库存 - (物理删除)
     *
     * @param ids 需要删除的现货库存主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteInventoryStockByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return inventoryStockMapper.deleteInventoryStockByIdsReal(ids);
    }

    /**
     * 删除现货库存信息 - (逻辑删除)
     *
     * @param id 现货库存主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteInventoryStockById(Long id) {
        this.deleteRel(id);
        return inventoryStockMapper.deleteInventoryStockById(id);
    }

    /**
     * 删除现货库存信息 - (物理删除)
     *
     * @param id 现货库存主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteInventoryStockByIdReal(Long id) {
        this.deleteRel(id);
        return inventoryStockMapper.deleteInventoryStockByIdReal(id);
    }
}
