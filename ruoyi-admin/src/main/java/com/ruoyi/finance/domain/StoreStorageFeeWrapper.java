package com.ruoyi.finance.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.purchase.domain.PurchaseOrderCost;
import com.ruoyi.purchase.domain.PurchaseOrderWrapper;
import com.ruoyi.store.domain.StoreStorageWrapper;

import java.util.List;

/**
 * 我司收款账户对象 jiayuhua_company_receive_account
 *
 * @author hongru
 * @date 2023-12-18
 */
public class StoreStorageFeeWrapper extends StoreStorageFee implements AppendixWrapper {


    private StoreStorageWrapper storeStorageInfo;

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

    public StoreStorageWrapper getStoreStorageInfo() {
        return storeStorageInfo;
    }

    public void setStoreStorageInfo(StoreStorageWrapper storeStorageInfo) {
        this.storeStorageInfo = storeStorageInfo;
    }
}
