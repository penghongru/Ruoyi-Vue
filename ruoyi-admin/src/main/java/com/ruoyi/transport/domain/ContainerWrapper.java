package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.domain.Product;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.store.domain.StoreOutboundWrapper;
import com.ruoyi.store.domain.StoreStorageWrapper;

import java.util.List;

public class ContainerWrapper extends Container implements AppendixWrapper {

    private ContainerWrapper parentContainerInfo;
    // todo 海运信息
    private Product productInfo;
    private StoreOutboundWrapper outboundInfo;
    private SysUser packagePrincipalInfo;
    private SysUser inspectPrincipalInfo;
    private CompanyWrapper startStoreInfo;
    // todo 启运仓库陆运
    private SysUser startPortPoundPrincipalInfo;
    private CompanyWrapper startPortInfo;
    private CompanyWrapper targetPortInfo;
    private SysUser targetPortPoundPrincipalInfo;
    private SysUser unloadPrincipalInfo;
    private CompanyWrapper targetStoreInfo;
    // todo 目的仓库陆运
    private StoreStorageWrapper storageInfo;

    public ContainerWrapper getParentContainerInfo() {
        return parentContainerInfo;
    }

    public void setParentContainerInfo(ContainerWrapper parentContainerInfo) {
        this.parentContainerInfo = parentContainerInfo;
    }

    public Product getProductInfo() {
        return productInfo;
    }

    public void setProductInfo(Product productInfo) {
        this.productInfo = productInfo;
    }

    public StoreOutboundWrapper getOutboundInfo() {
        return outboundInfo;
    }

    public void setOutboundInfo(StoreOutboundWrapper outboundInfo) {
        this.outboundInfo = outboundInfo;
    }

    public SysUser getPackagePrincipalInfo() {
        return packagePrincipalInfo;
    }

    public void setPackagePrincipalInfo(SysUser packagePrincipalInfo) {
        this.packagePrincipalInfo = packagePrincipalInfo;
    }

    public SysUser getInspectPrincipalInfo() {
        return inspectPrincipalInfo;
    }

    public void setInspectPrincipalInfo(SysUser inspectPrincipalInfo) {
        this.inspectPrincipalInfo = inspectPrincipalInfo;
    }

    public CompanyWrapper getStartStoreInfo() {
        return startStoreInfo;
    }

    public void setStartStoreInfo(CompanyWrapper startStoreInfo) {
        this.startStoreInfo = startStoreInfo;
    }

    public SysUser getStartPortPoundPrincipalInfo() {
        return startPortPoundPrincipalInfo;
    }

    public void setStartPortPoundPrincipalInfo(SysUser startPortPoundPrincipalInfo) {
        this.startPortPoundPrincipalInfo = startPortPoundPrincipalInfo;
    }

    public CompanyWrapper getStartPortInfo() {
        return startPortInfo;
    }

    public void setStartPortInfo(CompanyWrapper startPortInfo) {
        this.startPortInfo = startPortInfo;
    }

    public CompanyWrapper getTargetPortInfo() {
        return targetPortInfo;
    }

    public void setTargetPortInfo(CompanyWrapper targetPortInfo) {
        this.targetPortInfo = targetPortInfo;
    }

    public SysUser getTargetPortPoundPrincipalInfo() {
        return targetPortPoundPrincipalInfo;
    }

    public void setTargetPortPoundPrincipalInfo(SysUser targetPortPoundPrincipalInfo) {
        this.targetPortPoundPrincipalInfo = targetPortPoundPrincipalInfo;
    }

    public SysUser getUnloadPrincipalInfo() {
        return unloadPrincipalInfo;
    }

    public void setUnloadPrincipalInfo(SysUser unloadPrincipalInfo) {
        this.unloadPrincipalInfo = unloadPrincipalInfo;
    }

    public CompanyWrapper getTargetStoreInfo() {
        return targetStoreInfo;
    }

    public void setTargetStoreInfo(CompanyWrapper targetStoreInfo) {
        this.targetStoreInfo = targetStoreInfo;
    }

    public StoreStorageWrapper getStorageInfo() {
        return storageInfo;
    }

    public void setStorageInfo(StoreStorageWrapper storageInfo) {
        this.storageInfo = storageInfo;
    }
}
