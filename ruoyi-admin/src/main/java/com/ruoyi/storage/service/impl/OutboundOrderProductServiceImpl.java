package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.OutboundOrderProductMapper;
import com.ruoyi.storage.domain.OutboundOrderProduct;
import com.ruoyi.storage.service.IOutboundOrderProductService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 出库商品Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class OutboundOrderProductServiceImpl implements IOutboundOrderProductService {
    @Resource
    private OutboundOrderProductMapper outboundOrderProductMapper;

    /**
     * 查询出库商品
     *
     * @param id 出库商品主键
     * @return 出库商品
     */
    @Override
    public OutboundOrderProduct selectOutboundOrderProductById(Long id) {
        return outboundOrderProductMapper.selectOutboundOrderProductById(id);
    }

    /**
     * 查询出库商品列表
     *
     * @param outboundOrderProduct 出库商品
     * @return 出库商品
     */
    @Override
    public List<OutboundOrderProduct> selectOutboundOrderProductList(OutboundOrderProduct outboundOrderProduct) {
        return outboundOrderProductMapper.selectOutboundOrderProductList(outboundOrderProduct);
    }

    /**
     * 新增出库商品
     *
     * @param outboundOrderProduct 出库商品
     * @return 结果
     */
    @Override
    public int insertOutboundOrderProduct(OutboundOrderProduct outboundOrderProduct) {
        return outboundOrderProductMapper.insertOutboundOrderProduct(outboundOrderProduct);
    }

    @Transactional
    @Override
    public int insertOutboundOrderProductBatch(List<OutboundOrderProduct> outboundOrderProductList) {
        return StreamUtil.of(outboundOrderProductList)
                .mapToInt(this::insertOutboundOrderProduct)
                .sum();
    }

    /**
     * 修改出库商品
     *
     * @param outboundOrderProduct 出库商品
     * @return 结果
     */
    @Override
    public int updateOutboundOrderProduct(OutboundOrderProduct outboundOrderProduct) {
        return outboundOrderProductMapper.updateOutboundOrderProduct(outboundOrderProduct);
    }

    @Transactional
    @Override
    public int updateOutboundOrderProductBatch(List<OutboundOrderProduct> outboundOrderProductList) {
        return StreamUtil.of(outboundOrderProductList)
                .mapToInt(this::updateOutboundOrderProduct)
                .sum();
    }

    /**
     * 批量删除出库商品
     *
     * @param ids 需要删除的出库商品主键
     * @return 结果
     */
    @Override
    public int deleteOutboundOrderProductByIds(Long[] ids) {
        return outboundOrderProductMapper.deleteOutboundOrderProductByIds(ids);
    }

    /**
     * 删除出库商品信息
     *
     * @param id 出库商品主键
     * @return 结果
     */
    @Override
    public int deleteOutboundOrderProductById(Long id) {
        return outboundOrderProductMapper.deleteOutboundOrderProductById(id);
    }
}
