package com.ruoyi.business.domain.request.body;

import com.ruoyi.business.domain.*;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.utils.impl.IWrapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("集装箱新增模版")
public class ContainerWrapper extends Container implements IWrapper<Container> {
    public ContainerWrapper() {
    }
    public ContainerWrapper(Container container) {
        this.copySource(container);
    }


    private List<Pound> pounds;
    @ApiModelProperty("采购单集合")
    private List<PurchaseOrder> purchaseOrders;
    @ApiModelProperty("入库单集合")
    private List<StorageOrder> storageOrders;
    @ApiModelProperty("出库单集合")
    private List<OutboundOrder> outboundOrders;
    @ApiModelProperty("运输单集合")
    private List<Transport> transports;
    @ApiModelProperty("销售单集合")
    private List<SalesOrder> salesOrders;
    @ApiModelProperty("入库单费用统计")
    private List<SumFeeInfo> sumFeeInfos;

    public List<PurchaseOrder> getPurchaseOrders() {
        return purchaseOrders;
    }

    public void setPurchaseOrders(List<PurchaseOrder> purchaseOrders) {
        this.purchaseOrders = purchaseOrders;
    }

    public List<StorageOrder> getStorageOrders() {
        return storageOrders;
    }

    public void setStorageOrders(List<StorageOrder> storageOrders) {
        this.storageOrders = storageOrders;
    }

    public List<OutboundOrder> getOutboundOrders() {
        return outboundOrders;
    }

    public void setOutboundOrders(List<OutboundOrder> outboundOrders) {
        this.outboundOrders = outboundOrders;
    }

    public List<Transport> getTransports() {
        return transports;
    }

    public void setTransports(List<Transport> transports) {
        this.transports = transports;
    }

    public List<SalesOrder> getSalesOrders() {
        return salesOrders;
    }

    public void setSalesOrders(List<SalesOrder> salesOrders) {
        this.salesOrders = salesOrders;
    }

    public List<SumFeeInfo> getSumFeeInfos() {
        return sumFeeInfos;
    }

    public void setSumFeeInfos(List<SumFeeInfo> sumFeeInfos) {
        this.sumFeeInfos = sumFeeInfos;
    }

    public List<Pound> getPounds() {
        return pounds;
    }

    public void setPounds(List<Pound> pounds) {
        this.pounds = pounds;
    }
}
