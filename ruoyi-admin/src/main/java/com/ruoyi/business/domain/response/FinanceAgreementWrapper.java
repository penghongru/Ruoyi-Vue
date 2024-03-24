package com.ruoyi.business.domain.response;

import com.ruoyi.business.domain.FinanceAgreement;
import com.ruoyi.business.utils.impl.IWrapper;

public class FinanceAgreementWrapper extends FinanceAgreement implements IWrapper<FinanceAgreement> {

    private String feeTemplate;

    public String getFeeTemplate() {
        return feeTemplate;
    }

    public void setFeeTemplate(String feeTemplate) {
        this.feeTemplate = feeTemplate;
    }
}
