package com.ruoyi.sell.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class SalesRateWrapper extends SalesRate implements AppendixWrapper {

    private SalesOrderWrapper salesOrderInfo;
    private CustomerWrapper customerInfo;
    private SysUser evaluateInfo;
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

    public CustomerWrapper getCustomerInfo() {
        return customerInfo;
    }

    public void setCustomerInfo(CustomerWrapper customerInfo) {
        this.customerInfo = customerInfo;
    }

    public SalesOrderWrapper getSalesOrderInfo() {
        return salesOrderInfo;
    }

    public void setSalesOrderInfo(SalesOrderWrapper salesOrderInfo) {
        this.salesOrderInfo = salesOrderInfo;
    }

    public SysUser getEvaluateInfo() {
        return evaluateInfo;
    }

    public void setEvaluateInfo(SysUser evaluateInfo) {
        this.evaluateInfo = evaluateInfo;
    }
}
