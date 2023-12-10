package com.ruoyi.purchase.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.PurchaseRateMapper;
import com.ruoyi.purchase.domain.PurchaseRate;
import com.ruoyi.purchase.service.IPurchaseRateService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 采购评分Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-10
 */
@Service
public class PurchaseRateServiceImpl implements IPurchaseRateService {
    @Resource
    private PurchaseRateMapper purchaseRateMapper;

    /**
     * 查询采购评分
     * 
     * @param id 采购评分主键
     * @return 采购评分
     */
    @Override
    public PurchaseRate selectPurchaseRateById(Long id) {
        return purchaseRateMapper.selectPurchaseRateById(id);
    }

    /**
     * 查询采购评分列表
     * 
     * @param purchaseRate 采购评分
     * @return 采购评分
     */
    @Override
    public List<PurchaseRate> selectPurchaseRateList(PurchaseRate purchaseRate) {
        return purchaseRateMapper.selectPurchaseRateList(purchaseRate);
    }

    /**
     * 新增采购评分
     * 
     * @param purchaseRate 采购评分
     * @return 结果
     */
    @Override
    public PurchaseRate insertPurchaseRate(PurchaseRate purchaseRate) {
        purchaseRate.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseRate.setCreateTime(DateUtils.getNowDate());
        purchaseRate.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseRate.setUpdateTime(DateUtils.getNowDate());
        purchaseRateMapper.insertPurchaseRate(purchaseRate);
        return purchaseRate;
    }

    /**
     * 修改采购评分
     * 
     * @param purchaseRate 采购评分
     * @return 结果
     */
    @Override
    public PurchaseRate updatePurchaseRate(PurchaseRate purchaseRate) {
        purchaseRate.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseRate.setUpdateTime(DateUtils.getNowDate());
        purchaseRateMapper.updatePurchaseRate(purchaseRate);
        return purchaseRate;
    }

    /**
     * 批量删除采购评分
     * 
     * @param ids 需要删除的采购评分主键
     * @return 结果
     */
    @Override
    public int deletePurchaseRateByIds(Long[] ids) {
        return purchaseRateMapper.deletePurchaseRateByIds(ids);
    }

    /**
     * 删除采购评分信息
     * 
     * @param id 采购评分主键
     * @return 结果
     */
    @Override
    public int deletePurchaseRateById(Long id) {
        return purchaseRateMapper.deletePurchaseRateById(id);
    }
}
