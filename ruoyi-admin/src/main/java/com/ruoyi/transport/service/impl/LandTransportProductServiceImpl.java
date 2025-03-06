package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.LandTransportProductMapper;
import com.ruoyi.transport.domain.LandTransportProduct;
import com.ruoyi.transport.service.ILandTransportProductService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 陆运单商品Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class LandTransportProductServiceImpl implements ILandTransportProductService {
    @Resource
    private LandTransportProductMapper landTransportProductMapper;

    /**
     * 查询陆运单商品
     *
     * @param id 陆运单商品主键
     * @return 陆运单商品
     */
    @Override
    public LandTransportProduct selectLandTransportProductById(Long id) {
        return landTransportProductMapper.selectLandTransportProductById(id);
    }

    /**
     * 查询陆运单商品列表
     *
     * @param landTransportProduct 陆运单商品
     * @return 陆运单商品
     */
    @Override
    public List<LandTransportProduct> selectLandTransportProductList(LandTransportProduct landTransportProduct) {
        return landTransportProductMapper.selectLandTransportProductList(landTransportProduct);
    }

    /**
     * 新增陆运单商品
     *
     * @param landTransportProduct 陆运单商品
     * @return 结果
     */
    @Override
    public int insertLandTransportProduct(LandTransportProduct landTransportProduct) {
        return landTransportProductMapper.insertLandTransportProduct(landTransportProduct);
    }

    @Transactional
    @Override
    public int insertLandTransportProductBatch(List<LandTransportProduct> landTransportProductList) {
        return StreamUtil.of(landTransportProductList)
                .mapToInt(this::insertLandTransportProduct)
                .sum();
    }

    /**
     * 修改陆运单商品
     *
     * @param landTransportProduct 陆运单商品
     * @return 结果
     */
    @Override
    public int updateLandTransportProduct(LandTransportProduct landTransportProduct) {
        return landTransportProductMapper.updateLandTransportProduct(landTransportProduct);
    }

    @Transactional
    @Override
    public int updateLandTransportProductBatch(List<LandTransportProduct> landTransportProductList) {
        return StreamUtil.of(landTransportProductList)
                .mapToInt(this::updateLandTransportProduct)
                .sum();
    }

    /**
     * 批量删除陆运单商品
     *
     * @param ids 需要删除的陆运单商品主键
     * @return 结果
     */
    @Override
    public int deleteLandTransportProductByIds(Long[] ids) {
        return landTransportProductMapper.deleteLandTransportProductByIds(ids);
    }

    /**
     * 删除陆运单商品信息
     *
     * @param id 陆运单商品主键
     * @return 结果
     */
    @Override
    public int deleteLandTransportProductById(Long id) {
        return landTransportProductMapper.deleteLandTransportProductById(id);
    }
}
