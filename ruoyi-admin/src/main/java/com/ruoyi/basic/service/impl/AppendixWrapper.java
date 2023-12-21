package com.ruoyi.basic.service.impl;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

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
        if (Objects.nonNull(source)) {
            BeanUtils.copyBeanProp(this, source);
        }
    }
}
