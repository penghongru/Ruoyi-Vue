package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;

import java.util.List;

public class PortPoundWrapper extends PortPound implements AppendixWrapper {

    private TransportPanelWrapper transportPanelInfo;
    private List<ShipPackageWrapper> shipPackageList;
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

    public SysUser getPrincipalInfo() {
        return principalInfo;
    }

    public void setPrincipalInfo(SysUser principalInfo) {
        this.principalInfo = principalInfo;
    }

    public List<ShipPackageWrapper> getShipPackageList() {
        return shipPackageList;
    }

    public void setShipPackageList(List<ShipPackageWrapper> shipPackageList) {
        this.shipPackageList = shipPackageList;
    }

    public TransportPanelWrapper getTransportPanelInfo() {
        return transportPanelInfo;
    }

    public void setTransportPanelInfo(TransportPanelWrapper transportPanelInfo) {
        this.transportPanelInfo = transportPanelInfo;
    }
}
