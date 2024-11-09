package com.ruoyi.business.domain;

import io.swagger.annotations.ApiModel;

@ApiModel("首页供应商统计")
public class SupplierSum {
    private String name;
    private Integer preInCount;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPreInCount() {
        return preInCount;
    }

    public void setPreInCount(Integer preInCount) {
        this.preInCount = preInCount;
    }
}
