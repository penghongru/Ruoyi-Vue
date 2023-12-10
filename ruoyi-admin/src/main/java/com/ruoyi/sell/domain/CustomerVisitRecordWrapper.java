package com.ruoyi.sell.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.purchase.domain.Supplier;
import com.ruoyi.sell.domain.CustomerVisitRecord;

import java.util.List;

public class CustomerVisitRecordWrapper extends CustomerVisitRecord implements AppendixWrapper {

    public CustomerVisitRecordWrapper() {
    }

    private CustomerWrapper customerInfo;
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
        BeanUtils.copyBeanProp(this, source);
    }

    public SysUser getPrincipalInfo() {
        return principalInfo;
    }

    public void setPrincipalInfo(SysUser principalInfo) {
        this.principalInfo = principalInfo;
    }

    public CustomerWrapper getCustomerInfo() {
        return customerInfo;
    }

    public void setCustomerInfo(CustomerWrapper customerInfo) {
        this.customerInfo = customerInfo;
    }
}
