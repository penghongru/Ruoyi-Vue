package com.ruoyi.business.purchase.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.purchase.mapper.PurchaseOrderFinanceContractMapper;
import com.ruoyi.business.purchase.domain.PurchaseOrderFinanceContract;
import com.ruoyi.business.purchase.service.IPurchaseOrderFinanceContractService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购订单融资协议Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class PurchaseOrderFinanceContractServiceImpl implements IPurchaseOrderFinanceContractService {
    @Resource
    private PurchaseOrderFinanceContractMapper purchaseOrderFinanceContractMapper;

    /**
     * 查询采购订单融资协议
     *
     * @param id 采购订单融资协议主键
     * @return 采购订单融资协议
     */
    @Override
    public PurchaseOrderFinanceContract selectPurchaseOrderFinanceContractById(Long id) {
        return purchaseOrderFinanceContractMapper.selectPurchaseOrderFinanceContractById(id);
    }

    /**
     * 查询采购订单融资协议列表
     *
     * @param purchaseOrderFinanceContract 采购订单融资协议
     * @return 采购订单融资协议
     */
    @Override
    public List<PurchaseOrderFinanceContract> selectPurchaseOrderFinanceContractList(PurchaseOrderFinanceContract purchaseOrderFinanceContract) {
        return purchaseOrderFinanceContractMapper.selectPurchaseOrderFinanceContractList(purchaseOrderFinanceContract);
    }

    /**
     * 新增采购订单融资协议
     *
     * @param purchaseOrderFinanceContract 采购订单融资协议
     * @return 结果
     */
    @Override
    public int insertPurchaseOrderFinanceContract(PurchaseOrderFinanceContract purchaseOrderFinanceContract) {
        return purchaseOrderFinanceContractMapper.insertPurchaseOrderFinanceContract(purchaseOrderFinanceContract);
    }

    @Transactional
    @Override
    public int insertPurchaseOrderFinanceContractBatch(List<PurchaseOrderFinanceContract> purchaseOrderFinanceContractList) {
        return StreamUtil.of(purchaseOrderFinanceContractList)
                .mapToInt(this::insertPurchaseOrderFinanceContract)
                .sum();
    }

    /**
     * 修改采购订单融资协议
     *
     * @param purchaseOrderFinanceContract 采购订单融资协议
     * @return 结果
     */
    @Override
    public int updatePurchaseOrderFinanceContract(PurchaseOrderFinanceContract purchaseOrderFinanceContract) {
        return purchaseOrderFinanceContractMapper.updatePurchaseOrderFinanceContract(purchaseOrderFinanceContract);
    }

    @Transactional
    @Override
    public int updatePurchaseOrderFinanceContractBatch(List<PurchaseOrderFinanceContract> purchaseOrderFinanceContractList) {
        return StreamUtil.of(purchaseOrderFinanceContractList)
                .mapToInt(this::updatePurchaseOrderFinanceContract)
                .sum();
    }

    /**
     * 批量删除采购订单融资协议
     *
     * @param ids 需要删除的采购订单融资协议主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderFinanceContractByIds(Long[] ids) {
        return purchaseOrderFinanceContractMapper.deletePurchaseOrderFinanceContractByIds(ids);
    }

    /**
     * 删除采购订单融资协议信息
     *
     * @param id 采购订单融资协议主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderFinanceContractById(Long id) {
        return purchaseOrderFinanceContractMapper.deletePurchaseOrderFinanceContractById(id);
    }
}
