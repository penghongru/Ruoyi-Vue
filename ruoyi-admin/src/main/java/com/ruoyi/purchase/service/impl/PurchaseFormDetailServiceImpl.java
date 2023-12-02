package com.ruoyi.purchase.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.PurchaseFormDetailMapper;
import com.ruoyi.purchase.domain.PurchaseFormDetail;
import com.ruoyi.purchase.service.IPurchaseFormDetailService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 采购单详情Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-02
 */
@Service
public class PurchaseFormDetailServiceImpl implements IPurchaseFormDetailService {
    @Resource
    private PurchaseFormDetailMapper purchaseFormDetailMapper;

    /**
     * 查询采购单详情
     * 
     * @param id 采购单详情主键
     * @return 采购单详情
     */
    @Override
    public PurchaseFormDetail selectPurchaseFormDetailById(Long id) {
        return purchaseFormDetailMapper.selectPurchaseFormDetailById(id);
    }

    /**
     * 查询采购单详情列表
     * 
     * @param purchaseFormDetail 采购单详情
     * @return 采购单详情
     */
    @Override
    public List<PurchaseFormDetail> selectPurchaseFormDetailList(PurchaseFormDetail purchaseFormDetail) {
        return purchaseFormDetailMapper.selectPurchaseFormDetailList(purchaseFormDetail);
    }

    /**
     * 新增采购单详情
     * 
     * @param purchaseFormDetail 采购单详情
     * @return 结果
     */
    @Override
    public int insertPurchaseFormDetail(PurchaseFormDetail purchaseFormDetail) {
        purchaseFormDetail.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseFormDetail.setCreateTime(DateUtils.getNowDate());
        purchaseFormDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseFormDetail.setUpdateTime(DateUtils.getNowDate());
        return purchaseFormDetailMapper.insertPurchaseFormDetail(purchaseFormDetail);
    }

    /**
     * 修改采购单详情
     * 
     * @param purchaseFormDetail 采购单详情
     * @return 结果
     */
    @Override
    public int updatePurchaseFormDetail(PurchaseFormDetail purchaseFormDetail) {
        purchaseFormDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseFormDetail.setUpdateTime(DateUtils.getNowDate());
        return purchaseFormDetailMapper.updatePurchaseFormDetail(purchaseFormDetail);
    }

    /**
     * 批量删除采购单详情
     * 
     * @param ids 需要删除的采购单详情主键
     * @return 结果
     */
    @Override
    public int deletePurchaseFormDetailByIds(Long[] ids) {
        return purchaseFormDetailMapper.deletePurchaseFormDetailByIds(ids);
    }

    /**
     * 删除采购单详情信息
     * 
     * @param id 采购单详情主键
     * @return 结果
     */
    @Override
    public int deletePurchaseFormDetailById(Long id) {
        return purchaseFormDetailMapper.deletePurchaseFormDetailById(id);
    }
}
