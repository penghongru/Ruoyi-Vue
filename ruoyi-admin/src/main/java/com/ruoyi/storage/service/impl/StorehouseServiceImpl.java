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
import java.util.*;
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

            // 使用批量更新和插入方法
            if (!batch.isEmpty()) {
                // 先更新已存在的记录
                storehouseMapper.batchUpdateStock(storeHouseId, batch);
                // 再插入不存在的记录
                storehouseMapper.batchInsertStock(storeHouseId, batch);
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
     * 新增库存信息（使用自动合并逻辑）
     *
     * @param storehouse 仓库对象
     */
    @Transactional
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
                // 使用自动合并逻辑
                batchStorehouseStockWithAutoMerge(list);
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

        // 新增操作（使用自动合并逻辑）
        if (addList != null && !addList.isEmpty()) {
            // 确保每个记录都有仓库ID
            addList.forEach(item -> {
                if (item.getStorehouseId() == null) {
                    item.setStorehouseId(storehouseId);
                }
            });
            result += batchStorehouseStockWithAutoMerge(addList);
        }

        return result;
    }

    @Override
    @Transactional
    public int batchStorehouseStockWithAutoMerge(List<StorehouseStock> storehouseStockList) {
        if (storehouseStockList == null || storehouseStockList.isEmpty()) {
            return 0;
        }

        int result = 0;

        // 第一步：在内存中预合并相同分组条件的记录
        Map<String, StorehouseStock> mergedStockMap = premergeStockInMemory(storehouseStockList);

        List<StorehouseStock> toInsertList = new ArrayList<>();

        // 第二步：对预合并后的记录进行数据库合并检查
        for (StorehouseStock mergedStock : mergedStockMap.values()) {
            // 查找可合并的记录
            StorehouseStock existingStock = storehouseMapper.findMergeableStock(mergedStock);

            if (existingStock != null) {
                // 存在可合并的记录，更新数量
                Double addCount = mergedStock.getCount() != null ? mergedStock.getCount() : 0.0;
                String remark = StringUtils.isNotEmpty(mergedStock.getRemark()) ? mergedStock.getRemark() : null;

                result += storehouseMapper.updateStorehouseStockCount(
                        existingStock.getId(),
                        addCount,
                        remark,
                        mergedStock.getUpdateBy(),
                        new Date()
                );
            } else {
                // 不存在可合并的记录，添加到新增列表
                toInsertList.add(mergedStock);
            }
        }

        // 批量新增不需要合并的记录
        if (!toInsertList.isEmpty()) {
            result += storehouseMapper.batchStorehouseStock(toInsertList);
        }

        return result;
    }

    /**
     * 在内存中预合并相同分组条件的库存记录
     *
     * @param storehouseStockList 原始库存记录列表
     * @return 预合并后的库存记录Map，key为合并键，value为合并后的记录
     */
    private Map<String, StorehouseStock> premergeStockInMemory(List<StorehouseStock> storehouseStockList) {
        Map<String, StorehouseStock> mergedStockMap = new LinkedHashMap<>();

        for (StorehouseStock stock : storehouseStockList) {
            String mergeKey = generateMergeKey(stock);

            if (mergedStockMap.containsKey(mergeKey)) {
                // 存在相同分组条件的记录，合并数量
                StorehouseStock existingMerged = mergedStockMap.get(mergeKey);
                Double existingCount = existingMerged.getCount() != null ? existingMerged.getCount() : 0.0;
                Double newCount = stock.getCount() != null ? stock.getCount() : 0.0;
                existingMerged.setCount(existingCount + newCount);

                // 合并备注信息
                String existingRemark = existingMerged.getRemark();
                String newRemark = stock.getRemark();
                if (StringUtils.isNotEmpty(newRemark)) {
                    if (StringUtils.isNotEmpty(existingRemark)) {
                        existingMerged.setRemark(existingRemark + "; " + newRemark);
                    } else {
                        existingMerged.setRemark(newRemark);
                    }
                }
            } else {
                // 新的分组条件，直接添加
                mergedStockMap.put(mergeKey, stock);
            }
        }

        return mergedStockMap;
    }

    /**
     * 生成库存记录的合并键
     * 基于以下字段：storehouse_id, product_id, store_sku, sku, product_no, unit_price, year, type_id, type_name, category_name, img
     *
     * @param stock 库存记录
     * @return 合并键
     */
    private String generateMergeKey(StorehouseStock stock) {
        return String.join("|",
                String.valueOf(stock.getStorehouseId() != null ? stock.getStorehouseId() : 0),
                String.valueOf(stock.getProductId() != null ? stock.getProductId() : 0),
                stock.getStoreSku() != null ? stock.getStoreSku() : "",
                stock.getSku() != null ? stock.getSku() : "",
                stock.getProductNo() != null ? stock.getProductNo() : "",
                String.valueOf(stock.getUnitPrice() != null ? stock.getUnitPrice() : 0.0),
                stock.getYear() != null ? stock.getYear() : "",
                String.valueOf(stock.getTypeId() != null ? stock.getTypeId() : 0),
                stock.getTypeName() != null ? stock.getTypeName() : "",
                stock.getCategoryName() != null ? stock.getCategoryName() : "",
                stock.getImg() != null ? stock.getImg() : ""
        );
    }
}
