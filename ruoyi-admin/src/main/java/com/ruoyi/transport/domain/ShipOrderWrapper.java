package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class ShipOrderWrapper extends ShipOrder implements AppendixWrapper {

    private SysUser principalInfo;
    private ShipCompanyWrapper shipCompanyInfo;
    private PortWrapper startPortInfo;
    private PortWrapper targetPortInfo;
    private TransportPanelWrapper transportPanelInfo;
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

    public ShipCompanyWrapper getShipCompanyInfo() {
        return shipCompanyInfo;
    }

    public void setShipCompanyInfo(ShipCompanyWrapper shipCompanyInfo) {
        this.shipCompanyInfo = shipCompanyInfo;
    }

    public PortWrapper getStartPortInfo() {
        return startPortInfo;
    }

    public void setStartPortInfo(PortWrapper startPortInfo) {
        this.startPortInfo = startPortInfo;
    }

    public PortWrapper getTargetPortInfo() {
        return targetPortInfo;
    }

    public void setTargetPortInfo(PortWrapper targetPortInfo) {
        this.targetPortInfo = targetPortInfo;
    }

    public TransportPanelWrapper getTransportPanelInfo() {
        return transportPanelInfo;
    }

    public void setTransportPanelInfo(TransportPanelWrapper transportPanelInfo) {
        this.transportPanelInfo = transportPanelInfo;
    }
}
