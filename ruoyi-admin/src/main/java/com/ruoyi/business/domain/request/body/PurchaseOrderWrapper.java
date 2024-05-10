package com.ruoyi.business.domain.request.body;

import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.FinanceAgreement;
import com.ruoyi.business.domain.PurchaseOrder;
import com.ruoyi.business.domain.StorageOrder;
import com.ruoyi.business.domain.parse.SumFeeInfo;
import com.ruoyi.business.utils.impl.IWrapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("采购单模型")
public class PurchaseOrderWrapper extends PurchaseOrder implements IWrapper<PurchaseOrder> {
    @ApiModelProperty("库磅统计")
    private double storagePoundTotal;
    @ApiModelProperty("港磅统计")
    private double portPoundTotal;
    @ApiModelProperty("销售磅统计")
    private double salesPoundTotal;
    @ApiModelProperty("采购单关联的集装箱列表")
    private List<Container> containers;
    @ApiModelProperty("采购单关联的融资协议列表")
    private List<FinanceAgreement> financeAgreements;
    @ApiModelProperty("采购单关联的入库单")
    private List<StorageOrder> storageOrders;
    @ApiModelProperty("采购单费用统计")
    private List<SumFeeInfo> sumFeeInfos;

    public List<Container> getContainers() {
        return containers;
    }

    public void setContainers(List<Container> containers) {
        this.containers = containers;
    }

    public List<FinanceAgreement> getFinanceAgreements() {
        return financeAgreements;
    }

    public void setFinanceAgreements(List<FinanceAgreement> financeAgreements) {
        this.financeAgreements = financeAgreements;
    }

    public List<SumFeeInfo> getSumFeeInfos() {
        return sumFeeInfos;
    }

    public void setSumFeeInfos(List<SumFeeInfo> sumFeeInfos) {
        this.sumFeeInfos = sumFeeInfos;
    }

    public List<StorageOrder> getStorageOrders() {
        return storageOrders;
    }

    public void setStorageOrders(List<StorageOrder> storageOrders) {
        this.storageOrders = storageOrders;
    }

    public double getStoragePoundTotal() {
        return storagePoundTotal;
    }

    public void setStoragePoundTotal(double storagePoundTotal) {
        this.storagePoundTotal = storagePoundTotal;
    }

    public double getPortPoundTotal() {
        return portPoundTotal;
    }

    public void setPortPoundTotal(double portPoundTotal) {
        this.portPoundTotal = portPoundTotal;
    }

    public double getSalesPoundTotal() {
        return salesPoundTotal;
    }

    public void setSalesPoundTotal(double salesPoundTotal) {
        this.salesPoundTotal = salesPoundTotal;
    }
}
