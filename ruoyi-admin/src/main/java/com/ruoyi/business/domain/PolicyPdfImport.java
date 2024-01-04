package com.ruoyi.business.domain;

import javax.validation.constraints.NotBlank;

public class PolicyPdfImport {

    @NotBlank(message = "导入文件不能为空")
    private String fileList;

    public String getFileList() {
        return fileList;
    }

    public void setFileList(String fileList) {
        this.fileList = fileList;
    }
}
