package com.ruoyi.transport.domain;

import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.sell.domain.SalesOrderWrapper;

public class LandTransportWrapper extends LandTransport implements AppendixWrapper {

    private PurchaseOrderWrapper purchaseOrderInfo;
    private SalesOrderWrapper salesOrderInfo;
    private CompanyWrapper fleetInfo;
    private Container containerInfo;
    private SysUser principalInfo;
    private CompanyWrapper startPortInfo;
    private CompanyWrapper startStoreInfo;
    private CompanyWrapper targetPortInfo;
    private CompanyWrapper targetStoreInfo;
    private LandTransportWrapper.LandTransportFeeCost feeCost;

    public LandTransportWrapper.LandTransportFeeCost getFeeCost() {
        return feeCost;
    }

    public void setFeeCost(LandTransportWrapper.LandTransportFeeCost feeCost) {
        this.feeCost = feeCost;
    }


    public static class LandTransportFeeCost {
        private double cost = 0.0;
        private double fleetFeeCost = 0.0;
        private double trainLeatherCost = 0.0;
        private double packageFeeCost = 0.0;
        private double unloadFeeCost = 0.0;
        private double extFeeCost = 0.0;
        private double northCost = 0.0;
        private double southCost = 0.0;
        private double southStartPortChargeCost = 0.0;
        private double southStartPortBillCost = 0.0;
        private double southStartPortOrderCost = 0.0;
        private double southStartPortInvoiceCost = 0.0;
        private double southStartPortPoundCost = 0.0;
        private double southStartPortWashCost = 0.0;
        private double southStartPortFixCost = 0.0;
        private double southStartPortExtCost = 0.0;
        private double southTargetPortChargeCost = 0.0;
        private double southTargetPortBillCost = 0.0;
        private double southTargetPortOrderCost = 0.0;
        private double southTargetPortInvoiceCost = 0.0;
        private double southTargetPortPoundCost = 0.0;
        private double southTargetPortDelayCost = 0.0;
        private double southTargetPortWashCost = 0.0;
        private double southTargetPortFixCost = 0.0;
        private double southTargetPortReturnCost = 0.0;
        private double southTargetPortThcCost = 0.0;
        private double southTargetPortInfoCost = 0.0;
        private double southTargetPortExtCost = 0.0;
        private double northStartPortChargeCost = 0.0;
        private double northStartPortBillCost = 0.0;
        private double northStartPortOrderCost = 0.0;
        private double northStartPortInvoiceCost = 0.0;
        private double northStartPortPoundCost = 0.0;
        private double northStartPortDelayCost = 0.0;
        private double northStartPortWashCost = 0.0;
        private double northStartPortFixCost = 0.0;
        private double northStartPortExtCost = 0.0;
        private double northTargetPortChargeCost = 0.0;
        private double northTargetPortBillCost = 0.0;
        private double northTargetPortOrderCost = 0.0;
        private double northTargetPortInvoiceCost = 0.0;
        private double northTargetPortPoundCost = 0.0;
        private double northTargetPortDelayCost = 0.0;
        private double northTargetPortWashCost = 0.0;
        private double northTargetPortFixCost = 0.0;
        private double northTargetPortReturnCost = 0.0;
        private double northTargetPortThcCost = 0.0;
        private double northTargetPortInfoCost = 0.0;
        private double northTargetPortExtCost = 0.0;

        public double getCost() {
            return cost;
        }

        public void setCost(double cost) {
            this.cost = cost;
        }

        public double getFleetFeeCost() {
            return fleetFeeCost;
        }

        public void setFleetFeeCost(double fleetFeeCost) {
            this.fleetFeeCost = fleetFeeCost;
        }

        public double getTrainLeatherCost() {
            return trainLeatherCost;
        }

        public void setTrainLeatherCost(double trainLeatherCost) {
            this.trainLeatherCost = trainLeatherCost;
        }

        public double getPackageFeeCost() {
            return packageFeeCost;
        }

        public void setPackageFeeCost(double packageFeeCost) {
            this.packageFeeCost = packageFeeCost;
        }

        public double getUnloadFeeCost() {
            return unloadFeeCost;
        }

        public void setUnloadFeeCost(double unloadFeeCost) {
            this.unloadFeeCost = unloadFeeCost;
        }

