package com.ruoyi.business.domain.request.body;

import com.ruoyi.business.domain.Container;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("集装箱查询模型")
public class ContainerQuery extends Container {

    @ApiModelProperty("采购单id")
    private Long purchaseOrderId;
    @ApiModelProperty("入库单id")
    private Long storageOrderId;
    @ApiModelProperty("出库单id")
    private Long outboundOrderId;
    @ApiModelProperty("运输id")
    private Long transportOrderId;
    @ApiModelProperty("销售订单id")
    private Long salesOrderId;

    public Long getPurchaseOrderId() {
        return purchaseOrderId;
    }

    public void setPurchaseOrderId(Long purchaseOrderId) {
        this.purchaseOrderId = purchaseOrderId;
    }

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

    public Long getTransportOrderId() {
        return transportOrderId;
    }

    public void setTransportOrderId(Long transportOrderId) {
        this.transportOrderId = transportOrderId;
    }

    public Long getSalesOrderId() {
        return salesOrderId;
    }

    public void setSalesOrderId(Long salesOrderId) {
        this.salesOrderId = salesOrderId;
    }
}
