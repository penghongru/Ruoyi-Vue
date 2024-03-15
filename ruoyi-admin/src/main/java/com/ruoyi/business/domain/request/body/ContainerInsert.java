package com.ruoyi.business.domain.request.body;

import com.ruoyi.business.domain.Container;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("集装箱新增模版")
public class ContainerInsert  extends Container {
    @ApiModelProperty("采购单id集合")
    private List<Long> purchaseOrderIds;
    @ApiModelProperty("入库单id集合")
    private List<Long> storageOrderIds;
    @ApiModelProperty("出库单id集合")
    private List<Long> outboundOrderIds;
    @ApiModelProperty("运输单id集合")
    private List<Long> transportIds;
    @ApiModelProperty("销售单id集合")
    private List<Long> salesOrderIds;

    public List<Long> getPurchaseOrderIds() {
        return purchaseOrderIds;
    }

    public void setPurchaseOrderIds(List<Long> purchaseOrderIds) {
        this.purchaseOrderIds = purchaseOrderIds;
    }

    public List<Long> getStorageOrderIds() {
        return storageOrderIds;
    }

    public void setStorageOrderIds(List<Long> storageOrderIds) {
        this.storageOrderIds = storageOrderIds;
    }

    public List<Long> getOutboundOrderIds() {
        return outboundOrderIds;
    }

    public void setOutboundOrderIds(List<Long> outboundOrderIds) {
        this.outboundOrderIds = outboundOrderIds;
    }

    public List<Long> getTransportIds() {
        return transportIds;
    }

    public void setTransportIds(List<Long> transportIds) {
        this.transportIds = transportIds;
    }

    public List<Long> getSalesOrderIds() {
        return salesOrderIds;
    }

    public void setSalesOrderIds(List<Long> salesOrderIds) {
        this.salesOrderIds = salesOrderIds;
    }
}
