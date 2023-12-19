package com.ruoyi.store.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出入关系库对象 jiayuhua_rel_outbound_storage
 * 
 * @author hongru
 * @date 2023-12-19
 */
public class RelOutboundStorage extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 入库单id */
    private Long storageId;

    /** 出库单id */
    private Long outboundId;

    public void setStorageId(Long storageId){
        this.storageId = storageId;
    }

    public Long getStorageId(){
        return storageId;
    }
    public void setOutboundId(Long outboundId){
        this.outboundId = outboundId;
    }

    public Long getOutboundId(){
        return outboundId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("storageId", getStorageId())
            .append("outboundId", getOutboundId())
            .toString();
    }
}
