package com.ruoyi.purchase.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.purchase.mapper.PurchaseChangeMapper;
import com.ruoyi.purchase.domain.PurchaseChange;
import com.ruoyi.purchase.service.IPurchaseChangeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购单变更记录Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class PurchaseChangeServiceImpl implements IPurchaseChangeService {
    @Resource
    private PurchaseChangeMapper purchaseChangeMapper;

    /**
     * 查询采购单变更记录
     *
     * @param id 采购单变更记录主键
     * @return 采购单变更记录
     */
    @Override
    public PurchaseChange selectPurchaseChangeById(Long id) {
        return purchaseChangeMapper.selectPurchaseChangeById(id);
    }

    /**
     * 查询采购单变更记录列表
     *
     * @param purchaseChange 采购单变更记录
     * @return 采购单变更记录
     */
    @Override
    public List<PurchaseChange> selectPurchaseChangeList(PurchaseChange purchaseChange) {
        return purchaseChangeMapper.selectPurchaseChangeList(purchaseChange);
    }

    /**
     * 新增采购单变更记录
     *
     * @param purchaseChange 采购单变更记录
     * @return 结果
     */
    @Override
    public int insertPurchaseChange(PurchaseChange purchaseChange) {
        return purchaseChangeMapper.insertPurchaseChange(purchaseChange);
    }

    @Transactional
    @Override
    public int insertPurchaseChangeBatch(List<PurchaseChange> purchaseChangeList) {
        return StreamUtil.of(purchaseChangeList)
                .mapToInt(this::insertPurchaseChange)
                .sum();
    }

    /**
     * 修改采购单变更记录
     *
     * @param purchaseChange 采购单变更记录
     * @return 结果
     */
    @Override
    public int updatePurchaseChange(PurchaseChange purchaseChange) {
        return purchaseChangeMapper.updatePurchaseChange(purchaseChange);
    }

    @Transactional
    @Override
    public int updatePurchaseChangeBatch(List<PurchaseChange> purchaseChangeList) {
        return StreamUtil.of(purchaseChangeList)
                .mapToInt(this::updatePurchaseChange)
                .sum();
    }

    /**
     * 批量删除采购单变更记录
     *
     * @param ids 需要删除的采购单变更记录主键
     * @return 结果
     */
    @Override
    public int deletePurchaseChangeByIds(Long[] ids) {
        return purchaseChangeMapper.deletePurchaseChangeByIds(ids);
    }

    /**
     * 删除采购单变更记录信息
     *
     * @param id 采购单变更记录主键
     * @return 结果
     */
    @Override
    public int deletePurchaseChangeById(Long id) {
        return purchaseChangeMapper.deletePurchaseChangeById(id);
    }
}
