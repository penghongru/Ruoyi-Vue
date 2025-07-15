package com.ruoyi.business.domain;

import io.swagger.annotations.ApiModel;

@ApiModel("首页供应商统计")
public class SupplierSum {
    private Long id;
    private String name;
    private Integer preInCount;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
