package com.ruoyi.business.domain.request.body;

public class RelOutboundStorage {

    public RelOutboundStorage() {
    }

    public RelOutboundStorage(Long storageOrderId, Long outboundOrderId, Double productCount) {
        this.storageOrderId = storageOrderId;
        this.outboundOrderId = outboundOrderId;
        this.productCount = productCount;
    }

    private Long storageOrderId;
    private Long outboundOrderId;
    private Double productCount;

    public Long getStorageOrderId() {
        return storageOrderId;
    }

    public void setStorageOrderId(Long storageOrderId) {
        this.storageOrderId = storageOrderId;
    }

    public Long getOutboundOrderId() {
        return outboundOrderId;
    }

    public void setOutboundOrderId(Long outboundOrderId) {
        this.outboundOrderId = outboundOrderId;
    }

    public Double getProductCount() {
        return productCount;
    }

    public void setProductCount(Double productCount) {
        this.productCount = productCount;
    }
}
