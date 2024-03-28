package com.ruoyi.business.domain.request.body;

import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.SalesOrder;
import com.ruoyi.business.domain.Transport;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.utils.impl.IWrapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("运输模型")
public class TransportWrapper extends Transport implements IWrapper<Transport> {

    @ApiModelProperty("运输关联的集装箱")
    private List<Container> containers;
    @ApiModelProperty("运输关联的采购单,仅展示用")
    private List<PurchaseOrder> purchaseOrders;
    @ApiModelProperty("运输关联的销售单,仅展示用")
    private List<SalesOrder> salesOrders;
    @ApiModelProperty("运输费用统计")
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
}
