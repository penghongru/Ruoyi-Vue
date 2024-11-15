package com.ruoyi.storage.service.impl;

import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.storage.domain.Storehouse;
import com.ruoyi.storage.domain.StorehouseStock;
import com.ruoyi.storage.mapper.StorehouseMapper;
import com.ruoyi.storage.service.IStorehouseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 仓库Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class StorehouseServiceImpl implements IStorehouseService {
    @Resource
    private StorehouseMapper storehouseMapper;

    @Override
    public void updateStock(Long storeHouseId, List<Long> productIds) {
        StreamUtil.of(productIds)
                .forEach(productId -> {
                    storehouseMapper.updateStock(storeHouseId, productId);
                });
    }

    /**
     * 查询仓库
     *
     * @param id 仓库主键
     * @return 仓库
     */
    @Override
    public Storehouse selectStorehouseById(Long id) {
        return storehouseMapper.selectStorehouseById(id);
    }

    /**
     * 查询仓库列表
     *
     * @param storehouse 仓库
     * @return 仓库
     */
    @Override
    public List<Storehouse> selectStorehouseList(Storehouse storehouse) {
        return storehouseMapper.selectStorehouseList(storehouse);
    }

    /**
     * 新增仓库
     *
     * @param storehouse 仓库
     * @return 结果
     */
    @Transactional
    @Override
    public int insertStorehouse(Storehouse storehouse) {
        int rows = storehouseMapper.insertStorehouse(storehouse);
        insertStorehouseStock(storehouse);
        return rows;
    }

    @Transactional
    @Override
    public int insertStorehouseBatch(List<Storehouse> storehouseList) {
        return StreamUtil.of(storehouseList)
                .mapToInt(this::insertStorehouse)
                .sum();
    }

    /**
     * 修改仓库
     *
     * @param storehouse 仓库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateStorehouse(Storehouse storehouse) {
        storehouseMapper.deleteStorehouseStockByStorehouseId(storehouse.getId());
        insertStorehouseStock(storehouse);
        return storehouseMapper.updateStorehouse(storehouse);
    }

    @Transactional
    @Override
    public int updateStorehouseBatch(List<Storehouse> storehouseList) {
        return StreamUtil.of(storehouseList)
                .mapToInt(this::updateStorehouse)
                .sum();
    }

    /**
     * 批量删除仓库
     *
     * @param ids 需要删除的仓库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteStorehouseByIds(Long[] ids) {
        storehouseMapper.deleteStorehouseStockByStorehouseIds(ids);
        return storehouseMapper.deleteStorehouseByIds(ids);
    }

    /**
     * 删除仓库信息
     *
     * @param id 仓库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteStorehouseById(Long id) {
        storehouseMapper.deleteStorehouseStockByStorehouseId(id);
        return storehouseMapper.deleteStorehouseById(id);
    }

    /**
     * 新增库存信息
     *
     * @param storehouse 仓库对象
     */
    public void insertStorehouseStock(Storehouse storehouse) {
        List<StorehouseStock> storehouseStockList = storehouse.getStorehouseStockList();
        Long id = storehouse.getId();
        if (StringUtils.isNotNull(storehouseStockList)) {
            List<StorehouseStock> list = new ArrayList<StorehouseStock>();
            for (StorehouseStock storehouseStock : storehouseStockList) {
                storehouseStock.setStorehouseId(id);
                list.add(storehouseStock);
            }
            if (!list.isEmpty()) {
                storehouseMapper.batchStorehouseStock(list);
            }
        }
    }
}
