package com.ruoyi.business.domain;

import com.ruoyi.business.utils.impl.IWrapper;

public class StorageOrderWrapper extends StorageOrder implements IWrapper<StorageOrder> {

    public StorageOrderWrapper(StorageOrder storageOrder) {
        copySource(storageOrder);
    }

    private Float stack;
    private Double productPrice;

    public Float getStack() {
        return stack;
    }

    public void setStack(Float stack) {
        this.stack = stack;
    }

    public Double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }
}
