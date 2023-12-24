package com.ruoyi.transport.domain;

import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.annotation.Excel;

public class ContainerExport extends Container implements AppendixWrapper {
    @Excel(name = "父箱",sort = 1)
    private String parent;
    @Excel(name = "海运",sort = 5)
    private String seatTransport;
    @Excel(name = "商品",sort = 6)
    private String product;
    @Excel(name = "出库单",sort = 9)
    private String outbound;
    @Excel(name = "装箱负责人",sort = 12)
    private String packagePrincipalName;
    @Excel(name = "质检负责人",sort = 30)
    private String inspectPrincipalName;
    @Excel(name = "启运仓库",sort = 32)
    private String startStore;
    @Excel(name = "启运仓陆运",sort = 33)
    private String startLandTransport;
    @Excel(name = "启运港磅负责人",sort = 37)
    private String startPortPoundPrincipalName;
    @Excel(name = "启运港口",sort = 39)
    private String startPort;
    @Excel(name = "目的港口",sort = 67)
    private String targetPort;
    @Excel(name = "目的港磅负责人",sort = 107)
    private String targetPortPoundPrincipalName;
    @Excel(name = "卸船负责人",sort = 111)
    private String unloadPrincipalName;
    @Excel(name = "目的仓库",sort = 112)
    private String targetStore;
    @Excel(name = "目的仓陆运",sort = 113)
    private String targetLandTransport;
    @Excel(name = "入库单",sort = 114)
    private String storage;

    public String getParent() {
        return parent;
    }

    public void setParent(String parent) {
        this.parent = parent;
    }

    public String getSeatTransport() {
        return seatTransport;
    }

    public void setSeatTransport(String seatTransport) {
        this.seatTransport = seatTransport;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getOutbound() {
        return outbound;
    }

    public void setOutbound(String outbound) {
        this.outbound = outbound;
    }

    public String getPackagePrincipalName() {
        return packagePrincipalName;
    }

    public void setPackagePrincipalName(String packagePrincipalName) {
        this.packagePrincipalName = packagePrincipalName;
    }

    public String getInspectPrincipalName() {
        return inspectPrincipalName;
    }

    public void setInspectPrincipalName(String inspectPrincipalName) {
        this.inspectPrincipalName = inspectPrincipalName;
    }

    public String getStartStore() {
        return startStore;
    }

    public void setStartStore(String startStore) {
        this.startStore = startStore;
    }

    public String getStartLandTransport() {
        return startLandTransport;
    }

    public void setStartLandTransport(String startLandTransport) {
        this.startLandTransport = startLandTransport;
    }

    public String getStartPortPoundPrincipalName() {
        return startPortPoundPrincipalName;
    }

    public void setStartPortPoundPrincipalName(String startPortPoundPrincipalName) {
        this.startPortPoundPrincipalName = startPortPoundPrincipalName;
    }

    public String getStartPort() {
        return startPort;
    }

    public void setStartPort(String startPort) {
        this.startPort = startPort;
    }

    public String getTargetPort() {
        return targetPort;
    }

    public void setTargetPort(String targetPort) {
        this.targetPort = targetPort;
    }

    public String getTargetPortPoundPrincipalName() {
        return targetPortPoundPrincipalName;
    }

    public void setTargetPortPoundPrincipalName(String targetPortPoundPrincipalName) {
        this.targetPortPoundPrincipalName = targetPortPoundPrincipalName;
    }

    public String getUnloadPrincipalName() {
        return unloadPrincipalName;
    }

    public void setUnloadPrincipalName(String unloadPrincipalName) {
        this.unloadPrincipalName = unloadPrincipalName;
    }

    public String getTargetStore() {
        return targetStore;
    }

    public void setTargetStore(String targetStore) {
        this.targetStore = targetStore;
    }

    public String getTargetLandTransport() {
        return targetLandTransport;
    }

    public void setTargetLandTransport(String targetLandTransport) {
        this.targetLandTransport = targetLandTransport;
    }

    public String getStorage() {
        return storage;
    }

    public void setStorage(String storage) {
        this.storage = storage;
    }
}
