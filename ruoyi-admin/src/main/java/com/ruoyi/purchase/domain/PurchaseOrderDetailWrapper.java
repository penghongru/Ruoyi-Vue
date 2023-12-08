package com.ruoyi.purchase.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class PurchaseOrderDetailWrapper extends PurchaseOrderDetail implements AppendixWrapper {

    public PurchaseOrderDetailWrapper() {
    }

    private PurchaseOrderWrapper purchaseOrderInfo;
    private Product product;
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

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @Override
    public void copySource(AppendixSource source) {
        BeanUtils.copyBeanProp(this, source);
    }
}
