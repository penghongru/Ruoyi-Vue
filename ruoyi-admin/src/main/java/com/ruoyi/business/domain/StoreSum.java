package com.ruoyi.business.domain;

import io.swagger.annotations.ApiModel;

@ApiModel("首页店铺订单统计")
public class StoreSum {
    private Long id;
    private String name;
    private Integer preCount;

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

    public Integer getPreCount() {
        return preCount;
    }

    public void setPreCount(Integer preCount) {
        this.preCount = preCount;
    }
}
