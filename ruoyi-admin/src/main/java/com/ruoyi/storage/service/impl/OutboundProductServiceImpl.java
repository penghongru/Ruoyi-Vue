package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.OutboundProductMapper;
import com.ruoyi.storage.domain.OutboundProduct;
import com.ruoyi.storage.service.IOutboundProductService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 出库商品Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class OutboundProductServiceImpl implements IOutboundProductService {
    @Resource
    private OutboundProductMapper outboundProductMapper;

    /**
     * 查询出库商品
     *
     * @param id 出库商品主键
     * @return 出库商品
     */
    @Override
    public OutboundProduct selectOutboundProductById(Long id) {
        return outboundProductMapper.selectOutboundProductById(id);
    }

    /**
     * 查询出库商品列表
     *
     * @param outboundProduct 出库商品
     * @return 出库商品
     */
    @Override
    public List<OutboundProduct> selectOutboundProductList(OutboundProduct outboundProduct) {
        return outboundProductMapper.selectOutboundProductList(outboundProduct);
    }

    /**
     * 新增出库商品
     *
     * @param outboundProduct 出库商品
     * @return 结果
     */
    @Override
    public int insertOutboundProduct(OutboundProduct outboundProduct) {
        return outboundProductMapper.insertOutboundProduct(outboundProduct);
    }

    @Transactional
    @Override
    public int insertOutboundProductBatch(List<OutboundProduct> outboundProductList) {
        return StreamUtil.of(outboundProductList)
                .mapToInt(this::insertOutboundProduct)
                .sum();
    }

    /**
     * 修改出库商品
     *
     * @param outboundProduct 出库商品
     * @return 结果
     */
    @Override
    public int updateOutboundProduct(OutboundProduct outboundProduct) {
        return outboundProductMapper.updateOutboundProduct(outboundProduct);
    }

    @Transactional
    @Override
    public int updateOutboundProductBatch(List<OutboundProduct> outboundProductList) {
        return StreamUtil.of(outboundProductList)
                .mapToInt(this::updateOutboundProduct)
                .sum();
    }

    /**
     * 批量删除出库商品
     *
     * @param ids 需要删除的出库商品主键
     * @return 结果
     */
    @Override
    public int deleteOutboundProductByIds(Long[] ids) {
        return outboundProductMapper.deleteOutboundProductByIds(ids);
    }

    /**
     * 删除出库商品信息
     *
     * @param id 出库商品主键
     * @return 结果
     */
    @Override
    public int deleteOutboundProductById(Long id) {
        return outboundProductMapper.deleteOutboundProductById(id);
    }
}