        public double getExtFeeCost() {
            return extFeeCost;
        }

        public void setExtFeeCost(double extFeeCost) {
            this.extFeeCost = extFeeCost;
        }

        public double getNorthCost() {
            return northCost;
        }

        public void setNorthCost(double northCost) {
            this.northCost = northCost;
        }

        public double getSouthCost() {
            return southCost;
        }

        public void setSouthCost(double southCost) {
            this.southCost = southCost;
        }

        public double getSouthStartPortChargeCost() {
            return southStartPortChargeCost;
        }

        public void setSouthStartPortChargeCost(double southStartPortChargeCost) {
            this.southStartPortChargeCost = southStartPortChargeCost;
        }

        public double getSouthStartPortBillCost() {
            return southStartPortBillCost;
        }

        public void setSouthStartPortBillCost(double southStartPortBillCost) {
            this.southStartPortBillCost = southStartPortBillCost;
        }

        public double getSouthStartPortOrderCost() {
            return southStartPortOrderCost;
        }

        public void setSouthStartPortOrderCost(double southStartPortOrderCost) {
            this.southStartPortOrderCost = southStartPortOrderCost;
        }

        public double getSouthStartPortInvoiceCost() {
            return southStartPortInvoiceCost;
        }

        public void setSouthStartPortInvoiceCost(double southStartPortInvoiceCost) {
            this.southStartPortInvoiceCost = southStartPortInvoiceCost;
        }

        public double getSouthStartPortPoundCost() {
            return southStartPortPoundCost;
        }

        public void setSouthStartPortPoundCost(double southStartPortPoundCost) {
            this.southStartPortPoundCost = southStartPortPoundCost;
        }

        public double getSouthStartPortWashCost() {
            return southStartPortWashCost;
        }

        public void setSouthStartPortWashCost(double southStartPortWashCost) {
            this.southStartPortWashCost = southStartPortWashCost;
        }

        public double getSouthStartPortFixCost() {
            return southStartPortFixCost;
        }

        public void setSouthStartPortFixCost(double southStartPortFixCost) {
            this.southStartPortFixCost = southStartPortFixCost;
        }

        public double getSouthStartPortExtCost() {
            return southStartPortExtCost;
        }

        public void setSouthStartPortExtCost(double southStartPortExtCost) {
            this.southStartPortExtCost = southStartPortExtCost;
        }

        public double getSouthTargetPortChargeCost() {
            return southTargetPortChargeCost;
        }

        public void setSouthTargetPortChargeCost(double southTargetPortChargeCost) {
            this.southTargetPortChargeCost = southTargetPortChargeCost;
        }

        public double getSouthTargetPortBillCost() {
            return southTargetPortBillCost;
        }

        public void setSouthTargetPortBillCost(double southTargetPortBillCost) {
            this.southTargetPortBillCost = southTargetPortBillCost;
        }

        public double getSouthTargetPortOrderCost() {
            return southTargetPortOrderCost;
        }

        public void setSouthTargetPortOrderCost(double southTargetPortOrderCost) {
            this.southTargetPortOrderCost = southTargetPortOrderCost;
        }

        public double getSouthTargetPortInvoiceCost() {
            return southTargetPortInvoiceCost;
        }

        public void setSouthTargetPortInvoiceCost(double southTargetPortInvoiceCost) {
            this.southTargetPortInvoiceCost = southTargetPortInvoiceCost;
        }

        public double getSouthTargetPortPoundCost() {
            return southTargetPortPoundCost;
        }

        public void setSouthTargetPortPoundCost(double southTargetPortPoundCost) {
            this.southTargetPortPoundCost = southTargetPortPoundCost;
        }

        public double getSouthTargetPortDelayCost() {
            return southTargetPortDelayCost;
        }

        public void setSouthTargetPortDelayCost(double southTargetPortDelayCost) {
            this.southTargetPortDelayCost = southTargetPortDelayCost;
        }

        public double getSouthTargetPortWashCost() {
            return southTargetPortWashCost;
        }

        public void setSouthTargetPortWashCost(double southTargetPortWashCost) {
            this.southTargetPortWashCost = southTargetPortWashCost;
        }

