package com.ruoyi.business.domain;

import io.swagger.annotations.ApiModel;

@ApiModel("首页供应商统计")
public class SupplierSum {
    private String name;
    private Integer productCount;
    private Integer storageCount;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getProductCount() {
        return productCount;
    }

    public void setProductCount(Integer productCount) {
        this.productCount = productCount;
    }

    public Integer getStorageCount() {
        return storageCount;
    }

    public void setStorageCount(Integer storageCount) {
        this.storageCount = storageCount;
    }
}
