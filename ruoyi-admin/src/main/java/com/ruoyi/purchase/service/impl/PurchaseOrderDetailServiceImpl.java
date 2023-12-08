package com.ruoyi.purchase.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.domain.PurchaseOrderDetailWrapper;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.PurchaseOrderDetailMapper;
import com.ruoyi.purchase.domain.PurchaseOrderDetail;
import com.ruoyi.purchase.service.IPurchaseOrderDetailService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 采购单详情Service业务层处理
 *
 * @author hongru
 * @date 2023-12-08
 */
@Service
public class PurchaseOrderDetailServiceImpl implements IPurchaseOrderDetailService {
    @Resource
    private PurchaseOrderDetailMapper purchaseOrderDetailMapper;

    @Resource
    private IProductService productService;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Override
    public PurchaseOrderDetailWrapper wrapper(PurchaseOrderDetail purchaseOrderDetail) {
        PurchaseOrderDetailWrapper wrapper = new PurchaseOrderDetailWrapper();
        wrapper.copySource(purchaseOrderDetail);
        wrapper.setProduct(productService.selectProductById(wrapper.getProductId()));
        wrapper.setPurchaseOrderInfo(purchaseOrderService.wrapper(purchaseOrderService.selectPurchaseOrderById(wrapper.getOrderId())));
        return wrapper;
    }

    /**
     * 查询采购单详情
     *
     * @param id 采购单详情主键
     * @return 采购单详情
     */
    @Override
    public PurchaseOrderDetail selectPurchaseOrderDetailById(Long id) {
        return purchaseOrderDetailMapper.selectPurchaseOrderDetailById(id);
    }

    /**
     * 查询采购单详情列表
     *
     * @param purchaseOrderDetail 采购单详情
     * @return 采购单详情
     */
    @Override
    public List<PurchaseOrderDetail> selectPurchaseOrderDetailList(PurchaseOrderDetail purchaseOrderDetail) {
        return purchaseOrderDetailMapper.selectPurchaseOrderDetailList(purchaseOrderDetail);
    }

    /**
     * 新增采购单详情
     *
     * @param purchaseOrderDetail 采购单详情
     * @return 结果
     */
    @Override
    public PurchaseOrderDetail insertPurchaseOrderDetail(PurchaseOrderDetail purchaseOrderDetail) {
        purchaseOrderDetail.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseOrderDetail.setCreateTime(DateUtils.getNowDate());
        purchaseOrderDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseOrderDetail.setUpdateTime(DateUtils.getNowDate());
        purchaseOrderDetailMapper.insertPurchaseOrderDetail(purchaseOrderDetail);
        return purchaseOrderDetail;
    }

    /**
     * 修改采购单详情
     *
     * @param purchaseOrderDetail 采购单详情
     * @return 结果
     */
    @Override
    public PurchaseOrderDetail updatePurchaseOrderDetail(PurchaseOrderDetail purchaseOrderDetail) {
        purchaseOrderDetail.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseOrderDetail.setUpdateTime(DateUtils.getNowDate());
        purchaseOrderDetailMapper.updatePurchaseOrderDetail(purchaseOrderDetail);
        return purchaseOrderDetail;
    }

    /**
     * 批量删除采购单详情
     *
     * @param ids 需要删除的采购单详情主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderDetailByIds(Long[] ids) {
        return purchaseOrderDetailMapper.deletePurchaseOrderDetailByIds(ids);
    }

    /**
     * 删除采购单详情信息
     *
     * @param id 采购单详情主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderDetailById(Long id) {
        return purchaseOrderDetailMapper.deletePurchaseOrderDetailById(id);
    }
}
