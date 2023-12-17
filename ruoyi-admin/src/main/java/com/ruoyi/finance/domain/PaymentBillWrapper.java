package com.ruoyi.finance.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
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
    private ShipOrderWrapper shipOrderInfo;
    private CompanyReceiveAccount companyReceiveAccountInfo;


    public PurchaseOrderWrapper getPurchaseOrderInfo() {
        return purchaseOrderInfo;
    }

    public void setPurchaseOrderInfo(PurchaseOrderWrapper purchaseOrderInfo) {
        this.purchaseOrderInfo = purchaseOrderInfo;
    }

    public ShipOrderWrapper getShipOrderInfo() {
        return shipOrderInfo;
    }

    public void setShipOrderInfo(ShipOrderWrapper shipOrderInfo) {
        this.shipOrderInfo = shipOrderInfo;
    }

    public CompanyReceiveAccount getCompanyReceiveAccountInfo() {
        return companyReceiveAccountInfo;
    }

    public void setCompanyReceiveAccountInfo(CompanyReceiveAccount companyReceiveAccountInfo) {
        this.companyReceiveAccountInfo = companyReceiveAccountInfo;
    }

    @Override
    public List<Appendix> getImgList() {
        return null;
    }

    @Override
    public List<Appendix> getFileList() {
        return null;
    }

    @Override
    public void setImgList(List<Appendix> imgList) {

    }

    @Override
    public void setFileList(List<Appendix> fileList) {

    }
}
