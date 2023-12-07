package com.ruoyi.basic.domain;

import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class CompanyWrapper  extends Company implements AppendixWrapper {
    public CompanyWrapper() {
    }

    public CompanyWrapper(Company company) {
        BeanUtils.copyBeanProp(this,company);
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

    @Override
    public void copySource(AppendixSource source) {
        BeanUtils.copyBeanProp(this,source);
    }
}
