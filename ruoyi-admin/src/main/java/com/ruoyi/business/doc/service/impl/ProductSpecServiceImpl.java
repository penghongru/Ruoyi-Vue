package com.ruoyi.business.doc.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.doc.mapper.ProductSpecMapper;
import com.ruoyi.business.doc.domain.ProductSpec;
import com.ruoyi.business.doc.service.IProductSpecService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 产品规格Service业务层处理
 *
 * @author hongru
 * @date 2024-09-06
 */
@Service
public class ProductSpecServiceImpl implements IProductSpecService {
    @Resource
    private ProductSpecMapper productSpecMapper;

    /**
     * 查询产品规格
     *
     * @param id 产品规格主键
     * @return 产品规格
     */
    @Override
    public ProductSpec selectProductSpecById(Long id) {
        return productSpecMapper.selectProductSpecById(id);
    }

    /**
     * 查询产品规格列表
     *
     * @param productSpec 产品规格
     * @return 产品规格
     */
    @Override
    public List<ProductSpec> selectProductSpecList(ProductSpec productSpec) {
        return productSpecMapper.selectProductSpecList(productSpec);
    }

    /**
     * 新增产品规格
     *
     * @param productSpec 产品规格
     * @return 结果
     */
    @Override
    public int insertProductSpec(ProductSpec productSpec) {
        return productSpecMapper.insertProductSpec(productSpec);
    }

    @Transactional
    @Override
    public int insertProductSpecBatch(List<ProductSpec> productSpecList) {
        return StreamUtil.of(productSpecList)
                .mapToInt(this::insertProductSpec)
                .sum();
    }

    /**
     * 修改产品规格
     *
     * @param productSpec 产品规格
     * @return 结果
     */
    @Override
    public int updateProductSpec(ProductSpec productSpec) {
        return productSpecMapper.updateProductSpec(productSpec);
    }

    @Transactional
    @Override
    public int updateProductSpecBatch(List<ProductSpec> productSpecList) {
        return StreamUtil.of(productSpecList)
                .mapToInt(this::updateProductSpec)
                .sum();
    }

    /**
     * 批量删除产品规格
     *
     * @param ids 需要删除的产品规格主键
     * @return 结果
     */
    @Override
    public int deleteProductSpecByIds(Long[] ids) {
        return productSpecMapper.deleteProductSpecByIds(ids);
    }

    /**
     * 删除产品规格信息
     *
     * @param id 产品规格主键
     * @return 结果
     */
    @Override
    public int deleteProductSpecById(Long id) {
        return productSpecMapper.deleteProductSpecById(id);
    }
}
