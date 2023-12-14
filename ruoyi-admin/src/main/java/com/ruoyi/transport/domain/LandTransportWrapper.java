package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.store.domain.StoreUnitWrapper;

import java.util.List;

public class LandTransportWrapper extends LandTransport implements AppendixWrapper {

    private PortWrapper startPortInfo;
    private PortWrapper targetPortInfo;
    private StoreUnitWrapper startStoreUnitInfo;
    private StoreUnitWrapper targetStoreUnitInfo;
    private ShipOrderWrapper shipOrderInfo;
    private FleetWrapper fleetInfo;
    private ShipPackageWrapper shipPackageInfo;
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

    public StoreUnitWrapper getStartStoreUnitInfo() {
        return startStoreUnitInfo;
    }

    public void setStartStoreUnitInfo(StoreUnitWrapper startStoreUnitInfo) {
        this.startStoreUnitInfo = startStoreUnitInfo;
    }

    public StoreUnitWrapper getTargetStoreUnitInfo() {
        return targetStoreUnitInfo;
    }

    public void setTargetStoreUnitInfo(StoreUnitWrapper targetStoreUnitInfo) {
        this.targetStoreUnitInfo = targetStoreUnitInfo;
    }

    public ShipOrderWrapper getShipOrderInfo() {
        return shipOrderInfo;
    }

    public void setShipOrderInfo(ShipOrderWrapper shipOrderInfo) {
        this.shipOrderInfo = shipOrderInfo;
    }

    public FleetWrapper getFleetInfo() {
        return fleetInfo;
    }

    public void setFleetInfo(FleetWrapper fleetInfo) {
        this.fleetInfo = fleetInfo;
    }

    public ShipPackageWrapper getShipPackageInfo() {
        return shipPackageInfo;
    }

    public void setShipPackageInfo(ShipPackageWrapper shipPackageInfo) {
        this.shipPackageInfo = shipPackageInfo;
    }
}
