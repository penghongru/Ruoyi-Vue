package com.ruoyi.purchase.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购单融资协议关系对象 jiayuhua_rel_purchase_finance
 * 
 * @author hongru
 * @date 2023-12-19
 */
public class RelPurchaseFinance extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 采购单id */
    private Long purchaseOrderId;

    /** 融资协议id */
    private Long financeAgreementId;

    public void setPurchaseOrderId(Long purchaseOrderId){
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId(){
        return purchaseOrderId;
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
            .append("financeAgreementId", getFinanceAgreementId())
            .toString();
    }
}
