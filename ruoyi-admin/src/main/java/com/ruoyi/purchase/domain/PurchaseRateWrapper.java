package com.ruoyi.purchase.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class PurchaseRateWrapper extends PurchaseRate implements AppendixWrapper {

    public PurchaseRateWrapper() {
    }

    private float overallRate;
    private PurchaseOrderWrapper purchaseOrderInfo;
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

    public PurchaseOrderWrapper getPurchaseOrderInfo() {
        return purchaseOrderInfo;
    }

    public void setPurchaseOrderInfo(PurchaseOrderWrapper purchaseOrderInfo) {
        this.purchaseOrderInfo = purchaseOrderInfo;
    }

    public SysUser getEvaluateInfo() {
        return evaluateInfo;
    }

    public void setEvaluateInfo(SysUser evaluateInfo) {
        this.evaluateInfo = evaluateInfo;
    }

    @Override
    public void copySource(AppendixSource source) {
        BeanUtils.copyBeanProp(this, source);
    }

    public float getOverallRate() {
        return overallRate;
    }

    public void setOverallRate(float overallRate) {
        this.overallRate = overallRate;
    }
}