        public double getSouthTargetPortFixCost() {
            return southTargetPortFixCost;
        }

        public void setSouthTargetPortFixCost(double southTargetPortFixCost) {
            this.southTargetPortFixCost = southTargetPortFixCost;
        }

        public double getSouthTargetPortReturnCost() {
            return southTargetPortReturnCost;
        }

        public void setSouthTargetPortReturnCost(double southTargetPortReturnCost) {
            this.southTargetPortReturnCost = southTargetPortReturnCost;
        }

        public double getSouthTargetPortThcCost() {
            return southTargetPortThcCost;
        }

        public void setSouthTargetPortThcCost(double southTargetPortThcCost) {
            this.southTargetPortThcCost = southTargetPortThcCost;
        }

        public double getSouthTargetPortInfoCost() {
            return southTargetPortInfoCost;
        }

        public void setSouthTargetPortInfoCost(double southTargetPortInfoCost) {
            this.southTargetPortInfoCost = southTargetPortInfoCost;
        }

        public double getSouthTargetPortExtCost() {
            return southTargetPortExtCost;
        }

        public void setSouthTargetPortExtCost(double southTargetPortExtCost) {
            this.southTargetPortExtCost = southTargetPortExtCost;
        }

        public double getNorthStartPortChargeCost() {
            return northStartPortChargeCost;
        }

        public void setNorthStartPortChargeCost(double northStartPortChargeCost) {
            this.northStartPortChargeCost = northStartPortChargeCost;
        }

        public double getNorthStartPortBillCost() {
            return northStartPortBillCost;
        }

        public void setNorthStartPortBillCost(double northStartPortBillCost) {
            this.northStartPortBillCost = northStartPortBillCost;
        }

        public double getNorthStartPortOrderCost() {
            return northStartPortOrderCost;
        }

        public void setNorthStartPortOrderCost(double northStartPortOrderCost) {
            this.northStartPortOrderCost = northStartPortOrderCost;
        }

        public double getNorthStartPortInvoiceCost() {
            return northStartPortInvoiceCost;
        }

        public void setNorthStartPortInvoiceCost(double northStartPortInvoiceCost) {
            this.northStartPortInvoiceCost = northStartPortInvoiceCost;
        }

        public double getNorthStartPortPoundCost() {
            return northStartPortPoundCost;
        }

        public void setNorthStartPortPoundCost(double northStartPortPoundCost) {
            this.northStartPortPoundCost = northStartPortPoundCost;
        }

        public double getNorthStartPortDelayCost() {
            return northStartPortDelayCost;
        }

        public void setNorthStartPortDelayCost(double northStartPortDelayCost) {
            this.northStartPortDelayCost = northStartPortDelayCost;
        }

        public double getNorthStartPortWashCost() {
            return northStartPortWashCost;
        }

        public void setNorthStartPortWashCost(double northStartPortWashCost) {
            this.northStartPortWashCost = northStartPortWashCost;
        }

        public double getNorthStartPortFixCost() {
            return northStartPortFixCost;
        }

        public void setNorthStartPortFixCost(double northStartPortFixCost) {
            this.northStartPortFixCost = northStartPortFixCost;
        }

        public double getNorthStartPortExtCost() {
            return northStartPortExtCost;
        }

        public void setNorthStartPortExtCost(double northStartPortExtCost) {
            this.northStartPortExtCost = northStartPortExtCost;
        }

        public double getNorthTargetPortChargeCost() {
            return northTargetPortChargeCost;
        }

        public void setNorthTargetPortChargeCost(double northTargetPortChargeCost) {
            this.northTargetPortChargeCost = northTargetPortChargeCost;
        }

        public double getNorthTargetPortBillCost() {
            return northTargetPortBillCost;
        }

        public void setNorthTargetPortBillCost(double northTargetPortBillCost) {
            this.northTargetPortBillCost = northTargetPortBillCost;
        }

        public double getNorthTargetPortOrderCost() {
            return northTargetPortOrderCost;
        }

        public void setNorthTargetPortOrderCost(double northTargetPortOrderCost) {
            this.northTargetPortOrderCost = northTargetPortOrderCost;
        }

        public double getNorthTargetPortInvoiceCost() {
            return northTargetPortInvoiceCost;
        }

