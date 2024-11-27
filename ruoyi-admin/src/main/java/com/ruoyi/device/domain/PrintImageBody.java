package com.ruoyi.device.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("打印机图片打印")
public class PrintImageBody {
    @ApiModelProperty("该参数为需要打印的位图文件的名称")
    private String path;
    @ApiModelProperty("取值范围为   0 ≤ mode  ≤ 3, 48 ≤ mode  ≤ 51")
    private int mode;

    @ApiModelProperty("打印纸大小: 0-100*100;1-150*150;2-200*200")
    private String type = "2";

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getMode() {
        return mode;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
