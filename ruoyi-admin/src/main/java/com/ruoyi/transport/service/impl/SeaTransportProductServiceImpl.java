package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.SeaTransportProductMapper;
import com.ruoyi.transport.domain.SeaTransportProduct;
import com.ruoyi.transport.service.ISeaTransportProductService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 海运单商品Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class SeaTransportProductServiceImpl implements ISeaTransportProductService {
    @Resource
    private SeaTransportProductMapper seaTransportProductMapper;

    /**
     * 查询海运单商品
     *
     * @param id 海运单商品主键
     * @return 海运单商品
     */
    @Override
    public SeaTransportProduct selectSeaTransportProductById(Long id) {
        return seaTransportProductMapper.selectSeaTransportProductById(id);
    }

    /**
     * 查询海运单商品列表
     *
     * @param seaTransportProduct 海运单商品
     * @return 海运单商品
     */
    @Override
    public List<SeaTransportProduct> selectSeaTransportProductList(SeaTransportProduct seaTransportProduct) {
        return seaTransportProductMapper.selectSeaTransportProductList(seaTransportProduct);
    }

    /**
     * 新增海运单商品
     *
     * @param seaTransportProduct 海运单商品
     * @return 结果
     */
    @Override
    public int insertSeaTransportProduct(SeaTransportProduct seaTransportProduct) {
        return seaTransportProductMapper.insertSeaTransportProduct(seaTransportProduct);
    }

    @Transactional
    @Override
    public int insertSeaTransportProductBatch(List<SeaTransportProduct> seaTransportProductList) {
        return StreamUtil.of(seaTransportProductList)
                .mapToInt(this::insertSeaTransportProduct)
                .sum();
    }

    /**
     * 修改海运单商品
     *
     * @param seaTransportProduct 海运单商品
     * @return 结果
     */
    @Override
    public int updateSeaTransportProduct(SeaTransportProduct seaTransportProduct) {
        return seaTransportProductMapper.updateSeaTransportProduct(seaTransportProduct);
    }

    @Transactional
    @Override
    public int updateSeaTransportProductBatch(List<SeaTransportProduct> seaTransportProductList) {
        return StreamUtil.of(seaTransportProductList)
                .mapToInt(this::updateSeaTransportProduct)
                .sum();
    }

    /**
     * 批量删除海运单商品
     *
     * @param ids 需要删除的海运单商品主键
     * @return 结果
     */
    @Override
    public int deleteSeaTransportProductByIds(Long[] ids) {
        return seaTransportProductMapper.deleteSeaTransportProductByIds(ids);
    }

    /**
     * 删除海运单商品信息
     *
     * @param id 海运单商品主键
     * @return 结果
     */
    @Override
    public int deleteSeaTransportProductById(Long id) {
        return seaTransportProductMapper.deleteSeaTransportProductById(id);
    }
}
