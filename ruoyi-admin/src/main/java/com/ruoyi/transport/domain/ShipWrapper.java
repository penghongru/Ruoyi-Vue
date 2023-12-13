package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.PortWrapper;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class ShipWrapper extends Ship implements AppendixWrapper {

    private ShipCompanyWrapper shipCompanyInfo;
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

    public ShipCompanyWrapper getShipCompanyInfo() {
        return shipCompanyInfo;
    }

    public void setShipCompanyInfo(ShipCompanyWrapper shipCompanyInfo) {
        this.shipCompanyInfo = shipCompanyInfo;
    }
}
