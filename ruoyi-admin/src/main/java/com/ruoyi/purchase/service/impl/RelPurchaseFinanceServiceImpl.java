package com.ruoyi.purchase.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.RelPurchaseFinanceMapper;
import com.ruoyi.purchase.domain.RelPurchaseFinance;
import com.ruoyi.purchase.service.IRelPurchaseFinanceService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 采购单融资协议关系Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-19
 */
@Service
public class RelPurchaseFinanceServiceImpl implements IRelPurchaseFinanceService {
    @Resource
    private RelPurchaseFinanceMapper relPurchaseFinanceMapper;

    /**
     * 查询采购单融资协议关系
     * 
     * @param purchaseOrderId 采购单融资协议关系主键
     * @return 采购单融资协议关系
     */
    @Override
    public RelPurchaseFinance selectRelPurchaseFinanceByPurchaseOrderId(Long purchaseOrderId) {
        return relPurchaseFinanceMapper.selectRelPurchaseFinanceByPurchaseOrderId(purchaseOrderId);
    }

    /**
     * 查询采购单融资协议关系列表
     * 
     * @param relPurchaseFinance 采购单融资协议关系
     * @return 采购单融资协议关系
     */
    @Override
    public List<RelPurchaseFinance> selectRelPurchaseFinanceList(RelPurchaseFinance relPurchaseFinance) {
        return relPurchaseFinanceMapper.selectRelPurchaseFinanceList(relPurchaseFinance);
    }


    /**
     * 查询采购单融资协议关系列表
     *
     * @param  purchaseOrderIds
     * @return 采购单融资协议关系集合
     */
    @Override
    public List<RelPurchaseFinance> selectRelPurchaseFinanceListByPurchaseOrderIds(Long[] purchaseOrderIds){
        return relPurchaseFinanceMapper.selectRelPurchaseFinanceListByPurchaseOrderIds(purchaseOrderIds);
    }

    /**
     * 新增采购单融资协议关系
     * 
     * @param relPurchaseFinance 采购单融资协议关系
     * @return 结果
     */
    @Override
    public RelPurchaseFinance insertRelPurchaseFinance(RelPurchaseFinance relPurchaseFinance) {
        relPurchaseFinanceMapper.insertRelPurchaseFinance(relPurchaseFinance);
        return relPurchaseFinance;
    }

    /**
     * 修改采购单融资协议关系
     * 
     * @param relPurchaseFinance 采购单融资协议关系
     * @return 结果
     */
    @Override
    public RelPurchaseFinance updateRelPurchaseFinance(RelPurchaseFinance relPurchaseFinance) {
        relPurchaseFinanceMapper.updateRelPurchaseFinance(relPurchaseFinance);
        return relPurchaseFinance;
    }

    /**
     * 批量删除采购单融资协议关系
     * 
     * @param purchaseOrderIds 需要删除的采购单融资协议关系主键
     * @return 结果
     */
    @Override
    public int deleteRelPurchaseFinanceByPurchaseOrderIds(Long[] purchaseOrderIds) {
        return relPurchaseFinanceMapper.deleteRelPurchaseFinanceByPurchaseOrderIds(purchaseOrderIds);
    }

    /**
     * 删除采购单融资协议关系信息
     * 
     * @param purchaseOrderId 采购单融资协议关系主键
     * @return 结果
     */
    @Override
    public int deleteRelPurchaseFinanceByPurchaseOrderId(Long purchaseOrderId) {
        return relPurchaseFinanceMapper.deleteRelPurchaseFinanceByPurchaseOrderId(purchaseOrderId);
    }
}
