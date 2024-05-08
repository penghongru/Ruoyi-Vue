package com.ruoyi.business.domain.request.body;

import com.ruoyi.business.domain.*;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.utils.impl.IWrapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("销售单模型")
public class SalesOrderWrapper extends SalesOrder implements IWrapper<SalesOrder> {

    @ApiModelProperty("销售单关联的集装箱列表")
    private List<Container> containers;
    @ApiModelProperty("销售单关联的采购单列表, 仅展示用")
    private List<PurchaseOrder> purchaseOrders;
    @ApiModelProperty("销售单关联的入库单")
    private List<StorageOrder> storageOrders;
    @ApiModelProperty("销售单关联的出库单")
    private List<OutboundOrder> outboundOrders;
    @ApiModelProperty("销售单关联的运输列表,仅展示用")
    private List<Transport> transports;
    @ApiModelProperty("销售费用统计")
    private List<SumFeeInfo> sumFeeInfos;
    @ApiModelProperty("销售收入统计")
    private List<SumFeeInfo> sumSalesFeeInfos;

    public List<Container> getContainers() {
        return containers;
    }

    public void setContainers(List<Container> containers) {
        this.containers = containers;
    }

    public List<PurchaseOrder> getPurchaseOrders() {
        return purchaseOrders;
    }

    public void setPurchaseOrders(List<PurchaseOrder> purchaseOrders) {
        this.purchaseOrders = purchaseOrders;
    }

    public List<Transport> getTransports() {
        return transports;
    }

    public void setTransports(List<Transport> transports) {
        this.transports = transports;
    }

    public List<SumFeeInfo> getSumFeeInfos() {
        return sumFeeInfos;
    }

    public void setSumFeeInfos(List<SumFeeInfo> sumFeeInfos) {
        this.sumFeeInfos = sumFeeInfos;
    }

    public List<SumFeeInfo> getSumSalesFeeInfos() {
        return sumSalesFeeInfos;
    }

    public void setSumSalesFeeInfos(List<SumFeeInfo> sumSalesFeeInfos) {
        this.sumSalesFeeInfos = sumSalesFeeInfos;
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
}
