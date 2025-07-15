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
import java.util.stream.Collectors;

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
    @Transactional
    public void updateStock(Long storeHouseId, List<Long> productIds) {
        if (productIds == null || productIds.isEmpty()) {
            return;
        }

        // 去重，避免重复更新
        List<Long> distinctProductIds = productIds.stream()
                .distinct()
                .collect(Collectors.toList());

        // 分批处理，每批最多100个产品
        int batchSize = 100;
        for (int i = 0; i < distinctProductIds.size(); i += batchSize) {
            List<Long> batch = distinctProductIds.subList(
                    i, Math.min(i + batchSize, distinctProductIds.size())
            );

            // 使用批量更新方法
            if (!batch.isEmpty()) {
                storehouseMapper.batchUpdateStock(storeHouseId, batch);
            }
        }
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
     * 查询仓库基本信息（不包含产品列表）
     *
     * @param id 仓库主键
     * @return 仓库基本信息
     */
    @Override
    public Storehouse selectStorehouseBasicInfoById(Long id) {
        return storehouseMapper.selectStorehouseBasicInfoById(id);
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
     * 修改仓库 - 使用智能更新逻辑
     *
     * @param storehouse 仓库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateStorehouse(Storehouse storehouse) {
        // 更新仓库基本信息
        int result = storehouseMapper.updateStorehouse(storehouse);

        // 如果有库存数据变更，使用智能更新
        List<StorehouseStock> storehouseStockList = storehouse.getStorehouseStockList();
        if (storehouseStockList != null && !storehouseStockList.isEmpty()) {
            // 这里可以实现更复杂的逻辑来区分新增、修改、删除
            // 目前简化处理：如果有ID则是更新，没有ID则是新增
            List<StorehouseStock> addList = new ArrayList<>();
            List<StorehouseStock> updateList = new ArrayList<>();

            for (StorehouseStock stock : storehouseStockList) {
                if (stock.getId() == null) {
                    addList.add(stock);
                } else {
                    updateList.add(stock);
                }
            }

            smartUpdateStorehouseStock(storehouse.getId(), addList, updateList, null);
        }

        return result;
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

    @Override
    public List<StorehouseStock> selectStorehouseStockList(Long storehouseId, String sku) {
        return storehouseMapper.selectStorehouseStockList(storehouseId, sku);
    }

    @Override
    public List<StorehouseStock> selectStorehouseFormStockList(Long storehouseId, String sku) {
        return storehouseMapper.selectStorehouseFormStockList(storehouseId, sku);
    }

    @Override
    @Transactional
    public int smartUpdateStorehouseStock(Long storehouseId, List<StorehouseStock> addList,
                                          List<StorehouseStock> updateList, List<Long> deleteIds) {
        int result = 0;

        // 删除操作
        if (deleteIds != null && !deleteIds.isEmpty()) {
            result += storehouseMapper.batchDeleteStorehouseStock(deleteIds);
        }

        // 更新操作
        if (updateList != null && !updateList.isEmpty()) {
            // 确保每个记录都有仓库ID
            updateList.forEach(item -> {
                if (item.getStorehouseId() == null) {
                    item.setStorehouseId(storehouseId);
                }
            });
            result += storehouseMapper.batchUpdateStorehouseStock(updateList);
        }

        // 新增操作
        if (addList != null && !addList.isEmpty()) {
            // 确保每个记录都有仓库ID
            addList.forEach(item -> {
                if (item.getStorehouseId() == null) {
                    item.setStorehouseId(storehouseId);
                }
            });
            result += storehouseMapper.batchStorehouseStock(addList);
        }

        return result;
    }
}
