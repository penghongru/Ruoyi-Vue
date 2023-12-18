package com.ruoyi.store.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class StoreAgreementWrapper extends StoreAgreement implements AppendixWrapper {

    public StoreAgreementWrapper() {
    }

    private CompanyWrapper storeUnitInfo;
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

    public CompanyWrapper getStoreUnitInfo() {
        return storeUnitInfo;
    }

    public void setStoreUnitInfo(CompanyWrapper storeUnitInfo) {
        this.storeUnitInfo = storeUnitInfo;
    }
}
