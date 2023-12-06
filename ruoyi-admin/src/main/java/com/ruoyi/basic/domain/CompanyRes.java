package com.ruoyi.basic.domain;


import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class CompanyRes extends Company{

    public CompanyRes(Company company) {
        BeanUtils.copyBeanProp(this,company);
    }

    public CompanyRes(CompanyInsert company) {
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
}
