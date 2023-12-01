package com.ruoyi.purchase.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.PurchaseFormMapper;
import com.ruoyi.purchase.domain.PurchaseForm;
import com.ruoyi.purchase.service.IPurchaseFormService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 采购单Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-01
 */
@Service
public class PurchaseFormServiceImpl implements IPurchaseFormService {
    @Resource
    private PurchaseFormMapper purchaseFormMapper;

    /**
     * 查询采购单
     * 
     * @param id 采购单主键
     * @return 采购单
     */
    @Override
    public PurchaseForm selectPurchaseFormById(Long id) {
        return purchaseFormMapper.selectPurchaseFormById(id);
    }

    /**
     * 查询采购单列表
     * 
     * @param purchaseForm 采购单
     * @return 采购单
     */
    @Override
    public List<PurchaseForm> selectPurchaseFormList(PurchaseForm purchaseForm) {
        return purchaseFormMapper.selectPurchaseFormList(purchaseForm);
    }

    /**
     * 新增采购单
     * 
     * @param purchaseForm 采购单
     * @return 结果
     */
    @Override
    public int insertPurchaseForm(PurchaseForm purchaseForm) {
        purchaseForm.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseForm.setCreateTime(DateUtils.getNowDate());
        purchaseForm.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseForm.setUpdateTime(DateUtils.getNowDate());
        return purchaseFormMapper.insertPurchaseForm(purchaseForm);
    }

    /**
     * 修改采购单
     * 
     * @param purchaseForm 采购单
     * @return 结果
     */
    @Override
    public int updatePurchaseForm(PurchaseForm purchaseForm) {
        purchaseForm.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseForm.setUpdateTime(DateUtils.getNowDate());
        return purchaseFormMapper.updatePurchaseForm(purchaseForm);
    }

    /**
     * 批量删除采购单
     * 
     * @param ids 需要删除的采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseFormByIds(Long[] ids) {
        return purchaseFormMapper.deletePurchaseFormByIds(ids);
    }

    /**
     * 删除采购单信息
     * 
     * @param id 采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseFormById(Long id) {
        return purchaseFormMapper.deletePurchaseFormById(id);
    }
}
