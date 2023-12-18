package com.ruoyi.basic.domain;

import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;

public class CompanyVisitRecordWrapper extends CompanyVisitRecord implements AppendixWrapper {
    private CompanyWrapper companyInfo;
    private SysUser principalInfo;

    public CompanyWrapper getCompanyInfo() {
        return companyInfo;
    }

    public void setCompanyInfo(CompanyWrapper companyInfo) {
        this.companyInfo = companyInfo;
    }

    public SysUser getPrincipalInfo() {
        return principalInfo;
    }

    public void setPrincipalInfo(SysUser principalInfo) {
        this.principalInfo = principalInfo;
    }
}
