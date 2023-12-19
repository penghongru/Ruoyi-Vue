package com.ruoyi.purchase.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class FinanceAgreementWrapper extends FinanceAgreement implements AppendixWrapper {

    public FinanceAgreementWrapper() {
    }

    private long count;

    private CompanyWrapper financeUnitInfo;

    public CompanyWrapper getFinanceUnitInfo() {
        return financeUnitInfo;
    }

    public void setFinanceUnitInfo(CompanyWrapper financeUnitInfo) {
        this.financeUnitInfo = financeUnitInfo;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }
}
