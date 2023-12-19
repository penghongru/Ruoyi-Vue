package com.ruoyi.store.domain;

import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出入关系库对象 jiayuhua_rel_outbound_storage
 *
 * @author hongru
 * @date 2023-12-20
 */
public class RelOutboundStorage extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;


    public RelOutboundStorage() {
    }

    public RelOutboundStorage(Long storageId, Long outboundId, String count) {
        this.storageId = storageId;
        this.outboundId = outboundId;
        this.count = count;
    }

    /** 入库单id */
    private Long storageId;

    /** 出库单id */
    private Long outboundId;

    /** 出库商品数量 */
    @Excel(name = "出库商品数量")
    private String count;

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
    public void setCount(String count){
        this.count = count;
    }

    public String getCount(){
        return count;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("storageId", getStorageId())
                .append("outboundId", getOutboundId())
                .append("count", getCount())
                .toString();
    }

    @Override
    public Long getId() {
        return storageId;
    }
}
