package com.ruoyi.purchase.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.PurchaseFinancingAgreementMapper;
import com.ruoyi.purchase.domain.PurchaseFinancingAgreement;
import com.ruoyi.purchase.service.IPurchaseFinancingAgreementService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 采购融资协议Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-02
 */
@Service
public class PurchaseFinancingAgreementServiceImpl implements IPurchaseFinancingAgreementService {
    @Resource
    private PurchaseFinancingAgreementMapper purchaseFinancingAgreementMapper;

    /**
     * 查询采购融资协议
     * 
     * @param id 采购融资协议主键
     * @return 采购融资协议
     */
    @Override
    public PurchaseFinancingAgreement selectPurchaseFinancingAgreementById(Long id) {
        return purchaseFinancingAgreementMapper.selectPurchaseFinancingAgreementById(id);
    }

    /**
     * 查询采购融资协议列表
     * 
     * @param purchaseFinancingAgreement 采购融资协议
     * @return 采购融资协议
     */
    @Override
    public List<PurchaseFinancingAgreement> selectPurchaseFinancingAgreementList(PurchaseFinancingAgreement purchaseFinancingAgreement) {
        return purchaseFinancingAgreementMapper.selectPurchaseFinancingAgreementList(purchaseFinancingAgreement);
    }

    /**
     * 新增采购融资协议
     * 
     * @param purchaseFinancingAgreement 采购融资协议
     * @return 结果
     */
    @Override
    public int insertPurchaseFinancingAgreement(PurchaseFinancingAgreement purchaseFinancingAgreement) {
        purchaseFinancingAgreement.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseFinancingAgreement.setCreateTime(DateUtils.getNowDate());
        purchaseFinancingAgreement.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseFinancingAgreement.setUpdateTime(DateUtils.getNowDate());
        return purchaseFinancingAgreementMapper.insertPurchaseFinancingAgreement(purchaseFinancingAgreement);
    }

    /**
     * 修改采购融资协议
     * 
     * @param purchaseFinancingAgreement 采购融资协议
     * @return 结果
     */
    @Override
    public int updatePurchaseFinancingAgreement(PurchaseFinancingAgreement purchaseFinancingAgreement) {
        purchaseFinancingAgreement.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseFinancingAgreement.setUpdateTime(DateUtils.getNowDate());
        return purchaseFinancingAgreementMapper.updatePurchaseFinancingAgreement(purchaseFinancingAgreement);
    }

    /**
     * 批量删除采购融资协议
     * 
     * @param ids 需要删除的采购融资协议主键
     * @return 结果
     */
    @Override
    public int deletePurchaseFinancingAgreementByIds(Long[] ids) {
        return purchaseFinancingAgreementMapper.deletePurchaseFinancingAgreementByIds(ids);
    }

    /**
     * 删除采购融资协议信息
     * 
     * @param id 采购融资协议主键
     * @return 结果
     */
    @Override
    public int deletePurchaseFinancingAgreementById(Long id) {
        return purchaseFinancingAgreementMapper.deletePurchaseFinancingAgreementById(id);
    }
}
