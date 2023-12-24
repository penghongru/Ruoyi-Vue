package com.ruoyi.transport.domain;

import com.ruoyi.basic.service.impl.AppendixWrapper;

public class PackageExceptionWrapper extends PackageException implements AppendixWrapper {

    private ContainerWrapper shipPackageInfo;

    public ContainerWrapper getShipPackageInfo() {
        return shipPackageInfo;
    }

    public void setShipPackageInfo(ContainerWrapper shipPackageInfo) {
        this.shipPackageInfo = shipPackageInfo;
    }
}
