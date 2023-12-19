package com.ruoyi.store.domain;

import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.service.impl.AppendixSource;
import com.ruoyi.basic.service.impl.AppendixWrapper;
import com.ruoyi.common.utils.bean.BeanUtils;

import java.util.List;

public class RelOutboundStorageWrapper extends RelOutboundStorage implements AppendixWrapper {

    public RelOutboundStorageWrapper() {
    }

    public RelOutboundStorageWrapper(StoreStorageWrapper storeStorageInfo, StoreOutbound storeOutboundInfo) {
        this.storeStorageInfo = storeStorageInfo;
        this.storeOutboundInfo = storeOutboundInfo;
    }

    private StoreStorageWrapper storeStorageInfo;
    private StoreOutbound storeOutboundInfo;

    public StoreStorageWrapper getStoreStorageInfo() {
        return storeStorageInfo;
    }

    public void setStoreStorageInfo(StoreStorageWrapper storeStorageInfo) {
        this.storeStorageInfo = storeStorageInfo;
    }

    public StoreOutbound getStoreOutboundInfo() {
        return storeOutboundInfo;
    }

    public void setStoreOutboundInfo(StoreOutbound storeOutboundInfo) {
        this.storeOutboundInfo = storeOutboundInfo;
    }
}
