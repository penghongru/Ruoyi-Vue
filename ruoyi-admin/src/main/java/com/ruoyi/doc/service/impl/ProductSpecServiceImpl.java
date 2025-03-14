package com.ruoyi.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.doc.mapper.ProductSpecMapper;
import com.ruoyi.doc.domain.ProductSpec;
import com.ruoyi.doc.domain.wrapper.ProductSpecWrapper;
import com.ruoyi.doc.service.IProductSpecService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 产品规格管理Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Service
public class ProductSpecServiceImpl extends BaseService<ProductSpecWrapper> implements IProductSpecService {
    @Resource
    private ProductSpecMapper productSpecMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        ProductSpec query = new ProductSpec();
        query.setCode(code);
        return Optional.of(query)
                .map(productSpecMapper::selectProductSpecList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ProductSpecWrapper wrapper(ProductSpec productSpec) {
        ProductSpecWrapper wrapper = new ProductSpecWrapper(productSpec);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ProductSpecWrapper wrapper, ServiceFunction<ProductSpecWrapper> function) {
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
     * 查询产品规格管理
     *
     * @param id 产品规格管理主键
     * @return 产品规格管理
     */
    @Override
    public ProductSpecWrapper selectProductSpecById(Long id) {
        return this.wrapper(productSpecMapper.selectProductSpecById(id));
    }

    /**
     * 查询产品规格管理列表
     *
     * @param productSpec 产品规格管理
     * @return 产品规格管理
     */
    @Override
    public List<ProductSpec> selectProductSpecList(ProductSpec productSpec) {
        return productSpecMapper.selectProductSpecList(productSpec);
    }

    /**
     * 新增产品规格管理
     *
     * @param productSpec 产品规格管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductSpec(ProductSpecWrapper productSpec) {
        productSpec.setTenantId(getTenantId());
        return this.addRel(productSpec, productSpecMapper::insertProductSpec);
    }

    @Transactional
    @Override
    public int insertProductSpecBatch(List<ProductSpecWrapper> productSpecList) {
        return StreamUtil.of(productSpecList)
                .mapToInt(this::insertProductSpec)
                .sum();
    }

    /**
     * 修改产品规格管理
     *
     * @param productSpec 产品规格管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductSpec(ProductSpecWrapper productSpec) {
        this.deleteRel(productSpec.getId());
        productSpec.setVersion(productSpec.getVersion() + 1);
        return checkVersion(this.addRel(productSpec, productSpecMapper::updateProductSpec));
    }

    /**
     * 修改产品规格管理 不包含子表数据
     *
     * @param productSpec 产品规格管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductSpecOrigin(ProductSpecWrapper productSpec) {
        productSpec.setVersion(productSpec.getVersion() + 1);
        return checkVersion(productSpecMapper.updateProductSpec(productSpec));
    }

    @Transactional
    @Override
    public int updateProductSpecBatch(List<ProductSpecWrapper> productSpecList) {
        return StreamUtil.of(productSpecList)
                .mapToInt(this::updateProductSpec)
                .sum();
    }

    /**
     * 批量删除产品规格管理 - (逻辑删除)
     *
     * @param ids 需要删除的产品规格管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductSpecByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productSpecMapper.deleteProductSpecByIds(ids);
    }

    /**
     * 批量删除产品规格管理 - (物理删除)
     *
     * @param ids 需要删除的产品规格管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductSpecByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productSpecMapper.deleteProductSpecByIdsReal(ids);
    }

    /**
     * 删除产品规格管理信息 - (逻辑删除)
     *
     * @param id 产品规格管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductSpecById(Long id) {
        this.deleteRel(id);
        return productSpecMapper.deleteProductSpecById(id);
    }

    /**
     * 删除产品规格管理信息 - (物理删除)
     *
     * @param id 产品规格管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductSpecByIdReal(Long id) {
        this.deleteRel(id);
        return productSpecMapper.deleteProductSpecByIdReal(id);
    }
}
