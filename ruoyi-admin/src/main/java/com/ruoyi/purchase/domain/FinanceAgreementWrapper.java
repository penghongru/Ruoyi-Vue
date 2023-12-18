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

    private CompanyWrapper financeUnitInfo;
    private List<Appendix> imgList;
    private List<Appendix> fileList;

    public List<Appendix> getImgList() {
        return imgList;
    }

    public void setImgList(List<Appendix> imgList) {
        this.imgList = imgList;
    }

    public List<Appendix> getFileList() {
        return fileList;
    }

    public void setFileList(List<Appendix> fileList) {
        this.fileList = fileList;
    }

    @Override
    public void copySource(AppendixSource source) {
        BeanUtils.copyBeanProp(this, source);
    }

    public CompanyWrapper getFinanceUnitInfo() {
        return financeUnitInfo;
    }

    public void setFinanceUnitInfo(CompanyWrapper financeUnitInfo) {
        this.financeUnitInfo = financeUnitInfo;
    }
}
