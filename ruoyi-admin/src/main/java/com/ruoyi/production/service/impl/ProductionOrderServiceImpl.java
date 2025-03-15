package com.ruoyi.production.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.production.mapper.ProductionOrderMapper;
import com.ruoyi.production.domain.ProductionOrder;
import com.ruoyi.production.domain.wrapper.ProductionOrderWrapper;
import com.ruoyi.production.service.IProductionOrderService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 生产单Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class ProductionOrderServiceImpl extends BaseService<ProductionOrderWrapper> implements IProductionOrderService {
    @Resource
    private ProductionOrderMapper productionOrderMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        ProductionOrder query = new ProductionOrder();
        query.setCode(code);
        return Optional.of(query)
                .map(productionOrderMapper::selectProductionOrderList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ProductionOrderWrapper wrapper(ProductionOrder productionOrder) {
        ProductionOrderWrapper wrapper = new ProductionOrderWrapper(productionOrder);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ProductionOrderWrapper wrapper, ServiceFunction<ProductionOrderWrapper> function) {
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
     * 查询生产单
     *
     * @param id 生产单主键
     * @return 生产单
     */
    @Override
    public ProductionOrderWrapper selectProductionOrderById(Long id) {
        return this.wrapper(productionOrderMapper.selectProductionOrderById(id));
    }

    /**
     * 查询生产单列表
     *
     * @param productionOrder 生产单
     * @return 生产单
     */
    @Override
    public List<ProductionOrder> selectProductionOrderList(ProductionOrder productionOrder) {
        return productionOrderMapper.selectProductionOrderList(productionOrder);
    }

    /**
     * 新增生产单
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionOrder(ProductionOrderWrapper productionOrder) {
        productionOrder.setTenantId(getTenantId());
        return this.addRel(productionOrder, productionOrderMapper::insertProductionOrder);
    }

    @Transactional
    @Override
    public int insertProductionOrderBatch(List<ProductionOrderWrapper> productionOrderList) {
        return StreamUtil.of(productionOrderList)
                .mapToInt(this::insertProductionOrder)
                .sum();
    }

    /**
     * 修改生产单
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionOrder(ProductionOrderWrapper productionOrder) {
        this.deleteRel(productionOrder.getId());
        productionOrder.setVersion(productionOrder.getVersion() + 1);
        return checkVersion(this.addRel(productionOrder, productionOrderMapper::updateProductionOrder));
    }

    /**
     * 修改生产单 不包含子表数据
     *
     * @param productionOrder 生产单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionOrderOrigin(ProductionOrderWrapper productionOrder) {
        productionOrder.setVersion(productionOrder.getVersion() + 1);
        return checkVersion(productionOrderMapper.updateProductionOrder(productionOrder));
    }

    @Transactional
    @Override
    public int updateProductionOrderBatch(List<ProductionOrderWrapper> productionOrderList) {
        return StreamUtil.of(productionOrderList)
                .mapToInt(this::updateProductionOrder)
                .sum();
    }

    /**
     * 批量删除生产单 - (逻辑删除)
     *
     * @param ids 需要删除的生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productionOrderMapper.deleteProductionOrderByIds(ids);
    }

    /**
     * 批量删除生产单 - (物理删除)
     *
     * @param ids 需要删除的生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productionOrderMapper.deleteProductionOrderByIdsReal(ids);
    }

    /**
     * 删除生产单信息 - (逻辑删除)
     *
     * @param id 生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderById(Long id) {
        this.deleteRel(id);
        return productionOrderMapper.deleteProductionOrderById(id);
    }

    /**
     * 删除生产单信息 - (物理删除)
     *
     * @param id 生产单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionOrderByIdReal(Long id) {
        this.deleteRel(id);
        return productionOrderMapper.deleteProductionOrderByIdReal(id);
    }
}
