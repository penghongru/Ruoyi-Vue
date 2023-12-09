package com.ruoyi.store.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.transport.domain.FleetWrapper;

import java.util.List;

public class StoreStorageInspectionWrapper extends StoreStorageInspection implements AppendixWrapper {

    public StoreStorageInspectionWrapper() {
    }


    private StoreStorageWrapper storeStorageInfo;
    private SysUser gibberellaPrincipalInfo;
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

    public StoreStorageWrapper getStoreStorageInfo() {
        return storeStorageInfo;
    }

    public void setStoreStorageInfo(StoreStorageWrapper storeStorageInfo) {
        this.storeStorageInfo = storeStorageInfo;
    }

    public SysUser getGibberellaPrincipalInfo() {
        return gibberellaPrincipalInfo;
    }

    public void setGibberellaPrincipalInfo(SysUser gibberellaPrincipalInfo) {
        this.gibberellaPrincipalInfo = gibberellaPrincipalInfo;
    }
}
