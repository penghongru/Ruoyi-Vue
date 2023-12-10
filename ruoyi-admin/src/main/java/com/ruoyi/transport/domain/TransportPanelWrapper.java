package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.store.domain.StoreUnitWrapper;

import java.util.List;

public class TransportPanelWrapper extends TransportPanel implements AppendixWrapper {

    public TransportPanelWrapper() {
    }

    private PurchaseOrderWrapper purchaseOrderInfo;
    private Product productInfo;
    private StoreUnitWrapper outsetStoreUnitInfo;
    private StoreUnitWrapper destinationStoreUnitInfo;
    private PortWrapper destinationPortInfo;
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

    public PurchaseOrderWrapper getPurchaseOrderInfo() {
        return purchaseOrderInfo;
    }

    public void setPurchaseOrderInfo(PurchaseOrderWrapper purchaseOrderInfo) {
        this.purchaseOrderInfo = purchaseOrderInfo;
    }

    public Product getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(Product productInfo) {
        this.productInfo = productInfo;
    }

    public StoreUnitWrapper getOutsetStoreUnitInfo() {
        return outsetStoreUnitInfo;
    }

    public void setOutsetStoreUnitInfo(StoreUnitWrapper outsetStoreUnitInfo) {
        this.outsetStoreUnitInfo = outsetStoreUnitInfo;
    }

    public StoreUnitWrapper getDestinationStoreUnitInfo() {
        return destinationStoreUnitInfo;
    }

    public void setDestinationStoreUnitInfo(StoreUnitWrapper destinationStoreUnitInfo) {
        this.destinationStoreUnitInfo = destinationStoreUnitInfo;
    }

    public PortWrapper getDestinationPortInfo() {
        return destinationPortInfo;
    }

    public void setDestinationPortInfo(PortWrapper destinationPortInfo) {
        this.destinationPortInfo = destinationPortInfo;
    }
}
