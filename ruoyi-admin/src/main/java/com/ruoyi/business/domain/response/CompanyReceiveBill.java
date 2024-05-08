package com.ruoyi.business.domain.response;

import com.ruoyi.business.domain.Company;
import com.ruoyi.business.domain.ReceiveBill;
import com.ruoyi.business.utils.impl.IWrapper;

import java.util.List;

public class CompanyReceiveBill extends Company implements IWrapper<Company> {
    public CompanyReceiveBill() {
    }
    public CompanyReceiveBill(Company company) {
        this.copySource(company);
    }

    private List<ReceiveBill> receiveBills;

    public List<ReceiveBill> getReceiveBills() {
        return receiveBills;
    }

    public void setReceiveBills(List<ReceiveBill> receiveBills) {
        this.receiveBills = receiveBills;
    }
}
