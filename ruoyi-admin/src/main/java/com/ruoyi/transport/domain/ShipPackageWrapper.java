package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.store.domain.StoreUnitWrapper;

import java.util.List;

public class ShipPackageWrapper extends ShipPackage implements AppendixWrapper {

    private SysUser portPoundPrincipalInfo;
    private SysUser storePoundPrincipalInfo;
    private SysUser unLoadPrincipalInfo;
    private SysUser packagePrincipalInfo;
    private Product productInfo;
    private StoreUnitWrapper packageStoreUnitInfo;
    private PortWrapper packagePortInfo;
    private ShipOrderWrapper shipOrderInfo;
    private FleetWrapper fleetInfo;
    private ShipPackage parentPackageInfo;
    private List<ShipPackage> childPackageList;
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

    public Product getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(Product productInfo) {
        this.productInfo = productInfo;
    }

    public StoreUnitWrapper getPackageStoreUnitInfo() {
        return packageStoreUnitInfo;
    }

    public void setPackageStoreUnitInfo(StoreUnitWrapper packageStoreUnitInfo) {
        this.packageStoreUnitInfo = packageStoreUnitInfo;
    }

    public PortWrapper getPackagePortInfo() {
        return packagePortInfo;
    }

    public void setPackagePortInfo(PortWrapper packagePortInfo) {
        this.packagePortInfo = packagePortInfo;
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


    public ShipPackage getParentPackageInfo() {
        return parentPackageInfo;
    }

    public void setParentPackageInfo(ShipPackage parentPackageInfo) {
        this.parentPackageInfo = parentPackageInfo;
    }

    public List<ShipPackage> getChildPackageList() {
        return childPackageList;
    }

    public void setChildPackageList(List<ShipPackage> childPackageList) {
        this.childPackageList = childPackageList;
    }

    public SysUser getPortPoundPrincipalInfo() {
        return portPoundPrincipalInfo;
    }

    public void setPortPoundPrincipalInfo(SysUser portPoundPrincipalInfo) {
        this.portPoundPrincipalInfo = portPoundPrincipalInfo;
    }

    public SysUser getUnLoadPrincipalInfo() {
        return unLoadPrincipalInfo;
    }

    public void setUnLoadPrincipalInfo(SysUser unLoadPrincipalInfo) {
        this.unLoadPrincipalInfo = unLoadPrincipalInfo;
    }

    public SysUser getStorePoundPrincipalInfo() {
        return storePoundPrincipalInfo;
    }

    public void setStorePoundPrincipalInfo(SysUser storePoundPrincipalInfo) {
        this.storePoundPrincipalInfo = storePoundPrincipalInfo;
    }

    public SysUser getPackagePrincipalInfo() {
        return packagePrincipalInfo;
    }

    public void setPackagePrincipalInfo(SysUser packagePrincipalInfo) {
        this.packagePrincipalInfo = packagePrincipalInfo;
    }
}
