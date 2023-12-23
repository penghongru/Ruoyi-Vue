package com.ruoyi.finance.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.sell.domain.SalesOrderWrapper;
import com.ruoyi.store.domain.StoreOutboundWrapper;
import com.ruoyi.store.domain.StoreStorageWrapper;
import com.ruoyi.transport.domain.LandTransportWrapper;
import com.ruoyi.transport.domain.SeaTransportWrapper;
import com.ruoyi.transport.domain.ShipOrderWrapper;

import java.util.List;

/**
 * 我司收款账户对象 jiayuhua_company_receive_account
 *
 * @author hongru
 * @date 2023-12-18
 */
public class PaymentBillWrapper extends PaymentBill implements AppendixWrapper {

    private PurchaseOrderWrapper purchaseOrderInfo;
    private StoreStorageWrapper storeStorageInfo;
    private StoreOutboundWrapper storeOutboundInfo;
    private LandTransportWrapper landTransportInfo;
    private SeaTransportWrapper seaTransportInfo;
    private String sourceNum;
    private String sourceCompanyName;


    public PurchaseOrderWrapper getPurchaseOrderInfo() {
        return purchaseOrderInfo;
    }

    public void setPurchaseOrderInfo(PurchaseOrderWrapper purchaseOrderInfo) {
        this.purchaseOrderInfo = purchaseOrderInfo;
    }

    public StoreStorageWrapper getStoreStorageInfo() {
        return storeStorageInfo;
    }

    public void setStoreStorageInfo(StoreStorageWrapper storeStorageInfo) {
        this.storeStorageInfo = storeStorageInfo;
    }

    public StoreOutboundWrapper getStoreOutboundInfo() {
        return storeOutboundInfo;
    }

    public void setStoreOutboundInfo(StoreOutboundWrapper storeOutboundInfo) {
        this.storeOutboundInfo = storeOutboundInfo;
    }

    public LandTransportWrapper getLandTransportInfo() {
        return landTransportInfo;
    }

    public void setLandTransportInfo(LandTransportWrapper landTransportInfo) {
        this.landTransportInfo = landTransportInfo;
    }

    public SeaTransportWrapper getSeaTransportInfo() {
        return seaTransportInfo;
    }

    public void setSeaTransportInfo(SeaTransportWrapper seaTransportInfo) {
        this.seaTransportInfo = seaTransportInfo;
    }

    public String getSourceNum() {
        return sourceNum;
    }

    public void setSourceNum(String sourceNum) {
        this.sourceNum = sourceNum;
    }

    public String getSourceCompanyName() {
        return sourceCompanyName;
    }

    public void setSourceCompanyName(String sourceCompanyName) {
        this.sourceCompanyName = sourceCompanyName;
    }
}
