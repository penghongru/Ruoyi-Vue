package com.ruoyi.basic.service.impl;

import com.ruoyi.basic.domain.Appendix;

import java.util.List;

public interface AppendixWrapper  extends AppendixSource{

    List<Appendix> getImgList();

    List<Appendix> getFileList();

    void setImgList(List<Appendix> imgList);

    void setFileList(List<Appendix> fileList);

    void copySource(AppendixSource source);
}
