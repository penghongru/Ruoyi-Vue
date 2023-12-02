package com.ruoyi.purchase.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.PurchaseScoreMapper;
import com.ruoyi.purchase.domain.PurchaseScore;
import com.ruoyi.purchase.service.IPurchaseScoreService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 采购评分Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-02
 */
@Service
public class PurchaseScoreServiceImpl implements IPurchaseScoreService {
    @Resource
    private PurchaseScoreMapper purchaseScoreMapper;

    /**
     * 查询采购评分
     * 
     * @param id 采购评分主键
     * @return 采购评分
     */
    @Override
    public PurchaseScore selectPurchaseScoreById(Long id) {
        return purchaseScoreMapper.selectPurchaseScoreById(id);
    }

    /**
     * 查询采购评分列表
     * 
     * @param purchaseScore 采购评分
     * @return 采购评分
     */
    @Override
    public List<PurchaseScore> selectPurchaseScoreList(PurchaseScore purchaseScore) {
        return purchaseScoreMapper.selectPurchaseScoreList(purchaseScore);
    }

    /**
     * 新增采购评分
     * 
     * @param purchaseScore 采购评分
     * @return 结果
     */
    @Override
    public int insertPurchaseScore(PurchaseScore purchaseScore) {
        purchaseScore.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseScore.setCreateTime(DateUtils.getNowDate());
        purchaseScore.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseScore.setUpdateTime(DateUtils.getNowDate());
        return purchaseScoreMapper.insertPurchaseScore(purchaseScore);
    }

    /**
     * 修改采购评分
     * 
     * @param purchaseScore 采购评分
     * @return 结果
     */
    @Override
    public int updatePurchaseScore(PurchaseScore purchaseScore) {
        purchaseScore.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseScore.setUpdateTime(DateUtils.getNowDate());
        return purchaseScoreMapper.updatePurchaseScore(purchaseScore);
    }

    /**
     * 批量删除采购评分
     * 
     * @param ids 需要删除的采购评分主键
     * @return 结果
     */
    @Override
    public int deletePurchaseScoreByIds(Long[] ids) {
        return purchaseScoreMapper.deletePurchaseScoreByIds(ids);
    }

    /**
     * 删除采购评分信息
     * 
     * @param id 采购评分主键
     * @return 结果
     */
    @Override
    public int deletePurchaseScoreById(Long id) {
        return purchaseScoreMapper.deletePurchaseScoreById(id);
    }
}
