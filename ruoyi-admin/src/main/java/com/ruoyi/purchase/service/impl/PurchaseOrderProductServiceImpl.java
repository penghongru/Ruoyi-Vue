package com.ruoyi.purchase.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.purchase.mapper.PurchaseOrderProductMapper;
import com.ruoyi.purchase.domain.PurchaseOrderProduct;
import com.ruoyi.purchase.service.IPurchaseOrderProductService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购单商品Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class PurchaseOrderProductServiceImpl implements IPurchaseOrderProductService {
    @Resource
    private PurchaseOrderProductMapper purchaseOrderProductMapper;

    /**
     * 查询采购单商品
     *
     * @param id 采购单商品主键
     * @return 采购单商品
     */
    @Override
    public PurchaseOrderProduct selectPurchaseOrderProductById(Long id) {
        return purchaseOrderProductMapper.selectPurchaseOrderProductById(id);
    }

    /**
     * 查询采购单商品列表
     *
     * @param purchaseOrderProduct 采购单商品
     * @return 采购单商品
     */
    @Override
    public List<PurchaseOrderProduct> selectPurchaseOrderProductList(PurchaseOrderProduct purchaseOrderProduct) {
        return purchaseOrderProductMapper.selectPurchaseOrderProductList(purchaseOrderProduct);
    }

    /**
     * 新增采购单商品
     *
     * @param purchaseOrderProduct 采购单商品
     * @return 结果
     */
    @Override
    public int insertPurchaseOrderProduct(PurchaseOrderProduct purchaseOrderProduct) {
        return purchaseOrderProductMapper.insertPurchaseOrderProduct(purchaseOrderProduct);
    }

    @Transactional
    @Override
    public int insertPurchaseOrderProductBatch(List<PurchaseOrderProduct> purchaseOrderProductList) {
        return StreamUtil.of(purchaseOrderProductList)
                .mapToInt(this::insertPurchaseOrderProduct)
                .sum();
    }

    /**
     * 修改采购单商品
     *
     * @param purchaseOrderProduct 采购单商品
     * @return 结果
     */
    @Override
    public int updatePurchaseOrderProduct(PurchaseOrderProduct purchaseOrderProduct) {
        return purchaseOrderProductMapper.updatePurchaseOrderProduct(purchaseOrderProduct);
    }

    @Transactional
    @Override
    public int updatePurchaseOrderProductBatch(List<PurchaseOrderProduct> purchaseOrderProductList) {
        return StreamUtil.of(purchaseOrderProductList)
                .mapToInt(this::updatePurchaseOrderProduct)
                .sum();
    }

    /**
     * 批量删除采购单商品
     *
     * @param ids 需要删除的采购单商品主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderProductByIds(Long[] ids) {
        return purchaseOrderProductMapper.deletePurchaseOrderProductByIds(ids);
    }

    /**
     * 删除采购单商品信息
     *
     * @param id 采购单商品主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderProductById(Long id) {
        return purchaseOrderProductMapper.deletePurchaseOrderProductById(id);
    }
}
