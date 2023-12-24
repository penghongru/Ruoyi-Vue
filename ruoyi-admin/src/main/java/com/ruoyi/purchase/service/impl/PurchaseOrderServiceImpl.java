package com.ruoyi.purchase.service.impl;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.finance.domain.PaymentBill;
import com.ruoyi.finance.service.IPaymentBillService;
import com.ruoyi.purchase.domain.FinanceAgreementWrapper;
import com.ruoyi.purchase.domain.PurchaseOrder;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.purchase.domain.RelPurchaseFinance;
import com.ruoyi.purchase.mapper.PurchaseOrderMapper;
import com.ruoyi.purchase.service.IFinanceAgreementService;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.purchase.service.IRelPurchaseFinanceService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.utils.FeeUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.beans.Transient;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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

    @Resource
    private IPaymentBillService paymentBillService;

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
        wrapper.setFinanceAgreementList(StreamUtil.listStream(relPurchaseFinanceService.selectRelPurchaseFinanceList(relQuery)).map(rel -> {
            FinanceAgreementWrapper financeAgreementWrapper = financeAgreementService.wrapper(financeAgreementService.selectFinanceAgreementById(rel.getFinanceAgreementId()));
            financeAgreementWrapper.setCount(Optional.of(rel).map(RelPurchaseFinance::getCount).map(Long::parseLong).orElse(0L));
            return financeAgreementWrapper;
        }).collect(Collectors.toList()));
        double productCost = 0L;
        double interestCost = 0L;
        double rentCost = 0L;
        double profitCost = 0L;
        double storeCost = 0L;
        double cost = 0L;
        productCost += Optional.of(wrapper)
                .map(PurchaseOrder::getCount)
                .map(Double::parseDouble)
                .orElse(0.0)
                *
                Optional.of(wrapper)
                        .map(PurchaseOrder::getUnitPrice)
                        .map(Double::parseDouble)
                        .orElse(0.0);
        cost += productCost;
        for (int i = 0; i < StreamUtil.listStream(wrapper.getFinanceAgreementList()).count(); i++) {
            FinanceAgreementWrapper agree = wrapper.getFinanceAgreementList().get(i);
            interestCost += FeeUtil.calculate(agree.getInterestType(), Optional.of(agree).map(FinanceAgreementWrapper::getInterest).map(Double::parseDouble).orElse(0.0), agree.getCount());
            cost += interestCost;
            rentCost += FeeUtil.calculate(agree.getRentType(), Optional.of(agree).map(FinanceAgreementWrapper::getRent).map(Double::parseDouble).orElse(0.0), agree.getCount());
            cost += rentCost;
            profitCost += FeeUtil.calculate(agree.getProfitType(), Optional.of(agree).map(FinanceAgreementWrapper::getProfit).map(Double::parseDouble).orElse(0.0), agree.getCount());
            cost += profitCost;
            storeCost += FeeUtil.calculate(agree.getStoreType(), Optional.of(agree).map(FinanceAgreementWrapper::getStore).map(Double::parseDouble).orElse(0.0), agree.getCount());
            cost += storeCost;
        }
        wrapper.setProductCost(productCost);
        wrapper.setInterestCost(interestCost);
        wrapper.setRentCost(rentCost);
        wrapper.setProfitCost(profitCost);
        wrapper.setStoreCost(storeCost);
        wrapper.setCost(cost);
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
                .forEach(agree -> {
                    obj.setFinanceAgreementId(agree.getId());
                    obj.setCount(String.valueOf(agree.getCount()));
                    relPurchaseFinanceService.insertRelPurchaseFinance(obj);
                });
        PaymentBill paymentBill = new PaymentBill();
        paymentBill.setSourceId(purchaseOrder.getId());
        paymentBill.setPaymentType("采购费用");
        paymentBillService.insertPaymentBill(paymentBill);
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
                .forEach(agree -> {
                    obj.setFinanceAgreementId(agree.getId());
                    obj.setCount(String.valueOf(agree.getCount()));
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
    @Transient
    @Override
    public int deletePurchaseOrderByIds(Long[] ids) {
        Long[] paymentIds = Stream.of(ids)
                .flatMap(id -> {
                    PaymentBill paymentQuery = new PaymentBill();
                    paymentQuery.setSourceId(id);
                    return StreamUtil.listStream(paymentBillService.selectPaymentBillList(paymentQuery));
                })
                .map(PaymentBill::getId)
                .toArray(Long[]::new);
        paymentBillService.deletePaymentBillByIds(paymentIds);
        relPurchaseFinanceService.deleteRelPurchaseFinanceByPurchaseOrderIds(ids);
        return purchaseOrderMapper.deletePurchaseOrderByIds(ids);
    }

    /**
     * 删除采购单信息
     *
     * @param id 采购单主键
     * @return 结果
     */
    @Transient
    @Override
    public int deletePurchaseOrderById(Long id) {
        PaymentBill paymentQuery = new PaymentBill();
        paymentQuery.setSourceId(id);
        Long[] paymentIds = StreamUtil.listStream(paymentBillService.selectPaymentBillList(paymentQuery))
                .map(PaymentBill::getId)
                .toArray(Long[]::new);
        paymentBillService.deletePaymentBillByIds(paymentIds);
        relPurchaseFinanceService.deleteRelPurchaseFinanceByPurchaseOrderId(id);
        return purchaseOrderMapper.deletePurchaseOrderById(id);
    }

    @Override
    public int countTotal(Date date) {
        return purchaseOrderMapper.countTotal(date);
    }

    @Override
    public Long selectPurchaseOrderByOrderNum(String orderNum) {
        return purchaseOrderMapper.selectPurchaseOrderByOrderNum(orderNum);
    }
}
