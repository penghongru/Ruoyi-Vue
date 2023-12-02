package com.ruoyi.purchase.domain;

import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class PurchaseFormWrapper extends PurchaseForm {

    public PurchaseFormWrapper(PurchaseForm purchaseForm) {
        BeanUtils.copyBeanProp(this, purchaseForm);

    }

    private PurchaseFinancingAgreement financingInfo1;
    private PurchaseFinancingAgreement financingInfo2;

    private List<PurchaseFormDetail> products;


    public PurchaseFinancingAgreement getFinancingInfo1() {
        return financingInfo1;
    }

    public void setFinancingInfo1(PurchaseFinancingAgreement financingInfo1) {
        this.financingInfo1 = financingInfo1;
    }

    public PurchaseFinancingAgreement getFinancingInfo2() {
        return financingInfo2;
    }

    public void setFinancingInfo2(PurchaseFinancingAgreement financingInfo2) {
        this.financingInfo2 = financingInfo2;
    }

    public List<PurchaseFormDetail> getProducts() {
        return products;
    }

    public void setProducts(List<PurchaseFormDetail> products) {
        this.products = products;
    }
}
