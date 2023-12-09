package com.ruoyi.store.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出库对象 jiayuhua_store_outbound
 *
 * @author hongru
 * @date 2023-12-08
 */
public class StoreOutbound extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 出库单号 */
    @Excel(name = "出库单号")
    private String num;

    /** 仓库id */
    @Excel(name = "仓库id")
    private Long storeUnitId;

    /** 出库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outboundDate;

    /** 采购单id */
    @Excel(name = "采购单id")
    private Long purchaseOrderId;

    /** 我司负责人id */
    @Excel(name = "我司负责人id")
    private Long principal;

    /** 出库形式 */
    @Excel(name = "出库形式")
    private String outboundType;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setNum(String num){
        this.num = num;
    }

    public String getNum(){
        return num;
    }
    public void setStoreUnitId(Long storeUnitId){
        this.storeUnitId = storeUnitId;
    }

    public Long getStoreUnitId(){
        return storeUnitId;
    }
    public void setOutboundDate(Date outboundDate){
        this.outboundDate = outboundDate;
    }

    public Date getOutboundDate(){
        return outboundDate;
    }
    public void setPurchaseOrderId(Long purchaseOrderId){
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId(){
        return purchaseOrderId;
    }
    public void setPrincipal(Long principal){
        this.principal = principal;
    }

    public Long getPrincipal(){
        return principal;
    }
    public void setOutboundType(String outboundType){
        this.outboundType = outboundType;
    }

    public String getOutboundType(){
        return outboundType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("num", getNum())
            .append("storeUnitId", getStoreUnitId())
            .append("outboundDate", getOutboundDate())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("principal", getPrincipal())
            .append("outboundType", getOutboundType())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
