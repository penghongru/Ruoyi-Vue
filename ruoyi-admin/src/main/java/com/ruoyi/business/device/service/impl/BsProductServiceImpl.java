package com.ruoyi.business.device.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.device.mapper.BsProductMapper;
import com.ruoyi.business.device.domain.BsProduct;
import com.ruoyi.business.device.service.IBsProductService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 产品Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsProductServiceImpl implements IBsProductService {
    @Resource
    private BsProductMapper bsProductMapper;

    /**
     * 查询产品
     *
     * @param id 产品主键
     * @return 产品
     */
    @Override
    public BsProduct selectBsProductById(Long id) {
        return bsProductMapper.selectBsProductById(id);
    }

    /**
     * 查询产品列表
     *
     * @param bsProduct 产品
     * @return 产品
     */
    @Override
    public List<BsProduct> selectBsProductList(BsProduct bsProduct) {
        return bsProductMapper.selectBsProductList(bsProduct);
    }

    /**
     * 新增产品
     *
     * @param bsProduct 产品
     * @return 结果
     */
    @Override
    public int insertBsProduct(BsProduct bsProduct) {
        return bsProductMapper.insertBsProduct(bsProduct);
    }

    @Transactional
    @Override
    public int insertBsProductBatch(List<BsProduct> bsProductList) {
        return StreamUtil.of(bsProductList)
                .mapToInt(this::insertBsProduct)
                .sum();
    }

    /**
     * 修改产品
     *
     * @param bsProduct 产品
     * @return 结果
     */
    @Override
    public int updateBsProduct(BsProduct bsProduct) {
        return bsProductMapper.updateBsProduct(bsProduct);
    }

    @Transactional
    @Override
    public int updateBsProductBatch(List<BsProduct> bsProductList) {
        return StreamUtil.of(bsProductList)
                .mapToInt(this::updateBsProduct)
                .sum();
    }

    /**
     * 批量删除产品
     *
     * @param ids 需要删除的产品主键
     * @return 结果
     */
    @Override
    public int deleteBsProductByIds(Long[] ids) {
        return bsProductMapper.deleteBsProductByIds(ids);
    }

    /**
     * 删除产品信息
     *
     * @param id 产品主键
     * @return 结果
     */
    @Override
    public int deleteBsProductById(Long id) {
        return bsProductMapper.deleteBsProductById(id);
    }
}
