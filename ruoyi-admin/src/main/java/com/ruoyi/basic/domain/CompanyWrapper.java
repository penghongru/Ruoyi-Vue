package com.ruoyi.basic.domain;

import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class CompanyWrapper  extends Company implements AppendixWrapper {
    public CompanyWrapper() {
    }

    public CompanyWrapper(Company company) {
        BeanUtils.copyBeanProp(this,company);
    }

    private SalesAreaWrapper salesAreaInfo;
    private CompanyWrapper deliveryPortInfo;
    private CompanyWrapper startPortInfo;
    private SysUser principalInfo;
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
        BeanUtils.copyBeanProp(this,source);
    }

    public CompanyWrapper getDeliveryPortInfo() {
        return deliveryPortInfo;
    }

    public void setDeliveryPortInfo(CompanyWrapper deliveryPortInfo) {
        this.deliveryPortInfo = deliveryPortInfo;
    }

    public CompanyWrapper getStartPortInfo() {
        return startPortInfo;
    }

    public void setStartPortInfo(CompanyWrapper startPortInfo) {
        this.startPortInfo = startPortInfo;
    }

    public SysUser getPrincipalInfo() {
        return principalInfo;
    }

    public void setPrincipalInfo(SysUser principalInfo) {
        this.principalInfo = principalInfo;
    }

    public SalesAreaWrapper getSalesAreaInfo() {
        return salesAreaInfo;
    }

    public void setSalesAreaInfo(SalesAreaWrapper salesAreaInfo) {
        this.salesAreaInfo = salesAreaInfo;
    }
}
