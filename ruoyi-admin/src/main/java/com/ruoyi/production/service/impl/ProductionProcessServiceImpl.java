package com.ruoyi.production.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.production.mapper.ProductionProcessMapper;
import com.ruoyi.production.domain.ProductionProcess;
import com.ruoyi.production.domain.wrapper.ProductionProcessWrapper;
import com.ruoyi.production.service.IProductionProcessService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 生产工序Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class ProductionProcessServiceImpl extends BaseService<ProductionProcessWrapper> implements IProductionProcessService {
    @Resource
    private ProductionProcessMapper productionProcessMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        ProductionProcess query = new ProductionProcess();
        query.setCode(code);
        return Optional.of(query)
                .map(productionProcessMapper::selectProductionProcessList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ProductionProcessWrapper wrapper(ProductionProcess productionProcess) {
        ProductionProcessWrapper wrapper = new ProductionProcessWrapper(productionProcess);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ProductionProcessWrapper wrapper, ServiceFunction<ProductionProcessWrapper> function) {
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
     * 查询生产工序
     *
     * @param id 生产工序主键
     * @return 生产工序
     */
    @Override
    public ProductionProcessWrapper selectProductionProcessById(Long id) {
        return this.wrapper(productionProcessMapper.selectProductionProcessById(id));
    }

    /**
     * 查询生产工序列表
     *
     * @param productionProcess 生产工序
     * @return 生产工序
     */
    @Override
    public List<ProductionProcess> selectProductionProcessList(ProductionProcess productionProcess) {
        return productionProcessMapper.selectProductionProcessList(productionProcess);
    }

    /**
     * 新增生产工序
     *
     * @param productionProcess 生产工序
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionProcess(ProductionProcessWrapper productionProcess) {
        productionProcess.setTenantId(getTenantId());
        return this.addRel(productionProcess, productionProcessMapper::insertProductionProcess);
    }

    @Transactional
    @Override
    public int insertProductionProcessBatch(List<ProductionProcessWrapper> productionProcessList) {
        return StreamUtil.of(productionProcessList)
                .mapToInt(this::insertProductionProcess)
                .sum();
    }

    /**
     * 修改生产工序
     *
     * @param productionProcess 生产工序
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionProcess(ProductionProcessWrapper productionProcess) {
        this.deleteRel(productionProcess.getId());
        productionProcess.setVersion(productionProcess.getVersion() + 1);
        return checkVersion(this.addRel(productionProcess, productionProcessMapper::updateProductionProcess));
    }

    /**
     * 修改生产工序 不包含子表数据
     *
     * @param productionProcess 生产工序
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionProcessOrigin(ProductionProcessWrapper productionProcess) {
        productionProcess.setVersion(productionProcess.getVersion() + 1);
        return checkVersion(productionProcessMapper.updateProductionProcess(productionProcess));
    }

    @Transactional
    @Override
    public int updateProductionProcessBatch(List<ProductionProcessWrapper> productionProcessList) {
        return StreamUtil.of(productionProcessList)
                .mapToInt(this::updateProductionProcess)
                .sum();
    }

    /**
     * 批量删除生产工序 - (逻辑删除)
     *
     * @param ids 需要删除的生产工序主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionProcessByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productionProcessMapper.deleteProductionProcessByIds(ids);
    }

    /**
     * 批量删除生产工序 - (物理删除)
     *
     * @param ids 需要删除的生产工序主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionProcessByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productionProcessMapper.deleteProductionProcessByIdsReal(ids);
    }

    /**
     * 删除生产工序信息 - (逻辑删除)
     *
     * @param id 生产工序主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionProcessById(Long id) {
        this.deleteRel(id);
        return productionProcessMapper.deleteProductionProcessById(id);
    }

    /**
     * 删除生产工序信息 - (物理删除)
     *
     * @param id 生产工序主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionProcessByIdReal(Long id) {
        this.deleteRel(id);
        return productionProcessMapper.deleteProductionProcessByIdReal(id);
    }
}
