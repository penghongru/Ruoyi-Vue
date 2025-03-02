package com.ruoyi.business.purchase.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.purchase.mapper.PurchaseOrderContainerMapper;
import com.ruoyi.business.purchase.domain.PurchaseOrderContainer;
import com.ruoyi.business.purchase.service.IPurchaseOrderContainerService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购订单集装箱Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class PurchaseOrderContainerServiceImpl implements IPurchaseOrderContainerService {
    @Resource
    private PurchaseOrderContainerMapper purchaseOrderContainerMapper;

    /**
     * 查询采购订单集装箱
     *
     * @param id 采购订单集装箱主键
     * @return 采购订单集装箱
     */
    @Override
    public PurchaseOrderContainer selectPurchaseOrderContainerById(Long id) {
        return purchaseOrderContainerMapper.selectPurchaseOrderContainerById(id);
    }

    /**
     * 查询采购订单集装箱列表
     *
     * @param purchaseOrderContainer 采购订单集装箱
     * @return 采购订单集装箱
     */
    @Override
    public List<PurchaseOrderContainer> selectPurchaseOrderContainerList(PurchaseOrderContainer purchaseOrderContainer) {
        return purchaseOrderContainerMapper.selectPurchaseOrderContainerList(purchaseOrderContainer);
    }

    /**
     * 新增采购订单集装箱
     *
     * @param purchaseOrderContainer 采购订单集装箱
     * @return 结果
     */
    @Override
    public int insertPurchaseOrderContainer(PurchaseOrderContainer purchaseOrderContainer) {
        return purchaseOrderContainerMapper.insertPurchaseOrderContainer(purchaseOrderContainer);
    }

    @Transactional
    @Override
    public int insertPurchaseOrderContainerBatch(List<PurchaseOrderContainer> purchaseOrderContainerList) {
        return StreamUtil.of(purchaseOrderContainerList)
                .mapToInt(this::insertPurchaseOrderContainer)
                .sum();
    }

    /**
     * 修改采购订单集装箱
     *
     * @param purchaseOrderContainer 采购订单集装箱
     * @return 结果
     */
    @Override
    public int updatePurchaseOrderContainer(PurchaseOrderContainer purchaseOrderContainer) {
        return purchaseOrderContainerMapper.updatePurchaseOrderContainer(purchaseOrderContainer);
    }

    @Transactional
    @Override
    public int updatePurchaseOrderContainerBatch(List<PurchaseOrderContainer> purchaseOrderContainerList) {
        return StreamUtil.of(purchaseOrderContainerList)
                .mapToInt(this::updatePurchaseOrderContainer)
                .sum();
    }

    /**
     * 批量删除采购订单集装箱
     *
     * @param ids 需要删除的采购订单集装箱主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderContainerByIds(Long[] ids) {
        return purchaseOrderContainerMapper.deletePurchaseOrderContainerByIds(ids);
    }

    /**
     * 删除采购订单集装箱信息
     *
     * @param id 采购订单集装箱主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderContainerById(Long id) {
        return purchaseOrderContainerMapper.deletePurchaseOrderContainerById(id);
    }
}
