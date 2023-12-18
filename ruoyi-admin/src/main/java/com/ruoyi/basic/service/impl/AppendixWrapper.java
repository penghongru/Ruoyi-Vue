package com.ruoyi.basic.service.impl;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.Collections;
import java.util.List;

public interface AppendixWrapper  extends AppendixSource{

    default List<Appendix> getImgList(){
        return Collections.emptyList();
    }

    default List<Appendix> getFileList(){
        return Collections.emptyList();
    }

    default void setImgList(List<Appendix> imgList){};

    default void setFileList(List<Appendix> fileList){}

    default void copySource(AppendixSource source){
        BeanUtils.copyBeanProp(this, source);
    }
}
