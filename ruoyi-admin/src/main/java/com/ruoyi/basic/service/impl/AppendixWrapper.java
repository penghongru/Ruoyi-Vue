package com.ruoyi.basic.service.impl;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public interface AppendixWrapper  extends AppendixSource{

    List<Appendix> getImgList();

    List<Appendix> getFileList();

    void setImgList(List<Appendix> imgList);

    void setFileList(List<Appendix> fileList);

    default void copySource(AppendixSource source){
        BeanUtils.copyBeanProp(this, source);
    }
}
