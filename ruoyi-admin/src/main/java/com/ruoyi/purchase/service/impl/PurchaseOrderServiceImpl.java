package com.ruoyi.purchase.service.impl;

import java.beans.Transient;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.purchase.domain.*;
import com.ruoyi.purchase.service.*;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.PurchaseOrderMapper;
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

    @Resource
    private IRelPurchaseFinanceService relPurchaseFinanceService;

    @Resource
    private IFinanceAgreementService financeAgreementService;

    @Override
    public PurchaseOrderWrapper wrapper(PurchaseOrder purchaseOrder) {
        PurchaseOrderWrapper wrapper = new PurchaseOrderWrapper();
        wrapper.copySource(purchaseOrder);
        if (Objects.nonNull(wrapper.getSupplierId())) {
            wrapper.setSupplierInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getSupplierId())));
        }
        if (Objects.nonNull(wrapper.getPrincipal())) {
            wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        }
        if (Objects.nonNull(wrapper.getProductId())) {
            wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        }
        RelPurchaseFinance relQuery = new RelPurchaseFinance();
        relQuery.setPurchaseOrderId(wrapper.getId());
        wrapper.setFinanceAgreementList(StreamUtil.listStream(relPurchaseFinanceService.selectRelPurchaseFinanceList(relQuery))
                .map(RelPurchaseFinance::getFinanceAgreementId)
                .map(financeAgreementService::selectFinanceAgreementById)
                .map(financeAgreementService::wrapper)
                .collect(Collectors.toList()));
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
     * @param ids
     * @return 采购单集合
     */
    @Override
    public List<PurchaseOrder> selectPurchaseOrderListByIds(Long[] ids) {
        return purchaseOrderMapper.selectPurchaseOrderListByIds(ids);
    }

    /**
     * 新增采购单
     *
     * @param purchaseOrder 采购单
     * @return 结果
     */
    @Transient
    @Override
    public PurchaseOrder insertPurchaseOrder(PurchaseOrderWrapper purchaseOrder) {
        purchaseOrder.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseOrder.setCreateTime(DateUtils.getNowDate());
        purchaseOrder.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseOrder.setUpdateTime(DateUtils.getNowDate());
        purchaseOrderMapper.insertPurchaseOrder(purchaseOrder);
        RelPurchaseFinance obj = new RelPurchaseFinance();
        obj.setPurchaseOrderId(purchaseOrder.getId());
        StreamUtil.listStream(purchaseOrder.getFinanceAgreementList())
                .map(FinanceAgreement::getId)
                .forEach(agreementId -> {
                    obj.setFinanceAgreementId(agreementId);
                    relPurchaseFinanceService.insertRelPurchaseFinance(obj);
                });
        return purchaseOrder;
    }

    /**
     * 修改采购单
     *
     * @param purchaseOrder 采购单
     * @return 结果
     */
    @Transient
    @Override
    public PurchaseOrder updatePurchaseOrder(PurchaseOrderWrapper purchaseOrder) {
        purchaseOrder.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        purchaseOrder.setUpdateTime(DateUtils.getNowDate());
        purchaseOrderMapper.updatePurchaseOrder(purchaseOrder);
        relPurchaseFinanceService.deleteRelPurchaseFinanceByPurchaseOrderId(purchaseOrder.getId());
        RelPurchaseFinance obj = new RelPurchaseFinance();
        obj.setPurchaseOrderId(purchaseOrder.getId());
        StreamUtil.listStream(purchaseOrder.getFinanceAgreementList())
                .map(FinanceAgreement::getId)
                .forEach(agreementId -> {
                    obj.setFinanceAgreementId(agreementId);
                    relPurchaseFinanceService.insertRelPurchaseFinance(obj);
                });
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
        relPurchaseFinanceService.deleteRelPurchaseFinanceByPurchaseOrderIds(ids);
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
        relPurchaseFinanceService.deleteRelPurchaseFinanceByPurchaseOrderId(id);
        return purchaseOrderMapper.deletePurchaseOrderById(id);
    }
}
