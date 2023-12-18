package com.ruoyi.purchase.service.impl;

import java.util.List;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.domain.PurchaseOrderCost;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.purchase.service.IFinanceUnitService;
import com.ruoyi.purchase.service.ISupplierService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.PurchaseOrderMapper;
import com.ruoyi.purchase.domain.PurchaseOrder;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 采购单Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-19
 */
@Service
public class PurchaseOrderServiceImpl implements IPurchaseOrderService {
    @Resource
    private PurchaseOrderMapper purchaseOrderMapper;

    @Resource
    private ISysUserService userService;

    @Resource
    private ICompanyService companyService;

    @Resource
    private IProductService productService;


    @Override
    public PurchaseOrderWrapper wrapper(PurchaseOrder purchaseOrder) {
        PurchaseOrderWrapper wrapper = new PurchaseOrderWrapper();
        wrapper.copySource(purchaseOrder);
        wrapper.setSupplierInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getSupplierId())));
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        return wrapper;
    }




    /**
     * 查询采购单
     * 
     * @param id 采购单主键
     * @return 采购单
     */
    @Override
    public PurchaseOrder selectPurchaseOrderById(Long id) {
        return purchaseOrderMapper.selectPurchaseOrderById(id);
    }

    /**
     * 查询采购单列表
     * 
     * @param purchaseOrder 采购单
     * @return 采购单
     */
    @Override
    public List<PurchaseOrder> selectPurchaseOrderList(PurchaseOrder purchaseOrder) {
        return purchaseOrderMapper.selectPurchaseOrderList(purchaseOrder);
    }


    /**
     * 查询采购单列表
     *
     * @param  ids
     * @return 采购单集合
     */
    @Override
    public List<PurchaseOrder> selectPurchaseOrderListByIds(Long[] ids){
        return purchaseOrderMapper.selectPurchaseOrderListByIds(ids);
    }

    /**
     * 新增采购单
     * 
     * @param purchaseOrder 采购单
     * @return 结果
     */
    @Override
    public PurchaseOrder insertPurchaseOrder(PurchaseOrder purchaseOrder) {
        purchaseOrder.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseOrder.setCreateTime(DateUtils.getNowDate());
        purchaseOrder.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseOrder.setUpdateTime(DateUtils.getNowDate());
        purchaseOrderMapper.insertPurchaseOrder(purchaseOrder);
        return purchaseOrder;
    }

    /**
     * 修改采购单
     * 
     * @param purchaseOrder 采购单
     * @return 结果
     */
    @Override
    public PurchaseOrder updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        purchaseOrder.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseOrder.setUpdateTime(DateUtils.getNowDate());
        purchaseOrderMapper.updatePurchaseOrder(purchaseOrder);
        return purchaseOrder;
    }

    /**
     * 批量删除采购单
     * 
     * @param ids 需要删除的采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderByIds(Long[] ids) {
        return purchaseOrderMapper.deletePurchaseOrderByIds(ids);
    }

    /**
     * 删除采购单信息
     * 
     * @param id 采购单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseOrderById(Long id) {
        return purchaseOrderMapper.deletePurchaseOrderById(id);
    }
}
