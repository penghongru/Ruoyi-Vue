package com.ruoyi.business.domain;

import io.swagger.annotations.ApiModel;

@ApiModel("首页店铺订单统计")
public class StoreSum {
    private String name;
    private Integer preCount;
    private Integer outCount;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPreCount() {
        return preCount;
    }

    public void setPreCount(Integer preCount) {
        this.preCount = preCount;
    }

    public Integer getOutCount() {
        return outCount;
    }

    public void setOutCount(Integer outCount) {
        this.outCount = outCount;
    }
}
