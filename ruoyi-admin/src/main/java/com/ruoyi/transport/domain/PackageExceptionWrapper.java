package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class PackageExceptionWrapper extends PackageException implements AppendixWrapper {

    private ContainerWrapper shipPackageInfo;

    public ContainerWrapper getShipPackageInfo() {
        return shipPackageInfo;
    }

    public void setShipPackageInfo(ContainerWrapper shipPackageInfo) {
        this.shipPackageInfo = shipPackageInfo;
    }
}
