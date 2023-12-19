package com.ruoyi.purchase.domain;

import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购单融资协议关系对象 jiayuhua_rel_purchase_finance
 *
 * @author hongru
 * @date 2023-12-20
 */
public class RelPurchaseFinance extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 采购单id */
    @Excel(name = "采购单id")
    private Long purchaseOrderId;

    /** 融资采购商品数量 */
    @Excel(name = "融资采购商品数量")
    private String count;

    /** 融资协议id */
    @Excel(name = "融资协议id")
    private Long financeAgreementId;

    public void setPurchaseOrderId(Long purchaseOrderId){
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId(){
        return purchaseOrderId;
    }
    public void setCount(String count){
        this.count = count;
    }

    public String getCount(){
        return count;
    }
    public void setFinanceAgreementId(Long financeAgreementId){
        this.financeAgreementId = financeAgreementId;
    }

    public Long getFinanceAgreementId(){
        return financeAgreementId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("purchaseOrderId", getPurchaseOrderId())
                .append("count", getCount())
                .append("financeAgreementId", getFinanceAgreementId())
                .toString();
    }

    @Override
    public Long getId() {
        return purchaseOrderId;
    }
}
