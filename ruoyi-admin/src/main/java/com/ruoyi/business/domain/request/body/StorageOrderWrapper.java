package com.ruoyi.business.domain.request.body;

import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.StorageOrder;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.utils.impl.IWrapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("入库单模型")
public class StorageOrderWrapper extends StorageOrder implements IWrapper<StorageOrder> {

    public StorageOrderWrapper() {
    }

    public StorageOrderWrapper(StorageOrder storageOrder) {
        copySource(storageOrder);
    }

    private Double productCount;
    private Double productPrice;
    
    @ApiModelProperty("入库单关联的集装箱")
    private List<Container> containers;
    @ApiModelProperty("入库单关联的集装箱采购单信息,仅展示用")
    private List<PurchaseOrder> purchaseOrders;
    @ApiModelProperty("入库单关联的出库单信息,仅展示用")
    private List<RelOutboundWrapper> outboundOrders;
    @ApiModelProperty("入库单费用统计")
    private List<SumFeeInfo> sumFeeInfos;

    public Double getProductCount() {
        return productCount;
    }

    public void setProductCount(Double productCount) {
        this.productCount = productCount;
    }

    public Double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }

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

    public List<RelOutboundWrapper> getOutboundOrders() {
        return outboundOrders;
    }

    public void setOutboundOrders(List<RelOutboundWrapper> outboundOrders) {
        this.outboundOrders = outboundOrders;
    }

    public List<SumFeeInfo> getSumFeeInfos() {
        return sumFeeInfos;
    }

    public void setSumFeeInfos(List<SumFeeInfo> sumFeeInfos) {
        this.sumFeeInfos = sumFeeInfos;
    }
}
