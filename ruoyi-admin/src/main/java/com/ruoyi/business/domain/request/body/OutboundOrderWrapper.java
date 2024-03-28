package com.ruoyi.business.domain.request.body;

import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.OutboundOrder;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.utils.impl.IWrapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("出库单模型")
public class OutboundOrderWrapper extends OutboundOrder implements IWrapper<OutboundOrder> {


    @ApiModelProperty("出库单关联的集装箱")
    private List<Container> containers;
    @ApiModelProperty("出库单关联的集装箱采购单信息,仅展示用")
    private List<PurchaseOrder> purchaseOrders;
    @ApiModelProperty("出库单关联的入库单信息")
    private List<RelStorageWrapper> storageWrappers;
    @ApiModelProperty("出库单费用统计")
    private List<SumFeeInfo> sumFeeInfos;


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

    public List<RelStorageWrapper> getStorageWrappers() {
        return storageWrappers;
    }

    public void setStorageWrappers(List<RelStorageWrapper> storageWrappers) {
        this.storageWrappers = storageWrappers;
    }

    public List<SumFeeInfo> getSumFeeInfos() {
        return sumFeeInfos;
    }

    public void setSumFeeInfos(List<SumFeeInfo> sumFeeInfos) {
        this.sumFeeInfos = sumFeeInfos;
    }
}
