package com.ruoyi.production.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.production.mapper.ProductionRecordMapper;
import com.ruoyi.production.domain.ProductionRecord;
import com.ruoyi.production.domain.wrapper.ProductionRecordWrapper;
import com.ruoyi.production.service.IProductionRecordService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 生产记录Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class ProductionRecordServiceImpl extends BaseService<ProductionRecordWrapper> implements IProductionRecordService {
    @Resource
    private ProductionRecordMapper productionRecordMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        ProductionRecord query = new ProductionRecord();
        query.setCode(code);
        return Optional.of(query)
                .map(productionRecordMapper::selectProductionRecordList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ProductionRecordWrapper wrapper(ProductionRecord productionRecord) {
        ProductionRecordWrapper wrapper = new ProductionRecordWrapper(productionRecord);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ProductionRecordWrapper wrapper, ServiceFunction<ProductionRecordWrapper> function) {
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
     * 查询生产记录
     *
     * @param id 生产记录主键
     * @return 生产记录
     */
    @Override
    public ProductionRecordWrapper selectProductionRecordById(Long id) {
        return this.wrapper(productionRecordMapper.selectProductionRecordById(id));
    }

    /**
     * 查询生产记录列表
     *
     * @param productionRecord 生产记录
     * @return 生产记录
     */
    @Override
    public List<ProductionRecord> selectProductionRecordList(ProductionRecord productionRecord) {
        return productionRecordMapper.selectProductionRecordList(productionRecord);
    }

    /**
     * 新增生产记录
     *
     * @param productionRecord 生产记录
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionRecord(ProductionRecordWrapper productionRecord) {
        productionRecord.setTenantId(getTenantId());
        return this.addRel(productionRecord, productionRecordMapper::insertProductionRecord);
    }

    @Transactional
    @Override
    public int insertProductionRecordBatch(List<ProductionRecordWrapper> productionRecordList) {
        return StreamUtil.of(productionRecordList)
                .mapToInt(this::insertProductionRecord)
                .sum();
    }

    /**
     * 修改生产记录
     *
     * @param productionRecord 生产记录
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionRecord(ProductionRecordWrapper productionRecord) {
        this.deleteRel(productionRecord.getId());
        productionRecord.setVersion(productionRecord.getVersion() + 1);
        return checkVersion(this.addRel(productionRecord, productionRecordMapper::updateProductionRecord));
    }

    /**
     * 修改生产记录 不包含子表数据
     *
     * @param productionRecord 生产记录
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionRecordOrigin(ProductionRecordWrapper productionRecord) {
        productionRecord.setVersion(productionRecord.getVersion() + 1);
        return checkVersion(productionRecordMapper.updateProductionRecord(productionRecord));
    }

    @Transactional
    @Override
    public int updateProductionRecordBatch(List<ProductionRecordWrapper> productionRecordList) {
        return StreamUtil.of(productionRecordList)
                .mapToInt(this::updateProductionRecord)
                .sum();
    }

    /**
     * 批量删除生产记录 - (逻辑删除)
     *
     * @param ids 需要删除的生产记录主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionRecordByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productionRecordMapper.deleteProductionRecordByIds(ids);
    }

    /**
     * 批量删除生产记录 - (物理删除)
     *
     * @param ids 需要删除的生产记录主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionRecordByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productionRecordMapper.deleteProductionRecordByIdsReal(ids);
    }

    /**
     * 删除生产记录信息 - (逻辑删除)
     *
     * @param id 生产记录主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionRecordById(Long id) {
        this.deleteRel(id);
        return productionRecordMapper.deleteProductionRecordById(id);
    }

    /**
     * 删除生产记录信息 - (物理删除)
     *
     * @param id 生产记录主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionRecordByIdReal(Long id) {
        this.deleteRel(id);
        return productionRecordMapper.deleteProductionRecordByIdReal(id);
    }
}
