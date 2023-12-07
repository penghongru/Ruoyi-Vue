package com.ruoyi.basic.domain;

import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class PortWrapper extends Port {
    public PortWrapper(Port port) {
        if (port == null) {
            return;
        }
        BeanUtils.copyBeanProp(this, port);
    }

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
}
