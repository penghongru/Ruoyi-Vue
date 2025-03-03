package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.StorehouseProductMapper;
import com.ruoyi.storage.domain.StorehouseProduct;
import com.ruoyi.storage.service.IStorehouseProductService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 库存管理Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class StorehouseProductServiceImpl implements IStorehouseProductService {
    @Resource
    private StorehouseProductMapper storehouseProductMapper;

    /**
     * 查询库存管理
     *
     * @param id 库存管理主键
     * @return 库存管理
     */
    @Override
    public StorehouseProduct selectStorehouseProductById(Long id) {
        return storehouseProductMapper.selectStorehouseProductById(id);
    }

    /**
     * 查询库存管理列表
     *
     * @param storehouseProduct 库存管理
     * @return 库存管理
     */
    @Override
    public List<StorehouseProduct> selectStorehouseProductList(StorehouseProduct storehouseProduct) {
        return storehouseProductMapper.selectStorehouseProductList(storehouseProduct);
    }

    /**
     * 新增库存管理
     *
     * @param storehouseProduct 库存管理
     * @return 结果
     */
    @Override
    public int insertStorehouseProduct(StorehouseProduct storehouseProduct) {
        return storehouseProductMapper.insertStorehouseProduct(storehouseProduct);
    }

    @Transactional
    @Override
    public int insertStorehouseProductBatch(List<StorehouseProduct> storehouseProductList) {
        return StreamUtil.of(storehouseProductList)
                .mapToInt(this::insertStorehouseProduct)
                .sum();
    }

    /**
     * 修改库存管理
     *
     * @param storehouseProduct 库存管理
     * @return 结果
     */
    @Override
    public int updateStorehouseProduct(StorehouseProduct storehouseProduct) {
        return storehouseProductMapper.updateStorehouseProduct(storehouseProduct);
    }

    @Transactional
    @Override
    public int updateStorehouseProductBatch(List<StorehouseProduct> storehouseProductList) {
        return StreamUtil.of(storehouseProductList)
                .mapToInt(this::updateStorehouseProduct)
                .sum();
    }

    /**
     * 批量删除库存管理
     *
     * @param ids 需要删除的库存管理主键
     * @return 结果
     */
    @Override
    public int deleteStorehouseProductByIds(Long[] ids) {
        return storehouseProductMapper.deleteStorehouseProductByIds(ids);
    }

    /**
     * 删除库存管理信息
     *
     * @param id 库存管理主键
     * @return 结果
     */
    @Override
    public int deleteStorehouseProductById(Long id) {
        return storehouseProductMapper.deleteStorehouseProductById(id);
    }
}
