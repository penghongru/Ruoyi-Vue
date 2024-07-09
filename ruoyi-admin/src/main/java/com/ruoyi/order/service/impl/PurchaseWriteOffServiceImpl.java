package com.ruoyi.order.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.order.mapper.PurchaseWriteOffMapper;
import com.ruoyi.order.domain.PurchaseWriteOff;
import com.ruoyi.order.service.IPurchaseWriteOffService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购冲销Service业务层处理
 * 
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class PurchaseWriteOffServiceImpl implements IPurchaseWriteOffService {
    @Resource
    private PurchaseWriteOffMapper purchaseWriteOffMapper;

    /**
     * 查询采购冲销
     * 
     * @param id 采购冲销主键
     * @return 采购冲销
     */
    @Override
    public PurchaseWriteOff selectPurchaseWriteOffById(Long id) {
        return purchaseWriteOffMapper.selectPurchaseWriteOffById(id);
    }

    /**
     * 查询采购冲销列表
     * 
     * @param purchaseWriteOff 采购冲销
     * @return 采购冲销
     */
    @Override
    public List<PurchaseWriteOff> selectPurchaseWriteOffList(PurchaseWriteOff purchaseWriteOff) {
        return purchaseWriteOffMapper.selectPurchaseWriteOffList(purchaseWriteOff);
    }

    /**
     * 新增采购冲销
     * 
     * @param purchaseWriteOff 采购冲销
     * @return 结果
     */
    @Override
    public int insertPurchaseWriteOff(PurchaseWriteOff purchaseWriteOff) {
        return purchaseWriteOffMapper.insertPurchaseWriteOff(purchaseWriteOff);
    }

    @Transactional
    @Override
    public int insertPurchaseWriteOffBatch(List<PurchaseWriteOff> purchaseWriteOffList) {
        return StreamUtil.of(purchaseWriteOffList)
                .mapToInt(this::insertPurchaseWriteOff)
                .sum();
    }

    /**
     * 修改采购冲销
     * 
     * @param purchaseWriteOff 采购冲销
     * @return 结果
     */
    @Override
    public int updatePurchaseWriteOff(PurchaseWriteOff purchaseWriteOff) {
        return purchaseWriteOffMapper.updatePurchaseWriteOff(purchaseWriteOff);
    }

    @Transactional
    @Override
    public int updatePurchaseWriteOffBatch(List<PurchaseWriteOff> purchaseWriteOffList) {
        return StreamUtil.of(purchaseWriteOffList)
                .mapToInt(this::updatePurchaseWriteOff)
                .sum();
    }

    /**
     * 批量删除采购冲销
     * 
     * @param ids 需要删除的采购冲销主键
     * @return 结果
     */
    @Override
    public int deletePurchaseWriteOffByIds(Long[] ids) {
        return purchaseWriteOffMapper.deletePurchaseWriteOffByIds(ids);
    }

    /**
     * 删除采购冲销信息
     * 
     * @param id 采购冲销主键
     * @return 结果
     */
    @Override
    public int deletePurchaseWriteOffById(Long id) {
        return purchaseWriteOffMapper.deletePurchaseWriteOffById(id);
    }
}