        public void setNorthTargetPortInvoiceCost(double northTargetPortInvoiceCost) {
            this.northTargetPortInvoiceCost = northTargetPortInvoiceCost;
        }

        public double getNorthTargetPortPoundCost() {
            return northTargetPortPoundCost;
        }

        public void setNorthTargetPortPoundCost(double northTargetPortPoundCost) {
            this.northTargetPortPoundCost = northTargetPortPoundCost;
        }

        public double getNorthTargetPortDelayCost() {
            return northTargetPortDelayCost;
        }

        public void setNorthTargetPortDelayCost(double northTargetPortDelayCost) {
            this.northTargetPortDelayCost = northTargetPortDelayCost;
        }

        public double getNorthTargetPortWashCost() {
            return northTargetPortWashCost;
        }

        public void setNorthTargetPortWashCost(double northTargetPortWashCost) {
            this.northTargetPortWashCost = northTargetPortWashCost;
        }

        public double getNorthTargetPortFixCost() {
            return northTargetPortFixCost;
        }

        public void setNorthTargetPortFixCost(double northTargetPortFixCost) {
            this.northTargetPortFixCost = northTargetPortFixCost;
        }

        public double getNorthTargetPortReturnCost() {
            return northTargetPortReturnCost;
        }

        public void setNorthTargetPortReturnCost(double northTargetPortReturnCost) {
            this.northTargetPortReturnCost = northTargetPortReturnCost;
        }

        public double getNorthTargetPortThcCost() {
            return northTargetPortThcCost;
        }

        public void setNorthTargetPortThcCost(double northTargetPortThcCost) {
            this.northTargetPortThcCost = northTargetPortThcCost;
        }

        public double getNorthTargetPortInfoCost() {
            return northTargetPortInfoCost;
        }

        public void setNorthTargetPortInfoCost(double northTargetPortInfoCost) {
            this.northTargetPortInfoCost = northTargetPortInfoCost;
        }

        public double getNorthTargetPortExtCost() {
            return northTargetPortExtCost;
        }

        public void setNorthTargetPortExtCost(double northTargetPortExtCost) {
            this.northTargetPortExtCost = northTargetPortExtCost;
        }
    }



    public PurchaseOrderWrapper getPurchaseOrderInfo() {
        return purchaseOrderInfo;
    }

    public void setPurchaseOrderInfo(PurchaseOrderWrapper purchaseOrderInfo) {
        this.purchaseOrderInfo = purchaseOrderInfo;
    }

    public SalesOrderWrapper getSalesOrderInfo() {
        return salesOrderInfo;
    }

    public void setSalesOrderInfo(SalesOrderWrapper salesOrderInfo) {
        this.salesOrderInfo = salesOrderInfo;
    }

    public CompanyWrapper getFleetInfo() {
        return fleetInfo;
    }

    public void setFleetInfo(CompanyWrapper fleetInfo) {
        this.fleetInfo = fleetInfo;
    }

    public Container getContainerInfo() {
        return containerInfo;
    }

    public void setContainerInfo(Container containerInfo) {
        this.containerInfo = containerInfo;
    }

    public SysUser getPrincipalInfo() {
        return principalInfo;
    }

    public void setPrincipalInfo(SysUser principalInfo) {
        this.principalInfo = principalInfo;
    }

    public CompanyWrapper getStartPortInfo() {
        return startPortInfo;
    }

    public void setStartPortInfo(CompanyWrapper startPortInfo) {
        this.startPortInfo = startPortInfo;
    }

    public CompanyWrapper getStartStoreInfo() {
        return startStoreInfo;
    }

    public void setStartStoreInfo(CompanyWrapper startStoreInfo) {
        this.startStoreInfo = startStoreInfo;
    }

    public CompanyWrapper getTargetPortInfo() {
        return targetPortInfo;
    }

    public void setTargetPortInfo(CompanyWrapper targetPortInfo) {
        this.targetPortInfo = targetPortInfo;
    }

    public CompanyWrapper getTargetStoreInfo() {
        return targetStoreInfo;
    }

    public void setTargetStoreInfo(CompanyWrapper targetStoreInfo) {
        this.targetStoreInfo = targetStoreInfo;
    }
}
